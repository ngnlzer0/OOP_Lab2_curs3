package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.example.model.Plane;
import org.example.parser.DomPlaneParser;
import org.example.parser.PlaneParser;
import org.example.parser.SaxPlaneParser;
import org.example.parser.StaxPlaneParser;
import org.example.util.PlaneComparator;
import org.example.util.XmlValidator;
import org.example.util.XsltTransformer;

import java.util.Comparator;
import java.util.List;

public class Main {

    // Ініціалізуємо Logger
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    // Шляхи до файлів
    private static final String XML_FILE_PATH = "src/main/resources/planes.xml";
    private static final String XSD_FILE_PATH = "src/main/resources/planes.xsd";
    private static final String XSL_FILE_PATH = "src/main/resources/transform.xsl";
    private static final String XML_OUTPUT_PATH = "planes_grouped.xml";

    public static void main(String[] args) {
        logger.info("--- Application Started ---");

        // === 1. Валідація XML ===
        logger.info("--- Step 1: XSD Validation ---");
        boolean isValid = XmlValidator.validate(XML_FILE_PATH, XSD_FILE_PATH);
        if (!isValid) {
            logger.error("XML file is NOT valid. Terminating application.");
            return;
        }
        logger.info("XML file is valid against the XSD schema.");

        // === 2. Парсинг (DOM, SAX, StAX) ===
        // Викликаємо ВСІ три парсери, щоб показати, що вони працюють
        logger.info("\n--- Step 2: Parsing (Using all 3 parsers) ---");

        List<Plane> planes = null;

        try {
            // A. DOM Parser
            PlaneParser domParser = new DomPlaneParser();
            List<Plane> domList = domParser.parse(XML_FILE_PATH);
            logger.info("DOM Parser: found {} planes.", domList.size());

            // B. SAX Parser
            PlaneParser saxParser = new SaxPlaneParser();
            List<Plane> saxList = saxParser.parse(XML_FILE_PATH);
            logger.info("SAX Parser: found {} planes.", saxList.size());

            // C. StAX Parser
            PlaneParser staxParser = new StaxPlaneParser();
            List<Plane> staxList = staxParser.parse(XML_FILE_PATH);
            logger.info("StAX Parser: found {} planes.", staxList.size());

            // Для подальшої роботи (сортування) беремо будь-який зі списків (вони одинакові)
            planes = staxList;

            // === 3. Сортування (Comparator) ===
            logger.info("\n--- Step 3: Sorting (Type -> Price) ---");

            logger.info("List before sorting:");
            planes.forEach(p -> System.out.println(p));

            // Сортуємо
            planes.sort(new PlaneComparator());

            logger.info("\nList after sorting:");
            planes.forEach(p -> System.out.println(p.getModel() + " [" + p.getChars().getType() + "] - " + p.getPrice()));


            // === 4. XSLT Трансформація ===
            logger.info("\n--- Step 4: XSLT Transformation ---");
            XsltTransformer.transform(XML_FILE_PATH, XSL_FILE_PATH, XML_OUTPUT_PATH);
            // Logger всередині XsltTransformer сам виведе повідомлення про успіх

        } catch (Exception e) {
            logger.error("An error occurred during execution: ", e);
        }

        logger.info("--- Application Finished ---");
    }
}