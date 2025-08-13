package com.acme.legacy.shop;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import java.io.StringReader;
import java.io.StringWriter;

public class JaxbProcessor {
    public String roundTrip(Object o) {
        try {
            JAXBContext ctx = JAXBContext.newInstance(o.getClass());
            Marshaller m = ctx.createMarshaller();
            StringWriter sw = new StringWriter();
            m.marshal(o, sw);
            Unmarshaller u = ctx.createUnmarshaller();
            Object back = u.unmarshal(new StringReader(sw.toString()));
            return back.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
