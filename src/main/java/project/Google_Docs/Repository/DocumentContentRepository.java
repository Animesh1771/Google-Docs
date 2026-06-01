package project.Google_Docs.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import project.Google_Docs.Entity.DocumentContent;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface DocumentContentRepository extends JpaRepository<DocumentContent, Long> {

    // Primary fetch for editor load
    Optional<DocumentContent> findByDocumentId(Long documentId);

    // Lightweight update — bypasses @Version optimistic lock check.
    // Use ONLY for system-level saves (e.g. migration), not user saves.
    @Modifying
    @Query("UPDATE DocumentContent dc " +
            "SET dc.content = :content, dc.lastModified = :ts " +
            "WHERE dc.document.id = :docId")
    int forceUpdateContent(@Param("docId")   Long docId,
                           @Param("content") String content,
                           @Param("ts")      LocalDateTime ts);
}
