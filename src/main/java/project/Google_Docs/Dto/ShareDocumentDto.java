package project.Google_Docs.Dto;

import lombok.Data;
import project.Google_Docs.Entity.DocumentPermission;

@Data
public class ShareDocumentDto {
    private Long documentId;
    private String targetUserEmail;
    private DocumentPermission.Role permission;
}
