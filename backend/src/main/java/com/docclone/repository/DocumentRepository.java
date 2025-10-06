package com.docclone.repository;

import com.docclone.model.Document;
import com.docclone.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {
    List<Document> findByOwner(User owner);
    
    @Query("SELECT d FROM Document d WHERE d.owner = :user OR :user MEMBER OF d.collaborators")
    List<Document> findAllAccessibleDocuments(@Param("user") User user);
    
    @Query("SELECT d FROM Document d WHERE d.isPublic = true")
    List<Document> findAllPublicDocuments();
}
