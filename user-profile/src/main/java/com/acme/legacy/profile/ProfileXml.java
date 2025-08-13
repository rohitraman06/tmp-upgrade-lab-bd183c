package com.acme.legacy.profile;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import java.io.StringWriter;

public class ProfileXml {
    public String toXml(Profile p) {
        try {
            JAXBContext ctx = JAXBContext.newInstance(Profile.class);
            Marshaller m = ctx.createMarshaller();
            StringWriter sw = new StringWriter();
            m.marshal(p, sw);
            return sw.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
