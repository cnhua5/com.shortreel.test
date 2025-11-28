package com.thinkup.basead.n0.n;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public final class no extends n0n {
    private static final String m = "Companion";
    private static final String o = "CompanionAds";
    private ArrayList<n0> n = new ArrayList<>();

    public no(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, o);
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name == null || !name.equals(m)) {
                    n0n.m(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, m);
                    this.n.add(new n0(xmlPullParser));
                    xmlPullParser.require(3, null, m);
                }
            }
        }
    }

    public final ArrayList<n0> o() {
        return this.n;
    }
}
