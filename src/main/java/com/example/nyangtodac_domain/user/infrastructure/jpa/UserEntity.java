package com.example.nyangtodac_domain.user.infrastructure.jpa;

import com.example.nyangtodac_domain.user.domain.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "Users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer point;

    @Column(nullable = false)
    private String refreshToken;

    private UserEntity(String name, String email, Integer point, String refreshToken) {
        this.name = name;
        this.email = email;
        this.point = point;
        this.refreshToken = refreshToken;
    }

    public User toDomain() {
        return new User(id,  email, name, point, refreshToken);
    }

    public static UserEntity of(String name, String email) {
        return new UserEntity(name, email, 0, "");
    }

    public UserEntity update(String name) {
        this.name = name;
        return this;
    }

    public void spendPoints(Integer point) {
        this.point -= point;
    }

    public void earnPoints(Integer point) {
        this.point += point;
    }

    public void updateRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }
    
}
