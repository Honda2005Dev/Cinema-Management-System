package com.cinema.CinemaManagementSystem.Model;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
@Getter
@Setter
@Embeddable
public class TicketProductId implements Serializable {

    @Column(name = "ticket_id")
    private Long ticketId;

    @Column(name = "product_id")
    private Integer productId;

    public TicketProductId() {}

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof TicketProductId)) return false;

        TicketProductId other = (TicketProductId) obj;

        return java.util.Objects.equals(ticketId, other.ticketId) && java.util.Objects.equals(productId, other.productId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(ticketId, productId);
    }
}

