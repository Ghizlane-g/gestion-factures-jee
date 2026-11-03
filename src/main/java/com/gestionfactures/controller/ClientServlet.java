package com.gestionfactures.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/clients")
public class ClientServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        response.getWriter().println(
                "<!DOCTYPE html>" +
                        "<html>" +
                        "<head><title>Gestion des clients</title></head>" +
                        "<body>" +
                        "<h1>Bienvenue dans la gestion des clients</h1>" +
                        "</body>" +
                        "</html>"
        );
    }
}