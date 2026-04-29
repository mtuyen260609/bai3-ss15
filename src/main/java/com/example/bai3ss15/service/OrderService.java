package com.example.bai3ss15.service;

import lombok.RequiredArgsConstructor;
import com.example.bai3ss15.model.Order;
import com.example.bai3ss15.repository.OrderRepository;
import com.springframework.data.domain.*;
import com.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    public Page<Order> getOrdersByUser(
            Long userId,
            int page,
            int size,
            String status,
            String sortBy,
            String direction
    ) {

        if (page < 0) {
            page = 0;
        }

        List<String> validSortFields = List.of("createdAt", "totalPrice");
        if (!validSortFields.contains(sortBy)) {
            sortBy = "createdAt";
        }


        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Order> result;

        if (status == null || status.equalsIgnoreCase("ALL")) {
            result = orderRepository.findByUserId(userId, pageable);
        } else {
            result = orderRepository.findByUserIdAndStatus(userId, status, pageable);
        }


        if (page >= result.getTotalPages() && result.getTotalPages() > 0) {
            pageable = PageRequest.of(result.getTotalPages() - 1, size, sort);

            if (status == null || status.equalsIgnoreCase("ALL")) {
                result = orderRepository.findByUserId(userId, pageable);
            } else {
                result = orderRepository.findByUserIdAndStatus(userId, status, pageable);
            }
        }

        return result;
    }
}
