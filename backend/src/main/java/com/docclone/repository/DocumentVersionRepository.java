package com.docclone.repository;

import com.docclone.model.Document;
import com.docclone.model.DocumentVersion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DocumentVersionRepository extends JpaRepository<DocumentVersion, Long> {
    List<DocumentVersion> findByDocumentOrderByVersionNumberDesc(Document document);
    DocumentVersion findTopByDocumentOrderByVersionNumberDesc(Document document);
}
