package com.gym;

public class Member {
    public String fname;
    public String lname;
    public String email;
    public String phone;
    public String gender;
    public String nationality;
    public String age;
    public String language;
    public String contactName;
    public String phoneNumber;
    public String relationship;
    public String membershipType;
    public String startTime;
    public String endTime;
    public String paymentMethod;

    public String getFname() {
        return fname;
    }

    public String getLname() {
        return lname;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getGender() {
        return gender;
    }

    public String getNationality() {
        return nationality;
    }

    public String getAge() {
        return age;
    }

    public String getLanguage() {
        return language;
    }

    public String getContactName() {
        return contactName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getRelationship() {
        return relationship;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public Member(String fname, String lname, String email, String phone, String gender, String nationality, String age, String language, String contactName, String phoneNumber, String relationship, String membershipType, String startTime, String endTime, String paymentMethod) {
        this.fname = fname;
        this.lname = lname;
        this.email = email;
        this.phone = phone;
        this.gender = gender;
        this.nationality = nationality;
        this.age = age;
        this.language = language;
        this.contactName = contactName;
        this.phoneNumber = phoneNumber;
        this.relationship = relationship;
        this.membershipType = membershipType;
        this.startTime = startTime;
        this.endTime = endTime;
        this.paymentMethod = paymentMethod;
    }
}
