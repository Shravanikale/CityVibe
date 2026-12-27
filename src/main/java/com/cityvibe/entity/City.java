package com.cityvibe.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;


@Entity
@Table(name = "cities")
@Getter
@Setter
@NoArgsConstructor
public class City {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false)
	private String name;
	private String state;
	private String country = "India";
	@Column(nullable = false, precision = 9, scale = 6)
	private BigDecimal latitude;
	@Column(nullable = false, precision = 9, scale = 6)
	private BigDecimal longitude;
	@Column(name = "is_active")
	private boolean active = true;
}
