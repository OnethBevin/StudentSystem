package com.Test.Oneth.CrudOperations.Repository;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
public class StudentList {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int sId;
    @Column(nullable = false, length = 150)
    private String sName;
    @Column(nullable = false, length = 254)
    private String sEmail;
    @Column(nullable = false)
    private String sPhoneNO;
    @Column(nullable = false)
    private int sAge;
    @Column(nullable = false)
    private boolean registered;

    public StudentList() {}

    public StudentList(int sId, String sName, String sEmail, String sPhoneNo, int sAge, boolean registered) {
        this.sId = sId;
        this.sName=sName;
        this.sEmail=sEmail;
        this.sPhoneNO=sPhoneNo;
        this.sAge=sAge;
        this.registered=registered;
    }

    public int getSId() {
        return sId;
    }

    public void setSId(int sId) {
        this.sId = sId;
    }

    public String getSName() {
        return sName;
    }

    public void setSName(String sName) {
        this.sName = sName;
    }

    public String getSEmail() {
        return sEmail;
    }

    public void setSEmail(String sEmail) {
        this.sEmail = sEmail;
    }

    public String getSPhoneNO() {
        return sPhoneNO;
    }

    public void setSPhoneNO(String sPhoneNO) {
        this.sPhoneNO = sPhoneNO;
    }

    public int getSAge() {
        return sAge;
    }

    public void setSAge(int sAge) {
        this.sAge = sAge;
    }

    public boolean isRegistered() {
        return registered;
    }

    public void setRegistered(boolean registered) {
        this.registered = registered;
    }
}
