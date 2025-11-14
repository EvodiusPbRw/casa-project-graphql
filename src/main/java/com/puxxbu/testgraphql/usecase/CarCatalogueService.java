package com.puxxbu.testgraphql.usecase;

import com.puxxbu.testgraphql.domain.CarCatalogue;
import com.puxxbu.testgraphql.repository.CarCatalogueRepository;
import com.puxxbu.testgraphql.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CarCatalogueService {

    private final CarCatalogueRepository carCatalogueRepository;

    public List<CarCatalogue> getCatalogue() {
        return carCatalogueRepository.findAll();
    }

    public Optional<CarCatalogue> getCatalogueById(Long id) {
        return carCatalogueRepository.findById(id);
    }
}