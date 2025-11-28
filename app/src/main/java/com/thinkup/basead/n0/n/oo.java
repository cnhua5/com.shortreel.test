package com.thinkup.basead.n0.n;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public final class oo extends n0n {
    private static final String o = "Verification";
    private final ArrayList<noo> m = new ArrayList<>();

    public oo(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name == null || !name.equals(o)) {
                    n0n.m(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, o);
                    this.m.add(new noo(xmlPullParser));
                    xmlPullParser.require(3, null, o);
                }
            }
        }
    }

    private ArrayList<noo> o() {
        return this.m;
    }
}
