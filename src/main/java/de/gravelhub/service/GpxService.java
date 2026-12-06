package de.gravelhub.service;

import de.gravelhub.dto.TrackPointDto;

import java.util.ArrayList;
import java.util.List;
import java.time.Instant;
import java.io.InputStream;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class GpxService {

    public List<TrackPointDto> parseGpx(MultipartFile file) {

        if (file.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "GPX file is empty"
            );
        }

        try (InputStream input = file.getInputStream()) {

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();

            factory.setNamespaceAware(true);

            factory.setFeature(
                XMLConstants.FEATURE_SECURE_PROCESSING,
                true
            );

            factory.setFeature(
                "http://apache.org/xml/features/disallow-doctype-decl",
                true
            );

            factory.setAttribute(
                XMLConstants.ACCESS_EXTERNAL_DTD, ""
            );

            factory.setAttribute(
                XMLConstants.ACCESS_EXTERNAL_SCHEMA, ""
            );

            Document document = factory
                .newDocumentBuilder()
                .parse(input);

            NodeList nodes = document.getElementsByTagNameNS(
                "http://www.topografix.com/GPX/1/1",
                "trkpt"
            );

            List<TrackPointDto> points = new ArrayList<>();

            for (int i = 0; i < nodes.getLength(); i++) {

                Element element = (Element) nodes.item(i);

                double latitude = Double.parseDouble(
                    element.getAttribute("lat")
                );

                double longitude = Double.parseDouble(
                    element.getAttribute("lon")
                );

                String elevationText =
                    getElementText(element, "ele");

                String timeText =
                    getElementText(element, "time");

                Double elevation = elevationText == null
                    ? null
                    : Double.parseDouble(elevationText);

                Instant time = timeText == null
                    ? null
                    : Instant.parse(timeText);

                points.add(new TrackPointDto(
                    latitude,
                    longitude,
                    elevation,
                    time
                ));
            }

            return points;

        } catch (Exception ex) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Invalid GPX file",
                ex
            );
        }
    }

    private String getElementText(
        Element element, String tagName
    ) {
        NodeList nodes = element.getElementsByTagNameNS(
            "http://www.topografix.com/GPX/1/1",
            tagName
        );

        if (nodes.getLength() == 0) {
            return null;
        }

        return nodes.item(0).getTextContent();
    }
}