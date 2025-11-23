

package com.harvesthub.controller;

import com.harvesthub.model.Crop;
import com.harvesthub.service.CropService;
import com.harvesthub.service.CropServiceImpl;
import com.harvesthub.util.FileUploadUtil;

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
