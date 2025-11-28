package com.thinkup.basead.n0.n;

import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes7.dex */
public class m0 extends n0n {
    private String m;
    private String o;

    public m0(XmlPullParser xmlPullParser) {
        this.o = xmlPullParser.getAttributeValue(null, "id");
        this.m = n0n.o(xmlPullParser);
    }

    private String m() {
        return this.o;
    }

    public final String o() {
        return this.m;
    }
}
