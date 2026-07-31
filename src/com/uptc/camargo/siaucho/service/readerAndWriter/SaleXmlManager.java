package com.uptc.camargo.siaucho.service.readerAndWriter;

import java.io.File;
import java.util.ArrayList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.uptc.camargo.siaucho.model.NewSaleModel;
import com.uptc.camargo.siaucho.model.SaleProductModel;

/**
 * Clase encargada de la persistencia de ventas en archivo XML.
 *
 * Permite: 
 * - Crear el archivo XML si no existe 
 * - Guardar la lista completa de ventas 
 * - Leer las ventas almacenadas en el XML
 *
 * Usa DOM para manipulación del documento XML.
 */
public class SaleXmlManager {

    // Ruta del archivo XML donde se almacenan las ventas
    private static final File FILE = ImageDirectories.getBaseFolder().resolve("data/Sales.xml").toFile();

    /**
     * Crea el archivo XML si no existe o lo carga si ya existe.
     *
     * @return documento XML cargado o creado
     * @throws Exception si ocurre un error al parsear o crear el archivo
     */
    public Document createFile() throws Exception {
        // Asegura que el directorio exista
        FILE.getParentFile().mkdirs();
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        // Si el archivo ya existe, lo carga
        if (FILE.exists()) {
            return builder.parse(FILE);
        }
        // Si no existe, crea el documento raíz <sales>
        Document doc = builder.newDocument();
        Element root = doc.createElement("sales");
        doc.appendChild(root);
        // Guarda el archivo recién creado
        saveDocument(doc);
        return doc;
    }

    /**
     * Guarda el documento XML en el archivo físico.
     *
     * @param doc documento XML a guardar
     * @throws Exception si ocurre un error durante la escritura
     */
    private void saveDocument(Document doc) throws Exception {
        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer transformer = tf.newTransformer();
        // Formato legible (indentado)
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(FILE);
        // Escribe el XML en el archivo
        transformer.transform(source, result);
    }

    /**
     * Guarda la lista completa de ventas en XML.
     *
     * Cada venta se guarda como un registro histórico independiente, incluyendo
     * (código, nombre, precio y cantidad).
     *
     * Esto evita depender del inventario actual.
     *
     * @param sales lista de ventas a guardar
     * @throws Exception error al escribir archivo
     */
    public void saveFile(ArrayList<NewSaleModel> sales) throws Exception {

        Document doc = createFile();
        Element root = doc.getDocumentElement();

        // =========================
        // LIMPIAR XML ANTERIOR
        // =========================
        while (root.hasChildNodes()) {
            root.removeChild(root.getFirstChild());
        }

        // =========================
        // RECORRER VENTAS
        // =========================
        for (NewSaleModel sale : sales) {

            Element saleXML = doc.createElement("sale");

            // =========================
            // DATOS GENERALES DE VENTA
            // =========================
            saleXML.appendChild(createText(doc, "invoiceNumber", sale.getInvoiceNumber()));
            //saleXML.appendChild(createText(doc, "date", sale.getDate()));
            saleXML.appendChild(createText(doc, "customer", sale.getCustomer()));
            saleXML.appendChild(createText(doc, "seller", sale.getSeller()));

            // =========================
            // MÉTODO DE PAGO
            // =========================
            //saleXML.appendChild(createText(doc, "paymentMethod", sale.getPaymentMethod()));

            // =========================
            // DINERO RECIBIDO Y CAMBIO
            // =========================
            saleXML.appendChild(createText(doc, "amountReceived", String.valueOf(sale.getAmountReceived())));
            saleXML.appendChild(createText(doc, "change", String.valueOf(sale.getChange())));

            // =========================
            // PRODUCTOS VENDIDOS
            // =========================
            Element products = doc.createElement("products");

            for (SaleProductModel item : sale.getProducts()) {

                Element product = doc.createElement("product");

                product.appendChild(createText(doc, "productId", String.valueOf(item.getProductCode())));
                product.appendChild(createText(doc, "productName", item.getProductName()));
                product.appendChild(createText(doc, "unitPrice", String.valueOf(item.getUnitPrice())));
                product.appendChild(createText(doc, "quantity", String.valueOf(item.getQuantity())));

                products.appendChild(product);
            }

            saleXML.appendChild(products);

            // =========================
            // TOTALES DE LA VENTA
            // =========================
            saleXML.appendChild(createText(doc, "subtotal", String.valueOf(sale.getSubtotal())));
            saleXML.appendChild(createText(doc, "iva", String.valueOf(sale.getIva())));
            saleXML.appendChild(createText(doc, "discount", String.valueOf(sale.getDiscount())));
            saleXML.appendChild(createText(doc, "total", String.valueOf(sale.getTotal())));

            // Agregar venta al XML
            root.appendChild(saleXML);
        }

        // Guardar archivo final
        saveDocument(doc);
    }

