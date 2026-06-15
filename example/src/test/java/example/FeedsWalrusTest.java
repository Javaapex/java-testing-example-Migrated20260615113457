package example;

;

import example.values.CannedWalrusFood;
import example.values.Walrus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FeedsWalrusTest {

    @Mock
    private OpensCan opensCan;

    @InjectMocks
    private FeedsWalrus feedsWalrus;

    @BeforeEach
    public void setup() {
        when(opensCan.open(any(CannedWalrusFood.class))).thenReturn("openedCan");
    }

    @Test
    public void testFeed_GaryHasStomach() {
        // Arrange
        Walrus gary = new Walrus();
        CannedWalrusFood can = new CannedWalrusFood();

        // Act
        feedsWalrus.feed(gary, can);

        // Assert
        assertThat(gary.getStomach()).isEqualTo("openedCan");
    }

    @Test
    public void testFeed_NullGary() {
        // Arrange
        CannedWalrusFood can = new CannedWalrusFood();

        // Act and Assert
        assertThrows(NullPointerException.class, () -> feedsWalrus.feed(null, can));
    }

    @Test
    public void testFeed_EmptyCan() {
        // Arrange
        Walrus gary = new Walrus();
        CannedWalrusFood emptyCan = new CannedWalrusFood();

        // Act
        feedsWalrus.feed(gary, emptyCan);

        // Assert
        assertThat(gary.getStomach()).isNull();
    }

    @Test
    public void testFeed_NullCan() {
        // Arrange
        Walrus gary = new Walrus();

        // Act and Assert
        assertThrows(NullPointerException.class, () -> feedsWalrus.feed(gary, null));
    }
}