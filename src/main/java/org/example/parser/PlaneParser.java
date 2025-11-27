package org.example.parser;

import org.example.model.Plane;
import java.util.List;

public interface PlaneParser {
    List<Plane> parse(String fileName) throws Exception;
}