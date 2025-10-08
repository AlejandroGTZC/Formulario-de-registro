package com.example.demo;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MiServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String nombre = req.getParameter("nombre");
        String apellido = req.getParameter("apellido");
        String fechaStr = req.getParameter("fecha");

        
        LocalDate fecha = LocalDate.parse(fechaStr, DateTimeFormatter.ISO_LOCAL_DATE);

        
        String clave = nombre.substring(0, 2).toUpperCase()
                    + apellido.substring(0, 1).toUpperCase()
                    + String.valueOf(fecha.getYear()).substring(2)
                    + String.format("%02d", fecha.getMonthValue())
                    + String.format("%02d", fecha.getDayOfMonth());

        resp.setContentType("text/plain");
        resp.getWriter().write("Clave generada: " + clave);
    }
}