/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import dominio.Pokemon;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author norma
 */
@WebServlet(name = "AgregarPokemon", urlPatterns = {"/agregar-pokemon"})
public class AgregarPokemon extends HttpServlet {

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
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet AgregarPokemon</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet AgregarPokemon at " + request.getContextPath() + "</h1>");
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
        String nombre = request.getParameter("nombre");
        String numero = request.getParameter("numero");
        String tipo = request.getParameter("tipo");
        String urlImagen = request.getParameter("urlImagen");

        if (nombre == null || numero == null || tipo == null || urlImagen == null ||nombre.isEmpty() || numero.isEmpty() || tipo.isEmpty() || urlImagen.isEmpty()) {
            request.setAttribute("error", "Por favor llena todos los campos");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }else{
            Pokemon pokemon = new Pokemon(nombre, numero, tipo, urlImagen);
            Pokemon[] pokemones = {pokemon,
                new Pokemon("Charizard", "006", "Fuego/Volador", "https://www.pokemon.com/static-assets/content-assets/cms2/img/pokedex/full/006.png" ), 
                new Pokemon("Jigglypuff", "039", "Normal/Hada", "https://www.pokemon.com/static-assets/content-assets/cms2/img/pokedex/full/039.png" ),
                new Pokemon("Pikachu", "025", "Eléctrico", "https://www.pokemon.com/static-assets/content-assets/cms2/img/pokedex/full/025.png")};
            request.setAttribute("pokemones", pokemones);
            getServletContext().getRequestDispatcher("/pokemon.jsp")
                        .forward(request, response);
        }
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
