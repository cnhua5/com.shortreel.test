package com.thinkup.basead.n0.n;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public final class o00 extends n0n {
    private static final String m = "CreativeExtensions";
    private static final String n = "Linear";
    private static final String o = "Creative";
    private static final String o0 = "CompanionAds";
    private static final String oo = "NonLinearAds";
    private String m0;
    private ArrayList<o0o> mm;
    private mo0 mn;
    private String mo;
    private ArrayList<n0> n0;
    private mm0 no;
    private String om;
    private String on;

    public o00(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, o);
        this.om = xmlPullParser.getAttributeValue(null, "id");
        this.on = xmlPullParser.getAttributeValue(null, "sequence");
        this.m0 = xmlPullParser.getAttributeValue(null, "adID");
        this.mo = xmlPullParser.getAttributeValue(null, "apiFramework");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name == null || !name.equals(m)) {
                    if (name != null && name.equals(n)) {
                        xmlPullParser.require(2, null, n);
                        this.mn = new mo0(xmlPullParser);
                        xmlPullParser.require(3, null, n);
                    } else if (name != null && name.equals(o0)) {
                        xmlPullParser.require(2, null, o0);
                        this.n0 = new no(xmlPullParser).o();
                        xmlPullParser.require(3, null, o0);
                    } else if (name != null && name.equals(oo)) {
                        xmlPullParser.require(2, null, oo);
                        this.no = new mm0(xmlPullParser);
                        xmlPullParser.require(3, null, oo);
                    }
                }
                n0n.m(xmlPullParser);
            }
        }
    }

    private String o0() {
        return this.om;
    }

    private String om() {
        return this.m0;
    }

    private String on() {
        return this.mo;
    }

    private String oo() {
        return this.on;
    }

    public final ArrayList<n0> m() {
        return this.n0;
    }

    public final mm0 n() {
        return this.no;
    }

    public final mo0 o() {
        return this.mn;
    }

    private void o(ArrayList<n0> arrayList) {
        this.n0 = arrayList;
    }
}
