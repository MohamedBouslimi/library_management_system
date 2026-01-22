package com.library.model;

import java.time.LocalDate;

public class Librarian {
    private int id;
    private String employeeId;
    private String name;
    private String email;
    private String phone;
    private String username;
    private String password;
    private LocalDate hireDate;
    private boolean isActive;
    private String role;

    public Librarian() {
        this.hireDate = LocalDate.now();
        this.isActive = true;
        this.role = "LIBRARIAN";
    }

    public Librarian(String employeeId, String name, String email, String phone,
                     String username, String password) {
        this.employeeId = employeeId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.username = username;
        this.password = password;
        this.hireDate = LocalDate.now();
        this.isActive = true;
        this.role = "LIBRARIAN";
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return String.format("Librarian[ID=%d, EmployeeID=%s, Name='%s', Username='%s', " +
                        "Email='%s', Role='%s', Active=%s]",
                id, employeeId, name, username, email, role, isActive);
    }
}

