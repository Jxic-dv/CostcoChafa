package com.josexic.costcoChafa.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.security.PrivateKey;

@Entity
@Table(name = "clientes")
@AllArgsConstructor
@NoArgsConstructor
public class cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dpi_cliente")
    private Long dpiCliente;

    @Column(name = "nom_cliente")
    private String nomCliente;

    @Column(name = "apell_cliente")
    private String apellCliente;

    @Column(name = "direccion")
    private  String direccion;

    @Column(name = "estadon")
    private boolean estadon;

    public Long getDpiCliente() {
        return dpiCliente;
    }

    public void setDpiCliente(Long dpiCliente) {
        this.dpiCliente = dpiCliente;
    }

    public String getNomCliente() {
        return nomCliente;
    }

    public void setNomCliente(String nomCliente) {
        this.nomCliente = nomCliente;
    }

    public String getApellCliente() {
        return apellCliente;
    }

    public void setApellCliente(String apellCliente) {
        this.apellCliente = apellCliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public boolean isEstadon() {
        return estadon;
    }

    public void setEstadon(boolean estadon) {
        this.estadon = estadon;
    }
}
