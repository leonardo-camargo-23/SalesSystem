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

import com.uptc.camargo.siaucho.model.CategoryModel;

public class CategoryXmlManager {

    // Archivo donde se guardan las categorías en XML.
    // Antes lo estaba guardando dentro del proyecto, pero después de hacer pruebas
    // vi que no funcionaba bien cuando se ejecutaba fuera del IDE o al generar el .jar.
    // Por eso cambié la ruta para que se guarde en una carpeta externa de la app,
    // usando el directorio base, así ya no depende del proyecto y funciona mejor.
    private static final File FILE = ImageDirectories.getBaseFolder().resolve("data/Categories.xml").toFile();

    /**
     * Abre el archivo XML de categorías. Si no existe, lo crea con la estructura
     * base.
     *
     * @return Document XML listo para trabajar
     * @throws Exception si ocurre un error al leer o crear el archivo
     */
    public Document createFile() throws Exception {
        FILE.getParentFile().mkdirs();
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        // Si el archivo ya existe, se carga directamente
        if (FILE.exists()) {
            return builder.parse(FILE);
        }
        // Si no existe, se crea la estructura base
        Document doc = builder.newDocument();
        Element root = doc.createElement("categories");
        doc.appendChild(root);
        saveDocument(doc);
        return doc;
    }

    /**
     * Guarda el documento XML en disco.
     *
     * @param doc documento XML que será guardado
     * @throws Exception si ocurre un error durante la escritura
     */
    private void saveDocument(Document doc) throws Exception {
        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer transformer = tf.newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(FILE);
        transformer.transform(source, result);
    }

    /**
     * Guarda la lista completa de categorías en el archivo XML. Este método
     * sobrescribe el contenido anterior.
     *
     * @param categories lista de categorías a guardar
     * @throws Exception si ocurre un error al escribir el XML
     */
    public void saveFile(ArrayList<CategoryModel> categories) throws Exception {

        Document doc = createFile();
        Element root = doc.getDocumentElement();

        // Limpia el contenido anterior del XML
        while (root.hasChildNodes()) {
            root.removeChild(root.getFirstChild());
        }

        // Convierte cada categoría en un nodo XML
        for (CategoryModel category : categories) {

            Element categoryXML = doc.createElement("category");

            Element id = doc.createElement("id");
            id.appendChild(doc.createTextNode(String.valueOf(category.getId())));
            categoryXML.appendChild(id);

            Element name = doc.createElement("name");
            name.appendChild(doc.createTextNode(category.getName()));
            categoryXML.appendChild(name);

            Element description = doc.createElement("description");
            description.appendChild(doc.createTextNode(category.getDescription()));
            categoryXML.appendChild(description);

            Element color = doc.createElement("color");

            // Conversión de Color a formato HEX (#RRGGBB)
            String hexColor = String.format("#%02X%02X%02X", category.getColor().getRed(),
                    category.getColor().getGreen(), category.getColor().getBlue());

            color.appendChild(doc.createTextNode(hexColor));
            categoryXML.appendChild(color);

            Element status = doc.createElement("status");
            status.appendChild(doc.createTextNode(category.getStatus()));
            categoryXML.appendChild(status);

            root.appendChild(categoryXML);
        }

        saveDocument(doc);
    }

    /**
     * Lee todas las categorías almacenadas en el XML.
     *
     * @return lista de CategoryModel construida desde el archivo XML
     * @throws Exception si ocurre un error al leer o parsear el archivo
     */
    public ArrayList<CategoryModel> readFile() throws Exception {
        Document doc = createFile();
        doc.getDocumentElement().normalize();
        NodeList categoryList = doc.getElementsByTagName("category");
        ArrayList<CategoryModel> categories = new ArrayList<>();
        // Convierte cada nodo XML en un objeto CategoryModel
        for (int i = 0; i < categoryList.getLength(); i++) {
            Element categoryXML = (Element) categoryList.item(i);
            CategoryModel category = new CategoryModel();
            category.setId(Integer.parseInt(getText(categoryXML, "id")));
            category.setName(getText(categoryXML, "name"));
            category.setDescription(getText(categoryXML, "description"));
            category.setColor(Color.decode(getText(categoryXML, "color")));
            category.setStatus(getText(categoryXML, "status"));
            categories.add(category);
        }
        return categories;
    }

    /**
     * Obtiene el texto de una etiqueta dentro de un nodo XML.
     *
     * @param element nodo padre donde se busca la etiqueta
     * @param tag nombre de la etiqueta a consultar
     * @return contenido de la etiqueta como String
     */
    private String getText(Element element, String tag) {
        NodeList list = element.getElementsByTagName(tag);
        Element node = (Element) list.item(0);
        return node.getTextContent();
    }
    
}