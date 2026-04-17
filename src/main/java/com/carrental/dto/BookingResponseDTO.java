package com.carrental.dto;

import java.time.LocalDate;

public class BookingResponseDTO {
    private Long id;
    private Long carId;
    private Long userId;
    private LocalDate startDate;
    private LocalDate endDate;

 
    public BookingResponseDTO() {
    }

   
    public BookingResponseDTO(Long id, Long carId, Long userId, LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.carId = carId;
        this.userId = userId;
        this.startDate = startDate;
        this.endDate = endDate;
    }

  
    public Long getId() { return id; }
    public Long getCarId() { return carId; }
    public Long getUserId() { return userId; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    
 
    public void setId(Long id) { this.id = id; }
    public void setCarId(Long carId) { this.carId = carId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
}