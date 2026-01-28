
package com.summary.summary.controllers;

import com.summary.summary.VO.ResponseTemplateVo;
import com.summary.summary.services.SummaryService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.summary.summary.models.Summary;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/summary")
public class SummaryController {

    @Autowired
    private SummaryService summaryService;

    @PostMapping("/add")
    public ResponseEntity<Summary> createSummary(@RequestBody Summary summary) {
Summary savedSummary = summaryService.createSummary(summary);
    return new ResponseEntity<>(savedSummary, HttpStatus.CREATED);
        }

//
//    @GetMapping("/{bookId}")
//    public ResponseEntity<List<Summary>> getAllSummariesByBook(@PathVariable Long bookId) {
//        List<Summary> summaries = summaryService.getSummariesByBook(bookId);
//        return ResponseEntity.ok(summaries);
//    }
    
    
    
    @GetMapping("/all")
    public ResponseEntity<List<Summary>> getAllSummaries() {
        List<Summary> allSummaries = summaryService.getAllSummaries();
        return ResponseEntity.ok(allSummaries);
    }

    @GetMapping("/{summaryId}/top")
    public ResponseEntity<Summary> getTopSummary(@PathVariable Long summaryId) {
        Summary topSummary = summaryService.getTopSummary(summaryId);
        return ResponseEntity.ok(topSummary);
    }

    @GetMapping("/review-pending")
    public ResponseEntity<List<Summary>> getPendingSummaries() {
        List<Summary> pending = summaryService.getSummariesForReview();
        return ResponseEntity.ok(pending);
    }
    
    @GetMapping("/{bookId}")
    public ResponseEntity<ResponseTemplateVo> getAllSummariesByBook(@PathVariable Long bookId) {
    ResponseTemplateVo vo = summaryService.getSummarieswithBookByBookID(bookId);
        return ResponseEntity.ok(vo);    
    }
}
