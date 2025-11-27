package org.example.parser;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.example.model.*;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class DomPlaneParser implements PlaneParser {

    @Override
    public List<Plane> parse(String fileName) throws Exception {
        List<Plane> planes = new ArrayList<>();

        // 1. Отримуємо фабрику і білдер
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();

        // 2. Парсимо файл і отримуємо документ
        Document doc = builder.parse(new File(fileName));
        doc.getDocumentElement().normalize();

        // 3. Отримуємо список всіх нод <Plane>
        NodeList nodeList = doc.getElementsByTagName("Plane");

        for (int i = 0; i < nodeList.getLength(); i++) {
            Node node = nodeList.item(i);
            if (node.getNodeType() == Node.ELEMENT_NODE) {
                Element element = (Element) node;
                Plane plane = new Plane();

                // Атрибут
                plane.setId(element.getAttribute("id"));

                // Прості поля
                plane.setModel(getTagValue("Model", element));
                plane.setOrigin(getTagValue("Origin", element));
                plane.setPrice(Long.parseLong(getTagValue("Price", element)));

                // Складний об'єкт <Chars>
                Element charsNode = (Element) element.getElementsByTagName("Chars").item(0);
                Chars chars = plane.getChars();
                chars.setType(PlaneType.fromValue(getTagValue("Type", charsNode)));
                chars.setCrew(Integer.parseInt(getTagValue("Crew", charsNode)));

                // Обробка опціонального <Armament>
                NodeList armamentNodes = charsNode.getElementsByTagName("Armament");
                if (armamentNodes.getLength() > 0) {
                    Element armNode = (Element) armamentNodes.item(0);
                    Armament armament = new Armament();
                    armament.setRockets(Integer.parseInt(getTagValue("Rockets", armNode)));
                    armament.setHasRadar(Boolean.parseBoolean(getTagValue("Radar", armNode)));
                    chars.setArmament(armament);
                }

                // Складний об'єкт <Parameters>
                Element paramNode = (Element) element.getElementsByTagName("Parameters").item(0);
                Parameters params = plane.getParameters();
                params.setLength(Double.parseDouble(getTagValue("Length", paramNode)));
                params.setWidth(Double.parseDouble(getTagValue("Width", paramNode)));
                params.setHeight(Double.parseDouble(getTagValue("Height", paramNode)));

                planes.add(plane);
            }
        }
        return planes;
    }

    private static String getTagValue(String tag, Element element) {
        return element.getElementsByTagName(tag).item(0).getTextContent();
    }
}