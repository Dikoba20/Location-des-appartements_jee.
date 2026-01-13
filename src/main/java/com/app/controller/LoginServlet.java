package com.app.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    // 👉 Afficher la page login
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/login.jsp")
               .forward(request, response);
    }

    // 👉 Traiter le formulaire login
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Sécurité anti-null
        if (email == null || password == null) {
            response.sendRedirect(request.getContextPath() + "/login?error=missing");
            return;
        }

        // LOGIN ADMIN (temporaire, sans DB)
        if (email.equals("admin@app.com") && password.equals("admin123")) {

            HttpSession session = request.getSession();
            session.setAttribute("admin", email);

            response.sendRedirect(request.getContextPath() + "/admin/dashboard");

        } else {
            response.sendRedirect(request.getContextPath() + "/login?error=invalid");
        }
    }
}
