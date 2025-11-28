package p232o0ooo0oo;

import org.xmlpull.v1.XmlPullParser;

/* renamed from: o0ooɜo0ooșɜ.Oooo0ƜOooo0भƜ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC6463Oooo0Oooo0 {
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m17679O000oO000o(XmlPullParser xmlPullParser, String str) {
        return m17680oOOoooOOoo(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m17680oOOoooOOoo(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m17681oOoOoOoO(XmlPullParser xmlPullParser, String str) {
        return m17683oOooooOooo(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m17682oOooOoOooO(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m17683oOooooOooo(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 3;
    }
}
