package com.sqelab.lab06;

public class LibraryService {

    private final BookRepository repository;
    private final FineService fineService;
    private final NotificationService notifier;

    public LibraryService(BookRepository repository,
                          FineService fineService,
                          NotificationService notifier) {

        this.repository = repository;
        this.fineService = fineService;
        this.notifier = notifier;
    }

    public boolean borrowBook(String studentId, String bookId) {

        if (fineService.getUnpaidFine(studentId) > 0) {
            throw new IllegalStateException("Unpaid fine");
        }

        if (!repository.isAvailable(bookId)) {
            return false;
        }

        repository.markBorrowed(bookId, studentId);
        notifier.sendMessage(studentId, "Book " + bookId + " issued");

        return true;
    }
}