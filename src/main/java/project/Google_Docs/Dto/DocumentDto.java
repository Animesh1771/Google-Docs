package project.Google_Docs.Dto;

import lombok.Data;

@Data
public class DocumentDto{
    private Long documentId;
    private String email;
    private String title;
    private String content;
}
