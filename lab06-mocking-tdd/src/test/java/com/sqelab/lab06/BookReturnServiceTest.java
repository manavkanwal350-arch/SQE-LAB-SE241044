package com.sqelab.lab06;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class BookReturnServiceTest {

    /*
     * Test Plan:
     * 1. Book is marked as returned.
     * 2. Late return generates a fine of Rs. 10 per day.
     * 3. On-time return generates no fine or notification.
     * 4. Negative days late throws an exception.
     */

    private final BookRepository repository =
            mock(BookRepository.class);

    private final FineService fineService =
            mock(FineService.class);

    private final NotificationService notifier =
            mock(NotificationService.class);

    private final BookReturnService service =
            new BookReturnService(repository, fineService, notifier);

    @Test
    void bookIsMarkedAsReturned() {
        service.returnBook("S1", "B1", 0);
        verify(repository).markReturned("B1");
    }

    @Test
    void lateReturnGeneratesFineAndNotification() {
        service.returnBook("S1", "B1", 3);

        verify(repository).markReturned("B1");
        verify(fineService).addFine("S1", 30);
        verify(notifier).sendMessage(eq("S1"), anyString());
   
    }
        @Test
    void onTimeReturnGeneratesNoFineOrNotification() {
        service.returnBook("S1", "B1", 0);

        verify(repository).markReturned("B1");
        verifyNoInteractions(fineService, notifier);
    }
        @Test
    void negativeDaysAreRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> service.returnBook("S1", "B1", -1));

        verifyNoInteractions(repository, fineService, notifier);
    }
}