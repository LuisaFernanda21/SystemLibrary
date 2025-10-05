package com.library.patterns.strategy;

/**
 * Interfaz del patrón Strategy utilizada para aplicar diferentes
 * políticas de descuento a un monto dado.  Al implementar esta
 * interfaz, las clases pueden definir distintos comportamientos de
 * cálculo del descuento y ser cambiadas en tiempo de ejecución sin
 * modificar la lógica de la clase Order.
 */
@FunctionalInterface
public interface DiscountStrategy {
    /**
     * Aplica un descuento al subtotal del pedido.
     *
     * @param subtotal valor antes del descuento
     * @return valor total después de aplicar el descuento
     */
    double applyDiscount(double subtotal);
}