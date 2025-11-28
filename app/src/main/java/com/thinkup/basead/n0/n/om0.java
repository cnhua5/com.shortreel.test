package com.thinkup.basead.n0.n;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public final class om0 extends n0n {
    private static final String n = "AdVerifications";
    private static final String o0 = "Extension";
    private oo m;
    private String o;

    public om0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        this.o = xmlPullParser.getAttributeValue(null, "type");
        xmlPullParser.require(2, null, o0);
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name == null || !name.equals(n)) {
                    n0n.m(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, n);
                    this.m = new oo(xmlPullParser);
                    xmlPullParser.require(3, null, n);
                }
            }
        }
    }

    private String m() {
        return this.o;
    }

    public final oo o() {
        return this.m;
    }
}
