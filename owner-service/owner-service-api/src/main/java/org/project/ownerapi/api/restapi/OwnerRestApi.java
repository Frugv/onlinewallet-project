package org.project.ownerapi.api.restapi;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.project.ownerapi.domain.request.CreateFilterOwnerRequest;
import org.project.ownerapi.domain.request.CreateOwnerRequest;
import org.project.ownerapi.domain.request.UpdateOwnerRequest;
import org.project.ownerapi.domain.response.OwnerResponse;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.UUID;

@Tag(
        name = "Controller: Owners",
        description = "API методов: Owners"
)
@RequestMapping("/owners")
public interface OwnerRestApi {

    @Operation(
            summary = "Create owner",
            description = "POST method create owner"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Create owner"
            )
    })
    @PostMapping()
    OwnerResponse createOwner(@RequestBody CreateOwnerRequest createOwnerRequest);

    @Operation(
            summary = "Find all exiting owners",
            description = "GET method find all exiting owners"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Owners find"
            )
    })
    @GetMapping()
    List<OwnerResponse> findAllOwners();

    @Operation(
            summary = "Find owner by id",
            description = "GET method find owner by id"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Owner find"
            )
    })
    @GetMapping("/{ownerId}")
    OwnerResponse findOwnerById(@PathVariable("ownerId") UUID id);

    @Operation(
            summary = "Update owner by id",
            description = "PUT method update owner by id"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Update owner"
            )
    })
    @PutMapping("/{ownerId}")
    OwnerResponse updateOwner(@PathVariable("ownerId") UUID id, @Valid @RequestBody UpdateOwnerRequest updateOwnerRequest);

    @Operation(
            summary = "Delete owner by id",
            description = "DELETE method delete owner by id"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Delete owner"
            )
    })
    @DeleteMapping("/{ownerId}")
    ResponseEntity<?> deleteOwner(@PathVariable("ownerId") UUID id);

    @GetMapping("/internal/{ownerId}")
    boolean existsByOwnerId(@PathVariable("ownerId") UUID ownerId);

    @Operation(
            summary = "Find all exiting owners by filter",
            description = "GET method find all exiting owners by filter"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Owners find"
            )
    })
    @GetMapping("/search")
    List<OwnerResponse> findAllOwnersByFilter(@ParameterObject CreateFilterOwnerRequest createFilterOwnerRequest);
}