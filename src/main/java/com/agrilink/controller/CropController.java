/*
 * package com.agrilink.controller;
 * 
 * import com.agrilink.model.Crop; import com.agrilink.service.CropService;
 * import com.agrilink.service.CropServiceImpl; import
 * com.agrilink.util.FileUploadUtil;
 * 
 * import java.nio.file.Path; import java.io.IOException; import
 * jakarta.servlet.ServletException; import
 * jakarta.servlet.annotation.MultipartConfig; import
 * jakarta.servlet.annotation.WebServlet; import
 * jakarta.servlet.http.HttpServlet; import
 * jakarta.servlet.http.HttpServletRequest; import
 * jakarta.servlet.http.HttpServletResponse; import jakarta.servlet.http.Part;
 * 
 * 
 * @WebServlet("/uploadImage")
 * 
 * @MultipartConfig( fileSizeThreshold = 1024 * 1024 * 1, // 1MB maxFileSize =
 * 1024 * 1024 * 10, // 10MB maxRequestSize = 1024 * 1024 * 15 // 15MB ) public
 * class CropController extends HttpServlet {
 * 
 * private final CropService cropService = new CropServiceImpl();
 * 
 * @Override protected void doPost(HttpServletRequest request,
 * HttpServletResponse response) throws ServletException, IOException {
 * 
 * // Read form fields String cropName = request.getParameter("cropName"); int
 * quantity = Integer.parseInt(request.getParameter("quantity")); double price =
 * Double.parseDouble(request.getParameter("price")); int farmerId =
 * Integer.parseInt(request.getParameter("farmerId"));
 * 
 * // Read image file Part imagePart = request.getPart("image"); String fileName
 * = Path.of(imagePart.getSubmittedFileName()).getFileName().toString();
 * 
 * // Folder to save images inside project (WebContent/images/crops) String
 * uploadDir = getServletContext().getRealPath("") + "images/crops";
 * 
 * // Save image FileUploadUtil.saveFile(uploadDir, fileName, imagePart);
 * 
 * // Save crop info Crop crop = new Crop(); crop.setCropName(cropName);
 * crop.setQuantity(quantity); crop.setPrice(price); crop.setFarmerId(farmerId);
 * crop.setImagePath("images/crops/" + fileName); // Relative path
 * 
 * boolean isSaved = cropService.addCrop(crop);
 * 
 * if (isSaved) { response.sendRedirect("jsp/marketplace.jsp"); // Redirect to
 * marketplace after upload } else {
 * response.getWriter().println("Error uploading crop. Try again!"); } }
 * 
 * 
 * @WebServlet("/updateCrop")
 * 
 * @MultipartConfig public class UpdateCropController extends HttpServlet {
 * 
 * private CropService cropService = new CropServiceImpl();
 * 
 * protected void doPost(HttpServletRequest request, HttpServletResponse
 * response) throws ServletException, IOException {
 * 
 * int id = Integer.parseInt(request.getParameter("id")); Crop crop =
 * cropService.getCropById(id);
 * 
 * crop.setCropName(request.getParameter("cropName"));
 * crop.setQuantity(Integer.parseInt(request.getParameter("quantity")));
 * crop.setPrice(Double.parseDouble(request.getParameter("price")));
 * crop.setFarmerId(Integer.parseInt(request.getParameter("farmerId")));
 * 
 * Part imagePart = request.getPart("image");
 * 
 * if (imagePart != null && imagePart.getSize() > 0) { String fileName =
 * Path.of(imagePart.getSubmittedFileName()).getFileName().toString(); String
 * uploadDir = getServletContext().getRealPath("") + "images/crops";
 * 
 * FileUploadUtil.saveFile(uploadDir, fileName, imagePart);
 * crop.setImagePath("images/crops/" + fileName); }
 * 
 * cropService.updateCrop(crop);
 * 
 * response.sendRedirect("jsp/marketplace.jsp"); } }
 * 
 * 
 * @WebServlet("/deleteCrop") public class DeleteCropController extends
 * HttpServlet {
 * 
 * private CropService cropService = new CropServiceImpl();
 * 
 * protected void doGet(HttpServletRequest request, HttpServletResponse
 * response) throws IOException {
 * 
 * int id = Integer.parseInt(request.getParameter("id"));
 * cropService.deleteCrop(id);
 * 
 * response.sendRedirect("jsp/marketplace.jsp"); } }
 * 
 * }
 */


package com.agrilink.controller;

