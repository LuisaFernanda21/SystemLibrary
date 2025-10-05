package com.library.models;

/**
 * Clase Customer que hereda de User.  Representa a un cliente de la
 * biblioteca.  Tiene un nivel de membresía que puede influir en
 * descuentos u otras reglas de negocio.  Este ejemplo muestra el uso
 * de herencia conforme a los requisitos de la evidencia.
 */
public class Customer extends User {
    /**
     * Nivel de membresía: puede ser por ejemplo "ESTANDAR" o "PREMIUM".
     */
    private String membershipLevel;

    public Customer(int id, String name, String email, String membershipLevel) {
        super(id, name, email);
        this.membershipLevel = membershipLevel;
    }

    public String getMembershipLevel() {
        return membershipLevel;
    }

    public void setMembershipLevel(String membershipLevel) {
        this.membershipLevel = membershipLevel;
    }

    @Override
    public String toString() {
        return "Customer{" +
               "id=" + getId() +
               ", name='" + getName() + '\'' +
               ", email='" + getEmail() + '\'' +
               ", membershipLevel='" + membershipLevel + '\'' +
               '}';
    }
}