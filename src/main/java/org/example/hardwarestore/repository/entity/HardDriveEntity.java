package org.example.hardwarestore.repository.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import org.example.hardwarestore.model.ProductType;

@Entity
@Table(name = "hard_drives")
@PrimaryKeyJoinColumn(name = "id")
public class HardDriveEntity extends ProductEntity {

    @Column(name = "capacity_gb", nullable = false)
    private Integer capacityGb;

    public HardDriveEntity() {
        setType(ProductType.HARD_DRIVE);
    }

    public Integer getCapacityGb() {
        return capacityGb;
    }

    public void setCapacityGb(Integer capacityGb) {
        this.capacityGb = capacityGb;
    }
}
