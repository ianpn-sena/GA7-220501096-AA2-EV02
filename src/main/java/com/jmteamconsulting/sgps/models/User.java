package com.jmteamconsulting.sgps.models;

import jakarta.validation.constraints.NotNull;
import javax.persistence.Basic;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.GenerationType;

@Entity
public class User implements Serializable {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false)
    String idNumber;
    
    @Column(nullable = false)
    String email;
    
    @Column(nullable = false)
    String firstName;
    
    String middleName;
    
    @Column(nullable = false)
    String firstLastName;
    
    String secondLastName;
    
    @Column(nullable = false)
    String phoneNumber;
    
    @Column(nullable = false)
    String country;
    
    @Column(nullable = false)
    String department;
    
    @Column(nullable = false)
    String city;
    
    @Column(nullable = false)
    String address1;
    
    String address2;
    String zipCode;
    
    public User() {
        
    }
    
    public User(Long id, String idNumber, String email, String firstName, String middleName, String firstLastName, String secondLastName, String phoneNumber, String country, String department, String city, String address1, String address2, String zipCode) {
        this.id = id;
        this.idNumber = idNumber == null ? null : (idNumber.trim().equals("") ? null : idNumber.trim());
        this.email = email == null ? null : (email.trim().equals("") ? null : email.trim());
        this.firstName = firstName == null ? null : (firstName.trim().equals("") ? null : firstName.trim());
        this.middleName = middleName == null ? null : (middleName.trim().equals("") ? null : middleName.trim());
        this.firstLastName = firstLastName == null ? null : (firstLastName.trim().equals("") ? null : firstLastName.trim());
        this.secondLastName = secondLastName == null ? null : (secondLastName.trim().equals("") ? null : secondLastName.trim());
        this.phoneNumber = phoneNumber == null ? null : (phoneNumber.trim().equals("") ? null : phoneNumber.trim());
        this.country = country == null ? null : (country.trim().equals("") ? null : country.trim());
        this.department = department == null ? null : (department.trim().equals("") ? null : department.trim());
        this.city = city == null ? null : (city.trim().equals("") ? null : city.trim());
        this.address1 = address1 == null ? null : (address1.trim().equals("") ? null : address1.trim());
        this.address2 = address2 == null ? null : (address2.trim().equals("") ? null : address2.trim());
        this.zipCode = zipCode == null ? null : (zipCode.trim().equals("") ? null : zipCode.trim());
    }

    public User(String idNumber, String email, String firstName, String middleName, String firstLastName, String secondLastName, String phoneNumber, String country, String department, String city, String address1, String address2, String zipCode) {
        this(null, idNumber, email, firstName, middleName, firstLastName, secondLastName, phoneNumber, country, department, city, address1, address2, zipCode);
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber == null ? null : (idNumber.trim().equals("") ? null : idNumber.trim());
    }

    public void setEmail(String email) {
        this.email = email == null ? null : (email.trim().equals("") ? null : email.trim());
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName == null ? null : (firstName.trim().equals("") ? null : firstName.trim());
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName == null ? null : (middleName.trim().equals("") ? null : middleName.trim());
    }

    public void setFirstLastName(String firstLastName) {
        this.firstLastName = firstLastName == null ? null : (firstLastName.trim().equals("") ? null : firstLastName.trim());
    }

    public void setSecondLastName(String secondLastName) {
        this.secondLastName = secondLastName == null ? null : (secondLastName.trim().equals("") ? null : secondLastName.trim());
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber == null ? null : (phoneNumber.trim().equals("") ? null : phoneNumber.trim());
    }

    public void setCountry(String country) {
        this.country = country == null ? null : (country.trim().equals("") ? null : country.trim());
    }

    public void setDepartment(String department) {
        this.department = department == null ? null : (department.trim().equals("") ? null : department.trim());
    }

    public void setCity(String city) {
        this.city = city == null ? null : (city.trim().equals("") ? null : city.trim());
    }

    public void setAddress1(String address1) {
        this.address1 = address1 == null ? null : (address1.trim().equals("") ? null : address1.trim());
    }

    public void setAddress2(String address2) {
        this.address2 = address2 == null ? null : (address2.trim().equals("") ? null : address2.trim());
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode == null ? null : (zipCode.trim().equals("") ? null : zipCode.trim());
    }

    public Long getId() {
        return id;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getFirstLastName() {
        return firstLastName;
    }

    public String getSecondLastName() {
        return secondLastName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getCountry() {
        return country;
    }

    public String getDepartment() {
        return department;
    }

    public String getCity() {
        return city;
    }

    public String getAddress1() {
        return address1;
    }

    public String getAddress2() {
        return address2;
    }

    public String getZipCode() {
        return zipCode;
    }
}
