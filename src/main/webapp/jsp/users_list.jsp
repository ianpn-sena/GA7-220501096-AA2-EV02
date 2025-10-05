<%@page import="com.jmteamconsulting.sgps.models.User"%>
<%@page import="java.util.List"%>
<%@page contentType="application/json" pageEncoding="UTF-8"%>
[
    <%
        List<User> users = (List<User>) request.getAttribute("users");
        User user;
        
        for (int i = 0; i < users.size(); i++) {
            user = users.get(i);
            
            %>
                {
                    "id": "<%= user.getId() %>",
                    "idNumber": "<%= user.getIdNumber() %>",
                    "email": "<%= user.getEmail() %>",
                    "firstName": "<%= user.getFirstName() %>",
                    "middleName": "<%= user.getMiddleName() %>",
                    "firstLastName": "<%= user.getFirstLastName() %>",
                    "secondLastName": "<%= user.getSecondLastName() %>",
                    "phoneNumber": "<%= user.getPhoneNumber() %>",
                    "country": "<%= user.getCountry() %>",
                    "department": "<%= user.getDepartment() %>",
                    "city": "<%= user.getCity() %>",
                    "address1": "<%= user.getAddress1() %>",
                    "address2": "<%= user.getAddress2() %>",
                    "zipCode": "<%= user.getZipCode() %>"
                }
            <%
                
            if (i < users.size() - 1) {
                %>,<%             
            }
        }
    %>
]