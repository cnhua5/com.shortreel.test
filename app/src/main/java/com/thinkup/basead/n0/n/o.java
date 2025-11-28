package com.thinkup.basead.n0.n;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public final class o extends n0n {
    private static final String m = "InLine";
    private static final String n = "Wrapper";
    private static final String o = "Ad";
    private m0n o0;
    private String om;
    private String on;
    private non oo;

    public o(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, o);
        this.om = xmlPullParser.getAttributeValue(null, "id");
        this.on = xmlPullParser.getAttributeValue(null, "sequence");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(m)) {
                    xmlPullParser.require(2, null, m);
                    this.o0 = new m0n(xmlPullParser);
                    xmlPullParser.require(3, null, m);
                } else if (name == null || !name.equals(n)) {
                    n0n.m(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, n);
                    this.oo = new non(xmlPullParser);
                    xmlPullParser.require(3, null, n);
                }
            }
        }
    }

    private String n() {
        return this.om;
    }

    private String o0() {
        return this.on;
    }

    public final non m() {
        return this.oo;
    }

    public final m0n o() {
        return this.o0;
    }
}
