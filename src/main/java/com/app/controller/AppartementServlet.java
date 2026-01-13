package com.app.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.MultipartConfig;
import java.io.*;
import com.app.dao.AppartementDAO;

@MultipartConfig
public class AppartementServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("add".equals(action)) {

            String numero = request.getParameter("numero");
            String adresse = request.getParameter("adresse");
            int surface = Integer.parseInt(request.getParameter("surface"));
            double prix = Double.parseDouble(request.getParameter("prix"));

            // IMAGE
            Part imagePart = request.getPart("image");
            String imageName = imagePart.getSubmittedFileName();

            String uploadPath = getServletContext().getRealPath("")
                    + "images/appartements/";

            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdirs();

            imagePart.write(uploadPath + imageName);

            AppartementDAO dao = new AppartementDAO();
            dao.ajouterAppartement(numero, adresse, surface, prix, imageName);

            response.sendRedirect("admin/appartements.jsp");
        }
    }
}
