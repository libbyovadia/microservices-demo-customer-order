package orderService;

import com.example.orderservice.dto.OrderDto;
import com.example.orderservice.entity.Order;
import com.example.orderservice.exceptions.OrderDoesNotExistException;
import com.example.orderservice.repo.OrderRepo;
import com.example.orderservice.service.OrderService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    private OrderRepo orderRepo;

    @InjectMocks
    private OrderService orderService;


    @Test
    public void testFindById() {
        Order order = new Order(1L, 1L, "mock-order", "mocking order", 12.4);
        when(orderRepo.findById(1L))
                .thenReturn(Optional.of(order));

        OrderDto result = orderService.getOrder(order.getOrderId());
        assertEquals("mock-order", result.title());
        verify(orderRepo, times(1)).findById(1L);

    }

    @Test
    void shouldThrowExceptionWhenOrderDoesNotExist() {

        when(orderRepo.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                OrderDoesNotExistException.class,
                () -> orderService.getOrder(1L)
        );
    }
}
