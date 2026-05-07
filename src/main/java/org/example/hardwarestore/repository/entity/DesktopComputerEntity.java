package org.example.hardwarestore.repository.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import org.example.hardwarestore.model.DesktopFormFactor;
import org.example.hardwarestore.model.ProductType;

@Entity
@Table(name = "desktop_computers")
@PrimaryKeyJoinColumn(name = "id")
public class DesktopComputerEntity extends ProductEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "form_factor", nullable = false)
    private DesktopFormFactor formFactor;

    public DesktopComputerEntity() {
        setType(ProductType.DESKTOP);
    }

    public DesktopFormFactor getFormFactor() {
        return formFactor;
    }

    public void setFormFactor(DesktopFormFactor formFactor) {
        this.formFactor = formFactor;
    }
}
