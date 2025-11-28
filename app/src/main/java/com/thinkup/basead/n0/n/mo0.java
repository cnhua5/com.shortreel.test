package com.thinkup.basead.n0.n;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public final class mo0 extends n0n {
    private static final String m = "AdParameters";
    private static final String n = "Duration";
    private static final String o = "Linear";
    private static final String o0 = "MediaFiles";
    private static final String om = "VideoClicks";
    private static final String on = "Icons";
    private static final String oo = "TrackingEvents";
    private String m0;
    private oom mm;
    private ArrayList<moo> mn;
    private m mo;
    private ArrayList<mnm> n0;
    private ArrayList<on0> nm;
    private nom no;

    public mo0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, o);
        this.m0 = xmlPullParser.getAttributeValue(null, "skipoffset");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(m)) {
                    xmlPullParser.require(2, null, m);
                    this.mo = new m(xmlPullParser);
                    xmlPullParser.require(3, null, m);
                } else if (name != null && name.equals(n)) {
                    xmlPullParser.require(2, null, n);
                    this.mm = new oom(xmlPullParser);
                    xmlPullParser.require(3, null, n);
                } else if (name != null && name.equals(o0)) {
                    xmlPullParser.require(2, null, o0);
                    this.mn = new mom(xmlPullParser).o();
                    xmlPullParser.require(3, null, o0);
                } else if (name != null && name.equals(oo)) {
                    xmlPullParser.require(2, null, oo);
                    this.n0 = new mnn(xmlPullParser).o();
                    xmlPullParser.require(3, null, oo);
                } else if (name != null && name.equals(om)) {
                    xmlPullParser.require(2, null, om);
                    this.no = new nom(xmlPullParser);
                    xmlPullParser.require(3, null, om);
                } else if (name == null || !name.equals(on)) {
                    n0n.m(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, on);
                    this.nm = new m0o(xmlPullParser).o();
                    xmlPullParser.require(3, null, on);
                }
            }
        }
    }

    private m om() {
        return this.mo;
    }

    private ArrayList<on0> on() {
        return this.nm;
    }

    public final oom m() {
        return this.mm;
    }

    public final ArrayList<moo> n() {
        return this.mn;
    }

    public final String o() {
        return this.m0;
    }

    public final ArrayList<mnm> o0() {
        return this.n0;
    }

    public final nom oo() {
        return this.no;
    }
}
