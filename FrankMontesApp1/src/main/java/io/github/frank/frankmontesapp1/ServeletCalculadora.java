/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package io.github.frank.frankmontesapp1;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author fgabr
 */
@WebServlet(name = "ServeletCalculadora", urlPatterns = {"/ServeletCalculadora"})
public class ServeletCalculadora extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {

            // Pegando parâmetros
            String num1Str = request.getParameter("num1");
            String num2Str = request.getParameter("num2");
            String operacao = request.getParameter("operacao");

            Double resultado = null;
            String mensagem = "";

            if (num1Str != null && num2Str != null && operacao != null) {
                try {
                    double num1 = Double.parseDouble(num1Str);
                    double num2 = Double.parseDouble(num2Str);

                    Calculadora calc = new Calculadora();

                    switch (operacao) {
                        case "soma":
                            resultado = calc.somar(num1, num2);
                            System.out.println(resultado);
                            break;
                        case "subtracao":
                            resultado = calc.subtrair(num1, num2);
                            break;
                        case "multiplicacao":
                            resultado = calc.multiplicar(num1, num2);
                            break;
                        case "divisao":
                            resultado = calc.dividir(num1, num2);

                            break;
                        default:
                            mensagem = "Operação inválida.";
                    }
                } catch (NumberFormatException e) {
                    mensagem = "Erro: insira números válidos.";
                } catch (ArithmeticException e) {
                    mensagem = "Erro: " + e.getMessage();
                }
            }

            // HTML
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Calculadora</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Calculadora</h1>");

            // Formulário
            out.println("<form method='get' action='ServeletCalculadora'>");
            out.println("Número 1: <input type='text' name='num1' value='" + (num1Str != null ? num1Str : "") + "'><br><br>");
            out.println("Número 2: <input type='text' name='num2' value='" + (num2Str != null ? num2Str : "") + "'><br><br>");
            out.println("Operação: ");
            out.println("<select name='operacao'>");
            out.println("<option value='soma'" + ("soma".equals(operacao) ? " selected" : "") + ">Soma</option>");
            out.println("<option value='subtracao'" + ("subtracao".equals(operacao) ? " selected" : "") + ">Subtração</option>");
            out.println("<option value='multiplicacao'" + ("multiplicacao".equals(operacao) ? " selected" : "") + ">Multiplicação</option>");
            out.println("<option value='divisao'" + ("divisao".equals(operacao) ? " selected" : "") + ">Divisão</option>");
            out.println("<input type='submit' value='Calcular'>");
            out.println("</form>");

// Resultado abaixo do formulário
            if (resultado != null) {
                out.println("<h2>Resultado: " + resultado + "</h2>");
            } else if (!mensagem.isEmpty()) {
                out.println("<p style='color:red;'>" + mensagem + "</p>");
            }
        }
    }
        // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
        /**
         * Handles the HTTP <code>GET</code> method.
         *
         * @param request servlet request
         * @param response servlet response
         * @throws ServletException if a servlet-specific error occurs
         * @throws IOException if an I/O error occurs
         */
        @Override
        protected void doGet
        (HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            processRequest(request, response);
        }

        /**
         * Handles the HTTP <code>POST</code> method.
         *
         * @param request servlet request
         * @param response servlet response
         * @throws ServletException if a servlet-specific error occurs
         * @throws IOException if an I/O error occurs
         */
        @Override
        protected void doPost
        (HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            processRequest(request, response);
        }

        /**
         * Returns a short description of the servlet.
         *
         * @return a String containing servlet description
         */
        @Override
        public String getServletInfo
        
            () {
        return "Short description";
        }// </editor-fold>

    
}