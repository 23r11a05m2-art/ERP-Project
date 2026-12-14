package com.sarees.catalog.service;

import com.sarees.catalog.dto.DesignRequest;
import com.sarees.catalog.dto.DesignResponse;
import com.sarees.catalog.entity.Design;
import com.sarees.catalog.exception.DuplicateResourceException;
import com.sarees.catalog.exception.ResourceNotFoundException;
import com.sarees.catalog.repository.DesignRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service                    // Tells Spring: "create ONE instance of this, manage its lifecycle"
@RequiredArgsConstructor    // Lombok: generates a constructor for the 'final' field below
public class DesignService {

    // Spring automatically hands us a DesignRepository instance here.
    // We never write "new DesignRepository()" - this is Dependency Injection.
    private final DesignRepository designRepository;

    public DesignResponse createDesign(DesignRequest request) {
        // BUSINESS RULE: no two designs can share a design code.
        // This check belongs HERE (service), not in the Controller -
        // Controllers should stay "dumb" and just handle HTTP plumbing.
        if (designRepository.existsByDesignCode(request.getDesignCode())) {
            throw new DuplicateResourceException(
                    "Design with code '" + request.getDesignCode() + "' already exists");
        }

        Design design = new Design();
        design.setDesignCode(request.getDesignCode());
        design.setName(request.getName());
        design.setPatternType(request.getPatternType());
        design.setMachineSettingRef(request.getMachineSettingRef());
        design.setCostPerPiece(request.getCostPerPiece());
        design.setRetailPrice(request.getRetailPrice());
        design.setWholesalePrice(request.getWholesalePrice());
        design.setActive(true);

        Design saved = designRepository.save(design);
        return DesignResponse.fromEntity(saved);
    }

    public List<DesignResponse> getAllDesigns() {
        return designRepository.findAll()
                .stream()
                .map(DesignResponse::fromEntity)
                .toList();
    }

    public List<DesignResponse> getActiveDesigns() {
        return designRepository.findByIsActiveTrue()
                .stream()
                .map(DesignResponse::fromEntity)
                .toList();
    }

    public DesignResponse getDesignById(Long id) {
        Design design = findDesignOrThrow(id);
        return DesignResponse.fromEntity(design);
    }

    public DesignResponse updateDesign(Long id, DesignRequest request) {
        Design design = findDesignOrThrow(id);

        // If they're changing the code, make sure the NEW code isn't already taken
        // by a DIFFERENT design.
        if (!design.getDesignCode().equals(request.getDesignCode())
                && designRepository.existsByDesignCode(request.getDesignCode())) {
            throw new DuplicateResourceException(
                    "Design with code '" + request.getDesignCode() + "' already exists");
        }

        design.setDesignCode(request.getDesignCode());
        design.setName(request.getName());
        design.setPatternType(request.getPatternType());
        design.setMachineSettingRef(request.getMachineSettingRef());
        design.setCostPerPiece(request.getCostPerPiece());
        design.setRetailPrice(request.getRetailPrice());
        design.setWholesalePrice(request.getWholesalePrice());

        Design saved = designRepository.save(design);
        return DesignResponse.fromEntity(saved);
    }

    // Soft-delete: mark inactive rather than deleting the row.
    // WHY: if this design was ever used in a past sale or production run,
    // deleting it would break historical records and reports. Deactivating
    // just hides it from "designs I can currently manufacture."
    public void deactivateDesign(Long id) {
        Design design = findDesignOrThrow(id);
        design.setActive(false);
        designRepository.save(design);
    }

    private Design findDesignOrThrow(Long id) {
        return designRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Design not found with id: " + id));
    }
}
