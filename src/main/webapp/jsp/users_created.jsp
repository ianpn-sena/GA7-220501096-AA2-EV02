<%@page import="com.jmteamconsulting.sgps.models.User"%>
<%@page contentType="application/json" pageEncoding="UTF-8"%>
<%
    User user = (User) request.getAttribute("user");;

    if (user != null) {
%>
        {
            "id": <%= user.getId() %>,
            "idNumber": "<%= user.getIdNumber() %>",
            "email": "<%= user.getEmail() %>",
            "firstName": "<%= user.getFirstName() %>",
            "middleName": <%= user.getMiddleName() == null ? "null" : "\"%s\"".formatted(user.getMiddleName()) %>,
            "firstLastName": "<%= user.getFirstLastName() %>",
            "secondLastName": <%= user.getSecondLastName() == null ? "null" : "\"%s\"".formatted(user.getSecondLastName()) %>,
            "phoneNumber": "<%= user.getPhoneNumber() %>",
            "country": "<%= user.getCountry() %>",
            "department": "<%= user.getDepartment() %>",
            "city": "<%= user.getCity() %>",
            "address1": "<%= user.getAddress1() %>",
            "address2": <%= user.getAddress2() == null ? "null" : "\"%s\"".formatted(user.getAddress2()) %>,
            "zipCode": "<%= user.getZipCode() %>"
        }
<%
    }
%>