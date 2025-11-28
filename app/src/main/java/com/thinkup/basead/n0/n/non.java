package com.thinkup.basead.n0.n;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public final class non extends n0n {
    private static final String m = "AdSystem";
    private static final String n = "Impression";
    private static final String o = "Wrapper";
    private static final String o0 = "VASTAdTagURI";
    private static final String om = "Creatives";
    private static final String on = "Extensions";
    private static final String oo = "Error";
    private String m0;
    private String mm;
    private n mn;
    private String mo;
    private no0 n0;
    private ArrayList<m0m> nm;
    private ArrayList<o00> nn;
    private oon no;
    private omo o00;

    public non(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, o);
        this.m0 = xmlPullParser.getAttributeValue(null, "followAdditionalWrappers");
        this.mo = xmlPullParser.getAttributeValue(null, "allowMultipleAds");
        this.mm = xmlPullParser.getAttributeValue(null, "fallbackOnNoAd");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(m)) {
                    xmlPullParser.require(2, null, m);
                    this.mn = new n(xmlPullParser);
                    xmlPullParser.require(3, null, m);
                } else if (name != null && name.equals(oo)) {
                    xmlPullParser.require(2, null, oo);
                    this.no = new oon(xmlPullParser);
                    xmlPullParser.require(3, null, oo);
                } else if (name != null && name.equals(o0)) {
                    xmlPullParser.require(2, null, o0);
                    this.n0 = new no0(xmlPullParser);
                    xmlPullParser.require(3, null, o0);
                } else if (name != null && name.equals(n)) {
                    if (this.nm == null) {
                        this.nm = new ArrayList<>();
                    }
                    xmlPullParser.require(2, null, n);
                    this.nm.add(new m0m(xmlPullParser));
                    xmlPullParser.require(3, null, n);
                } else if (name != null && name.equals(om)) {
                    xmlPullParser.require(2, null, om);
                    this.nn = new o0n(xmlPullParser).o();
                    xmlPullParser.require(3, null, om);
                } else if (name == null || !name.equals(on)) {
                    n0n.m(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, on);
                    this.o00 = new omo(xmlPullParser);
                    xmlPullParser.require(3, null, on);
                }
            }
        }
    }

    private omo m0() {
        return this.o00;
    }

    private String o0() {
        return this.mo;
    }

    private n om() {
        return this.mn;
    }

    private oon on() {
        return this.no;
    }

    private String oo() {
        return this.mm;
    }

    public final ArrayList<m0m> m() {
        return this.nm;
    }

    public final ArrayList<o00> n() {
        return this.nn;
    }

    public final no0 o() {
        return this.n0;
    }
}
