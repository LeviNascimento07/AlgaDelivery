package com.algaworks.algadelivery.delivery.tracking.domain.model;

import com.algaworks.algadelivery.delivery.tracking.exception.DomainException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

class DeliveryTest {

    @Test
    public void shouldChangeStatusToPlaced() {
        Delivery delivery =  Delivery.draft();

        delivery.editPreparationDetails(createdValidPreparationDetails());

        delivery.place();

        assertEquals(DeliveryStatus.WAITING_FOR_COURIER,delivery.getStatus());
        assertNotNull(delivery.getPlacedAt());
    }

    @Test
    public void shouldNotToPlace() {
        Delivery delivery =  Delivery.draft();

        assertThrows(DomainException.class, () ->{
            delivery.place();
        });

        assertEquals(DeliveryStatus.DRAFT,delivery.getStatus());
        assertNull(delivery.getPlacedAt());
    }

    private Delivery.PreparationDetails createdValidPreparationDetails() {
      ContactPoint sender =  ContactPoint.builder()
               .zipCode("00000-00")
               .street("Rua São Paulo")
               .number("100")
               .complement("casa")
               .name("João Silva")
               .phone("(85) 90000-1234")
               .build();

       ContactPoint recipient =  ContactPoint.builder()
                .zipCode("12331-342")
                .street("Rua  Paulo")
                .number("500")
                .complement("")
                .name("Maria Silva")
                .phone("(85) 90080-1234")
                .build();


        return Delivery.PreparationDetails.builder()
                .sender(sender)
                .recipient(recipient)
                .distanceFee(new BigDecimal("15.00"))
                .courierPayout( new BigDecimal("5.00"))
                .expectedDeliveryTime(Duration.ofHours(5))
                .build();
    }

}