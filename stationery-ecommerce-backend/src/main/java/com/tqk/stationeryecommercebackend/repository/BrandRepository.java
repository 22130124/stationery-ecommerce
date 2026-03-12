package com.tqk.stationeryecommercebackend.repository;

import com.tqk.stationeryecommercebackend.model.Brand;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BrandRepository extends JpaRepository<Brand, Integer> {
    List<Brand> findByStatus(Brand.BrandStatus status);
}
