package org.example.parser;

import org.example.model.*;

import javax.xml.namespace.QName;
import javax.xml.stream.XMLEventReader;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.events.Attribute;
import javax.xml.stream.events.EndElement;
import javax.xml.stream.events.StartElement;
import javax.xml.stream.events.XMLEvent;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class StaxPlaneParser implements PlaneParser {

    @Override
    public List<Plane> parse(String fileName) throws Exception {
        List<Plane> planes = new ArrayList<>();
        Plane currentPlane = null;

        // Створюємо фабрику для читання подій
        XMLInputFactory factory = XMLInputFactory.newInstance();
        XMLEventReader eventReader = factory.createXMLEventReader(new FileInputStream(fileName));

        while (eventReader.hasNext()) {
            XMLEvent event = eventReader.nextEvent();

            // 1. Якщо це початок тегу
            if (event.isStartElement()) {
                StartElement startElement = event.asStartElement();
                String qName = startElement.getName().getLocalPart();

                switch (qName) {
                    case "Plane":
                        currentPlane = new Plane();
                        Attribute idAttr = startElement.getAttributeByName(new QName("id"));
                        if (idAttr != null) {
                            currentPlane.setId(idAttr.getValue());
                        }
                        break;
                    case "Model":
                        // nextEvent() - перехід до тексту всередині тегу
                        event = eventReader.nextEvent();
                        currentPlane.setModel(event.asCharacters().getData());
                        break;
                    case "Origin":
                        event = eventReader.nextEvent();
                        currentPlane.setOrigin(event.asCharacters().getData());
                        break;
                    case "Price":
                        event = eventReader.nextEvent();
                        currentPlane.setPrice(Long.parseLong(event.asCharacters().getData()));
                        break;

                    // Chars
                    case "Type":
                        event = eventReader.nextEvent();
                        currentPlane.getChars().setType(PlaneType.fromValue(event.asCharacters().getData()));
                        break;
                    case "Crew":
                        event = eventReader.nextEvent();
                        currentPlane.getChars().setCrew(Integer.parseInt(event.asCharacters().getData()));
                        break;

                    case "Armament":
                        // Створюємо об'єкт тільки коли зустріли тег, бо він опціональний
                        currentPlane.getChars().setArmament(new Armament());
                        break;
                    case "Rockets":
                        event = eventReader.nextEvent();
                        currentPlane.getChars().getArmament().setRockets(Integer.parseInt(event.asCharacters().getData()));
                        break;
                    case "Radar":
                        event = eventReader.nextEvent();
                        currentPlane.getChars().getArmament().setHasRadar(Boolean.parseBoolean(event.asCharacters().getData()));
                        break;

                    // Parameters
                    case "Length":
                        event = eventReader.nextEvent();
                        currentPlane.getParameters().setLength(Double.parseDouble(event.asCharacters().getData()));
                        break;
                    case "Width":
                        event = eventReader.nextEvent();
                        currentPlane.getParameters().setWidth(Double.parseDouble(event.asCharacters().getData()));
                        break;
                    case "Height":
                        event = eventReader.nextEvent();
                        currentPlane.getParameters().setHeight(Double.parseDouble(event.asCharacters().getData()));
                        break;
                }
            }

            // 2. Якщо це кінець тегу
            if (event.isEndElement()) {
                EndElement endElement = event.asEndElement();
                if (endElement.getName().getLocalPart().equals("Plane")) {
                    planes.add(currentPlane);
                }
            }
        }
        return planes;
    }
}
