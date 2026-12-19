package com.Test.Oneth.CrudOperations.src;

public class StudentResponse {
    private int sId;
    private String sName;
    private String sEmail;
    private String sPhoneNO;
    private int sAge;
    private boolean registered;

    public StudentResponse(int sId, String sName , String sEmail, String sPhoneNO, int sAge, boolean registered){
        this.sId=sId;
        this.sName=sName;
        this.sEmail=sEmail;
        this.sPhoneNO=sPhoneNO;
        this.sAge=sAge;
        this.registered=registered;
    }

    public int getSId() {
        return sId;
    }

    public String getSName() {
        return sName;
    }

    public String getSEmail() {
        return sEmail;
    }

    public String getSPhoneNO() {
        return sPhoneNO;
    }

    public int getSAge() {
        return sAge;
    }

    public boolean isRegistered() {
        return registered;
    }
}
