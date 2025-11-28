package com.thinkup.basead.n0.n;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public final class noo extends n0n {
    private static final String m = "VerificationParameters";
    private static final String o = "JavaScriptResource";
    private String n;
    private String o0;
    private String om;
    private String oo;

    public noo(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        this.n = xmlPullParser.getAttributeValue(null, "vendor");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(o)) {
                    xmlPullParser.require(2, null, o);
                    this.om = xmlPullParser.getAttributeValue(null, "apiFramework");
                    this.o0 = n0n.o(xmlPullParser);
                    xmlPullParser.require(3, null, o);
                } else if (name == null || !name.equals(m)) {
                    n0n.m(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, m);
                    this.oo = n0n.o(xmlPullParser);
                    xmlPullParser.require(3, null, m);
                }
            }
        }
    }

    private String m() {
        return this.o0;
    }

    private String n() {
        return this.oo;
    }

    private String o() {
        return this.n;
    }

    private String o0() {
        return this.om;
    }
}
