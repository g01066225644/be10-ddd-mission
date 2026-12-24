package com.back.boundedContext.market.app.useCase;

import com.back.boundedContext.market.domain.Cart;
import com.back.boundedContext.market.domain.Order;
import com.back.boundedContext.market.out.OrderRepository;
import com.back.global.dto.RsData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketCreateOrderUseCase {
    private final OrderRepository orderRepository;

    public RsData<Order> createOrder(Cart cart){
          Order m_order = new Order(cart);
          Order order = orderRepository.save(m_order);
          cart.clearItems();
          return new RsData<>("201-1", "%d주문이 완료되었습니다.".formatted(order.getId()), order);
    }
}
