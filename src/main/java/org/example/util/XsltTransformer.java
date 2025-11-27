package org.example.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.io.File;

public class XsltTransformer {
    private static final Logger logger = LoggerFactory.getLogger(XsltTransformer.class);

    public static void transform(String xmlPath, String xslPath, String outputPath) {
        try {
            TransformerFactory factory = TransformerFactory.newInstance();
            Transformer transformer = factory.newTransformer(new StreamSource(new File(xslPath)));

            StreamSource source = new StreamSource(new File(xmlPath));
            StreamResult result = new StreamResult(new File(outputPath));

            transformer.transform(source, result);
            logger.info("Transformation successful. Output saved to: {}", outputPath);
        } catch (TransformerException e) {
            logger.error("Transformation failed: {}", e.getMessage());
        }
    }
}
