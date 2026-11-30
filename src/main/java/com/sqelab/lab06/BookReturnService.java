package com.sqelab.lab06;

public class BookReturnService {

    private final BookRepository repository;

    public BookReturnService(BookRepository repository,
                             FineService fineService,
                             NotificationService notifier) {
        this.repository = repository;
    }

    public void returnBook(String studentId, String bookId, int daysLate) {
        repository.markReturned(bookId);
    }
}