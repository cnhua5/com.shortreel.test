package com.thinkup.basead.n0.n;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public final class mon extends n0n {
    private static final String m = "StaticResource";
    private static final String n = "IFrameResource";
    private static final String o = "NonLinear";
    private static final String o0 = "HTMLResource";
    private static final String om = "NonLinearClickThrough";
    private static final String on = "NonLinearClickTracking";
    private static final String oo = "AdParameters";
    private String m0;
    private String mm;
    private String mn;
    private String mo;
    private String n0;
    private String nm;
    private String nn;
    private String no;
    private String o00;
    private omn o0m;
    private omm o0n;
    private mn0 o0o;
    private m oo0;
    private mmm oom;
    private mmo ooo;

    public mon(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, o);
        this.m0 = xmlPullParser.getAttributeValue(null, "id");
        this.mo = xmlPullParser.getAttributeValue(null, "width");
        this.mm = xmlPullParser.getAttributeValue(null, "height");
        this.mn = xmlPullParser.getAttributeValue(null, "expandedWidth");
        this.n0 = xmlPullParser.getAttributeValue(null, "expandedHeight");
        this.no = xmlPullParser.getAttributeValue(null, "scalable");
        this.nm = xmlPullParser.getAttributeValue(null, "maintainAspectRatio");
        this.nn = xmlPullParser.getAttributeValue(null, "minSuggestedDuration");
        this.o00 = xmlPullParser.getAttributeValue(null, "apiFramework");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(m)) {
                    xmlPullParser.require(2, null, m);
                    this.o0o = new mn0(xmlPullParser);
                    xmlPullParser.require(3, null, m);
                } else if (name != null && name.equals(n)) {
                    xmlPullParser.require(2, null, n);
                    this.o0m = new omn(xmlPullParser);
                    xmlPullParser.require(3, null, n);
                } else if (name != null && name.equals(o0)) {
                    xmlPullParser.require(2, null, o0);
                    this.o0n = new omm(xmlPullParser);
                    xmlPullParser.require(3, null, o0);
                } else if (name != null && name.equals(oo)) {
                    xmlPullParser.require(2, null, oo);
                    this.oo0 = new m(xmlPullParser);
                    xmlPullParser.require(3, null, oo);
                } else if (name != null && name.equals(om)) {
                    xmlPullParser.require(2, null, om);
                    this.ooo = new mmo(xmlPullParser);
                    xmlPullParser.require(3, null, om);
                } else if (name == null || !name.equals(on)) {
                    n0n.m(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, on);
                    this.oom = new mmm(xmlPullParser);
                    xmlPullParser.require(3, null, on);
                }
            }
        }
    }

    private String m() {
        return this.mo;
    }

    private String m0() {
        return this.nn;
    }

    private mn0 mm() {
        return this.o0o;
    }

    private omn mn() {
        return this.o0m;
    }

    private String mo() {
        return this.o00;
    }

    private String n() {
        return this.mm;
    }

    private omm n0() {
        return this.o0n;
    }

    private mmo nm() {
        return this.ooo;
    }

    private mmm nn() {
        return this.oom;
    }

    private m no() {
        return this.oo0;
    }

    private String o() {
        return this.m0;
    }

    private String o0() {
        return this.mn;
    }

    private String om() {
        return this.no;
    }

    private String on() {
        return this.nm;
    }

    private String oo() {
        return this.n0;
    }
}
