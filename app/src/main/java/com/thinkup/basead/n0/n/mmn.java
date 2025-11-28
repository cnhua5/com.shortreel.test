package com.thinkup.basead.n0.n;

import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes7.dex */
public final class mmn extends n0n {
    private String m;
    private String n;
    private String o;

    public mmn(XmlPullParser xmlPullParser) {
        this.o = xmlPullParser.getAttributeValue(null, "model");
        this.m = xmlPullParser.getAttributeValue(null, "currency");
        this.n = n0n.o(xmlPullParser);
    }

    private String m() {
        return this.m;
    }

    private String n() {
        return this.n;
    }

    private String o() {
        return this.o;
    }
}
