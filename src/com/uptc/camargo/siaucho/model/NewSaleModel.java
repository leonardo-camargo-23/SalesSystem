package com.uptc.camargo.siaucho.model;

import java.time.LocalDate;
import java.util.ArrayList;

import com.uptc.camargo.siaucho.enums.PaymentMethod;

/**
 * Representa una venta realizada en el sistema.
 *
 * Contiene la información general de la factura, los productos vendidos y los
 * valores económicos asociados a la operación.
 */
public class NewSaleModel {

	private int id;
	
	// Número único de la factura.
	private String invoiceNumber;

	// Fecha en la que se realizó la venta.
	private LocalDate date;

	// Nombre del cliente.
	private String customer;

	// Nombre del vendedor responsable de la venta.
	private String seller;

	// Lista de productos incluidos en la venta.
	private ArrayList<SaleProductModel> products;

	// Valor antes de impuestos y descuentos.
	private double subtotal;

	// Valor correspondiente al IVA.
	private double iva;

	// Valor total de los descuentos aplicados.
	private double discount;

	// Valor final a pagar.
	private double total;

	// Método de pago utilizado.
	private PaymentMethod paymentMethod;

	// Valor recibido del cliente (solo aplica para efectivo).
	private double amountReceived;

	// Cambio entregado al cliente.
	private double change;

	/**
	 * Construye una nueva venta.
	 *
	 * Inicializa la lista de productos asociada a la venta.
	 */
	public NewSaleModel() {
		products = new ArrayList<>();
	}
	
	/**
	 * Obtiene el identificador de la venta.
	 *
	 * @return identificador de la venta.
	 */
	public int getId() {
		return id;
	}

	/**
	 * Modifica el identificador de la venta.
	 *
	 * @param id nuevo identificador.
	 */
	public void setId(int id) {
		this.id = id;
	}

	/**
	 * Obtiene el número de la factura.
	 *
	 * @return número de factura.
	 */
	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	/**
	 * Establece el número de la factura.
	 *
	 * @param invoiceNumber número de factura.
	 */
	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	/**
	 * Obtiene la fecha de la venta.
	 *
	 * @return fecha de la venta.
	 */
	public LocalDate getDate() {
		return date;
	}

	/**
	 * Establece la fecha de la venta.
	 *
	 * @param date fecha de la venta.
	 */
	public void setDate(LocalDate date) {
		this.date = date;
	}

	/**
	 * Obtiene el nombre del cliente.
	 *
	 * @return nombre del cliente.
	 */
	public String getCustomer() {
		return customer;
	}

	/**
	 * Establece el nombre del cliente.
	 *
	 * @param customer nombre del cliente.
	 */
	public void setCustomer(String customer) {
		this.customer = customer;
	}

	/**
	 * Obtiene el nombre del vendedor.
	 *
	 * @return nombre del vendedor.
	 */
	public String getSeller() {
		return seller;
	}

	/**
	 * Establece el nombre del vendedor.
	 *
	 * @param seller nombre del vendedor.
	 */
	public void setSeller(String seller) {
		this.seller = seller;
	}

	/**
	 * Obtiene la lista de productos vendidos.
	 *
	 * @return lista de productos.
	 */
	public ArrayList<SaleProductModel> getProducts() {
		return products;
	}

	/**
	 * Establece la lista de productos vendidos.
	 *
	 * @param products lista de productos.
	 */
	public void setProducts(ArrayList<SaleProductModel> products) {
		this.products = products;
	}

	/**
	 * Obtiene el subtotal de la venta.
	 *
	 * @return subtotal.
	 */
	public double getSubtotal() {
		return subtotal;
	}

	/**
	 * Establece el subtotal de la venta.
	 *
	 * @param subtotal subtotal.
	 */
	public void setSubtotal(double subtotal) {
		this.subtotal = subtotal;
	}

	/**
	 * Obtiene el IVA de la venta.
	 *
	 * @return IVA.
	 */
	public double getIva() {
		return iva;
	}

