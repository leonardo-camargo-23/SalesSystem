package com.uptc.camargo.siaucho.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;

import com.uptc.camargo.siaucho.database.DatabaseConnection;
import com.uptc.camargo.siaucho.enums.PaymentMethod;
import com.uptc.camargo.siaucho.model.NewSaleModel;
import com.uptc.camargo.siaucho.model.SaleProductModel;

public class SaleDAO {
	
	/**
	 * Registra una nueva venta en la base de datos.
	 *
	 * La operación almacena la información general de la venta, registra cada uno
	 * de los productos vendidos y actualiza el inventario correspondiente.
	 *
	 * Todas las operaciones se ejecutan dentro de una única transacción para
	 * garantizar la integridad de la información.
	 *
	 * @param sale venta que será registrada.
	 * @throws SQLException si ocurre un error durante el proceso.
	 */
	public void insert(NewSaleModel sale) throws SQLException {
		Connection connection = DatabaseConnection.getConnection();
		try {
			// Iniciar la transacción
			connection.setAutoCommit(false);

			// Registrar la venta y obtener el identificador generado
			int saleId = insertSale(connection, sale);

			// Registrar los productos vendidos
			insertSaleDetails(connection, saleId, sale);

			// Actualizar el inventario
			updateProductStock(connection, sale);

			// Confirmar la transacción
			connection.commit();
		} catch (SQLException e) {
			// Revertir todos los cambios
			connection.rollback();
			throw e;
		} finally {
			connection.setAutoCommit(true);
			connection.close();
		}
	}
	
	/**
	 * Inserta la información general de una venta.
	 *
	 * @param connection conexión activa.
	 * @param sale venta a registrar.
	 * @return identificador generado para la venta.
	 * @throws SQLException si ocurre un error.
	 */
	private int insertSale(Connection connection, NewSaleModel sale) throws SQLException {
		String sql = """
				INSERT INTO sales (
				    invoice_number,
				    date,
				    customer,
				    seller,
				    subtotal,
				    iva,
				    discount,
				    total,
				    payment_method,
				    amount_received,
				    change_amount
				)
				VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
				""";
		try (PreparedStatement statement = connection.prepareStatement(sql,
				Statement.RETURN_GENERATED_KEYS)) {
			
			statement.setString(1, sale.getInvoiceNumber());
			statement.setString(2, sale.getDate().toString());
			statement.setString(3, sale.getCustomer());
			statement.setString(4, sale.getSeller());
			statement.setDouble(5, sale.getSubtotal());
			statement.setDouble(6, sale.getIva());
			statement.setDouble(7, sale.getDiscount());
			statement.setDouble(8, sale.getTotal());
			statement.setString(9, sale.getPaymentMethod().getValue());
			statement.setDouble(10, sale.getAmountReceived());
			statement.setDouble(11, sale.getChange());

			statement.executeUpdate();

			ResultSet keys = statement.getGeneratedKeys();

			if (keys.next()) {
				return keys.getInt(1);
			}
			throw new SQLException("No fue posible obtener el identificador de la venta.");
		}
	}
	
	/**
	 * Registra el detalle de los productos pertenecientes a una venta.
	 *
	 * Recorre todos los productos asociados a la venta y almacena cada uno como una
	 * línea independiente dentro de la tabla sale_details.
	 *
	 * @param connection conexión activa a la base de datos.
	 * @param saleId     identificador de la venta registrada.
	 * @param sale       venta cuyos productos serán almacenados.
	 * @throws SQLException si ocurre un error durante la inserción.
	 */
	private void insertSaleDetails(Connection connection, int saleId, NewSaleModel sale) throws SQLException {
		String sql = """
				INSERT INTO sale_details (
				    sale_id,
				    product_code,
				    product_name,
				    unit_price,
				    quantity,
				    subtotal
				)
				VALUES (?, ?, ?, ?, ?, ?)
				""";
		try (PreparedStatement statement = connection.prepareStatement(sql)) {

			// Registrar cada producto vendido
			for (SaleProductModel product : sale.getProducts()) {

				statement.setInt(1, saleId);
				statement.setInt(2, product.getProductCode());
				statement.setString(3, product.getProductName());
				statement.setDouble(4, product.getUnitPrice());
				statement.setInt(5, product.getQuantity());
				statement.setDouble(6, product.getSubtotal());

				statement.executeUpdate();
			}
		}
	}
	
