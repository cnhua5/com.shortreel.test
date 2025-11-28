package com.thinkup.basead.n0.n;

import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes7.dex */
public final class n extends n0n {
    private String m;
    private String o;

    public n(XmlPullParser xmlPullParser) {
        this.o = xmlPullParser.getAttributeValue(null, "version");
        this.m = n0n.o(xmlPullParser);
    }

    private String m() {
        return this.m;
    }

    private String o() {
        return this.o;
    }
}
