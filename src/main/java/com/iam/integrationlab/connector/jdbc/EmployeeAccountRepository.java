package com.iam.integrationlab.connector.jdbc;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


@Repository 
public class EmployeeAccountRepository {


    private final JdbcTemplate jdbcTemplate;

    public EmployeeAccountRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;

    }

    public List<EmployeeAccount> findAllAccounts(){

        String sql="""
                SELECT employee_id, username, department, status
                FROM employee_accounts
                """;


        return jdbcTemplate.query(sql, (resultSet, rowNumber) -> {

            return new EmployeeAccount(
                resultSet.getInt("employee_id"),
                resultSet.getString("username"),
                resultSet.getString("department"),
                resultSet.getString("status")
            );


        });
        

    }

    public List<EmployeeAccount> findAllAccountsByDepartment(String department){

        String sql="""
                SELECT employee_id, username, department, status
                FROM employee_accounts
                WHERE department=?
                """;


        return jdbcTemplate.query(sql, (resultSet, rowNumber) -> {

            return new EmployeeAccount(
                resultSet.getInt("employee_id"),
                resultSet.getString("username"),
                resultSet.getString("department"),
                resultSet.getString("status")
            );
        }, department);
        
    }

    public EmployeeAccount findAccountByEmployeeId(int employeeId) {

    String sql = """
            SELECT employee_id, username, department, status
            FROM employee_accounts
            WHERE employee_id = ?
            """;

    return jdbcTemplate.queryForObject(sql, (resultSet, rowNumber) -> {

        return new EmployeeAccount(
                resultSet.getInt("employee_id"),
                resultSet.getString("username"),
                resultSet.getString("department"),
                resultSet.getString("status")
        );

    }, employeeId);
}

}
