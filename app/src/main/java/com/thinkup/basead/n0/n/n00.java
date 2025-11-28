package com.thinkup.basead.n0.n;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public final class n00 extends n0n {
    private static final String m = "Error";
    private static final String n = "Ad";
    private static final String o = "VAST";
    private oon o0;
    private String om;
    private ArrayList<o> oo;

    public n00(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, o);
        this.om = xmlPullParser.getAttributeValue(null, "version");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(m)) {
                    xmlPullParser.require(2, null, m);
                    this.o0 = new oon(xmlPullParser);
                    xmlPullParser.require(3, null, m);
                } else if (name == null || !name.equals(n)) {
                    n0n.m(xmlPullParser);
                } else {
                    if (this.oo == null) {
                        this.oo = new ArrayList<>();
                    }
                    xmlPullParser.require(2, null, n);
                    this.oo.add(new o(xmlPullParser));
                    xmlPullParser.require(3, null, n);
                }
            }
        }
    }

    private oon m() {
        return this.o0;
    }

    private String n() {
        return this.om;
    }

    public final ArrayList<o> o() {
        return this.oo;
    }
}
