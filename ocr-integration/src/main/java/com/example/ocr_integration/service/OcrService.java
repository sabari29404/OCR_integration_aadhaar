package com.example.ocr_integration.service;

import com.example.ocr_integration.entity.OcrData;
import com.example.ocr_integration.repository.OcrDataRepository;
import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class OcrService {

    @Value("${tesseract.datapath}")
    private String datapath;

    private final OcrDataRepository ocrDataRepository;

    public OcrService(OcrDataRepository ocrDataRepository) {
        this.ocrDataRepository = ocrDataRepository;
    }

    public Map<String, String> extractSpecificData(File file) {
        try {
            ITesseract tesseract = new Tesseract();
            tesseract.setDatapath(datapath);
            tesseract.setLanguage("eng+hin");
            tesseract.setPageSegMode(6);
            tesseract.setOcrEngineMode(1);

            String rawText = tesseract.doOCR(file);

            return parseFields(rawText);

        } catch (Exception e) {
            throw new RuntimeException("OCR Failed", e);
        }
    }

    public OcrData extractAndSave(File file) {

        Map<String, String> extractedData = extractSpecificData(file);

        OcrData data = new OcrData();
        data.setName(extractedData.get("Name"));
        data.setDob(extractedData.get("DOB"));
        data.setGender(extractedData.get("Gender"));
        data.setAadhaar_number(extractedData.get("AadhaarNumber"));

        return ocrDataRepository.save(data);
    }

    private Map<String, String> parseFields(String text) {

        Map<String, String> data = new HashMap<>();

        // Aadhaar number
        Pattern aadhaarPattern = Pattern.compile("\\b\\d{4}\\s?\\d{4}\\s?\\d{4}\\b");
        Matcher aadhaarMatcher = aadhaarPattern.matcher(text);
        if (aadhaarMatcher.find()) {
            data.put("AadhaarNumber", aadhaarMatcher.group());
        }

        // DOB
        Pattern dobPattern = Pattern.compile("\\b\\d{2}/\\d{2}/\\d{4}\\b");
        Matcher dobMatcher = dobPattern.matcher(text);
        if (dobMatcher.find()) {
            data.put("DOB", dobMatcher.group());
        }

        // Gender
        Pattern genderPattern = Pattern.compile("\\b(Male|Female)\\b", Pattern.CASE_INSENSITIVE);
        Matcher genderMatcher = genderPattern.matcher(text);
        if (genderMatcher.find()) {
            data.put("Gender", genderMatcher.group());
        }

        // Name
        String[] lines = text.split("\\n");

        for (int i = 0; i < lines.length; i++) {
            if (lines[i].contains("DOB") && i > 0) {
                data.put("Name", lines[i - 1].trim());
            }
        }

        return data;
    }
}