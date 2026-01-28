
package com.summary.summary.VO;

import com.summary.summary.services.Book;
import com.summary.summary.models.Summary;



public class ResponseTemplateVo {
    private Summary summary;
    private Book book;
    
    public ResponseTemplateVo() {
    }

    public ResponseTemplateVo(Summary summary, Book book) {
        this.summary = summary;
        this.book = book;
    }

    public Summary getSummary() {
        return summary;
    }

    public void setSummary(Summary summary) {
        this.summary = summary;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }
}
