package com.urbancrisis.backend.repo;

import com.urbancrisis.backend.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class JdbcUserRepository implements UserRepo {

    private final JdbcTemplate jdbc;
    private final SimpleJdbcInsert insert;

    public JdbcUserRepository(DataSource ds) {
        this.jdbc = new JdbcTemplate(ds);
    this.insert = new SimpleJdbcInsert(ds).withTableName("users").usingGeneratedKeyColumns("id");
    }

    private final RowMapper<User> mapper = new RowMapper<>() {
        @Override
        public User mapRow(ResultSet rs, int rowNum) throws SQLException {
            User u = new User();
            u.setId(rs.getLong("id"));
            u.setUsername(rs.getString("username"));
            u.setPassword(rs.getString("password"));
            u.setRole(rs.getString("role"));
            return u;
        }
    };

    @Override
    public User save(User user) {
        if (user.getId() == null) {
            Map<String,Object> params = new HashMap<>();
            params.put("username", user.getUsername());
            params.put("password", user.getPassword());
            params.put("role", user.getRole());
            Number id = insert.executeAndReturnKey(params);
            user.setId(id.longValue());
            return user;
        } else {
            jdbc.update("UPDATE users SET username=?,password=?,role=? WHERE id=?", user.getUsername(), user.getPassword(), user.getRole(), user.getId());
            return user;
        }
    }

    @Override
    public Optional<User> findByUsername(String username) {
        var list = jdbc.query("SELECT * FROM users WHERE username = ?", mapper, username);
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }
}
