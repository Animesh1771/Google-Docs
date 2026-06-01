package project.Google_Docs.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import project.Google_Docs.Entity.Document;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {

    //List<Document> findByEmail(String email);

    Document getById(Long id);

    // Bump updatedAt without loading the full entity
    @Modifying
    @Query("UPDATE Document d SET d.updatedAt = :ts WHERE d.id = :docId")
    void updateTimestamp(@Param("docId") Long docId,
                         @Param("ts")    LocalDateTime ts);
}
