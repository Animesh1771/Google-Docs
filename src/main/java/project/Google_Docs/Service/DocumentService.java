package project.Google_Docs.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import project.Google_Docs.Dto.DocumentDto;
import project.Google_Docs.Dto.ShareDocumentDto;
import project.Google_Docs.Entity.Document;
import project.Google_Docs.Entity.DocumentContent;
import project.Google_Docs.Entity.DocumentPermission;
import project.Google_Docs.Entity.User;
import project.Google_Docs.Repository.DocumentPermissionRepository;
import project.Google_Docs.Repository.DocumentRepository;
import project.Google_Docs.Repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final UserRepository userRepository;
    private final DocumentPermissionRepository documentPermissionRepository;

    private User getUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));
    }


    public List<Document> getAllDocument(String email) {
        User user=getUser(email);
        List<DocumentPermission> docPermissions  =documentPermissionRepository.findByUserId(user.getId());
        return docPermissions.stream()
                .map(DocumentPermission::getDocument)
                .toList();

    }

    public Document createDocument(DocumentDto request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Document document = new Document();
        DocumentContent content = new DocumentContent();
        document.setTitle(
                request.getTitle() != null ? request.getTitle() : "Untitled Document"
        );
        document.setOwner(user);
        content.setContent(
                request.getContent() != null ? request.getContent() : "<p></p>"
        );
        content.setDocument(document);
        document.setContent(content);

        return documentRepository.save(document);
    }

    public String deleteDocument(Long documentId) {
        Document document = documentRepository.findById(documentId)
                .orElseThrow(() -> new RuntimeException("Document not found"));
        documentRepository.delete(document);
        return "Document Deleted";
    }

    @Transactional
    public Document updateDocument(DocumentDto request) {
        Document document = documentRepository.findById(request.getDocumentId())
                .orElseThrow(() ->
                        new RuntimeException("Document not found"));

       // User user=getUser(request.getEmail());
        boolean isEditor =
                documentPermissionRepository
                        .existsByDocumentIdAndUserIdAndRole(
                                request.getDocumentId(),
                                //user.getId(),
                                request.getEmail(),
                                DocumentPermission.Role.EDITOR
                        );
        if (!isEditor) {
            throw new RuntimeException(
                    "You do not have edit access"
            );
        }
        if (request.getTitle() != null) {
            document.setTitle(request.getTitle());
        }
        if (request.getContent() != null) {
            DocumentContent content = document.getContent();
            content.setContent(request.getContent());
        }
        //return documentRepository.save(document);
        return document;
    }

    public String shareDocument(ShareDocumentDto request,String ownerEmail) {
//        Authentication authentication =
//                SecurityContextHolder
//                        .getContext()
//                        .getAuthentication();

//        String loggedInEmail = authentication.getName();

        Document document = documentRepository.findById(request.getDocumentId())
                .orElseThrow(() -> new RuntimeException("Document not found"));


        if (!document.getOwner().getEmail().equals(ownerEmail)) {
            throw new RuntimeException("Only owner can share document");
        }

        User targetUser = userRepository
                .findByEmail(request.getTargetUserEmail())
                .orElseThrow(() ->
                        new RuntimeException("Target user not found"));

        DocumentPermission permission = documentPermissionRepository
                        .findByDocumentIdAndUserEmail(request.getDocumentId(),
                                request.getTargetUserEmail())
                        .orElse(new DocumentPermission());

        permission.setDocument(document);
        permission.setUser(targetUser);
        permission.setRole(request.getPermission());

        documentPermissionRepository.save(permission);
        return "Document shared successfully";
    }
}