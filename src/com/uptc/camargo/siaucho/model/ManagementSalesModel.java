package com.uptc.camargo.siaucho.model;

import java.util.ArrayList;

/**
 * Modelo encargado de gestionar todas las ventas del sistema.
 *
 * Permite almacenar, consultar y administrar múltiples ventas realizadas en el
 * sistema.
 */
public class ManagementSalesModel {

    // Lista de todas las ventas registradas
    private ArrayList<NewSaleModel> sales;

    // Constructor por defecto. Inicializa la lista de ventas.
    public ManagementSalesModel() {
        sales = new ArrayList<>();
    }

    /**
     * Agrega una nueva venta al sistema.
     *
     * @param sale venta a registrar
     */
    public void addSale(NewSaleModel sale) {
        sales.add(sale);
    }

    /**
     * Obtiene todas las ventas registradas.
     *
     * @return lista de ventas
     */
    public ArrayList<NewSaleModel> getSales() {
        return sales;
    }

    /**
     * Reemplaza completamente la lista de ventas.
     *
     * @param sales nueva lista de ventas
     */
    public void setSales(ArrayList<NewSaleModel> sales) {
        this.sales = sales;
    }

    /**
     * Genera el siguiente número de factura basado en la última venta registrada.
     *
     * Si no hay ventas, inicia en "000001". Si existe la última venta, incrementa
     * su código numérico.
     *
     * @return nuevo número de factura
     */
    public String generateNextInvoiceNumber() {
        if (sales.isEmpty()) {
            return "000001";
        }
        String lastCode = sales.get(sales.size() - 1).getInvoiceNumber();
        if (lastCode == null || lastCode.isEmpty()) {
            return "000001";
        }
        try {
            // Convierte el código a número
            int number = Integer.parseInt(lastCode);
            // Incrementa
            number++;
            // String.format(...) crea una cadena con un formato específico.
            // "%06d":
            // % -> indica el inicio de un especificador de formato.
            // 0 -> rellena los espacios vacíos con ceros.
            // 6 -> ancho mínimo de 6 caracteres.
            // d -> formatea el valor como un número entero decimal.
            // Ejemplos:
            // 1 -> "000001"
            // 25 -> "000025"
            // 1234 -> "001234"
            // 123456 -> "123456"
            return String.format("%06d", number);
        } catch (NumberFormatException e) {
            // Si el código no es numérico, reinicia
            return "000001";
        }
    }

    /**
     * Retorna la cantidad total de ventas registradas.
     *
     * @return número de ventas
     */
    public int getTotalSales() {
        return sales.size();
    }

}
