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

        // Limpia contenido anterior del XML
        while (root.hasChildNodes()) {
            root.removeChild(root.getFirstChild());
        }
        // Recorre cada venta
        for (NewSaleModel sale : sales) {

            Element saleXML = doc.createElement("sale");

            // Datos generales de la venta
            Element invoiceNumber = doc.createElement("invoiceNumber");
            invoiceNumber.appendChild(doc.createTextNode(sale.getInvoiceNumber()));
            saleXML.appendChild(invoiceNumber);

            Element date = doc.createElement("date");
            date.appendChild(doc.createTextNode(sale.getDate()));
            saleXML.appendChild(date);

            Element customer = doc.createElement("customer");
            customer.appendChild(doc.createTextNode(sale.getCustomer()));
            saleXML.appendChild(customer);

            Element seller = doc.createElement("seller");
            seller.appendChild(doc.createTextNode(sale.getSeller()));
            saleXML.appendChild(seller);

            // Productos vendidos
            Element products = doc.createElement("products");

            for (SaleProductModel item : sale.getProducts()) {
                Element product = doc.createElement("product");

                // Código del producto
                Element productId = doc.createElement("productId");
                productId.appendChild(doc.createTextNode(String.valueOf(item.getProductCode())));
                product.appendChild(productId);

                // Nombre del producto (snapshot)
                Element productName = doc.createElement("productName");
                productName.appendChild(doc.createTextNode(item.getProductName()));
                product.appendChild(productName);

                // Precio unitario en el momento de la venta
                Element unitPrice = doc.createElement("unitPrice");
                unitPrice.appendChild(doc.createTextNode(String.valueOf(item.getUnitPrice())));
                product.appendChild(unitPrice);

                // Cantidad vendida
                Element quantity = doc.createElement("quantity");
                quantity.appendChild(doc.createTextNode(String.valueOf(item.getQuantity())));
                product.appendChild(quantity);

                products.appendChild(product);
            }
            saleXML.appendChild(products);

            // Totales
            Element subtotal = doc.createElement("subtotal");
            subtotal.appendChild(doc.createTextNode(String.valueOf(sale.getSubtotal())));
            saleXML.appendChild(subtotal);

            Element iva = doc.createElement("iva");
            iva.appendChild(doc.createTextNode(String.valueOf(sale.getIva())));
            saleXML.appendChild(iva);

            Element discount = doc.createElement("discount");
            discount.appendChild(doc.createTextNode(String.valueOf(sale.getDiscount())));
            saleXML.appendChild(discount);

            Element total = doc.createElement("total");
            total.appendChild(doc.createTextNode(String.valueOf(sale.getTotal())));
            saleXML.appendChild(total);

            root.appendChild(saleXML);
        }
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

        // Recorre todas las ventas
        for (int i = 0; i < saleList.getLength(); i++) {
            Element saleXML = (Element) saleList.item(i);

            NewSaleModel sale = new NewSaleModel();

            // Datos generales
            sale.setInvoiceNumber(getText(saleXML, "invoiceNumber"));
            sale.setDate(getText(saleXML, "date"));
            sale.setCustomer(getText(saleXML, "customer"));
            sale.setSeller(getText(saleXML, "seller"));

            sale.setSubtotal(Double.parseDouble(getText(saleXML, "subtotal")));
            sale.setIva(Double.parseDouble(getText(saleXML, "iva")));
            sale.setDiscount(Double.parseDouble(getText(saleXML, "discount")));
            sale.setTotal(Double.parseDouble(getText(saleXML, "total")));

            // Productos
            NodeList productList = saleXML.getElementsByTagName("product");

            for (int j = 0; j < productList.getLength(); j++) {
                Element productXML = (Element) productList.item(j);

                int productId = Integer.parseInt(getText(productXML, "productId"));
                String productName = getText(productXML, "productName");
                double unitPrice = Double.parseDouble(getText(productXML, "unitPrice"));
                int quantity = Integer.parseInt(getText(productXML, "quantity"));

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
    
}