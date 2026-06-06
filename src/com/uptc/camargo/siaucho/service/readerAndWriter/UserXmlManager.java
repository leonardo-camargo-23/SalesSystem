package com.uptc.camargo.siaucho.service.readerAndWriter;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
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

import com.uptc.camargo.siaucho.model.UserModel;

public class UserXmlManager {

    // Archivo donde se guardan los usuarios.
    // Se utiliza una ruta externa para permitir lectura y escritura
    // incluso cuando la aplicación se ejecuta desde un .jar.
    private static final File FILE = ImageDirectories.getBaseFolder().resolve("data/Users.xml").toFile();

    /**
     * Obtiene el archivo XML de usuarios. Si aún no existe, copia el XML inicial
     * desde resources.
     *
     * @return documento XML listo para usar
     * @throws Exception si ocurre un error
     */
    public Document createFile() throws Exception {
        // Crea el directorio padre y los subdirectorios necesarios si no existen
        FILE.getParentFile().mkdirs();

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();

        // Si ya existe el XML externo se utiliza directamente
        if (FILE.exists()) {
            return builder.parse(FILE);
        }
        // Si no existe, copiar el XML inicial desde resources
        InputStream input = getClass().getResourceAsStream("/defectUser/Users.xml");
        if (input != null) {
            Files.copy(input, FILE.toPath());
            input.close();
            return builder.parse(FILE);
        }
        // Si tampoco existe en resources se crea vacío
        Document doc = builder.newDocument();
        Element root = doc.createElement("users");
        doc.appendChild(root);
        saveDocument(doc);
        return doc;
    }

    /**
     * Guarda el documento XML en disco.
     *
     * @param doc documento XML
     * @throws Exception si ocurre un error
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
     * Guarda la lista completa de usuarios.
     *
     * @param users lista de usuarios
     * @throws Exception si ocurre un error
     */
    public void saveFile(ArrayList<UserModel> users) throws Exception {
        Document doc = createFile();
        Element root = doc.getDocumentElement();
        // Limpiar contenido anterior
        while (root.hasChildNodes()) {
            root.removeChild(root.getFirstChild());
        }
        for (UserModel user : users) {

            Element userXML = doc.createElement("user");

            Element userName = doc.createElement("userName");
            userName.appendChild(doc.createTextNode(user.getUserName()));
            userXML.appendChild(userName);

            Element password = doc.createElement("password");
            password.appendChild(doc.createTextNode(user.getPassword()));
            userXML.appendChild(password);

            Element role = doc.createElement("role");
            role.appendChild(doc.createTextNode(user.getRole()));
            userXML.appendChild(role);

            Element status = doc.createElement("status");
            status.appendChild(doc.createTextNode(user.getStatus()));
            userXML.appendChild(status);

            root.appendChild(userXML);
        }
        saveDocument(doc);
    }

    /**
     * Lee todos los usuarios almacenados en el XML.
     *
     * @return lista de usuarios
     * @throws Exception si ocurre un error
     */
    public ArrayList<UserModel> readFile() throws Exception {
        Document doc = createFile();
        doc.getDocumentElement().normalize();
        NodeList userList = doc.getElementsByTagName("user");
        ArrayList<UserModel> users = new ArrayList<>();
        for (int i = 0; i < userList.getLength(); i++) {
            Element userXML = (Element) userList.item(i);
            UserModel user = new UserModel();
            user.setUserName(getText(userXML, "userName"));
            user.setPassword(getText(userXML, "password"));
            user.setRole(getText(userXML, "role"));
            user.setStatus(getText(userXML, "status"));

            users.add(user);
        }
        return users;
    }

    /**
     * Obtiene el texto de una etiqueta XML.
     *
     * @param element nodo padre
     * @param tag     nombre de la etiqueta
     * @return contenido de la etiqueta
     */
    private String getText(Element element, String tag) {
        NodeList list = element.getElementsByTagName(tag);
        Element node = (Element) list.item(0);
        return node.getTextContent();
    }

}
