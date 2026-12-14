package com.sarees.catalog.repository;

import com.sarees.catalog.entity.Design;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DesignRepository extends JpaRepository<Design, Long> {

    // JpaRepository<Design, Long> already gives you, for free, with ZERO code:
    // save(design), findById(id), findAll(), deleteById(id), count(), existsById(id)

    // Below: Spring reads the METHOD NAME and builds the SQL query itself.
    // "findByDesignCode" -> SELECT * FROM designs WHERE design_code = ?
    Optional<Design> findByDesignCode(String designCode);

    // "findByIsActiveTrue" -> SELECT * FROM designs WHERE is_active = true
    List<Design> findByIsActiveTrue();

    // "findByPatternType" -> SELECT * FROM designs WHERE pattern_type = ?
    List<Design> findByPatternType(String patternType);

    boolean existsByDesignCode(String designCode);
}
