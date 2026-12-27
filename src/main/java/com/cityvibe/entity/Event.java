package com.cityvibe.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
public class Event {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "city_id")
	private City city;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "organizer_id")
	private User organizer;
	
	@Column(nullable = false)
	private String title;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Category category;
	
	@Column(columnDefinition = "TEXT")
	private String description;
	
	@Column(name = "venue_name")
	private String venueName;
	
	private String address;
	
	@Column(nullable = false, precision = 9, scale = 6)
	private BigDecimal latitude;
	
	@Column(nullable = false, precision = 9, scale = 6)
	private BigDecimal longitude;
	
	@Column(name = "start_time", nullable = false)
	private LocalDateTime startTime;
	
	@Column(name = "end_time", nullable = false)
	private LocalDateTime endTime;
	
	@Column(name = "ticket_price", nullable = false)
	private BigDecimal ticketPrice;
	
	@Column(name = "total_seats")
	private int totalSeats;
	
	@Column(name = "available_seats")
	private int availableSeats;
	
	@Enumerated(EnumType.STRING)
	private Status status = Status.PUBLISHED;
	
	

}
