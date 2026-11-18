/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apppostgresymongod.app.domain;

import java.math.BigDecimal;

/**
 *
 * @author USUARIO
 */
public record adicional(
        String codigo,
        String concepto,
        Integer cantidad,
        BigDecimal preciounitario
        )
{}
