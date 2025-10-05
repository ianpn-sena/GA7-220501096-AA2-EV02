package com.jmteamconsulting.sgps.servlets;

import com.jmteamconsulting.sgps.controller.UserController;
import com.jmteamconsulting.sgps.models.User;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * Define Servlet que responde a solicitudes GET y POST en /usuarios
 * 
 * @author ianpineda
 */
@WebServlet("/usuarios")
@MultipartConfig
public class UsersServlet extends HttpServlet {
    // Obtiene referencia al controlador
    UserController userController = new UserController();
    
    /**
     * Atiende a solicitudes GET.
     * 
     * @param request La solicitud
     * @param response La respuesta que está siendo preparada
     * @throws ServletException Error interno de Servlet en caso de ocurrir
     * @throws IOException Error de entrada o salida en caso de ocurrir
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Obtiene todos los registros User en el sistema
        List<User> users = userController.getUsers();
        
        // Prepara una respuesta, asignando los usuarios como el atributo "user"
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/users_list.jsp");        
        request.setAttribute("users", users);
        
        // Redirige la respuesta al JSP de listado de usuarios, JSON.
        dispatcher.forward(request, response);
    }

    /**
     * Atiende a solicitudes POST.
     * 
     * @param request La solicitud
     * @param response La respuesta que está siend preparada
     * @throws ServletException Error interno de Servlet en caso de ocurrir
     * @throws IOException Error de entrada o salida en caso de ocurrir
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Lee todos los parámetros de User de la solicitud.
        // Note que los nombres de los campos son tales como fueron definidos en el HTML del frontend.
        String idNumber = request.getParameter("form_perfil_numero_de_documento");
        String email = request.getParameter("form_perfil_email");
        String firstName = request.getParameter("form_perfil_primer_nombre");
        String middleName = request.getParameter("form_perfil_segundo_nombre");
        String firstLastName = request.getParameter("form_perfil_primer_apellido");
        String secondLastName = request.getParameter("form_perfil_segundo_apellido");
        String phoneNumber = request.getParameter("form_perfil_numero_de_telefono");
        String country = request.getParameter("form_perfil_pais");
        String department = request.getParameter("form_perfil_departamento");
        String city = request.getParameter("form_perfil_ciudad");
        String address1 = request.getParameter("form_perfil_direccion_1");
        String address2 = request.getParameter("form_perfil_direccion_2");
        String zipCode = request.getParameter("form_perfil_codigo_zip");
        
        // Se crea un nuevo usuario sin ID con los datos leídos de la solicitud.
        // Note que no se está asignando un ID (PK); esto lo maneja la base de datos al crear el registro.
        User user = new User(idNumber, email, firstName, middleName, firstLastName, secondLastName, phoneNumber, country, city, department, address1, address2, zipCode);
        userController.createUser(user);
        
        // Prepara una respuesta
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/users_created.jsp");
        request.setAttribute("user", user);
        
        // Redirige la respuesta al JSP de respuesta de usuario creado, JSON.
        dispatcher.forward(request, response);
    }

    /**
     * Obtiene información básica de la Servlet.
     * 
     * @return Nombre amigable de la Servlet.
     */
    @Override
    public String getServletInfo() {
        return "User Servlet";
    }
}
