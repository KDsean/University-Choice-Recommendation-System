package com.consultantlangchain4j;


import com.consultantlangchain4j.pojo.Reservation;
import com.consultantlangchain4j.service.ReservationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
public class ReservationServiceTest {

    @Autowired
    private ReservationService reservationService;
    @Test
    //测试添加
    void testInsert(){
         Reservation reservation =new Reservation(null,"张三","男","12345678901", LocalDateTime.now(),"北京",580);
         reservationService.insert(reservation);
    }
    @Test
    //测试查询
    void testFindByPhone(){
        String phone = "12345678901";
        Reservation reservation = reservationService.findByPhone(phone);
        System.out.println(reservation);
    }
}
