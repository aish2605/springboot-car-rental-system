package com.carrental.dto;

public class CarRequestDTO {

    private String carName;
    private String brand;
    private double pricePerDay;
    private String imageUrl;
    private boolean available;

    public CarRequestDTO() {}

    public CarRequestDTO(String carName, String brand, double pricePerDay, String imageUrl, boolean available) {
        this.carName = carName;
        this.brand = brand;
        this.pricePerDay = pricePerDay;
        this.imageUrl = imageUrl;
        this.available = available;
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

	public String getModel() {
	
		return null;
	}
}

