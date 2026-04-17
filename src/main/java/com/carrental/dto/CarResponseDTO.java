package com.carrental.dto;

public class CarResponseDTO {

    private Long id;
    private String carName;
    private String brand;
    private double pricePerDay;
    private String imageUrl;
    private boolean available;

    public CarResponseDTO(Long id, String carName, String brand, double pricePerDay,
                          String imageUrl, boolean available) {
        this.id = id;
        this.carName = carName;
        this.brand = brand;
        this.pricePerDay = pricePerDay;
        this.imageUrl = imageUrl;
        this.available = available;
    }



    public CarResponseDTO(Long id2, String brand2, String model, Double pricePerDay2, String imageUrl2) {
	
	}

	public Long getId() {
        return id;
    }

    public String getCarName() {
        return carName;
    }

    public String getBrand() {
        return brand;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public boolean isAvailable() {
        return available;
    }
}
