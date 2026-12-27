package com.cityvibe.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transports")
@Getter
@Setter
@NoArgsConstructor
public class Transport {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "provider_id")
	private User provider;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "transport_type", nullable = false)
	private TransportType transportType;
	
	@Column(name = "operator_name", nullable = false)
	private String operatorName;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "from_city_id")
	private City fromCity;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "to_city_id")
	private City toCity;
	
	@Column(name = "pickup_latitude", precision = 9, scale = 6)
	private BigDecimal pickupLatitude;
	
	@Column(name = "pickup_longitude", precision = 9, scale = 6)
	private BigDecimal pickupLongitude;
	
	@Column(name = "departure_time")
	private LocalDateTime departureTime;
	
	@Column(name = "arrival_time")
	private LocalDateTime arrivalTime;
	
	@Column(nullable = false)
	private BigDecimal price;
	
	@Column(name = "total_seats")
	private int totalSeats;
	
	@Column(name = "available_seats")
	private int availableSeats;
	
	@Column(name = "is_active")
	private boolean active = true;
	


}
