package spending;

;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FetchesUserPaymentsByMonthTest {

    @Mock
    private UserPaymentRepository userPaymentRepository;

    @InjectMocks
    private FetchesUserPaymentsByMonth<Long> fetchesUserPaymentsByMonth;

    @BeforeEach
    void setup() {
        fetchesUserPaymentsByMonth = FetchesUserPaymentsByMonth.getInstance();
    }

    @Test
    void fetch_returnsEmptySetWhenUserNotFound() {
        // Given
        long userId = 1;
        int year = 2022;
        int month = 1;

        // When
        Set<Long> payments = fetchesUserPaymentsByMonth.fetch(userId, year, month);

        // Then
        assertThat(payments).isEmpty();
    }

    @Test
    void fetch_throwsRuntimeExceptionWhenDataAccessNotImplemented() {
        // Given
        long userId = 1;
        int year = 2022;
        int month = 1;

        // When
        // Then
        assertThatThrownBy(() -> fetchesUserPaymentsByMonth.fetch(userId, year, month))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Data access will be implemented by a different team later");
    }

    @Test
    void fetch_returnsPaymentsForValidUser() {
        // Given
        long userId = 1;
        int year = 2022;
        int month = 1;
        Set<Long> payments = Set.of(1L, 2L, 3L);

        when(userPaymentRepository.getPaymentsForUser(userId, year, month)).thenReturn(payments);

        // When
        Set<Long> result = fetchesUserPaymentsByMonth.fetch(userId, year, month);

        // Then
        assertThat(result).isEqualTo(payments);
    }

    @Test
    void fetch_returnsEmptySetWhenYearIsBefore1970() {
        // Given
        long userId = 1;
        int year = 1969;
        int month = 1;

        // When
        Set<Long> payments = fetchesUserPaymentsByMonth.fetch(userId, year, month);

        // Then
        assertThat(payments).isEmpty();
    }

    @Test
    void fetch_returnsEmptySetWhenMonthIsInvalid() {
        // Given
        long userId = 1;
        int year = 2022;
        int month = 13;

        // When
        Set<Long> payments = fetchesUserPaymentsByMonth.fetch(userId, year, month);

        // Then
        assertThat(payments).isEmpty();
    }
}