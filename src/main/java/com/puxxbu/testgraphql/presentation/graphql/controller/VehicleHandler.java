package com.puxxbu.testgraphql.presentation.graphql.controller;


import com.puxxbu.testgraphql.domain.Brand;
import com.puxxbu.testgraphql.domain.CarCatalogue;
import com.puxxbu.testgraphql.domain.Vehicle;
import com.puxxbu.testgraphql.domain.VehicleType;
import com.puxxbu.testgraphql.usecase.BrandService;
import com.puxxbu.testgraphql.usecase.CarCatalogueService;
import com.puxxbu.testgraphql.usecase.VehicleService;
import com.puxxbu.testgraphql.usecase.VehicleTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class VehicleHandler {

    private final VehicleService vehicleService;

    private final CarCatalogueService carCatalogueService;

    // Vehicle queries
    @QueryMapping
    public List<Vehicle> getCars() {
        return vehicleService.getCars();
    }

    @QueryMapping
    public Optional<Vehicle> getCarById(@Argument Long id) {
        return vehicleService.getCarById(id);
    }

    // CarCatalogue queries
    @QueryMapping
    public List<CarCatalogue> getCatalogue() {
        return carCatalogueService.getCatalogue();
    }

    @QueryMapping
    public Optional<CarCatalogue> getCatalogueById(@Argument Long id) {
        return carCatalogueService.getCatalogueById(id);
    }

    // Resolve relationships
    @SchemaMapping
    public Brand brand(Vehicle vehicle) {
        return vehicle.getBrand();
    }

    @SchemaMapping
    public VehicleType type(Vehicle vehicle) {
        return vehicle.getType();
    }

    @SchemaMapping
    public CarCatalogue catalogue(Vehicle vehicle) {
        return vehicle.getCarCatalogue();
    }

    @SchemaMapping
    public Vehicle vehicle(CarCatalogue carCatalogue) {
        return carCatalogue.getVehicle();
    }
}