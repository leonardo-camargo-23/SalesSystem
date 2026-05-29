package com.uptc.camargo.siaucho.service.readerAndWriter;

import java.awt.Color;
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

import com.uptc.camargo.siaucho.model.CategoryFormModel;

public class CategoryXmlManager {

    private static final String PATH = "resources/database/Categories.xml";

    /**
     * Crea el archivo XML si no existe
     */
    public Document createFile() throws Exception {
        File file = new File(PATH);
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();

        // Si existe lo abre
        if (file.exists()) {
            return builder.parse(file);
        }
        // Crear nuevo documento
        Document doc = builder.newDocument();
        // Raíz <categories>
        Element root = doc.createElement("categories");
        doc.appendChild(root);
        // Guardar archivo
        saveDocument(doc);
        return doc;
    }

    /**
     * Guarda el documento XML
     */
    private void saveDocument(Document doc) throws Exception {
        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer transformer = tf.newTransformer();
        // Formato bonito XML
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(new File(PATH));
        transformer.transform(source, result);
    }

    /**
     * Guarda lista de categorías
     */
    public void saveFile(ArrayList<CategoryFormModel> categories) throws Exception {
        // Crear o abrir XML
        Document doc = createFile();
        // Obtener raíz
        Element root = doc.getDocumentElement();
        // Limpiar contenido anterior
        while (root.hasChildNodes()) {
            root.removeChild(root.getFirstChild());
        }
        // Recorrer categorías
        for (CategoryFormModel category : categories) {
            // <category>
            Element categoryXML = doc.createElement("category");
            // ---- ID ---- //
            Element id = doc.createElement("id");
            id.appendChild(doc.createTextNode(String.valueOf(category.getId())));
            categoryXML.appendChild(id);
            // ---- NAME ---- //
            Element name = doc.createElement("name");
            name.appendChild(doc.createTextNode(category.getName()));
            categoryXML.appendChild(name);
            // ---- DESCRIPTION ---- //
            Element description = doc.createElement("description");
            description.appendChild(doc.createTextNode(category.getDescription()));
            categoryXML.appendChild(description);
            // ---- COLOR ---- //
            Element color = doc.createElement("color");
            String hexColor = String.format("#%02X%02X%02X", category.getColor().getRed(),
                    category.getColor().getGreen(), category.getColor().getBlue());
            color.appendChild(doc.createTextNode(hexColor));
            categoryXML.appendChild(color);
            // ---- STATUS ---- //
            Element status = doc.createElement("status");
            status.appendChild(doc.createTextNode(category.getStatus()));
            categoryXML.appendChild(status);
            // Agregar categoría a raíz
            root.appendChild(categoryXML);
        }
        // Guardar XML
        saveDocument(doc);
    }

    /**
     * Lee categorías del XML
     */
    public ArrayList<CategoryFormModel> readFile() throws Exception {
        // Abrir XML
        Document doc = createFile();
        // Normalizar
        doc.getDocumentElement().normalize();
        // Obtener categorías
        NodeList categoryList = doc.getElementsByTagName("category");
        ArrayList<CategoryFormModel> categories = new ArrayList<>();
        // Recorrer categorías
        for (int i = 0; i < categoryList.getLength(); i++) {
            Element categoryXML = (Element) categoryList.item(i);
            int id = Integer.parseInt(getText(categoryXML, "id"));
            String name = getText(categoryXML, "name");
            String description = getText(categoryXML, "description");
            String colorHex = getText(categoryXML, "color");
            String status = getText(categoryXML, "status");
            // Convertir HEX -> Color
            Color color = Color.decode(colorHex);
            // Crear objeto
            CategoryFormModel category = new CategoryFormModel();

            category.setId(id);
            category.setName(name);
            category.setDescription(description);
            category.setColor(color);
            category.setStatus(status);

            categories.add(category);
        }
        return categories;
    }

    /**
     * Obtiene texto de una etiqueta XML
     */
    private String getText(Element element, String tag) {
        NodeList list = element.getElementsByTagName(tag);
        Element node = (Element) list.item(0);
        return node.getTextContent();
    }

}