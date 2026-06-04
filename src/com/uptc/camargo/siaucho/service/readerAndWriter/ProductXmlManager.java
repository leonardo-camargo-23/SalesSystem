package com.uptc.camargo.siaucho.service.readerAndWriter;

import java.io.File;
import java.time.LocalDate;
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

import com.uptc.camargo.siaucho.model.ProductModel;

public class ProductXmlManager {

    // Archivo donde se guardan los productos de forma persistente
    private static final File FILE = ImageDirectories.getBaseFolder().resolve("data/Products.xml").toFile();

    /**
     * Crea el XML si no existe o lo abre si ya está creado
     */
    public Document createFile() throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        // Asegura que exista la carpeta antes de trabajar con el archivo
        FILE.getParentFile().mkdirs();
        // Si el archivo ya existe, simplemente lo carga
        if (FILE.exists()) {
            return builder.parse(FILE);
        }
        // Si no existe, se crea la estructura base del XML
        Document doc = builder.newDocument();
        Element root = doc.createElement("products");
        doc.appendChild(root);
        saveDocument(doc);
        return doc;
    }

    /**
     * Guarda el documento XML en disco
     */
    private void saveDocument(Document doc) throws Exception {
        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer transformer = tf.newTransformer();
        // Formato legible para el archivo XML
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(FILE);
        transformer.transform(source, result);
    }

    /**
     * Guarda todos los productos en el XML (reescribe el archivo completo)
     */
    public void saveFile(ArrayList<ProductModel> products) throws Exception {
        Document doc = createFile();
        Element root = doc.getDocumentElement();
        // Limpia el contenido actual del XML antes de guardar de nuevo
        while (root.hasChildNodes()) {
            root.removeChild(root.getFirstChild());
        }
        // Se recorre la lista y se convierte cada producto en nodo XML
        for (ProductModel product : products) {
            Element productXML = doc.createElement("product");
            
            Element code = doc.createElement("code");
            code.appendChild(doc.createTextNode(String.valueOf(product.getCode())));
            productXML.appendChild(code);

            Element name = doc.createElement("name");
            name.appendChild(doc.createTextNode(product.getName()));
            productXML.appendChild(name);

            Element categoryId = doc.createElement("categoryId");
            categoryId.appendChild(doc.createTextNode(String.valueOf(product.getCategory())));
            productXML.appendChild(categoryId);

            Element brand = doc.createElement("brand");
            brand.appendChild(doc.createTextNode(product.getBrand()));
            productXML.appendChild(brand);

            Element status = doc.createElement("status");
            status.appendChild(doc.createTextNode(product.getStatus()));
            productXML.appendChild(status);

            Element purchasePrice = doc.createElement("purchasePrice");
            purchasePrice.appendChild(doc.createTextNode(String.valueOf(product.getPurchasePrice())));
            productXML.appendChild(purchasePrice);

            Element salePrice = doc.createElement("salePrice");
            salePrice.appendChild(doc.createTextNode(String.valueOf(product.getSalePrice())));
            productXML.appendChild(salePrice);

            Element currentStock = doc.createElement("currentStock");
            currentStock.appendChild(doc.createTextNode(String.valueOf(product.getCurrentStock())));
            productXML.appendChild(currentStock);

            Element minimumStock = doc.createElement("minimumStock");
            minimumStock.appendChild(doc.createTextNode(String.valueOf(product.getMinimumStock())));
            productXML.appendChild(minimumStock);

            Element entryDate = doc.createElement("entryDate");
            entryDate.appendChild(
                    doc.createTextNode(product.getEntryDate() != null ? product.getEntryDate().toString() : ""));
            productXML.appendChild(entryDate);

            Element image = doc.createElement("imagePath");
            image.appendChild(doc.createTextNode(product.getImagePath()));
            productXML.appendChild(image);

            Element description = doc.createElement("description");
            description.appendChild(doc.createTextNode(product.getDetailedDescription()));
            productXML.appendChild(description);

            root.appendChild(productXML);
        }
        // Guarda los cambios en el archivo físico
        saveDocument(doc);
    }

    /**
     * Lee los productos almacenados en el XML y los convierte a objetos Java
     */
    public ArrayList<ProductModel> readFile() throws Exception {

        Document doc = createFile();
        doc.getDocumentElement().normalize();

        NodeList productList = doc.getElementsByTagName("product");

        ArrayList<ProductModel> products = new ArrayList<>();

        // Recorre cada nodo del XML y lo transforma en un ProductModel
        for (int i = 0; i < productList.getLength(); i++) {

            Element productXML = (Element) productList.item(i);

            ProductModel product = new ProductModel();

            product.setCode(Integer.parseInt(getText(productXML, "code")));
            product.setName(getText(productXML, "name"));
            product.setCategory(Integer.parseInt(getText(productXML, "categoryId")));
            product.setBrand(getText(productXML, "brand"));
            product.setStatus(getText(productXML, "status"));

            product.setPurchasePrice(Double.parseDouble(getText(productXML, "purchasePrice")));
            product.setSalePrice(Double.parseDouble(getText(productXML, "salePrice")));

            product.setCurrentStock(Integer.parseInt(getText(productXML, "currentStock")));
            product.setMinimumStock(Integer.parseInt(getText(productXML, "minimumStock")));

            String dateText = getText(productXML, "entryDate");
            if (!dateText.isBlank()) {
                product.setEntryDate(LocalDate.parse(dateText));
            }
            product.setImagePath(getText(productXML, "imagePath"));
            product.setDetailedDescription(getText(productXML, "description"));

            products.add(product);
        }
        return products;
    }

    /**
     * Obtiene el texto de un nodo XML específico
     */
    private String getText(Element element, String tag) {
        NodeList list = element.getElementsByTagName(tag);
        Element node = (Element) list.item(0);
        return node.getTextContent();
    }
    
}