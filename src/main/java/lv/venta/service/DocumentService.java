package lv.venta.service;

import org.apache.poi.xwpf.usermodel.*;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;
import java.io.IOException;

@Service
public class DocumentService {

    public void createRikojumsDocx(String filePath) throws IOException {

        XWPFDocument document = new XWPFDocument();

        XWPFParagraph paragraph = document.createParagraph();
        paragraph.setAlignment(ParagraphAlignment.CENTER);

        XWPFRun run = paragraph.createRun();
        run.setText("RĪKOJUMS");
        run.setBold(true);
        run.setFontSize(16);

        try (FileOutputStream out = new FileOutputStream(filePath)) {
            document.write(out);
        }

        document.close();
    }
}
