package example;

;

import example.values.CannedWalrusFood;
import example.values.WalrusFood;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class OpensCanTest {

    @Mock
    private CannedWalrusFood can;

    @InjectMocks
    private OpensCan opensCan;

    @BeforeEach
    void setup() {
        opensCan = new OpensCan();
    }

    @Test
    void testOpenValidCan() {
        // Arrange
        WalrusFood expected = new WalrusFood();
        when(can.extractContents()).thenReturn(expected);

        // Act
        WalrusFood actual = opensCan.open(can);

        // Assert
        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void testOpenNullCan() {
        // Act and Assert
        assertThatThrownBy(() -> opensCan.open(null)).isInstanceOf(NullPointerException.class);
    }

    @Test
    void testOpenEmptyCan() {
        // Arrange
        when(can.extractContents()).thenReturn(null);

        // Act
        WalrusFood actual = opensCan.open(can);

        // Assert
        assertThat(actual).isNull();
    }

    @Test
    void testOpenCanWithContents() {
        // Arrange
        WalrusFood expected = new WalrusFood();
        when(can.extractContents()).thenReturn(expected);

        // Act
        WalrusFood actual = opensCan.open(can);

        // Assert
        assertThat(actual).isEqualTo(expected);
    }
}