	/**
	 * Actualiza el inventario de los productos vendidos.
	 *
	 * Descuenta del stock actual la cantidad registrada en cada línea de la venta.
	 *
	 * @param connection conexión activa a la base de datos.
	 * @param sale       venta registrada.
	 * @throws SQLException si ocurre un error durante la actualización.
	 */
	private void updateProductStock(Connection connection, NewSaleModel sale) throws SQLException {
		String sql = """
				UPDATE products
				SET current_stock = current_stock - ?
				WHERE code = ?
				""";
		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			for (SaleProductModel product : sale.getProducts()) {

				statement.setInt(1, product.getQuantity());
				statement.setInt(2, product.getProductCode());

				statement.executeUpdate();
			}
		}
	}
	
	/**
	 * Verifica si existe una venta con el identificador indicado.
	 *
	 * @param id identificador de la venta.
	 * @return true si la venta existe; false en caso contrario.
	 * @throws SQLException si ocurre un error durante la consulta.
	 */
	public boolean existsById(int id) throws SQLException {
		return findById(id) != null;
	}
	
	/**
	 * Busca una venta por su identificador.
	 *
	 * Recupera la información general de la venta y todos los productos asociados a
	 * ella.
	 *
	 * @param id identificador de la venta.
	 * @return venta encontrada o null si no existe.
	 * @throws SQLException si ocurre un error durante la consulta.
	 */
	public NewSaleModel findById(int id) throws SQLException {
		String sql = """
				SELECT
				    id,
				    invoice_number,
				    date,
				    customer,
				    seller,
				    subtotal,
				    iva,
				    discount,
				    total,
				    payment_method,
				    amount_received,
				    change_amount
				FROM sales
				WHERE id = ?
				""";
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {

			statement.setInt(1, id);

			try (ResultSet result = statement.executeQuery()) {
				if (result.next()) {
					NewSaleModel sale = buildSale(result);
					sale.setProducts(loadSaleDetails(connection, id));
					return sale;
				}
			}
		}
		return null;
	}
	
	/**
	 * Obtiene todas las ventas registradas.
	 *
	 * Cada venta incluye su información general y el detalle de productos vendidos.
	 *
	 * @return lista de ventas registradas.
	 * @throws SQLException si ocurre un error durante la consulta.
	 */
	public ArrayList<NewSaleModel> findAll() throws SQLException {
		ArrayList<NewSaleModel> sales = new ArrayList<>();
		String sql = """
				SELECT
				    id,
				    invoice_number,
				    date,
				    customer,
				    seller,
				    subtotal,
				    iva,
				    discount,
				    total,
				    payment_method,
				    amount_received,
				    change_amount
				FROM sales
				ORDER BY id DESC
				""";
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql);
				ResultSet result = statement.executeQuery()) {
			while (result.next()) {
				NewSaleModel sale = buildSale(result);
				sale.setProducts(loadSaleDetails(connection, result.getInt("id")));
				sales.add(sale);
			}
		}
		return sales;
	}
	
	/**
	 * Construye un objeto NewSaleModel a partir de un registro obtenido desde la
	 * base de datos.
	 *
	 * @param result resultado de la consulta.
	 * @return venta construida.
	 * @throws SQLException si ocurre un error al leer los datos.
	 */
	private NewSaleModel buildSale(ResultSet result) throws SQLException {

		NewSaleModel sale = new NewSaleModel();

		sale.setId(result.getInt("id"));
		sale.setInvoiceNumber(result.getString("invoice_number"));
		sale.setDate(LocalDate.parse(result.getString("date")));
		sale.setCustomer(result.getString("customer"));
		sale.setSeller(result.getString("seller"));
		sale.setSubtotal(result.getDouble("subtotal"));
		sale.setIva(result.getDouble("iva"));
		sale.setDiscount(result.getDouble("discount"));
		sale.setTotal(result.getDouble("total"));

		sale.setPaymentMethod(PaymentMethod.fromValue(result.getString("payment_method")));

		sale.setAmountReceived(result.getDouble("amount_received"));
		sale.setChange(result.getDouble("change_amount"));

		return sale;
	}
	
	/**
	 * Obtiene todos los productos pertenecientes a una venta.
	 *
	 * @param connection conexión activa.
	 * @param saleId     identificador de la venta.
	 * @return lista de productos vendidos.
	 * @throws SQLException si ocurre un error durante la consulta.
	 */
	private ArrayList<SaleProductModel> loadSaleDetails(Connection connection, int saleId) throws SQLException {
		ArrayList<SaleProductModel> products = new ArrayList<>();
		String sql = """
				SELECT
				    product_code,
				    product_name,
				    unit_price,
				    quantity
				FROM sale_details
				WHERE sale_id = ?
				ORDER BY id
				""";
		try (PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, saleId);
			try (ResultSet result = statement.executeQuery()) {
				while (result.next()) {
					products.add(new SaleProductModel(result.getInt("product_code"), result.getString("product_name"),
							result.getDouble("unit_price"), result.getInt("quantity")));
				}
			}
		}
		return products;
	}
	
	/**
	 * Obtiene el siguiente número de factura disponible.
	 *
	 * @return número de factura generado.
	 * @throws SQLException si ocurre un error durante la consulta.
	 */
	public String generateInvoiceNumber() throws SQLException {

		String sql = "SELECT MAX(id) FROM sales";
		try (Connection connection = DatabaseConnection.getConnection();
				Statement statement = connection.createStatement();
				ResultSet result = statement.executeQuery(sql)) {
			int nextId = 1;
			if (result.next()) {
				nextId = result.getInt(1) + 1;
			}
			return String.format("FAC-%06d", nextId);
		}
	}
	
}
