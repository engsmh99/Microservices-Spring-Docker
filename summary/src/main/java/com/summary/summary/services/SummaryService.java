
package com.summary.summary.services;

import com.summary.summary.VO.ResponseTemplateVo;
import com.summary.summary.models.Summary;
import com.summary.summary.enums.SummaryStatus;
import com.summary.summary.repositories.SummaryRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class SummaryService {

    @Autowired
    private SummaryRepository summaryRepository;

    @Autowired
    private RestTemplate restTemplate; 

    @Transactional
    public Summary createSummary(Summary summary) {
        String catalogUrl = "http://SUMMARY-SERVICE/books/" + summary.getBookId();     

        try {
            Book book = restTemplate.getForObject(catalogUrl, Book.class);

            if (book != null) {
                summary.setStatus(SummaryStatus.UNDER_REVIEW);
                return summaryRepository.save(summary);
            }
        } catch (Exception e) {
       
            throw new RuntimeException("Sorry, there is no book, so you can't add summary" );
            
        }
        return null;
    }
    

    public List<Summary> getSummariesByBook(Long bookId) {
        return summaryRepository.findByBookId(bookId);
    }
    
    public ResponseTemplateVo getSummarieswithBookByBookID(Long bookId) {
        ResponseTemplateVo vo = new ResponseTemplateVo();
        
        List<Summary> summaries = summaryRepository.findByBookId(bookId);

        Book book = restTemplate.getForObject("http://localhost:9091/books/" + bookId, Book.class);        
        if (!summaries.isEmpty()) {
            vo.setSummary(summaries.get(0)); 
        }
        vo.setBook(book);
        
        return vo;
    }

    public Summary getTopSummary(Long bookId) {
        return summaryRepository.findTopByBookIdOrderByReliabilityNumberDesc(bookId)
                .orElseThrow(() -> new RuntimeException("there is no summaries for this book"));
    }

    public List<Summary> getSummariesForReview() {
        return summaryRepository.findByStatus(SummaryStatus.UNDER_REVIEW);
    }
    
    public List<Summary> getAllSummaries() {
        return summaryRepository.findAll();
    }
}