package gildedrose;

;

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
public class ItemTest {

    @Mock
    private Item item;

    @InjectMocks
    private Item itemInstance;

    @BeforeEach
    void setup() {
        itemInstance = new Item("Test Item", 10, 5);
    }

    @Test
    void testItemConstructor() {
        // Test with valid input
        itemInstance = new Item("Test Item", 10, 5);
        assertThat(itemInstance.name).isEqualTo("Test Item");
        assertThat(itemInstance.sellIn).isEqualTo(10);
        assertThat(itemInstance.quality).isEqualTo(5);

        // Test with null input
        assertThatThrownBy(() -> new Item(null, 10, 5))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void testItemToString() {
        // Test with valid input
        assertThat(itemInstance.toString()).isEqualTo("Test Item, 10, 5");

        // Test with null input
        itemInstance.name = null;
        assertThatThrownBy(itemInstance::toString)
                .isInstanceOf(NullPointerException.class);
    }
}