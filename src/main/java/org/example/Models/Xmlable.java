package org.example.Models;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

public interface Xmlable {

    String getTag();
    String[] getXmlFields();

    static <T extends Xmlable> T fromElement(Element el, Class<T> clazz) throws Exception {
        T row = clazz.getDeclaredConstructor().newInstance();
        for (String field : row.getXmlFields()) {
            var node = el.getElementsByTagName(field).item(0);
            if (node == null) continue;
            String value = node.getTextContent();
            String getter = "get" + field.substring(0, 1).toUpperCase() + field.substring(1);
            String setter = "set" + field.substring(0, 1).toUpperCase() + field.substring(1);
            Class<?> type = clazz.getMethod(getter).getReturnType();
            if (type == int.class || type == Integer.class) {
                clazz.getMethod(setter, int.class).invoke(row, Integer.parseInt(value));
            } else {
                clazz.getMethod(setter, String.class).invoke(row, value);
            }
        }
        return row;
    }

    default Element toElement(Document doc) {
        Element el = doc.createElement(getTag());
        for (String field : getXmlFields()) {
            Element child = doc.createElement(field);
            String getter = "get" + field.substring(0, 1).toUpperCase() + field.substring(1);
            try {
                Object value = getClass().getMethod(getter).invoke(this);
                child.setTextContent(String.valueOf(value));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            el.appendChild(child);
        }
        return el;
    }
}
