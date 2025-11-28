package com.thinkup.basead.n0.n;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public final class on0 extends n0n {
    private static final String m = "StaticResource";
    private static final String n = "IFrameResource";
    private static final String o = "Icon";
    private static final String o0 = "HTMLResource";
    private static final String om = "IconViewTracking";
    private static final String oo = "IconClicks";
    private String m0;
    private String mm;
    private String mn;
    private String mo;
    private String n0;
    private String nm;
    private mn0 nn;
    private String no;
    private omn o00;
    private onn o0m;
    private m00 o0n;
    private omm o0o;
    private String on;

    public on0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, o);
        this.on = xmlPullParser.getAttributeValue(null, "program");
        this.m0 = xmlPullParser.getAttributeValue(null, "width");
        this.mo = xmlPullParser.getAttributeValue(null, "height");
        this.mm = xmlPullParser.getAttributeValue(null, "xPosition");
        this.mn = xmlPullParser.getAttributeValue(null, "yPosition");
        this.n0 = xmlPullParser.getAttributeValue(null, "duration");
        this.no = xmlPullParser.getAttributeValue(null, "offset");
        this.nm = xmlPullParser.getAttributeValue(null, "apiFramework");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(m)) {
                    xmlPullParser.require(2, null, m);
                    this.nn = new mn0(xmlPullParser);
                    xmlPullParser.require(3, null, m);
                } else if (name != null && name.equals(n)) {
                    xmlPullParser.require(2, null, n);
                    this.o00 = new omn(xmlPullParser);
                    xmlPullParser.require(3, null, n);
                } else if (name != null && name.equals(o0)) {
                    xmlPullParser.require(2, null, o0);
                    this.o0o = new omm(xmlPullParser);
                    xmlPullParser.require(3, null, o0);
                } else if (name != null && name.equals(oo)) {
                    xmlPullParser.require(2, null, oo);
                    this.o0m = new onn(xmlPullParser);
                    xmlPullParser.require(3, null, oo);
                } else if (name == null || !name.equals(om)) {
                    n0n.m(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, om);
                    this.o0n = new m00(xmlPullParser);
                    xmlPullParser.require(3, null, om);
                }
            }
        }
    }

    private String m() {
        return this.m0;
    }

    private String m0() {
        return this.nm;
    }

    private String n() {
        return this.mo;
    }

    private String o() {
        return this.on;
    }

    private String o0() {
        return this.mm;
    }

    private String om() {
        return this.n0;
    }

    private String on() {
        return this.no;
    }

    private String oo() {
        return this.mn;
    }
}
