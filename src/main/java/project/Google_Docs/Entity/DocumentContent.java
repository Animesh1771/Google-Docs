package project.Google_Docs.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "document_contents")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class DocumentContent {

    @Id
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "document_id")
    private Document document;


    @Column(nullable = false, columnDefinition = "TEXT")
    private String content = "<p></p>";

    @Column(nullable = false)
    private LocalDateTime lastModified;

    @Version
    @Column(nullable = false)
    private Long version = 0L;

    @PrePersist
    @PreUpdate
    protected void onSave() {
        lastModified = LocalDateTime.now();
    }

}