package com.puxxbu.testgraphql.repository;

import com.puxxbu.testgraphql.domain.CarCatalogue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CarCatalogueRepository extends JpaRepository<CarCatalogue, Long> {

    Optional<CarCatalogue> findByVehicleId(Long vehicleId);
    
    List<CarCatalogue> findByReadyStock(Boolean readyStock);
    
    List<CarCatalogue> findByStockQuantityGreaterThan(Integer stockQuantity);
    
    @Query("SELECT cc FROM CarCatalogue cc WHERE cc.price BETWEEN :minPrice AND :maxPrice")
    List<CarCatalogue> findByPriceRange(@Param("minPrice") java.math.BigDecimal minPrice, 
                                       @Param("maxPrice") java.math.BigDecimal maxPrice);
    
    @Query("SELECT cc FROM CarCatalogue cc WHERE cc.vehicle.brand.id = :brandId")
    List<CarCatalogue> findByBrandId(@Param("brandId") Long brandId);
    
    @Query("SELECT cc FROM CarCatalogue cc WHERE cc.vehicle.type.id = :typeId")
    List<CarCatalogue> findByTypeId(@Param("typeId") Long typeId);
    
    List<CarCatalogue> findByVehicleNameContainingIgnoreCase(String vehicleName);
}