package lv.venta.controller;

import lv.venta.service.DocumentService;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    /*@GetMapping("/create/docx")
    public String generateDocx() throws IOException {
        documentService.createRikojumsDocx("piemers.docx");
        return "DOCX fails izveidots";
    }**/
}
