package com.thinkup.basead.n0.n;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public final class onn extends n0n {
    private static final String m = "IconClickThrough";
    private static final String n = "IconClickTracking";
    private static final String o = "IconClicks";
    private ono o0;
    private onm oo;

    public onn(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, o);
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(m)) {
                    xmlPullParser.require(2, null, m);
                    this.o0 = new ono(xmlPullParser);
                    xmlPullParser.require(3, null, m);
                } else if (name == null || !name.equals(n)) {
                    n0n.m(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, n);
                    this.oo = new onm(xmlPullParser);
                    xmlPullParser.require(3, null, n);
                }
            }
        }
    }

    private onm m() {
        return this.oo;
    }

    private ono o() {
        return this.o0;
    }
}
