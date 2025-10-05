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
import java.util.Arrays;
import java.util.List;

@WebServlet("/ususarios")
@MultipartConfig
public class UsersServlet extends HttpServlet {
    UserController userController = new UserController();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/users_list.jsp");
        List<User> users = Arrays.asList(
            new User(1L, "1143358333", "ianpinedanieto@gmail.com", "Ian", null, "Pineda", "Nieto", "3225143936", "Colombia", "Bolívar", "Cartagena", "Dirección", null, "130005"),
            new User(2L, "45445137", "maronipe@gmail.com", "María", "Del Rosario", "Nieto", "Pérez", "3220000000", "Colombia", "Bolívar", "Cartagena", "Dirección", null, "130005")
        );
        
        request.setAttribute("users", users);
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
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
        
        System.out.println(idNumber);
        
        User user = new User(idNumber, email, firstName, middleName, firstLastName, secondLastName, phoneNumber, country, city, department, address1, address2, zipCode);
        userController.createUser(user);
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/users_created.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    public String getServletInfo() {
        return "User Servlet";
    }
}
