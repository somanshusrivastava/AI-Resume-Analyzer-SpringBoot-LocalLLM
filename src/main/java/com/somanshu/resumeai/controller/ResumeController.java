package com.somanshu.resumeai.controller;

import com.somanshu.resumeai.model.ResumeAnalysis;
import com.somanshu.resumeai.repository.ResumeRepository;
import com.somanshu.resumeai.service.OllamaService;
import com.somanshu.resumeai.util.PdfExtractor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequiredArgsConstructor
public class ResumeController {

    private final OllamaService ollamaService;
    private final ResumeRepository resumeRepository;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/upload")
    public String upload(@RequestParam("file") MultipartFile file,
                         Model model) {

        try {
            String originalText = PdfExtractor.extractText(file);

            // Store original length (for performance analysis)
            int originalLength = originalText.length();

            // Trim resume text before sending to AI
            String textToSend = originalText;

            if (originalText.length() > 4000) {
                textToSend = originalText.substring(0, 4000);
            }

            model.addAttribute("originalLength", originalLength);
            model.addAttribute("sentLength", textToSend.length());


            String aiResponse = ollamaService.analyzeResume(textToSend);

            // Extract score from AI response
            double score = 0;

            try {
                java.util.regex.Pattern pattern =
                        java.util.regex.Pattern.compile("(\\d{1,3})/100");

                java.util.regex.Matcher matcher =
                        pattern.matcher(aiResponse);

                if (matcher.find()) {
                    score = Double.parseDouble(matcher.group(1));
                }
            } catch (Exception e) {
                score = 0;
            }

            model.addAttribute("result", aiResponse);
            model.addAttribute("score", score);

            // Save full original resume in DB
            ResumeAnalysis analysis =
                    new ResumeAnalysis(null, originalText, aiResponse);

            resumeRepository.save(analysis);

        } catch (Exception e) {
            model.addAttribute("result", "Error: " + e.getMessage());
            model.addAttribute("score", 0);
        }

        return "result";
    }


    @GetMapping("/history")
    public String history(Model model) {
        model.addAttribute("analyses",
                resumeRepository.findAll());
        return "history";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id,
                       Model model) {

        ResumeAnalysis analysis =
                resumeRepository.findById(id).orElse(null);

        if (analysis == null) {
            return "redirect:/history";
        }

        String aiResponse = analysis.getAiResponse();

        double score = 0;

        try {
            java.util.regex.Pattern pattern =
                    java.util.regex.Pattern.compile("(\\d{1,3})/100");

            java.util.regex.Matcher matcher =
                    pattern.matcher(aiResponse);

            if (matcher.find()) {
                score = Double.parseDouble(matcher.group(1));
            }
        } catch (Exception e) {
            score = 0;
        }

        model.addAttribute("result", aiResponse);
        model.addAttribute("score", score);

        return "result";
    }
}
