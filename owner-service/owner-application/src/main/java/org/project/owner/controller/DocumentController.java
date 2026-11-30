package org.project.owner.controller;

import lombok.RequiredArgsConstructor;
import org.project.owner.api.restapi.DocumentRestApi;
import org.project.owner.domain.request.CreateDocumentRequest;
import org.project.owner.domain.request.UpdateDocumentRequest;
import org.project.owner.domain.response.DocumentResponse;
import org.project.owner.service.DocumentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class DocumentController implements DocumentRestApi {

    private final DocumentService documentService;

    @Override
    public DocumentResponse createDocument(CreateDocumentRequest createDocumentRequest) {
        return documentService.createDocument(createDocumentRequest);
    }

    @Override
    public DocumentResponse findDocumentById(UUID id) {
        return documentService.findDocumentById(id);
    }

    @Override
    public List<DocumentResponse> findAllDocuments() {
        return documentService.findAllDocuments();
    }

    @Override
    public DocumentResponse updateDocument(UUID id, UpdateDocumentRequest updateDocumentRequest) {
        return documentService.updateDocument(id, updateDocumentRequest);
    }

    @Override
    public ResponseEntity<?> deleteDocument(UUID id) {
        documentService.deleteDocument(id);
        return ResponseEntity.noContent().build();
    }
}
