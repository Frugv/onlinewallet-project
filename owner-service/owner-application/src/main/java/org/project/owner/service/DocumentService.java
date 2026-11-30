package org.project.owner.service;

import org.project.owner.domain.request.CreateDocumentRequest;
import org.project.owner.domain.request.UpdateDocumentRequest;
import org.project.owner.domain.response.DocumentResponse;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

public interface DocumentService {

    @Transactional
    DocumentResponse createDocument(CreateDocumentRequest createDocumentRequest);

    DocumentResponse findDocumentById(UUID id);

    List<DocumentResponse> findAllDocuments();

    @Transactional
    DocumentResponse updateDocument(UUID id, UpdateDocumentRequest updateDocumentRequest);

    @Transactional
    void deleteDocument(UUID id);
}
