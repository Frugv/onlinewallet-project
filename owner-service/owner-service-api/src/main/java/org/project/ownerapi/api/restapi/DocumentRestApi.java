package org.project.ownerapi.api.restapi;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.project.ownerapi.domain.request.CreateDocumentRequest;
import org.project.ownerapi.domain.request.UpdateDocumentRequest;
import org.project.ownerapi.domain.response.DocumentResponse;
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
        name = "Controller: Owner's documents",
        description = "API методов: Owner's documents"
)
@RequestMapping("/documents")
public interface DocumentRestApi {

    @Operation(
            summary = "Create document",
            description = "POST method create document"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Create document"
            )
    })
    @PostMapping()
    DocumentResponse createDocument(@Valid @RequestBody CreateDocumentRequest createDocumentRequest);

    @Operation(
            summary = "Find document by id",
            description = "GET method find document by id"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Document find"
            )
    })
    @GetMapping("/{documentId}")
    DocumentResponse findDocumentById(@PathVariable("documentId") UUID id);

    @Operation(
            summary = "Find all exiting documents",
            description = "GET method find all documents"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Documents find"
            )
    })
    @GetMapping()
    List<DocumentResponse> findAllDocuments();

    @Operation(
            summary = "Update document by id",
            description = "PUT method update document by id"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Update document"
            )
    })
    @PutMapping("/{documentId}")
    DocumentResponse updateDocument(@PathVariable("documentId") UUID id, @Valid @RequestBody UpdateDocumentRequest updateDocumentRequest);

    @Operation(
            summary = "Delete document by id",
            description = "DELETE method delete document by id"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Delete document"
            )
    })
    @DeleteMapping("/{documentId}")
    ResponseEntity<?> deleteDocument(@PathVariable("documentId") UUID id);
}
