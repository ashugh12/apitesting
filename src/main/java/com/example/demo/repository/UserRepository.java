
package com.example.demo.repository;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.User;



@Repository
public class UserRepository{
    public final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<User> getAllUser() {
        String sql = "SELECT * FROM users";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            User user = new User();
            user.setId(rs.getLong("id"));
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
            user.setPrimaryMobile(rs.getString("primary_mobile"));
            user.setSecondaryMobile(rs.getString("secondary_mobile"));
            user.setAadhaar(rs.getString("aadhaar"));
            user.setPan(rs.getString("pan"));
            user.setDateOfBirth(rs.getObject("date_of_birth", java.time.LocalDate.class));
            user.setPlaceOfBirth(rs.getString("place_of_birth"));
            user.setCurrentAddress(rs.getString("current_address"));
            user.setPermanentAddress(rs.getString("permanent_address"));
            user.setIsDeleted(rs.getBoolean("is_deleted"));
            user.setCreatedAt(rs.getObject("created_at", java.time.LocalDateTime.class));
            user.setUpdatedAt(rs.getObject("updated_at", java.time.LocalDateTime.class));
            return user;
        });
    }


    public User createUser(User user) {

        String sql = "INSERT INTO users (name, email, primary_mobile, secondary_mobile, aadhaar, pan, date_of_birth, place_of_birth, current_address, permanent_address) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                user.getName(),
                user.getEmail(),
                user.getPrimaryMobile(),
                user.getSecondaryMobile(),
                user.getAadhaar(),
                user.getPan(),
                user.getDateOfBirth(),
                user.getPlaceOfBirth(),
                user.getCurrentAddress(),
                user.getPermanentAddress()
        );
        return user;
    }

    public User getUserById(Long id) {
        String sql = "SELECT * FROM users WHERE id = ?";
    
        return jdbcTemplate.queryForObject(sql, new Object[]{id}, (rs, rowNum) -> {
            User user = new User();
            user.setId(rs.getLong("id"));
            user.setName(rs.getString("name"));
            user.setEmail(rs.getString("email"));
            user.setPrimaryMobile(rs.getString("primary_mobile"));
            user.setSecondaryMobile(rs.getString("secondary_mobile"));
            user.setAadhaar(rs.getString("aadhaar"));
            user.setPan(rs.getString("pan"));
            user.setDateOfBirth(rs.getObject("date_of_birth", java.time.LocalDate.class));
            user.setPlaceOfBirth(rs.getString("place_of_birth"));
            user.setCurrentAddress(rs.getString("current_address"));
            user.setPermanentAddress(rs.getString("permanent_address"));
            user.setIsDeleted(rs.getBoolean("is_deleted"));
    
            if (rs.getTimestamp("created_at") != null) {
                user.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
            }
    
            if (rs.getTimestamp("updated_at") != null) {
                user.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
            }
    
            return user;
        });
    }
    

    public User updateUser(User user) {
        String sql = "UPDATE users SET name = ?, email = ?, primary_mobile = ?, secondary_mobile = ?, aadhaar = ?, pan = ?, date_of_birth = ?, place_of_birth = ?, current_address = ?, permanent_address = ? WHERE id = ?";
        jdbcTemplate.update(sql,
                user.getName(),
                user.getEmail(),
                user.getPrimaryMobile(),
                user.getSecondaryMobile(),
                user.getAadhaar(),
                user.getPan(),
                user.getDateOfBirth(),
                user.getPlaceOfBirth(),
                user.getCurrentAddress(),
                user.getPermanentAddress(),
                user.getId()
        );
        return user;
    }
}