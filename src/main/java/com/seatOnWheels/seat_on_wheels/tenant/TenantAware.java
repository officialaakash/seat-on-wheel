package com.seatOnWheels.seat_on_wheels.tenant;


import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@MappedSuperclass
@Data
public abstract class TenantAware {
    @Column(name = "tenant_id", nullable = true, updatable = false)
    protected UUID tenantId;
}