package com.cityvibe.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "city_id")
	private City city;
	
	@Column(name = "full_name", nullable = false)
	private String fullName;
	
	@Column(nullable = false, unique = true)
	private String email;
	
	private String phone;
	
	@Column(name = "password_hash", nullable = false)
	private String passwordHash;
	
	@Enumerated(EnumType.STRING)
	private Role role = Role.USER;
	
	@Column(name = "is_active")
	private boolean active = true;
	
	@Column(name = "created_at")
	private LocalDateTime createdAt = LocalDateTime.now();

	
}
