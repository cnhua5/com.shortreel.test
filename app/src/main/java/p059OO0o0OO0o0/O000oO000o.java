package p059OO0o0OO0o0;

import com.google.android.exoplayer2.ParserException;
import com.google.common.collect.Oo00oOo00o;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p059OO0o0OO0o0.C1042oOooooOooo;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6463Oooo0Oooo0;

/* renamed from: OO0o0ȵOO0o0ڰȵ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O000oO000o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final String[] f1460oOooOoOooO = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final String[] f1461oOooooOooo = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final String[] f1459oOoOoOoO = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static long m1186O000oO000o(XmlPullParser xmlPullParser) throws NumberFormatException {
        for (String str : f1461oOooooOooo) {
            String strM17682oOooOoOooO = AbstractC6463Oooo0Oooo0.m17682oOooOoOooO(xmlPullParser, str);
            if (strM17682oOooOoOooO != null) {
                long j = Long.parseLong(strM17682oOooOoOooO);
                if (j == -1) {
                    return -9223372036854775807L;
                }
                return j;
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static Oo00oOo00o m1187O00ooO00oo(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooOM10875O0OooO0Ooo = Oo00oOo00o.m10875O0OooO0Ooo();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (AbstractC6463Oooo0Oooo0.m17679O000oO000o(xmlPullParser, str3)) {
                String strM17682oOooOoOooO = AbstractC6463Oooo0Oooo0.m17682oOooOoOooO(xmlPullParser, str2 + ":Mime");
                String strM17682oOooOoOooO2 = AbstractC6463Oooo0Oooo0.m17682oOooOoOooO(xmlPullParser, str2 + ":Semantic");
                String strM17682oOooOoOooO3 = AbstractC6463Oooo0Oooo0.m17682oOooOoOooO(xmlPullParser, str2 + ":Length");
                String strM17682oOooOoOooO4 = AbstractC6463Oooo0Oooo0.m17682oOooOoOooO(xmlPullParser, str2 + ":Padding");
                if (strM17682oOooOoOooO == null || strM17682oOooOoOooO2 == null) {
                    return Oo00oOo00o.m10882O0oooO0ooo();
                }
                c5186oOooOoOooOM10875O0OooO0Ooo.mo10872oOooOoOooO(new C1042oOooooOooo.oOooOoOooO(strM17682oOooOoOooO, strM17682oOooOoOooO2, strM17682oOooOoOooO3 != null ? Long.parseLong(strM17682oOooOoOooO3) : 0L, strM17682oOooOoOooO4 != null ? Long.parseLong(strM17682oOooOoOooO4) : 0L));
            }
        } while (!AbstractC6463Oooo0Oooo0.m17681oOoOoOoO(xmlPullParser, str4));
        return c5186oOooOoOooOM10875O0OooO0Ooo.m10898O0o0oO0o0o();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m1188oOOoooOOoo(XmlPullParser xmlPullParser) {
        for (String str : f1460oOooOoOooO) {
            String strM17682oOooOoOooO = AbstractC6463Oooo0Oooo0.m17682oOooOoOooO(xmlPullParser, str);
            if (strM17682oOooOoOooO != null) {
                return Integer.parseInt(strM17682oOooOoOooO) == 1;
            }
        }
        return false;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static Oo00oOo00o m1189oOoOoOoO(XmlPullParser xmlPullParser) throws NumberFormatException {
        for (String str : f1459oOoOoOoO) {
            String strM17682oOooOoOooO = AbstractC6463Oooo0Oooo0.m17682oOooOoOooO(xmlPullParser, str);
            if (strM17682oOooOoOooO != null) {
                return Oo00oOo00o.m10884OOo0OOo0(new C1042oOooooOooo.oOooOoOooO("image/jpeg", "Primary", 0L, 0L), new C1042oOooooOooo.oOooOoOooO("video/mp4", "MotionPhoto", Long.parseLong(strM17682oOooOoOooO), 0L));
            }
        }
        return Oo00oOo00o.m10882O0oooO0ooo();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C1042oOooooOooo m1190oOooOoOooO(String str) {
        try {
            return m1191oOooooOooo(str);
        } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static C1042oOooooOooo m1191oOooooOooo(String str) throws XmlPullParserException, IOException, NumberFormatException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!AbstractC6463Oooo0Oooo0.m17679O000oO000o(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw ParserException.m8356oOooOoOooO("Couldn't find xmp metadata", null);
        }
        Oo00oOo00o oo00oOo00oM10882O0oooO0ooo = Oo00oOo00o.m10882O0oooO0ooo();
        long jM1186O000oO000o = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (AbstractC6463Oooo0Oooo0.m17679O000oO000o(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!m1188oOOoooOOoo(xmlPullParserNewPullParser)) {
                    return null;
                }
                jM1186O000oO000o = m1186O000oO000o(xmlPullParserNewPullParser);
                oo00oOo00oM10882O0oooO0ooo = m1189oOoOoOoO(xmlPullParserNewPullParser);
            } else if (AbstractC6463Oooo0Oooo0.m17679O000oO000o(xmlPullParserNewPullParser, "Container:Directory")) {
                oo00oOo00oM10882O0oooO0ooo = m1187O00ooO00oo(xmlPullParserNewPullParser, "Container", "Item");
            } else if (AbstractC6463Oooo0Oooo0.m17679O000oO000o(xmlPullParserNewPullParser, "GContainer:Directory")) {
                oo00oOo00oM10882O0oooO0ooo = m1187O00ooO00oo(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!AbstractC6463Oooo0Oooo0.m17681oOoOoOoO(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (oo00oOo00oM10882O0oooO0ooo.isEmpty()) {
            return null;
        }
        return new C1042oOooooOooo(jM1186O000oO000o, oo00oOo00oM10882O0oooO0ooo);
    }
}
