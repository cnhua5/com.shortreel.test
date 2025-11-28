package com.thinkup.basead.n0.n;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public final class n0 extends n0n {
    private static final String m = "StaticResource";
    private static final String m0 = "CompanionClickTracking";
    private static final String mo = "TrackingEvents";
    private static final String n = "IFrameResource";
    private static final String o = "Companion";
    private static final String o0 = "HTMLResource";
    private static final String om = "AltText";
    private static final String on = "CompanionClickThrough";
    private static final String oo = "AdParameters";
    private String mm;
    private String mn;
    private String n0;
    private String nm;
    private String nn;
    private String no;
    private String o00;
    private String o0m;
    private mn0 o0n;
    private String o0o;
    private nm om0;
    private ArrayList<mnm> omm;
    private nn omo;
    private omn oo0;
    private m oom;
    private on oon;
    private omm ooo;

    public n0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, o);
        this.mm = xmlPullParser.getAttributeValue(null, "id");
        this.mn = xmlPullParser.getAttributeValue(null, "width");
        this.n0 = xmlPullParser.getAttributeValue(null, "height");
        this.no = xmlPullParser.getAttributeValue(null, "assetWidth");
        this.nm = xmlPullParser.getAttributeValue(null, "assetHeight");
        this.nn = xmlPullParser.getAttributeValue(null, "expandedWidth");
        this.o00 = xmlPullParser.getAttributeValue(null, "expandedHeight");
        this.o0o = xmlPullParser.getAttributeValue(null, "apiFramework");
        this.o0m = xmlPullParser.getAttributeValue(null, "adSlotID");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(m)) {
                    xmlPullParser.require(2, null, m);
                    this.o0n = new mn0(xmlPullParser);
                    xmlPullParser.require(3, null, m);
                } else if (name != null && name.equals(n)) {
                    xmlPullParser.require(2, null, n);
                    this.oo0 = new omn(xmlPullParser);
                    xmlPullParser.require(3, null, n);
                } else if (name != null && name.equals(o0)) {
                    xmlPullParser.require(2, null, o0);
                    this.ooo = new omm(xmlPullParser);
                    xmlPullParser.require(3, null, o0);
                } else if (name != null && name.equals(oo)) {
                    xmlPullParser.require(2, null, oo);
                    this.oom = new m(xmlPullParser);
                    xmlPullParser.require(3, null, oo);
                } else if (name != null && name.equals(om)) {
                    xmlPullParser.require(2, null, om);
                    this.oon = new on(xmlPullParser);
                    xmlPullParser.require(3, null, om);
                } else if (name != null && name.equals(on)) {
                    xmlPullParser.require(2, null, on);
                    this.om0 = new nm(xmlPullParser);
                    xmlPullParser.require(3, null, on);
                } else if (name != null && name.equals(m0)) {
                    xmlPullParser.require(2, null, m0);
                    this.omo = new nn(xmlPullParser);
                    xmlPullParser.require(3, null, m0);
                } else if (name == null || !name.equals(mo)) {
                    n0n.m(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, mo);
                    this.omm = new mnn(xmlPullParser).o();
                    xmlPullParser.require(3, null, mo);
                }
            }
        }
    }

    private String mm() {
        return this.no;
    }

    private String mn() {
        return this.nm;
    }

    private String mo() {
        return this.mm;
    }

    private String n0() {
        return this.nn;
    }

    private String nm() {
        return this.o0o;
    }

    private String nn() {
        return this.o0m;
    }

    private String no() {
        return this.o00;
    }

    private m o00() {
        return this.oom;
    }

    private on o0o() {
        return this.oon;
    }

    public final String m() {
        return this.n0;
    }

    public final ArrayList<mnm> m0() {
        return this.omm;
    }

    public final mn0 n() {
        return this.o0n;
    }

    public final String o() {
        return this.mn;
    }

    public final omn o0() {
        return this.oo0;
    }

    public final nm om() {
        return this.om0;
    }

    public final nn on() {
        return this.omo;
    }

    public final omm oo() {
        return this.ooo;
    }
}
