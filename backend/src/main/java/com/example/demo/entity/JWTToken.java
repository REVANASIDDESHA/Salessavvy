package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "jwt_tokens")
public class JWTToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Specifies that the tokenId will be auto-generated.
    private Integer token_id; // Stores the unique identifier for each token.

    @ManyToOne // Establishes a many-to-one relationship with the User entity.
    @JoinColumn(name = "user_id", nullable = false) // Links the token to a specific user in the Users table.
    private User user; // Represents the user associated with the token.

    @Column(nullable = false) // Ensures that the token cannot be null.
    private String token; // Stores the JWT token string.

    @Column(nullable = false) // Ensures that the expiration time cannot be null.
    private LocalDateTime expiresAt; // Stores the expiration time of the token.

	public JWTToken(Integer tokenId, User user, String token, LocalDateTime expiresAt) {
		super();
		this.token_id = tokenId;
		this.user = user;
		this.token = token;
		this.expiresAt = expiresAt;
	}

	public JWTToken(User user, String token, LocalDateTime expiresAt) {
		super();
		this.user = user;
		this.token = token;
		this.expiresAt = expiresAt;
	}

    public Integer getToken_id() {
		return token_id;
	}

	public void setToken_id(Integer token_id) {
		this.token_id = token_id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getJwt_token() {
		return token;
	}

	public void setJwt_token(String jwt_token) {
		this.token = jwt_token;
	}

	public LocalDateTime getExpiresAt() {
		return expiresAt;
	}

	public void setExpiresAt(LocalDateTime expiresAt) {
		this.expiresAt = expiresAt;
	}

	// Getters and Setters
    public JWTToken() {
		// TODO Auto-generated constructor stub
	}
    
    
}