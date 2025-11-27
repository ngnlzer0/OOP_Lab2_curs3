package org.example.parser;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;
import org.example.model.*;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class SaxPlaneParser implements PlaneParser {

    @Override
    public List<Plane> parse(String fileName) throws Exception {
        SAXParserFactory factory = SAXParserFactory.newInstance();
        SAXParser parser = factory.newSAXParser();

        PlaneHandler handler = new PlaneHandler();
        parser.parse(new File(fileName), handler);

        return handler.getPlanes();
    }

    // Внутрішній клас-обробник подій
    private static class PlaneHandler extends DefaultHandler {
        private List<Plane> planes = new ArrayList<>();
        private Plane currentPlane;
        private StringBuilder data; // Буфер для тексту між тегами

        // Прапорці для відстеження контексту
        private boolean inChars = false;
        private boolean inArmament = false;
        private boolean inParameters = false;

        public List<Plane> getPlanes() {
            return planes;
        }

        @Override
        public void startElement(String uri, String localName, String qName, Attributes attributes) {
            data = new StringBuilder(); // Очищаємо буфер

            if (qName.equalsIgnoreCase("Plane")) {
                currentPlane = new Plane();
                currentPlane.setId(attributes.getValue("id"));
            } else if (qName.equalsIgnoreCase("Chars")) {
                inChars = true;
            } else if (qName.equalsIgnoreCase("Armament")) {
                inArmament = true;
                currentPlane.getChars().setArmament(new Armament());
            } else if (qName.equalsIgnoreCase("Parameters")) {
                inParameters = true;
            }
        }

        @Override
        public void characters(char[] ch, int start, int length) {
            data.append(new String(ch, start, length));
        }

        @Override
        public void endElement(String uri, String localName, String qName) {
            // Перевіряємо, чи є у нас поточний літак (щоб не ловити сміття)
            if (currentPlane == null) return;

            String text = data.toString().trim();

            switch (qName) {
                case "Plane":
                    planes.add(currentPlane);
                    currentPlane = null;
                    break;
                case "Model":
                    currentPlane.setModel(text);
                    break;
                case "Origin":
                    currentPlane.setOrigin(text);
                    break;
                case "Price":
                    currentPlane.setPrice(Long.parseLong(text));
                    break;

                // Chars block
                case "Type":
                    currentPlane.getChars().setType(PlaneType.fromValue(text));
                    break;
                case "Crew":
                    currentPlane.getChars().setCrew(Integer.parseInt(text));
                    break;

                // Armament block
                case "Rockets":
                    currentPlane.getChars().getArmament().setRockets(Integer.parseInt(text));
                    break;
                case "Radar":
                    currentPlane.getChars().getArmament().setHasRadar(Boolean.parseBoolean(text));
                    break;

                // Parameters block
                case "Length":
                    currentPlane.getParameters().setLength(Double.parseDouble(text));
                    break;
                case "Width":
                    currentPlane.getParameters().setWidth(Double.parseDouble(text));
                    break;
                case "Height":
                    currentPlane.getParameters().setHeight(Double.parseDouble(text));
                    break;
            }
        }
    }
}