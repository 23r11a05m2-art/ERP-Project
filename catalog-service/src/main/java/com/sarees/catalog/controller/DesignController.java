package com.sarees.catalog.controller;

import com.sarees.catalog.dto.DesignRequest;
import com.sarees.catalog.dto.DesignResponse;
import com.sarees.catalog.service.DesignService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController                      // Every method returns JSON, not an HTML page
@RequestMapping("/api/v1/designs")    // Base path for every endpoint below
@RequiredArgsConstructor
public class DesignController {

    private final DesignService designService;

    // POST /api/v1/designs
    // @Valid triggers all the @NotBlank/@DecimalMin checks on DesignRequest automatically
    @PostMapping
    public ResponseEntity<DesignResponse> createDesign(@Valid @RequestBody DesignRequest request) {
        DesignResponse response = designService.createDesign(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED); // 201
    }

    // GET /api/v1/designs
    // GET /api/v1/designs?activeOnly=true
    @GetMapping
    public ResponseEntity<List<DesignResponse>> getAllDesigns(
            @RequestParam(required = false, defaultValue = "false") boolean activeOnly) {
        List<DesignResponse> designs = activeOnly
                ? designService.getActiveDesigns()
                : designService.getAllDesigns();
        return ResponseEntity.ok(designs); // 200
    }

    // GET /api/v1/designs/5
    @GetMapping("/{id}")
    public ResponseEntity<DesignResponse> getDesignById(@PathVariable Long id) {
        return ResponseEntity.ok(designService.getDesignById(id));
    }

    // PUT /api/v1/designs/5
    @PutMapping("/{id}")
    public ResponseEntity<DesignResponse> updateDesign(
            @PathVariable Long id, @Valid @RequestBody DesignRequest request) {
        return ResponseEntity.ok(designService.updateDesign(id, request));
    }

    // DELETE /api/v1/designs/5   (soft delete - deactivates, doesn't erase)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deactivateDesign(@PathVariable Long id) {
        designService.deactivateDesign(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
