package com.thinkup.basead.n0.n;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public final class mm0 extends n0n {
    private static final String m = "NonLinear";
    private static final String n = "TrackingEvents";
    private static final String o = "NonLinearAds";
    private ArrayList<mon> o0 = new ArrayList<>();
    private ArrayList<mnm> oo;

    public mm0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, o);
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(m)) {
                    xmlPullParser.require(2, null, m);
                    this.o0.add(new mon(xmlPullParser));
                    xmlPullParser.require(3, null, m);
                } else if (name == null || !name.equals(n)) {
                    n0n.m(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, n);
                    this.oo = new mnn(xmlPullParser).o();
                    xmlPullParser.require(3, null, n);
                }
            }
        }
    }

    private ArrayList<mon> m() {
        return this.o0;
    }

    public final ArrayList<mnm> o() {
        return this.oo;
    }
}
