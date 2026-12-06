package com.databaseIntergration.one_to_many;


import com.databaseIntergration.one_to_many.entity.Order;
import com.databaseIntergration.one_to_many.entity.User;
import com.databaseIntergration.one_to_many.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.zip.Adler32;

@Component
@RequiredArgsConstructor
public class Test implements CommandLineRunner {
    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {

        System.out.println("Hello World");

//
//        User user = User.builder()
//                .name("Vannoy1")
//                .build();
//
//        Order order = Order.builder()
//                .orderNumber("ORD-0012")
//                .totalAmount(100.0)
//                .build();
//
//        Order order1 = Order.builder()
//                .orderNumber("ORD-0022")
//                .totalAmount(110.0)
//                .build();
//
//        user.addOrder(order);
//        user.addOrder(order1);
//
//         userRepository.save(user);
//
    }
}
