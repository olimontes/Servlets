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
@WebServlet(name = "ServeletPonto", urlPatterns = {"/ServeletPonto"})
public class ServeletPonto extends HttpServlet {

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
        
        String x1Str = request.getParameter("x1");
        String y1Str = request.getParameter("y1");
        String x2Str = request.getParameter("x2");
        String y2Str = request.getParameter("y2");
        
        // Se os parâmetros forem nulos, significa que é o primeiro acesso ao servlet.
        // Se houver valores, significa que o formulário foi enviado.
        if (x1Str == null || y1Str == null || x2Str == null || y2Str == null) {
            
            // Exibir o formulário HTML
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Calculadora de Distância</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Calcular Distância entre Pontos</h1>");
            out.println("<form method='POST' action='ServeletPonto'>");
            out.println("<h3>Ponto 1</h3>");
            out.println("Coordenada X: <input type='text' name='x1'><br>");
            out.println("Coordenada Y: <input type='text' name='y1'><br><br>");
            out.println("<h3>Ponto 2</h3>");
            out.println("Coordenada X: <input type='text' name='x2'><br>");
            out.println("Coordenada Y: <input type='text' name='y2'><br><br>");
            out.println("<input type='submit' value='Calcular'>");
            out.println("</form>");
            out.println("</body>");
            out.println("</html>");

        } else {
            // Processar o cálculo, já que o formulário foi enviado
            String mensagem = "";
            double distancia = 0.0;
            boolean sucesso = false;

            try {
                // Tratar entradas vazias
                if (x1Str.isEmpty() || y1Str.isEmpty() || x2Str.isEmpty() || y2Str.isEmpty()) {
                    throw new IllegalArgumentException("Todos os campos devem ser preenchidos.");
                }

                // Converter os parâmetros para double e tratar NumberFormatException
                double x1 = Double.parseDouble(x1Str);
                double y1 = Double.parseDouble(y1Str);
                double x2 = Double.parseDouble(x2Str);
                double y2 = Double.parseDouble(y2Str);

                // Utilizar a classe Ponto para a lógica de negócio
                Ponto ponto = new Ponto(x1, y1, x2, y2);
                distancia = ponto.calcularDistancia();
                sucesso = true;

            } catch (NumberFormatException e) {
                mensagem = "Erro: Por favor, insira números válidos para as coordenadas.";
            } catch (IllegalArgumentException e) {
                mensagem = "Erro: " + e.getMessage();
            }

            // Gerar a página HTML com o resultado ou a mensagem de erro
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Distância entre Pontos</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Cálculo de Distância</h1>");

            if (sucesso) {
                out.println("<p>A distância entre os pontos é: **" + String.format("%.2f", distancia) + "**</p>");
            } else {
                out.println("<p style='color:red;'>" + mensagem + "</p>");
            }

            out.println("<a href='ServeletPonto'>Voltar para o formulário</a>");
            out.println("</body>");
            out.println("</html>");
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
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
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
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
