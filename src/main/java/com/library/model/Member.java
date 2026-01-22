package com.library.model;

import java.time.LocalDate;

public class Member {
    private int id;
    private String memberId;
    private String name;
    private String email;
    private String phone;
    private String address;
    private LocalDate membershipDate;
    private MembershipType membershipType;
    private boolean isActive;
    private double fineBalance;

    public enum MembershipType {
        STUDENT, TEACHER, GENERAL, PREMIUM
    }

    public Member() {
        this.membershipDate = LocalDate.now();
        this.isActive = true;
        this.fineBalance = 0.0;
    }

    public Member(String memberId, String name, String email, String phone,
                  String address, MembershipType membershipType) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.membershipType = membershipType;
        this.membershipDate = LocalDate.now();
        this.isActive = true;
        this.fineBalance = 0.0;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getMembershipDate() {
        return membershipDate;
    }

    public void setMembershipDate(LocalDate membershipDate) {
        this.membershipDate = membershipDate;
    }

    public MembershipType getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(MembershipType membershipType) {
        this.membershipType = membershipType;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public double getFineBalance() {
        return fineBalance;
    }

    public void setFineBalance(double fineBalance) {
        this.fineBalance = fineBalance;
    }

    @Override
    public String toString() {
        return String.format("Member[ID=%d, MemberID=%s, Name='%s', Email='%s', Phone='%s', " +
                        "Type=%s, Active=%s, Fine=%.2f]",
                id, memberId, name, email, phone, membershipType, isActive, fineBalance);
    }
}

