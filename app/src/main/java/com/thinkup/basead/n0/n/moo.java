package com.thinkup.basead.n0.n;

import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes7.dex */
public final class moo extends n0n {
    private String m;
    private String m0;
    private String mm;
    private String mn;
    private String mo;
    private String n;
    private String n0;
    private String nm;
    private String no;
    private String o;
    private String o0;
    private String om;
    private String on;
    private String oo;

    public moo(XmlPullParser xmlPullParser) {
        this.o = xmlPullParser.getAttributeValue(null, "id");
        this.n = xmlPullParser.getAttributeValue(null, "delivery");
        this.o0 = xmlPullParser.getAttributeValue(null, "type");
        this.oo = xmlPullParser.getAttributeValue(null, "bitrate");
        this.om = xmlPullParser.getAttributeValue(null, "minBitrate");
        this.on = xmlPullParser.getAttributeValue(null, "maxBitrate");
        this.m0 = xmlPullParser.getAttributeValue(null, "width");
        this.mo = xmlPullParser.getAttributeValue(null, "height");
        this.mm = xmlPullParser.getAttributeValue(null, "xPosition");
        this.mn = xmlPullParser.getAttributeValue(null, "yPosition");
        this.n0 = xmlPullParser.getAttributeValue(null, "duration");
        this.no = xmlPullParser.getAttributeValue(null, "offset");
        this.nm = xmlPullParser.getAttributeValue(null, "apiFramework");
        this.m = n0n.o(xmlPullParser);
    }

    private String m0() {
        return this.om;
    }

    private String mm() {
        return this.mm;
    }

    private String mn() {
        return this.mn;
    }

    private String mo() {
        return this.on;
    }

    private String n0() {
        return this.n0;
    }

    private String nm() {
        return this.nm;
    }

    private String no() {
        return this.no;
    }

    private String om() {
        return this.n;
    }

    private String on() {
        return this.oo;
    }

    private String oo() {
        return this.o;
    }

    public final String m() {
        return this.o0;
    }

    public final String n() {
        return this.m0;
    }

    public final String o() {
        return this.m;
    }

    public final String o0() {
        return this.mo;
    }
}
