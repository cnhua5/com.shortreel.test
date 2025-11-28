package com.thinkup.basead.n0.n;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public final class nom extends n0n {
    private static final String m = "ClickThrough";
    private static final String n = "ClickTracking";
    private static final String o = "VideoClicks";
    private static final String o0 = "CustomClick";
    private ArrayList<mn> om = new ArrayList<>();
    private ArrayList<oo0> on = new ArrayList<>();
    private mm oo;

    public nom(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, o);
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(m)) {
                    xmlPullParser.require(2, null, m);
                    this.oo = new mm(xmlPullParser);
                    xmlPullParser.require(3, null, m);
                } else if (name != null && name.equals(n)) {
                    xmlPullParser.require(2, null, n);
                    this.om.add(new mn(xmlPullParser));
                    xmlPullParser.require(3, null, n);
                } else if (name == null || !name.equals(o0)) {
                    n0n.m(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, o0);
                    this.on.add(new oo0(xmlPullParser));
                    xmlPullParser.require(3, null, o0);
                }
            }
        }
    }

    private ArrayList<oo0> n() {
        return this.on;
    }

    public final ArrayList<mn> m() {
        return this.om;
    }

    public final mm o() {
        return this.oo;
    }
}
