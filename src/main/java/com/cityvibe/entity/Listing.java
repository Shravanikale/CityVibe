package com.cityvibe.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;


@Entity
@Table(name = "listings")
@Getter
@Setter
@NoArgsConstructor
public class Listing {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "city_id")
	private City city;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "owner_id")
	private User owner;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "listing_type", nullable = false)
	private ListingType listingType;
	
	@Column(nullable = false)
	private String name;
	
	@Column(columnDefinition = "TEXT")
	private String description;
	
	private String address;
	
	@Column(nullable = false, precision = 9, scale = 6)
	private BigDecimal latitude;
	
	@Column(nullable = false, precision = 9, scale = 6)
	private BigDecimal longitude;
	
	private BigDecimal price;
	
	@Column(name = "total_units")
	private Integer totalUnits;
	
	@Column(name = "available_units")
	private Integer availableUnits;
	
	@Column(name = "is_active")
	private boolean active = true;
	
	
}
