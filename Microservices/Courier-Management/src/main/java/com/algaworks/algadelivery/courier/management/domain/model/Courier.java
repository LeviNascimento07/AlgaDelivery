package com.algaworks.algadelivery.courier.management.domain.model;


import lombok.*;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Setter(AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PACKAGE)
public class Courier {

    @EqualsAndHashCode.Include
    private UUID id;

    @Setter(AccessLevel.PUBLIC)
    private String name;

    @Setter(AccessLevel.PUBLIC)
    private String phone;

    private Integer fulFilledDeliveryQuantity;

    private Integer pendingDeliveryQuantity;

    private OffsetDateTime lastFullfilleDeliveryAt;

    private List<AssignedDelivery> peddingDeliveries =  new ArrayList<>();

    public List<AssignedDelivery> getPeddingDeliveries() {
        return Collections.unmodifiableList(this.peddingDeliveries);
    }

    public static Courier brandNew(String name, String phone){
        Courier courier = new Courier();
        courier.setId(UUID.randomUUID());
        courier.setName(name);
        courier.setPhone(phone);
        courier.setPendingDeliveryQuantity(0);
        courier.setFulFilledDeliveryQuantity(0);
        return courier;
    }

    public void assing(UUID deliveryId){
        this.peddingDeliveries.add(
                AssignedDelivery.pending(deliveryId)
        );
        this.pendingDeliveryQuantity++;
    }

    public void fulfill(UUID deliveryId){
        AssignedDelivery delivery = this.peddingDeliveries.stream().filter(
                d -> d.getId().equals(deliveryId)
        ).findFirst().orElseThrow();
        this.peddingDeliveries.remove(delivery);

        this.pendingDeliveryQuantity--;
        this.fulFilledDeliveryQuantity++;
        this.lastFullfilleDeliveryAt = OffsetDateTime.now();
    }

}
