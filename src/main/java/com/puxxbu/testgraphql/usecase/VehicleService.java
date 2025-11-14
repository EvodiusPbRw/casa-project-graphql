package com.puxxbu.testgraphql.usecase;

import com.puxxbu.testgraphql.domain.Vehicle;
import com.puxxbu.testgraphql.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public List<Vehicle> getCars() {
        return vehicleRepository.findAll();
    }

    public Optional<Vehicle> getCarById(Long id) {
        return vehicleRepository.findById(id);
    }
}