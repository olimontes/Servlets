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
@WebServlet(name = "ServeletConversor", urlPatterns = {"/ServeletConversor"})
public class ServeletConversor extends HttpServlet {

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

        // Parâmetros do formulário
        String valorStr = request.getParameter("valor");
        String unidadeOrigem = request.getParameter("origem");
        String unidadeDestino = request.getParameter("destino");
        
        String mensagem = "";
        Double resultado = null;
        boolean sucesso = false;

        // Se o formulário foi enviado, processa o cálculo
        if (valorStr != null && !valorStr.isEmpty()) {
            try {
                // Converte o valor para número
                double valor = Double.parseDouble(valorStr);

                // Instancia a classe de lógica de negócio e realiza a conversão
                Conversor conversor = new Conversor(valor, unidadeOrigem, unidadeDestino);
                resultado = conversor.converter();
                sucesso = true;

            } catch (NumberFormatException e) {
                mensagem = "Erro: O valor inserido não é um número válido.";
            } catch (IllegalArgumentException e) {
                mensagem = "Erro: " + e.getMessage();
            }
        }

        // --- Geração do HTML ---
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Conversor de Unidades</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Conversor de Unidades</h1>");

        // Formulário HTML para o usuário inserir dados
        out.println("<form method='POST' action='ServeletConversor'>");
        out.println("Valor: <input type='text' name='valor' value='" + (valorStr != null ? valorStr : "") + "'><br><br>");
        out.println("De: ");
        out.println("<select name='origem'>");
        out.println("<option value='celsius' " + ("celsius".equals(unidadeOrigem) ? "selected" : "") + ">Celsius</option>");
        out.println("<option value='fahrenheit' " + ("fahrenheit".equals(unidadeOrigem) ? "selected" : "") + ">Fahrenheit</option>");
        out.println("<option value='metros' " + ("metros".equals(unidadeOrigem) ? "selected" : "") + ">Metros</option>");
        out.println("<option value='centimetros' " + ("centimetros".equals(unidadeOrigem) ? "selected" : "") + ">Centímetros</option>");
        out.println("</select>");
        out.println("Para: ");
        out.println("<select name='destino'>");
        out.println("<option value='fahrenheit' " + ("fahrenheit".equals(unidadeDestino) ? "selected" : "") + ">Fahrenheit</option>");
        out.println("<option value='celsius' " + ("celsius".equals(unidadeDestino) ? "selected" : "") + ">Celsius</option>");
        out.println("<option value='centimetros' " + ("centimetros".equals(unidadeDestino) ? "selected" : "") + ">Centímetros</option>");
        out.println("<option value='metros' " + ("metros".equals(unidadeDestino) ? "selected" : "") + ">Metros</option>");
        out.println("</select><br><br>");
        out.println("<input type='submit' value='Converter'>");
        out.println("</form>");
        
        // Exibe o resultado ou a mensagem de erro
        if (sucesso) {
            out.println("<h2>Resultado: " + String.format("%.2f", resultado) + "</h2>");
        } else if (!mensagem.isEmpty()) {
            out.println("<p style='color:red;'>" + mensagem + "</p>");
        }
        
        out.println("</body>");
        out.println("</html>");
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
