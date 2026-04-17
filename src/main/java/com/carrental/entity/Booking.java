package com.carrental.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "booking")
public class Booking {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public User getUser() {
	return user;
}
public void setUser(User user) {
	this.user = user;
}
public Car getCar() {
	return car;
}
public void setCar(Car car) {
	this.car = car;
}
public LocalDate getStartDate() {
	return startDate;
}
public void setStartDate(LocalDate startDate) {
	this.startDate = startDate;
}
public LocalDate getEndDate() {
	return endDate;
}
public void setEndDate(LocalDate endDate) {
	this.endDate = endDate;
}
public double getTotalPrice() {
	return totalPrice;
}
public void setTotalPrice(double totalPrice) {
	this.totalPrice = totalPrice;
}
@ManyToOne
@JoinColumn(name = "user_id")
private User user;


@ManyToOne
@JoinColumn(name = "car_id")
private Car car;


private LocalDate startDate;
private LocalDate endDate;

@Column(name = "total_price")
private double totalPrice;
@Column(name = "status")
private String status; 

@Column
private String paymentStatus;

public String getPaymentStatus() {
	return paymentStatus;
}
public void setPaymentStatus(String paymentStatus) {
	this.paymentStatus = paymentStatus;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}





}
