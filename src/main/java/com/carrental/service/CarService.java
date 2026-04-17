package com.carrental.service;

import com.carrental.entity.Car;

import java.util.List;

public interface CarService {

    Car addCar(Car car);

    List<Car> getAllCars();

    void deleteCar(Long id);
}



