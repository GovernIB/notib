package es.caib.notib.logic.intf.util;

import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Attr;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

/**
 * Desinfecta fitxers SVG per evitar XSS via arxius d'imatge d'entitat.
 * Elimina etiquetes i atributs perillosos (scripts, event handlers,
 * javascript:, data:, entitats externes XXE).
 */
public class SVGSanitizer {

	private static final Set<String> ALLOWED_TAGS = new HashSet<>(Arrays.asList(
			"svg", "path", "circle", "rect", "ellipse", "line", "polyline", "polygon",
			"g", "defs", "use", "symbol", "marker", "clipPath", "mask", "pattern",
			"linearGradient", "radialGradient", "stop", "text", "tspan"
	));

	private static final Set<String> ALLOWED_ATTRS = new HashSet<>(Arrays.asList(
			"id", "class", "style", "width", "height", "x", "y", "x1", "y1", "x2", "y2",
			"cx", "cy", "r", "rx", "ry", "points", "d", "fill", "stroke", "stroke-width",
			"stroke-linecap", "stroke-linejoin", "opacity", "fill-opacity", "stroke-opacity",
			"transform", "viewBox", "preserveAspectRatio", "xml:space", "xmlns", "xmlns:xlink",
			"href", "xlink:href"
	));

	public static String sanitize(String svg) {
		if (svg == null || svg.isBlank()) {
			return svg;
		}

		try {
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			dbf.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
			dbf.setFeature("http://xml.org/sax/features/external-general-entities", false);
			dbf.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
			dbf.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
			dbf.setXIncludeAware(false);
			dbf.setExpandEntityReferences(false);

			DocumentBuilder db = dbf.newDocumentBuilder();
			org.w3c.dom.Document doc = db.parse(new InputSource(new StringReader(svg)));

			sanitizeNode(doc.getDocumentElement());

			TransformerFactory tf = TransformerFactory.newInstance();
			tf.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
			Transformer t = tf.newTransformer();
			t.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
			StringWriter sw = new StringWriter();
			t.transform(new DOMSource(doc), new StreamResult(sw));
			return sw.toString();

		} catch (Exception e) {
			throw new IllegalArgumentException("SVG no vàlid o no es pot desinfectar", e);
		}
	}

	private static void sanitizeNode(Node node) {
		if (node.getNodeType() != Node.ELEMENT_NODE) {
			return;
		}

		Element el = (Element) node;
		String tag = el.getTagName();

		if (!ALLOWED_TAGS.contains(tag)) {
			Node parent = node.getParentNode();
			if (parent != null) {
				parent.removeChild(node);
			}
			return;
		}

		NamedNodeMap attrs = el.getAttributes();
		List<String> toRemove = new ArrayList<>();
		for (int i = 0; i < attrs.getLength(); i++) {
			Attr attr = (Attr) attrs.item(i);
			String name = attr.getName();
			String value = attr.getValue();

			if (!isAttrAllowed(name, value)) {
				toRemove.add(name);
			}
		}
		for (String name : toRemove) {
			el.removeAttribute(name);
		}

		NodeList children = el.getChildNodes();
		for (int i = children.getLength() - 1; i >= 0; i--) {
			sanitizeNode(children.item(i));
		}
	}

	private static boolean isAttrAllowed(String name, String value) {
		if (name.startsWith("on")) {
			return false;
		}

		if (("xlink:href".equals(name) || "href".equals(name)) && value != null) {
			String lower = value.toLowerCase();
			if (lower.startsWith("javascript:") || lower.startsWith("data:") || lower.startsWith("vbscript:")) {
				return false;
			}
		}

		return ALLOWED_ATTRS.contains(name);
	}

}
