package com.sqelab.lab06;

public class BookReturnService {

    private static final int FINE_PER_DAY = 10;

    private final BookRepository repository;
    private final FineService fineService;
    private final NotificationService notifier;

    public BookReturnService(BookRepository repository,
                             FineService fineService,
                             NotificationService notifier) {
        this.repository = repository;
        this.fineService = fineService;
        this.notifier = notifier;
    }

    public void returnBook(String studentId, String bookId, int daysLate) {

        validateDaysLate(daysLate);

        repository.markReturned(bookId);

        if (daysLate > 0) {
            int fine = daysLate * FINE_PER_DAY;

            fineService.addFine(studentId, fine);

            notifier.sendMessage(studentId,
                    "Late return fine: Rs. " + fine);
        }
    }

    private void validateDaysLate(int daysLate) {
        if (daysLate < 0) {
            throw new IllegalArgumentException("Days late cannot be negative");
        }
    }
}