	/**
	 * Establece el IVA de la venta.
	 *
	 * @param iva valor del IVA.
	 */
	public void setIva(double iva) {
		this.iva = iva;
	}

	/**
	 * Obtiene el descuento aplicado.
	 *
	 * @return descuento.
	 */
	public double getDiscount() {
		return discount;
	}

	/**
	 * Establece el descuento aplicado.
	 *
	 * @param discount descuento.
	 */
	public void setDiscount(double discount) {
		this.discount = discount;
	}

	/**
	 * Obtiene el valor total de la venta.
	 *
	 * @return total.
	 */
	public double getTotal() {
		return total;
	}

	/**
	 * Establece el valor total de la venta.
	 *
	 * @param total valor total.
	 */
	public void setTotal(double total) {
		this.total = total;
	}

	/**
	 * Obtiene el método de pago utilizado.
	 *
	 * @return método de pago.
	 */
	public PaymentMethod getPaymentMethod() {
		return paymentMethod;
	}

	/**
	 * Establece el método de pago utilizado.
	 *
	 * @param paymentMethod método de pago.
	 */
	public void setPaymentMethod(PaymentMethod paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	/**
	 * Obtiene el valor recibido del cliente.
	 *
	 * @return valor recibido.
	 */
	public double getAmountReceived() {
		return amountReceived;
	}

	/**
	 * Establece el valor recibido del cliente.
	 *
	 * @param amountReceived valor recibido.
	 */
	public void setAmountReceived(double amountReceived) {
		this.amountReceived = amountReceived;
	}

	/**
	 * Obtiene el cambio entregado al cliente.
	 *
	 * @return cambio.
	 */
	public double getChange() {
		return change;
	}

	/**
	 * Establece el cambio entregado al cliente.
	 *
	 * @param change cambio.
	 */
	public void setChange(double change) {
		this.change = change;
	}

	/**
	 * Obtiene el número total de unidades vendidas.
	 *
	 * Recorre todos los productos registrados en la venta y suma la cantidad de
	 * unidades de cada uno.
	 *
	 * @return total de unidades vendidas.
	 */
	public int getTotalProducts() {
		int totalProducts = 0;
		for (SaleProductModel item : products) {
			totalProducts += item.getQuantity();
		}
		return totalProducts;
	}
	
	/**
	 * Agrega un producto a la venta utilizando un ProductModel.
	 *
	 * Si el producto ya existe dentro de la venta actual, aumenta su cantidad. En
	 * caso contrario, crea un nuevo registro dentro de la venta.
	 *
	 * @param product  producto vendido.
	 * @param quantity cantidad vendida.
	 */
	public void addProduct(ProductModel product, int quantity) {
		for (SaleProductModel item : products) {
			if (item.getProductCode() == product.getCode()) {
				item.setQuantity(item.getQuantity() + quantity);
				return;
			}
		}
		addProductHistory(product.getCode(), product.getName(), product.getSalePrice(), quantity);
	}

	/**
	 * Agrega un producto a la venta conservando la información histórica del mismo.
	 *
	 * Se almacena el código, nombre, precio unitario y cantidad del producto en el
	 * momento de realizar la venta, evitando depender de futuras modificaciones del
	 * catálogo de productos.
	 *
	 * @param productCode código del producto.
	 * @param name        nombre del producto.
	 * @param unitPrice   precio unitario registrado en la venta.
	 * @param quantity    cantidad vendida.
	 */
	public void addProductHistory(int productCode, String name, double unitPrice, int quantity) {
		SaleProductModel item = new SaleProductModel(productCode, name, unitPrice, quantity);
		products.add(item);
	}

	/**
	 * Elimina un producto de la venta.
	 *
	 * @param index posición del producto dentro de la lista.
	 */
	public void removeProduct(int index) {
		if (index >= 0 && index < products.size()) {
			products.remove(index);
		}
	}

	/**
	 * Elimina todos los productos registrados en la venta.
	 */
	public void clearProducts() {
		products.clear();
	}

}