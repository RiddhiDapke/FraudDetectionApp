package com.finance.frauddetection.repository;

import com.finance.frauddetection.model.Customer;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CustomerRepository {

    private JdbcTemplate jdbcTemplate;
    private RowMapper<Customer> rowMapper = (rs, rowNum) -> new Customer(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("account_number"),
            rs.getString("registered_country")

    );

    public CustomerRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }



    public List<Customer> getCustomers() {
        return jdbcTemplate.query("SELECT * FROM customer", rowMapper);
    }


    public Customer getCustomerById(int id) {
        return jdbcTemplate.queryForObject("SELECT * FROM customer WHERE id = ?" , rowMapper, id);
    }
}
