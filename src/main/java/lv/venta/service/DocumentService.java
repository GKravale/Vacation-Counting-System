package lv.venta.service;

import lv.venta.model.Employee;
import lv.venta.model.ProjectLeaveOrder;
import lv.venta.model.SBLeaveOrder;
import lv.venta.model.ScienceBase;
import org.apache.poi.xwpf.usermodel.*;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class DocumentService {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public void createProjectRikojumsDocx(ProjectLeaveOrder order, String filePath) throws IOException {
        ensureParentDirExists(filePath);

        try (XWPFDocument document = new XWPFDocument()) {

            XWPFParagraph title = document.createParagraph();
            title.setAlignment(ParagraphAlignment.CENTER);
            XWPFRun t = title.createRun();
            t.setText("RĪKOJUMS");
            t.setBold(true);
            t.setFontSize(16);

            addBlankLine(document);

            addKeyValueLine(document, "Rīkojuma Nr.: ", safe(order.getOrderNr()));
            addKeyValueLine(document, "Datums: ", format(order.getOrderDate()));

            Employee employee = order.getProjectEmployee() != null ? order.getProjectEmployee().getEmployee() : null;
            addKeyValueLine(document, "Darbinieks: ", fullName(employee));

            String projectTitle = (order.getProjectEmployee() != null
                    && order.getProjectEmployee().getProject() != null)
                    ? order.getProjectEmployee().getProject().getTitle()
                    : "N/A";
            addKeyValueLine(document, "Projekts: ", projectTitle);

            addBlankLine(document);

            String sentence =
                    "Piešķirt atvaļinājumu uz " + trim(order.getLeaveDays()) + " dienām laika periodā no " +
                            format(order.getPeriodStartDate()) + " līdz " + format(order.getPeriodEndDate()) + ".";
            addPlainLine(document, sentence);

            addBlankLine(document);
            addBlankLine(document);

            Employee approver = (order.getProjectEmployee() != null
                    && order.getProjectEmployee().getProject() != null)
                    ? order.getProjectEmployee().getProject().getLeaveApprover()
                    : null;

            addPlainLine(document, "___________________________");
            addPlainLine(document, fullName(approver));
            addPlainLine(document, "(Projekta vadītājs)");

            try (FileOutputStream out = new FileOutputStream(filePath)) {
                document.write(out);
            }
        }
    }

    public void createScienceBaseRikojumsDocx(SBLeaveOrder order, String filePath) throws IOException {
        ensureParentDirExists(filePath);

        try (XWPFDocument document = new XWPFDocument()) {

            XWPFParagraph title = document.createParagraph();
            title.setAlignment(ParagraphAlignment.CENTER);
            XWPFRun t = title.createRun();
            t.setText("RĪKOJUMS");
            t.setBold(true);
            t.setFontSize(16);

            addBlankLine(document);

            addKeyValueLine(document, "Rīkojuma Nr.: ", safe(order.getOrderNr()));
            addKeyValueLine(document, "Datums: ", format(order.getOrderDate()));

            Employee employee = (order.getScienceBaseElection() != null)
                    ? order.getScienceBaseElection().getEmployee()
                    : null;
            addKeyValueLine(document, "Darbinieks: ", fullName(employee));

            ScienceBase sb = (order.getScienceBaseElection() != null)
                    ? order.getScienceBaseElection().getScienceBase()
                    : null;
            String sbTitle = (sb != null) ? safe(sb.getPositionTitle()) : "N/A";
            addKeyValueLine(document, "Zinātniskā bāze: ", sbTitle);

            addBlankLine(document);

            String sentence =
                    "Piešķirt atvaļinājumu uz " + trim(order.getLeaveDays()) + " dienām laika periodā no " +
                            format(order.getPeriodStartDate()) + " līdz " + format(order.getPeriodEndDate()) + ".";
            addPlainLine(document, sentence);

            addBlankLine(document);
            addBlankLine(document);

            Employee approver = (sb != null) ? sb.getApprover() : null;

            addPlainLine(document, "___________________________");
            addPlainLine(document, fullName(approver));
            addPlainLine(document, "(Zinātniskās bāzes apstiprinātājs)");

            try (FileOutputStream out = new FileOutputStream(filePath)) {
                document.write(out);
            }
        }
    }


    private void addKeyValueLine(XWPFDocument document, String key, String value) {
        XWPFParagraph p = document.createParagraph();
        p.setAlignment(ParagraphAlignment.LEFT);
        XWPFRun r = p.createRun();
        r.setFontSize(12);
        r.setText(key + value);
    }

    private void addPlainLine(XWPFDocument document, String text) {
        XWPFParagraph p = document.createParagraph();
        p.setAlignment(ParagraphAlignment.LEFT);
        XWPFRun r = p.createRun();
        r.setFontSize(12);
        r.setText(text);
    }

    private void addBlankLine(XWPFDocument document) {
        XWPFParagraph p = document.createParagraph();
        p.setAlignment(ParagraphAlignment.LEFT);
        p.createRun().addBreak();
    }

    private void ensureParentDirExists(String filePath) throws IOException {
        Path parent = Paths.get(filePath).toAbsolutePath().getParent();
        if (parent != null && !Files.exists(parent)) {
            Files.createDirectories(parent);
        }
    }

    private String format(LocalDate date) {
        return date == null ? "N/A" : date.format(DATE_FMT);
    }

    private String fullName(Employee e) {
        if (e == null) return "N/A";
        String name = e.getName() != null ? e.getName().trim() : "";
        String surname = e.getSurname() != null ? e.getSurname().trim() : "";
        String full = (name + " " + surname).trim();
        return full.isBlank() ? "N/A" : full;
    }

    private String safe(String s) {
        return (s == null || s.isBlank()) ? "N/A" : s;
    }

    private String trim(float v) {
        return (v == (long) v) ? String.valueOf((long) v) : String.valueOf(v);
    }
}
