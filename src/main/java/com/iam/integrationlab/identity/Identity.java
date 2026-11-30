package com.iam.integrationlab.identity;

public class Identity {

    private int employeeId;
    private String fullName;
    private String department;
    private String employmentStatus;

    public Identity(int employeeId, String fullName, String department, String employmentStatus){
        this.employeeId=employeeId;
        this.fullName=fullName;
        this.department=department;
        this.employmentStatus=employmentStatus;

    }

    public int getEmployeeId(){
        return employeeId;
    }

    public String getFullName(){
        return fullName;
    }

    public String getDepartment(){
        return department;
    }

    public String getEmploymentStatus(){
        return employmentStatus;
    }




}
