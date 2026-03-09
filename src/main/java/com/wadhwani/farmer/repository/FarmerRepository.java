package com.wadhwani.farmer.repository;

import com.wadhwani.farmer.entity.Farmer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FarmerRepository extends JpaRepository<Farmer, Long> {

    /**
     * Custom finder method. Spring Data JPA will automatically
     * implement the query based on the method name.
     * * @param language The language code (e.g., "hi", "mr")
     * @return List of farmers matching the language
     */
    List<Farmer> findByLanguage(String language);
}
