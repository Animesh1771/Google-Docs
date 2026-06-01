package project.Google_Docs.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import project.Google_Docs.Entity.DocumentPermission;

import java.util.List;
import java.util.Optional;

@Repository
public interface DocumentPermissionRepository
        extends JpaRepository<DocumentPermission, Long> {


    Optional<DocumentPermission> findByDocumentIdAndUserId(Long documentId, Long userId);

    List<DocumentPermission> findByDocumentId(Long documentId);

    List<DocumentPermission> findByUserId(Long userId);

    boolean existsByDocumentIdAndUserId(Long documentId, Long userId);

    boolean existsByDocumentIdAndUserIdAndRole(Long documentId,
                                               String email,
                                               DocumentPermission.Role role);

    Optional<DocumentPermission> findByDocumentIdAndUserEmail(Long documentId, String email);

    // All editors of a document (for WebSocket broadcast filtering)
    @Query("SELECT dp FROM DocumentPermission dp " +
            "WHERE dp.document.id = :docId AND dp.role = :role")
    List<DocumentPermission> findByDocumentIdAndRole(
            @Param("docId") Long docId,
            @Param("role") DocumentPermission.Role role);

    // Delete a permission directly (alternative to load-then-delete)
    void deleteByDocumentIdAndUserId(Long documentId, Long userId);
}