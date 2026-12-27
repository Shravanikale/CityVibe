package com.cityvibe.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
@Getter
@Setter
@NoArgsConstructor
public class Booking {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "booking_code", nullable = false, unique = true)
	private String bookingCode;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "user_id")
	private User user;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "booking_type", nullable = false)
	private BookingType bookingType;
	
	// exactly one of these three is set (DB CHECK + service validation)
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "event_id")
	private Event event;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "listing_id")
	private Listing listing;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "transport_id")
	private Transport transport;
	
	private int quantity = 1;
	@Column(name = "check_in")
	private LocalDateTime checkIn;
	
	@Column(name = "check_out")
	private LocalDateTime checkOut;
	
	@Column(name = "user_latitude", precision = 9, scale = 6)
	private BigDecimal userLatitude;
	
	@Column(name = "user_longitude", precision = 9, scale = 6)
	private BigDecimal userLongitude;
	
	@Column(name = "distance_km")
	private BigDecimal distanceKm;
	
	@Column(name = "total_amount", nullable = false)
	private BigDecimal totalAmount;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "payment_method")
	private PaymentMethod paymentMethod;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "payment_status")
	private PaymentStatus paymentStatus = PaymentStatus.UNPAID;
	
	@Column(name = "gateway_txn_id")
	private String gatewayTxnId;
	
	@Column(name = "paid_at")
	private LocalDateTime paidAt;
	
	@Enumerated(EnumType.STRING)
	private Status status = Status.PENDING;
	
	@Column(name = "created_at")
	private LocalDateTime createdAt = LocalDateTime.now();

}
