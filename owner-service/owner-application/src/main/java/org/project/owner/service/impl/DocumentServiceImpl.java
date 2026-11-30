package org.project.owner.service.impl;

import lombok.RequiredArgsConstructor;
import org.project.owner.domain.request.UpdateDocumentRequest;
import org.project.owner.converter.document.DocumentToCreateDocumentResponseConverter;
import org.project.owner.converter.document.RequestToCreateDocumentResponseConverter;
import org.project.owner.converter.document.RequestToUpdateDocumentResponseConverter;
import org.project.owner.database.entity.Document;
import org.project.owner.database.entity.Owner;
import org.project.owner.repository.DocumentRepository;
import org.project.owner.repository.OwnerRepository;
import org.project.owner.domain.request.CreateDocumentRequest;
import org.project.owner.domain.response.DocumentResponse;
import org.project.owner.exception.document.DocumentNotFoundException;
import org.project.owner.exception.owner.OwnerNotFoundException;
import org.project.owner.service.DocumentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService {

    private final DocumentRepository documentRepository;
    private final OwnerRepository ownerRepository;

    private final DocumentToCreateDocumentResponseConverter documentToCreateDocumentResponseConverter;
    private final RequestToCreateDocumentResponseConverter createDocumentResponseConverter;
    private final RequestToUpdateDocumentResponseConverter requestToUpdateDocumentResponseConverter;

    @Transactional
    @Override
    public DocumentResponse createDocument(CreateDocumentRequest createDocumentRequest) {
        Owner owner = ownerRepository.findById(createDocumentRequest.getUserId())
                .orElseThrow(() -> new OwnerNotFoundException(createDocumentRequest.getUserId()));

        Document document = createDocumentResponseConverter.convert(createDocumentRequest, owner.getId());

        documentRepository.save(document);

        return documentToCreateDocumentResponseConverter.convert(document);
    }

    @Override
    public DocumentResponse findDocumentById(UUID id) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new DocumentNotFoundException(id));
        return documentToCreateDocumentResponseConverter.convert(document);
    }

    @Override
    public List<DocumentResponse> findAllDocuments() {
        return documentRepository.findAll().stream()
                .map(documentToCreateDocumentResponseConverter::convert)
                .toList();
    }

    @Transactional
    @Override
    public DocumentResponse updateDocument(UUID id, UpdateDocumentRequest updateDocumentRequest) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new DocumentNotFoundException(id));

        requestToUpdateDocumentResponseConverter.update(updateDocumentRequest, document);

        Document updateDocument = documentRepository.saveAndFlush(document);

        return documentToCreateDocumentResponseConverter.convert(updateDocument);
    }

    @Transactional
    @Override
    public void deleteDocument(UUID id) {
        documentRepository.findById(id)
                .map(document -> {
                    documentRepository.delete(document);
                    return true;
                })
                .orElseThrow(() -> new DocumentNotFoundException(id));
    }
}
