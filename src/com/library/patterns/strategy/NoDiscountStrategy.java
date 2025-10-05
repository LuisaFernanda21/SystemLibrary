package com.library.patterns.strategy;

/**
 * Estrategia que no aplica ningún descuento.  Este comportamiento se
 * utiliza cuando el cliente no tiene membresía o cuando no corresponde
 * descuento alguno.
 */
public class NoDiscountStrategy implements DiscountStrategy {
    @Override
    public double applyDiscount(double subtotal) {
        return subtotal;
    }
}