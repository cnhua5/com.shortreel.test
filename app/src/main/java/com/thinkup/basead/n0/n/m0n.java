package com.thinkup.basead.n0.n;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public final class m0n extends n0n {
    private static final String m = "AdSystem";
    private static final String m0 = "Error";
    private static final String mm = "Creatives";
    private static final String mn = "Extensions";
    private static final String mo = "Impression";
    private static final String n = "AdTitle";
    private static final String n0 = "AdVerifications";
    private static final String o = "InLine";
    private static final String o0 = "Description";
    private static final String om = "Pricing";
    private static final String on = "Survey";
    private static final String oo = "Advertiser";
    private o0 nm;
    private ooo nn;
    private n no;
    private om o00;
    private mno o0m;
    private oon o0n;
    private mmn o0o;
    private ArrayList<m0m> oo0;
    private omo oom;
    private oo oon;
    private ArrayList<o00> ooo;

    public m0n(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, o);
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(m)) {
                    xmlPullParser.require(2, null, m);
                    this.no = new n(xmlPullParser);
                    xmlPullParser.require(3, null, m);
                } else if (name != null && name.equals(n)) {
                    xmlPullParser.require(2, null, n);
                    this.nm = new o0(xmlPullParser);
                    xmlPullParser.require(3, null, n);
                } else if (name != null && name.equals(o0)) {
                    xmlPullParser.require(2, null, o0);
                    this.nn = new ooo(xmlPullParser);
                    xmlPullParser.require(3, null, o0);
                } else if (name != null && name.equals(oo)) {
                    xmlPullParser.require(2, null, oo);
                    this.o00 = new om(xmlPullParser);
                    xmlPullParser.require(3, null, oo);
                } else if (name != null && name.equals(om)) {
                    xmlPullParser.require(2, null, om);
                    this.o0o = new mmn(xmlPullParser);
                    xmlPullParser.require(3, null, om);
                } else if (name != null && name.equals(on)) {
                    xmlPullParser.require(2, null, on);
                    this.o0m = new mno(xmlPullParser);
                    xmlPullParser.require(3, null, on);
                } else if (name != null && name.equals(m0)) {
                    xmlPullParser.require(2, null, m0);
                    this.o0n = new oon(xmlPullParser);
                    xmlPullParser.require(3, null, m0);
                } else if (name != null && name.equals(mo)) {
                    if (this.oo0 == null) {
                        this.oo0 = new ArrayList<>();
                    }
                    xmlPullParser.require(2, null, mo);
                    this.oo0.add(new m0m(xmlPullParser));
                    xmlPullParser.require(3, null, mo);
                } else if (name != null && name.equals(mm)) {
                    xmlPullParser.require(2, null, mm);
                    this.ooo = new o0n(xmlPullParser).o();
                    xmlPullParser.require(3, null, mm);
                } else if (name != null && name.equals(mn)) {
                    xmlPullParser.require(2, null, mn);
                    this.oom = new omo(xmlPullParser);
                    xmlPullParser.require(3, null, mn);
                } else if (name == null || !name.equals(n0)) {
                    n0n.m(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, n0);
                    this.oon = new oo(xmlPullParser);
                    xmlPullParser.require(3, null, n0);
                }
            }
        }
    }

    private n m0() {
        return this.no;
    }

    private mmn mm() {
        return this.o0o;
    }

    private mno mn() {
        return this.o0m;
    }

    private om mo() {
        return this.o00;
    }

    public final ooo m() {
        return this.nn;
    }

    public final oon n() {
        return this.o0n;
    }

    public final o0 o() {
        return this.nm;
    }

    public final ArrayList<m0m> o0() {
        return this.oo0;
    }

    public final omo om() {
        return this.oom;
    }

    public final oo on() {
        return this.oon;
    }

    public final ArrayList<o00> oo() {
        return this.ooo;
    }

    private void o(ArrayList<o00> arrayList) {
        this.ooo = arrayList;
    }
}