    /**
     * Lee todas las ventas desde XML.
     *
     * Reconstruye ventas como registros históricos completos, sin depender del
     * inventario actual.
     *
     * @return lista de ventas
     * @throws Exception error al leer archivo
     */
    public ArrayList<NewSaleModel> readFile() throws Exception {

        Document doc = createFile();
        doc.getDocumentElement().normalize();

        NodeList saleList = doc.getElementsByTagName("sale");

        ArrayList<NewSaleModel> sales = new ArrayList<>();

        // =========================
        // RECORRER TODAS LAS VENTAS
        // =========================
        for (int i = 0; i < saleList.getLength(); i++) {

            Element saleXML = (Element) saleList.item(i);

            NewSaleModel sale = new NewSaleModel();

            // =========================
            // DATOS GENERALES
            // =========================
            sale.setInvoiceNumber(getText(saleXML, "invoiceNumber"));
            //sale.setDate(getText(saleXML, "date"));
            sale.setCustomer(getText(saleXML, "customer"));
            sale.setSeller(getText(saleXML, "seller"));

            // =========================
            // MÉTODO DE PAGO
            // =========================
            //sale.setPaymentMethod(getText(saleXML, "paymentMethod"));

            // =========================
            // DINERO RECIBIDO Y CAMBIO
            // =========================
            sale.setAmountReceived(parseDouble(getText(saleXML, "amountReceived")));
            sale.setChange(parseDouble(getText(saleXML, "change")));

            // =========================
            // TOTALES
            // =========================
            sale.setSubtotal(parseDouble(getText(saleXML, "subtotal")));
            sale.setIva(parseDouble(getText(saleXML, "iva")));
            sale.setDiscount(parseDouble(getText(saleXML, "discount")));
            sale.setTotal(parseDouble(getText(saleXML, "total")));

            // =========================
            // PRODUCTOS DE LA VENTA
            // =========================
            NodeList productList = saleXML.getElementsByTagName("product");

            for (int j = 0; j < productList.getLength(); j++) {

                Element productXML = (Element) productList.item(j);

                int productId = parseInt(getText(productXML, "productId"));
                String productName = getText(productXML, "productName");
                double unitPrice = parseDouble(getText(productXML, "unitPrice"));
                int quantity = parseInt(getText(productXML, "quantity"));

                sale.addProductHistory(productId, productName, unitPrice, quantity);
            }

            sales.add(sale);
        }

        return sales;
    }

    /**
     * Obtiene el texto de un nodo XML específico.
     *
     * @param element nodo padre
     * @param tag     etiqueta a buscar
     * @return contenido textual del nodo
     */
    private String getText(Element element, String tag) {
        NodeList list = element.getElementsByTagName(tag);
        Element node = (Element) list.item(0);
        return node.getTextContent();
    }
    
    private Element createText(Document doc, String tag, String value) {
        Element element = doc.createElement(tag);
        element.appendChild(doc.createTextNode(value == null ? "" : value));
        return element;
    }

    private double parseDouble(String value) {
        try {
            return (value == null || value.isEmpty()) ? 0 : Double.parseDouble(value);
        } catch (Exception e) {
            return 0;
        }
    }

    private int parseInt(String value) {
        try {
            return (value == null || value.isEmpty()) ? 0 : Integer.parseInt(value);
        } catch (Exception e) {
            return 0;
        }
    }
    
}