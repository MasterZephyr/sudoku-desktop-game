package models;

import org.junit.jupiter.api.Test;
import sudoku.model.models.SudokuField;

import java.beans.PropertyChangeListener;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SudokuFieldListenerTest {

    @Test
    public void testRemovedListenerReceivesNoFurtherNotifications() {

        // Arrange
        SudokuField field = new SudokuField();
        AtomicInteger notifications = new AtomicInteger(0);

        PropertyChangeListener listener =
                event -> notifications.incrementAndGet();

        field.addPropertyChangeListener(listener);

        // Act
        field.setValue(5);
        field.removePropertyChangeListener(listener);
        field.setValue(7);

        // Assert
        assertEquals(1, notifications.get());
        assertEquals(7, field.getValue());
    }
}
