
package com.summary.summary.models;
import com.summary.summary.enums.SummaryStatus;


import jakarta.persistence.*;


@Entity

@Table(name = "summaries")
public class Summary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long bookId; 

    @Column(nullable = false)
    private Long authorId; 

    @Lob 
    private String content;

    private String videoUrl; 

    private double reliabilityNumber; 

    private String citations; 

    @Enumerated(EnumType.STRING)
    private SummaryStatus status; 
    
    public Summary() {}

    public Summary(Long id, Long bookId, Long authorId, String content, SummaryStatus status) {
        this.id = id;
        this.bookId = bookId;
        this.authorId = authorId;
        this.content = content;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }

    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public SummaryStatus getStatus() { return status; }
    public void setStatus(SummaryStatus status) { this.status = status; }
    
}    
