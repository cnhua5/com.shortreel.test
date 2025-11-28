package com.thinkup.basead.n0.n;

import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes7.dex */
public final class mnm extends n0n {
    private String m;
    private String o;

    public mnm(XmlPullParser xmlPullParser) {
        this.o = xmlPullParser.getAttributeValue(null, "event");
        this.m = n0n.o(xmlPullParser);
    }

    public final String m() {
        return this.m;
    }

    public final String o() {
        return this.o;
    }

    private void o(String str) {
        this.o = str;
    }
}
