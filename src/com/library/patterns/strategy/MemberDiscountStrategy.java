package com.library.patterns.strategy;

/**
 * Estrategia que aplica un descuento fijo a un monto.  Para este
 * ejemplo, se aplica un 10 % de descuento a los clientes con
 * membresía *premium*.  Se podría parametrizar para niveles de
 * membresía diferentes.
 */
public class MemberDiscountStrategy implements DiscountStrategy {
    private final double discountPercentage;

    /**
     * Crea una nueva estrategia de descuento para miembros.
     *
     * @param discountPercentage porcentaje de descuento (0–1).  Por ejemplo,
     *                           0.1 representa un 10 %.
     */
    public MemberDiscountStrategy(double discountPercentage) {
        if (discountPercentage < 0 || discountPercentage > 1) {
            throw new IllegalArgumentException("discountPercentage must be between 0 and 1");
        }
        this.discountPercentage = discountPercentage;
    }

    @Override
    public double applyDiscount(double subtotal) {
        return subtotal - (subtotal * discountPercentage);
    }
}