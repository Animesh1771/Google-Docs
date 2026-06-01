package project.Google_Docs.Controller;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import project.Google_Docs.Dto.DocumentDto;
import project.Google_Docs.Dto.ShareDocumentDto;
import project.Google_Docs.Entity.Document;
import project.Google_Docs.Service.DocumentService;

import java.util.List;

@Controller
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/document")
public class DocumentController {
    private final DocumentService documentService;

    @GetMapping("/email/{email}")
    public List<Document> homePage(@PathVariable String email){
        return documentService.getAllDocument(email);
    };

    @PutMapping("/create")
    public String updateContent(@RequestBody DocumentDto request) {
        documentService.createDocument(request);
        return "Create Successfully";
    }

    @DeleteMapping("/{documentId}")
    public String deleteDocument(@PathVariable Long documentId) {
        return documentService.deleteDocument(documentId);
    }

    @PutMapping("/update")
    public Document updateDocument(@RequestBody DocumentDto request) {
        return documentService.updateDocument(request);
    }
    @PutMapping("/permission/{OwnerEmail}")
    public String shareDocument(@RequestBody ShareDocumentDto request,String OwnerEmail) {
        return documentService.shareDocument(request,OwnerEmail);
    }
}
