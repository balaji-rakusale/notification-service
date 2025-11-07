package com.optimuminfosystem.pfm.notification_service.service;

import com.optimuminfosystem.pfm.notification_service.model.Notification;
import com.optimuminfosystem.pfm.notification_service.repository.NotificationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class NotificationServiceTest {

    private NotificationRepository notificationRepository;
    private NotificationService notificationService;

    private Notification notification;

    @BeforeEach
    void setUp() {
        notificationRepository = mock(NotificationRepository.class);
        notificationService = new NotificationService(notificationRepository);

        notification = new Notification();
        notification.setId(1L);
        notification.setUserId(1L);
        notification.setCategory("Groceries");
        notification.setBudgetAmount(1000.0);
        notification.setExpenseAmount(1200.0);
        notification.setExpenseDescription("Weekly shopping");
    }

    @Test
    void testCreateNotification() {
        when(notificationRepository.save(any(Notification.class))).thenReturn(notification);

        Notification saved = notificationService.createNotification(notification);

        assertNotNull(saved);
        assertEquals(1L, saved.getId());
        assertEquals("Groceries", saved.getCategory());

        ArgumentCaptor<Notification> captor = ArgumentCaptor.forClass(Notification.class);
        verify(notificationRepository).save(captor.capture());
        Notification captured = captor.getValue();
        assertEquals(1200.0, captured.getExpenseAmount());
    }

    @Test
    void testGetNotificationsByUserId() {
        when(notificationRepository.findByUserId(1L)).thenReturn(Arrays.asList(notification));

        List<Notification> notifications = notificationService.getNotificationsByUserId(1L);

        assertNotNull(notifications);
        assertEquals(1, notifications.size());
        assertEquals("Groceries", notifications.get(0).getCategory());

        verify(notificationRepository).findByUserId(1L);
    }
}
