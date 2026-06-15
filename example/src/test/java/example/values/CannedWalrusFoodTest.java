package example.values;

.values;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

import example.values.WalrusFood;

@ExtendWith(MockitoExtension.class)
public class CannedWalrusFoodTest {

    @Mock
    private WalrusFood food;

    @InjectMocks
    private CannedWalrusFood cannedWalrusFood;

    @BeforeEach
    public void setup() {
        cannedWalrusFood = new CannedWalrusFood(food);
    }

    @Test
    public void testExtractContents() {
        // Test with valid WalrusFood
        when(food.getFoodType()).thenReturn("ValidFood");
        WalrusFood contents = cannedWalrusFood.extractContents();
        assertEquals("ValidFood", contents.getFoodType());
        verify(food, times(1)).getFoodType();
        verify(food, times(1)).setFoodType(null);

        // Test with null WalrusFood
        when(food.getFoodType()).thenReturn(null);
        assertThrows(NullPointerException.class, () -> cannedWalrusFood.extractContents());

        // Test with empty WalrusFood
        when(food.getFoodType()).thenReturn("");
        WalrusFood emptyContents = cannedWalrusFood.extractContents();
        assertEquals("", emptyContents.getFoodType());
        verify(food, times(1)).getFoodType();
        verify(food, times(1)).setFoodType(null);
    }

    @Test
    public void testExtractContentsWithNullFood() {
        // Test with null WalrusFood
        cannedWalrusFood.food = null;
        assertThrows(NullPointerException.class, () -> cannedWalrusFood.extractContents());
    }

    @Test
    public void testExtractContentsWithEmptyFood() {
        // Test with empty WalrusFood
        cannedWalrusFood.food = new WalrusFood();
        WalrusFood emptyContents = cannedWalrusFood.extractContents();
        assertEquals("", emptyContents.getFoodType());
        verify(food, times(1)).getFoodType();
        verify(food, times(1)).setFoodType(null);
    }
}