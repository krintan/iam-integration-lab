package com.iam.integrationlab.connector.jdbc;

public class EmployeeAccount {

    private int employeeId;
    private String username;
    private String department;
    private String status;

    public EmployeeAccount(int employeeId, String username, String department, String status){

        this.employeeId = employeeId;
        this.username = username;
        this.department = department;
        this.status = status;

    }

    public int getEmployeeId(){
        return employeeId;
    }

    public String getUsername(){
        return username;
    }

    public String getDepartment(){
        return department;
    }

    public String getStatus(){
        return status;
    }

}
