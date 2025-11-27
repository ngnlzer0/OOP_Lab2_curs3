package org.example;

import org.example.model.Plane;
import org.example.model.PlaneType;
import org.example.parser.DomPlaneParser;
import org.example.parser.PlaneParser;
import org.example.parser.SaxPlaneParser;
import org.example.parser.StaxPlaneParser;
import org.example.util.PlaneComparator;
import org.example.util.XmlValidator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

class ParserTest {

    private static final String XML_PATH = "src/main/resources/planes.xml";
    private static final String XSD_PATH = "src/main/resources/planes.xsd";

    @Test
    void testDomParser() throws Exception {
        System.out.println("Testing DOM Parser...");
        PlaneParser parser = new DomPlaneParser();
        List<Plane> planes = parser.parse(XML_PATH);

        checkPlanes(planes);
    }

    @Test
    void testSaxParser() throws Exception {
        System.out.println("Testing SAX Parser...");
        PlaneParser parser = new SaxPlaneParser();
        List<Plane> planes = parser.parse(XML_PATH);

        checkPlanes(planes);
    }

    @Test
    void testStaxParser() throws Exception {
        System.out.println("Testing StAX Parser...");
        PlaneParser parser = new StaxPlaneParser();
        List<Plane> planes = parser.parse(XML_PATH);

        checkPlanes(planes);
    }

    @Test
    void testValidator() {
        System.out.println("Testing XML Validator...");
        boolean isValid = XmlValidator.validate(XML_PATH, XSD_PATH);
        Assertions.assertTrue(isValid, "Файл planes.xml має бути валідним");
    }

    @Test
    void testComparator() {
        System.out.println("Testing Comparator...");

        Plane p1 = new Plane();
        p1.getChars().setType(PlaneType.FIGHTER);
        p1.setPrice(100);

        Plane p2 = new Plane();
        p2.getChars().setType(PlaneType.SCOUT);
        p2.setPrice(200);

        Plane p3 = new Plane();
        p3.getChars().setType(PlaneType.FIGHTER);
        p3.setPrice(50);

        List<Plane> list = java.util.Arrays.asList(p1, p2, p3);
        list.sort(new PlaneComparator());

        // Перевіряємо порядок:
        // 1. Fighter (50) - найдешевший винищувач
        // 2. Fighter (100) - дорожчий винищувач
        // 3. Scout (200) - інший тип

        Assertions.assertEquals(50, list.get(0).getPrice());
        Assertions.assertEquals(100, list.get(1).getPrice());
        Assertions.assertEquals(PlaneType.SCOUT, list.get(2).getChars().getType());
    }

    // Допоміжний метод, щоб не дублювати код перевірки для кожного парсера
    private void checkPlanes(List<Plane> planes) {
        // 1. Має бути 3 літаки
        Assertions.assertEquals(3, planes.size(), "Кількість літаків має бути 3");

        // 2. Перевіряємо F-16 (перший у списку)
        Plane f16 = planes.get(0);
        Assertions.assertEquals("f16", f16.getId());
        Assertions.assertEquals("F-16 Fighting Falcon", f16.getModel());
        Assertions.assertEquals(6, f16.getChars().getArmament().getRockets());

        // 3. Перевіряємо U-2 (останній, розвідник)
        Plane scout = planes.get(2);
        Assertions.assertEquals("u2s", scout.getId());
        Assertions.assertNull(scout.getChars().getArmament(), "У розвідника поле Armament має бути null");
    }
}