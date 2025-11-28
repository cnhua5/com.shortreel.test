package com.thinkup.basead.n0.n;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public final class o0m extends n0n {
    private static final String m = "CreativeExtension";
    private static final String o = "CreativeExtensions";
    private ArrayList<o0o> n = new ArrayList<>();

    private o0m(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, o);
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name == null || !name.equals(m)) {
                    n0n.m(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, m);
                    this.n.add(new o0o(xmlPullParser));
                    xmlPullParser.require(3, null, m);
                }
            }
        }
    }

    private ArrayList<o0o> o() {
        return this.n;
    }
}
