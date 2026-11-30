package com.sqelab.lab06;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LibraryServiceTest {

    private BookRepository repository;
    private FineService fineService;
    private NotificationService notifier;
    private LibraryService service;

    @BeforeEach
    void setUp() {
        repository = mock(BookRepository.class);
        fineService = mock(FineService.class);
        notifier = mock(NotificationService.class);

        service = new LibraryService(repository, fineService, notifier);
    }

    @Test
    void studentWithUnpaidFine() {

        when(fineService.getUnpaidFine("S1")).thenReturn(100);

        assertThrows(IllegalStateException.class,
                () -> service.borrowBook("S1", "B1"));

        verifyNoInteractions(repository);
        verifyNoInteractions(notifier);
    }

    @Test
    void bookNotAvailable() {

        when(fineService.getUnpaidFine("S1")).thenReturn(0);
        when(repository.isAvailable("B1")).thenReturn(false);

        assertFalse(service.borrowBook("S1", "B1"));

        verify(repository, never()).markBorrowed(anyString(), anyString());
        verifyNoInteractions(notifier);
    }

    @Test
    void successfulBookBorrowing() {

        when(fineService.getUnpaidFine("S1")).thenReturn(0);
        when(repository.isAvailable("B1")).thenReturn(true);

        assertTrue(service.borrowBook("S1", "B1"));

        verify(repository).markBorrowed("B1", "S1");
        verify(notifier).sendMessage("S1", "Book B1 issued");
    }
}