package com.example.demootelconsumer;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;

@Repository
public class UserRepository {

    private final JdbcClient jdbcClient;

    public UserRepository(DataSource dataSource) {
        this.jdbcClient = JdbcClient.create(dataSource);
    }

    public User findUser(Long id) {
        String sql = """
                select *
                from xd_user
                where id = :id
                """;
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(User.class)
                .single();
    }

    public record User(Long id, String name, Integer age) {
    }
}

