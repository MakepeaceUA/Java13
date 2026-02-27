package com.example.jk01;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/calculate")
public class MaxNumberServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("index.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        try {
            String s1 = req.getParameter("num1");
            String s2 = req.getParameter("num2");
            String s3 = req.getParameter("num3");
            String operation = req.getParameter("operation");

            double n1 = Double.parseDouble(s1);
            double n2 = Double.parseDouble(s2);
            double n3 = Double.parseDouble(s3);

            double result = 0;
            String label = "";

            if (operation == null)
            {
                operation = "max";
            }

            switch (operation)
            {
                case "min":
                    result = Math.min(n1, Math.min(n2, n3));
                    label = "Минимум";
                    break;
                case "avg":
                    result = (n1 + n2 + n3) / 3.0;
                    label = "Среднее арифметическое";
                    break;
                case "max":
                default:
                    result = Math.max(n1, Math.max(n2, n3));
                    label = "Максимум";
                    break;
            }

            req.setAttribute("n1", n1);
            req.setAttribute("n2", n2);
            req.setAttribute("n3", n3);
            req.setAttribute("op", operation);

            req.setAttribute("resultVal", result);
            req.setAttribute("resultLabel", label);

        }
        catch (Exception e)
        {

            req.setAttribute("resultVal", "Ошибка ввода");
        }

        req.getRequestDispatcher("index.jsp").forward(req, resp);
    }
}