import com.agrilink.model.Crop;
import com.agrilink.service.CropService;
import com.agrilink.service.CropServiceImpl;
import com.agrilink.util.FileUploadUtil;

import java.io.IOException;
import java.nio.file.Path;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/CropController")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024 * 1,
        maxFileSize = 1024 * 1024 * 10,
        maxRequestSize = 1024 * 1024 * 15
)
public class CropController extends HttpServlet {

    private final CropService cropService = new CropServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        switch (action) {
            case "create":
                createCrop(request, response);
                break;

            case "update":
                updateCrop(request, response);
                break;

            case "delete":
                deleteCrop(request, response);
                break;

            default:
                response.getWriter().println("INVALID ACTION");
        }
    }

    /*protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("delete".equals(action)) {
            deleteCrop(request, response);
        } else if ("edit".equals(action)) {
            updateCrop(request, response);
        } else {
          //  listCrops(request, response);
        }
    }*/
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("delete".equals(action)) {
            deleteCrop(request, response);
        } else if ("edit".equals(action)) {
            // Fetch crop by id and forward to JSP
            String idStr = request.getParameter("id");
            if (idStr != null && !idStr.isEmpty()) {
                int cropId = Integer.parseInt(idStr);
                Crop crop = cropService.getCropById(cropId);
                request.setAttribute("crop", crop);
                request.setAttribute("mode", "edit");
                request.getRequestDispatcher("/jsp/upload-image.jsp").forward(request, response);
                return;
            }
            response.sendRedirect("jsp/marketplace.jsp");
        } else {
            // Optional: list crops
            response.sendRedirect("jsp/marketplace.jsp");
        }
    }



    // -------------------------------
    //      CREATE CROP
    // -------------------------------
    private void createCrop(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String cropName = request.getParameter("cropName");
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        double price = Double.parseDouble(request.getParameter("price"));
        int farmerId = Integer.parseInt(request.getParameter("farmerId"));

        Part imagePart = request.getPart("image");
        String fileName = Path.of(imagePart.getSubmittedFileName()).getFileName().toString();

        String uploadDir = getServletContext().getRealPath("") + "images/crops";
        FileUploadUtil.saveFile(uploadDir, fileName, imagePart);

        Crop crop = new Crop();
        crop.setCropName(cropName);
        crop.setQuantity(quantity);
        crop.setPrice(price);
        crop.setFarmerId(farmerId);
        crop.setImagePath("images/crops/" + fileName);

        cropService.addCrop(crop);

        response.sendRedirect("jsp/marketplace.jsp");
    }

    // -------------------------------
    //      UPDATE CROP
    // -------------------------------
    private void updateCrop(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	String idStr = request.getParameter("cropId");
    	if(idStr == null || idStr.isEmpty()) {
    	    System.out.println("❌ cropId missing in updateCrop");
    	    response.sendRedirect("jsp/marketplace.jsp");
    	    return;
    	}
    	int cropId = Integer.parseInt(idStr);

      //  int id = Integer.parseInt(request.getParameter("id"));
        Crop crop = cropService.getCropById(cropId);

        crop.setCropName(request.getParameter("cropName"));
        crop.setQuantity(Integer.parseInt(request.getParameter("quantity")));
        crop.setPrice(Double.parseDouble(request.getParameter("price")));
        crop.setFarmerId(Integer.parseInt(request.getParameter("farmerId")));

        Part imagePart = request.getPart("image");

        if (imagePart != null && imagePart.getSize() > 0) {
            String fileName = Path.of(imagePart.getSubmittedFileName()).getFileName().toString();
            String uploadDir = getServletContext().getRealPath("") + "images/crops";

            FileUploadUtil.saveFile(uploadDir, fileName, imagePart);
            crop.setImagePath("images/crops/" + fileName);
        }

        cropService.updateCrop(crop);
        response.sendRedirect("jsp/marketplace.jsp");
    }

    // -------------------------------
    //      DELETE CROP
    // -------------------------------
    private void deleteCrop(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

    	String idStr = request.getParameter("cropId");
    	if(idStr == null || idStr.isEmpty()) {
    	    System.out.println("❌ cropId missing in deleteCrop");
    	    response.sendRedirect("jsp/marketplace.jsp");
    	    return;
    	}
    	int cropId = Integer.parseInt(idStr);

     //   int id = Integer.parseInt(request.getParameter("id"));
        cropService.deleteCrop(cropId);

        response.sendRedirect("jsp/marketplace.jsp");
    }
}
