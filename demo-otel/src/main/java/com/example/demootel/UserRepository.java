package com.example.demootel;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestClient;

import javax.sql.DataSource;

@Repository
public class UserRepository {

    private final JdbcClient jdbcClient;
    private final RestClient restClient;

    public UserRepository(DataSource dataSource, RestClient restClient) {
        this.jdbcClient = JdbcClient.create(dataSource);
        this.restClient = restClient;
    }

    public boolean isBankUser(Long id) {
        String sql = """
                  select exists(select *
                from xd_user
                where id = :id
                  and bank_worker_flag = true);
                """;
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(Boolean.class)
                .single();
    }

    public User findUser(Long id) {
        return restClient.get()
                .uri("/bank/users/v1/" + id)
                .retrieve()
                .body(User.class);
    }

    public record User(Long id, String name, Integer age) {
    }
}

