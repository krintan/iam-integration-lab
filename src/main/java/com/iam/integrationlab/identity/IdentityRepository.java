package com.iam.integrationlab.identity;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class IdentityRepository {

    private final JdbcTemplate jdbcTemplate;

    public IdentityRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Identity> findAllIdentities() {
        String sql = """
                SELECT employee_id, full_name, department, employment_status
                FROM identities
                """;

        return jdbcTemplate.query(sql, (resultSet, rowNumber) -> {

            return new Identity(
                resultSet.getInt("employee_id"),
                resultSet.getString("full_name"),
                resultSet.getString("department"),
                resultSet.getString("employment_status")
            );
        });
    }
}
