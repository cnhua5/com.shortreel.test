package p188o00oo00o;

import android.text.Layout;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.common.base.AbstractC5168oOoOoOoO;
import com.thinkup.core.common.n.mo;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p084OOoO0OOoO0.O0OOoO0OOo;
import p084OOoO0OOoO0.O0Oo0O0Oo0;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6463Oooo0Oooo0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: o00oɓo00oǚɓ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOoOoOoO extends O0OOoO0OOo {

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final XmlPullParserFactory f16980O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static final Pattern f16971O0oOoO0oOo = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static final Pattern f16972O0oo0O0oo0 = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static final Pattern f16974O0ooO0oo = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static final Pattern f16973O0oooO0ooo = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static final Pattern f16975OOOoOOOo = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static final Pattern f16976OOo0OOo0 = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public static final Pattern f16977OOoOOOoO = Pattern.compile("^(\\d+) (\\d+)$");

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public static final C6324oOooooOooo f16978Oo00oOo00o = new C6324oOooooOooo(30.0f, 1, 1);

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public static final oOooOoOooO f16979Oo0OOOo0OO = new oOooOoOooO(32, 15);

    /* renamed from: o00oɓo00oǚɓ.oOoOŞoOoO๓Ş$oOoOŞoOoO๓Ş, reason: invalid class name and collision with other inner class name */
    public static final class C0685oOoOoOoO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f16981oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f16982oOooooOooo;

        public C0685oOoOoOoO(int i, int i2) {
            this.f16981oOooOoOooO = i;
            this.f16982oOooooOooo = i2;
        }
    }

    /* renamed from: o00oɓo00oǚɓ.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f16983oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f16984oOooooOooo;

        public oOooOoOooO(int i, int i2) {
            this.f16983oOooOoOooO = i;
            this.f16984oOooooOooo = i2;
        }
    }

    /* renamed from: o00oɓo00oǚɓ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6324oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int f16985oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final float f16986oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f16987oOooooOooo;

        public C6324oOooooOooo(float f, int i, int i2) {
            this.f16986oOooOoOooO = f;
            this.f16987oOooooOooo = i;
            this.f16985oOoOoOoO = i2;
        }
    }

    public oOoOoOoO() throws XmlPullParserException {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f16980O0oOOO0oOO = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public static O0O0oO0O0o m16771Oo0OOOo0OO(O0O0oO0O0o o0O0oO0O0o) {
        return o0O0oO0O0o == null ? new O0O0oO0O0o() : o0O0oO0O0o;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public static boolean m16772Oo0OoOo0Oo(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals(TtmlNode.TAG_INFORMATION);
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public static Layout.Alignment m16773Oo0o0Oo0o0(String str) {
        String strM10735O000oO000o = AbstractC5168oOoOoOoO.m10735O000oO000o(str);
        strM10735O000oO000o.getClass();
        switch (strM10735O000oO000o) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public static oOooOoOooO m16774Oo0oOOo0oO(XmlPullParser xmlPullParser, oOooOoOooO oooooooooo) throws SubtitleDecoderException, NumberFormatException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return oooooooooo;
        }
        Matcher matcher = f16977OOoOOOoO.matcher(attributeValue);
        if (!matcher.matches()) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return oooooooooo;
        }
        try {
            int i = Integer.parseInt((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(1)));
            int i2 = Integer.parseInt((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(2)));
            if (i != 0 && i2 != 0) {
                return new oOooOoOooO(i, i2);
            }
            throw new SubtitleDecoderException("Invalid cell resolution " + i + " " + i2);
        } catch (NumberFormatException unused) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("TtmlDecoder", "Ignoring malformed cell resolution: " + attributeValue);
            return oooooooooo;
        }
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public static Map m16775OoO0OOoO0O(XmlPullParser xmlPullParser, Map map, oOooOoOooO oooooooooo, C0685oOoOoOoO c0685oOoOoOoO, Map map2, Map map3) throws XmlPullParserException, IOException, NumberFormatException {
        do {
            xmlPullParser.next();
            if (AbstractC6463Oooo0Oooo0.m17679O000oO000o(xmlPullParser, "style")) {
                String strM17682oOooOoOooO = AbstractC6463Oooo0Oooo0.m17682oOooOoOooO(xmlPullParser, "style");
                O0O0oO0O0o o0O0oO0O0oM16782Ooo00Ooo00 = m16782Ooo00Ooo00(xmlPullParser, new O0O0oO0O0o());
                if (strM17682oOooOoOooO != null) {
                    for (String str : m16783Ooo0OOoo0O(strM17682oOooOoOooO)) {
                        o0O0oO0O0oM16782Ooo00Ooo00.m16753oOooOoOooO((O0O0oO0O0o) map.get(str));
                    }
                }
                String strM16720O0O0oO0O0o = o0O0oO0O0oM16782Ooo00Ooo00.m16720O0O0oO0O0o();
                if (strM16720O0O0oO0O0o != null) {
                    map.put(strM16720O0O0oO0O0o, o0O0oO0O0oM16782Ooo00Ooo00);
                }
            } else if (AbstractC6463Oooo0Oooo0.m17679O000oO000o(xmlPullParser, "region")) {
                O000oO000o o000oO000oM16779OoOoOOoOoO = m16779OoOoOOoOoO(xmlPullParser, oooooooooo, c0685oOoOoOoO);
                if (o000oO000oM16779OoOoOOoOoO != null) {
                    map2.put(o000oO000oM16779OoOoOOoOoO.f16932oOooOoOooO, o000oO000oM16779OoOoOOoOoO);
                }
            } else if (AbstractC6463Oooo0Oooo0.m17679O000oO000o(xmlPullParser, "metadata")) {
                m16778OoOO0OoOO0(xmlPullParser, map3);
            }
        } while (!AbstractC6463Oooo0Oooo0.m17681oOoOoOoO(xmlPullParser, "head"));
        return map;
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public static C6324oOooooOooo m16776OoO0oOoO0o(XmlPullParser xmlPullParser) throws SubtitleDecoderException, NumberFormatException {
        float f;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            if (AbstractC6462OooOoOooOo.m17661oOO00oOO00(attributeValue2, " ").length != 2) {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
            f = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f = 1.0f;
        }
        C6324oOooooOooo c6324oOooooOooo = f16978Oo00oOo00o;
        int i2 = c6324oOooooOooo.f16987oOooooOooo;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i2 = Integer.parseInt(attributeValue3);
        }
        int i3 = c6324oOooooOooo.f16985oOoOoOoO;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i3 = Integer.parseInt(attributeValue4);
        }
        return new C6324oOooooOooo(i * f, i2, i3);
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public static void m16777OoO0OoO0(String str, O0O0oO0O0o o0O0oO0O0o) throws SubtitleDecoderException {
        Matcher matcher;
        String str2;
        String[] strArrM17661oOO00oOO00 = AbstractC6462OooOoOooOo.m17661oOO00oOO00(str, "\\s+");
        if (strArrM17661oOO00oOO00.length == 1) {
            matcher = f16974O0ooO0oo.matcher(str);
        } else {
            if (strArrM17661oOO00oOO00.length != 2) {
                throw new SubtitleDecoderException("Invalid number of entries for fontSize: " + strArrM17661oOO00oOO00.length + mo.on0);
            }
            matcher = f16974O0ooO0oo.matcher(strArrM17661oOO00oOO00[1]);
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new SubtitleDecoderException("Invalid expression for fontSize: '" + str + "'.");
        }
        str2 = (String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(3));
        str2.getClass();
        switch (str2) {
            case "%":
                o0O0oO0O0o.m16739Oo0o0Oo0o0(3);
                break;
            case "em":
                o0O0oO0O0o.m16739Oo0o0Oo0o0(2);
                break;
            case "px":
                o0O0oO0O0o.m16739Oo0o0Oo0o0(1);
                break;
            default:
                throw new SubtitleDecoderException("Invalid unit for fontSize: '" + str2 + "'.");
        }
        o0O0oO0O0o.m16738Oo0OoOo0Oo(Float.parseFloat((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(1))));
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public static void m16778OoOO0OoOO0(XmlPullParser xmlPullParser, Map map) throws XmlPullParserException, IOException {
        String strM17682oOooOoOooO;
        do {
            xmlPullParser.next();
            if (AbstractC6463Oooo0Oooo0.m17679O000oO000o(xmlPullParser, "image") && (strM17682oOooOoOooO = AbstractC6463Oooo0Oooo0.m17682oOooOoOooO(xmlPullParser, "id")) != null) {
                map.put(strM17682oOooOoOooO, xmlPullParser.nextText());
            }
        } while (!AbstractC6463Oooo0Oooo0.m17681oOoOoOoO(xmlPullParser, "metadata"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b5  */
    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p188o00oo00o.O000oO000o m16779OoOoOOoOoO(org.xmlpull.v1.XmlPullParser r17, p188o00oo00o.oOoOoOoO.oOooOoOooO r18, p188o00oo00o.oOoOoOoO.C0685oOoOoOoO r19) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 566
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p188o00oo00o.oOoOoOoO.m16779OoOoOOoOoO(org.xmlpull.v1.XmlPullParser, o00oɓo00oǚɓ.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, o00oɓo00oǚɓ.oOoOŞoOoO๓Ş$oOoOŞoOoO๓Ş):o00oɓo00oǚɓ.O000oŠO000o͗Š");
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public static float m16780OoOooOoOoo(String str) {
        Matcher matcher = f16973O0oooO0ooo.matcher(str);
        if (!matcher.matches()) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("TtmlDecoder", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(1)))));
        } catch (NumberFormatException e) {
            AbstractC6447O0oo0O0oo0.m17411O0OooO0Ooo("TtmlDecoder", "Failed to parse shear: " + str, e);
            return Float.MAX_VALUE;
        }
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public static oOOoooOOoo m16781OoOoOoOo(XmlPullParser xmlPullParser, oOOoooOOoo oooooooooo, Map map, C6324oOooooOooo c6324oOooooOooo) throws SubtitleDecoderException, NumberFormatException {
        String attributeValue;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        int attributeCount = xmlPullParser2.getAttributeCount();
        String strSubstring = null;
        O0O0oO0O0o o0O0oO0O0oM16782Ooo00Ooo00 = m16782Ooo00Ooo00(xmlPullParser2, null);
        long jM16784Ooo0oOoo0o = -9223372036854775807L;
        long jM16784Ooo0oOoo0o2 = -9223372036854775807L;
        long jM16784Ooo0oOoo0o3 = -9223372036854775807L;
        String[] strArr = null;
        String str = "";
        int i = 0;
        while (i < attributeCount) {
            String attributeName = xmlPullParser2.getAttributeName(i);
            int i2 = attributeCount;
            attributeValue = xmlPullParser2.getAttributeValue(i);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    i++;
                    xmlPullParser2 = xmlPullParser;
                    attributeCount = i2;
                case "dur":
                    jM16784Ooo0oOoo0o3 = m16784Ooo0oOoo0o(attributeValue, c6324oOooooOooo);
                    break;
                case "end":
                    jM16784Ooo0oOoo0o2 = m16784Ooo0oOoo0o(attributeValue, c6324oOooooOooo);
                    break;
                case "begin":
                    jM16784Ooo0oOoo0o = m16784Ooo0oOoo0o(attributeValue, c6324oOooooOooo);
                    break;
                case "style":
                    String[] strArrM16783Ooo0OOoo0O = m16783Ooo0OOoo0O(attributeValue);
                    if (strArrM16783Ooo0OOoo0O.length > 0) {
                        strArr = strArrM16783Ooo0OOoo0O;
                        break;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
            i++;
            xmlPullParser2 = xmlPullParser;
            attributeCount = i2;
        }
        if (oooooooooo != null) {
            long j = oooooooooo.f16967oOOoooOOoo;
            if (j != -9223372036854775807L) {
                if (jM16784Ooo0oOoo0o != -9223372036854775807L) {
                    jM16784Ooo0oOoo0o += j;
                }
                if (jM16784Ooo0oOoo0o2 != -9223372036854775807L) {
                    jM16784Ooo0oOoo0o2 += j;
                }
            }
        }
        long j2 = jM16784Ooo0oOoo0o;
        if (jM16784Ooo0oOoo0o2 == -9223372036854775807L) {
            if (jM16784Ooo0oOoo0o3 != -9223372036854775807L) {
                jM16784Ooo0oOoo0o2 = j2 + jM16784Ooo0oOoo0o3;
            } else if (oooooooooo != null) {
                long j3 = oooooooooo.f16958O000oO000o;
                if (j3 != -9223372036854775807L) {
                    jM16784Ooo0oOoo0o2 = j3;
                }
            }
        }
        return oOOoooOOoo.m16758oOoOoOoO(xmlPullParser.getName(), j2, jM16784Ooo0oOoo0o2, o0O0oO0O0oM16782Ooo00Ooo00, strArr, str, strSubstring, oooooooooo);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0020  */
    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p188o00oo00o.O0O0oO0O0o m16782Ooo00Ooo00(org.xmlpull.v1.XmlPullParser r12, p188o00oo00o.O0O0oO0O0o r13) {
        /*
            Method dump skipped, instructions count: 928
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p188o00oo00o.oOoOoOoO.m16782Ooo00Ooo00(org.xmlpull.v1.XmlPullParser, o00oɓo00oǚɓ.O0O0oŦO0O0oࢼŦ):o00oɓo00oǚɓ.O0O0oŦO0O0oࢼŦ");
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public static String[] m16783Ooo0OOoo0O(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : AbstractC6462OooOoOooOo.m17661oOO00oOO00(strTrim, "\\s+");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b4  */
    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long m16784Ooo0oOoo0o(java.lang.String r13, p188o00oo00o.oOoOoOoO.C6324oOooooOooo r14) throws com.google.android.exoplayer2.text.SubtitleDecoderException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p188o00oo00o.oOoOoOoO.m16784Ooo0oOoo0o(java.lang.String, o00oɓo00oǚɓ.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ):long");
    }

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public static C0685oOoOoOoO m16785OooOoOooOo(XmlPullParser xmlPullParser) {
        String strM17682oOooOoOooO = AbstractC6463Oooo0Oooo0.m17682oOooOoOooO(xmlPullParser, "extent");
        if (strM17682oOooOoOooO == null) {
            return null;
        }
        Matcher matcher = f16976OOo0OOo0.matcher(strM17682oOooOoOooO);
        if (!matcher.matches()) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("TtmlDecoder", "Ignoring non-pixel tts extent: " + strM17682oOooOoOooO);
            return null;
        }
        try {
            return new C0685oOoOoOoO(Integer.parseInt((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(1))), Integer.parseInt((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(2))));
        } catch (NumberFormatException unused) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("TtmlDecoder", "Ignoring malformed tts extent: " + strM17682oOooOoOooO);
            return null;
        }
    }

    @Override // p084OOoO0OOoO0.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public O0Oo0O0Oo0 mo1757OOoOOOoO(byte[] bArr, int i, boolean z) throws XmlPullParserException, SubtitleDecoderException, NumberFormatException, IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f16980O0oOOO0oOO.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new O000oO000o(""));
            int i2 = 0;
            C0685oOoOoOoO c0685oOoOoOoOM16785OooOoOooOo = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            C6324oOooooOooo c6324oOooooOoooM16776OoO0oOoO0o = f16978Oo00oOo00o;
            oOooOoOooO ooooooooooM16774Oo0oOOo0oO = f16979Oo0OOOo0OO;
            O0OOoO0OOo o0OOoO0OOo = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                oOOoooOOoo oooooooooo = (oOOoooOOoo) arrayDeque.peek();
                if (i2 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            c6324oOooooOoooM16776OoO0oOoO0o = m16776OoO0oOoO0o(xmlPullParserNewPullParser);
                            ooooooooooM16774Oo0oOOo0oO = m16774Oo0oOOo0oO(xmlPullParserNewPullParser, f16979Oo0OOOo0OO);
                            c0685oOoOoOoOM16785OooOoOooOo = m16785OooOoOooOo(xmlPullParserNewPullParser);
                        }
                        C6324oOooooOooo c6324oOooooOooo = c6324oOooooOoooM16776OoO0oOoO0o;
                        C0685oOoOoOoO c0685oOoOoOoO = c0685oOoOoOoOM16785OooOoOooOo;
                        oOooOoOooO oooooooooo2 = ooooooooooM16774Oo0oOOo0oO;
                        if (m16772Oo0OoOo0Oo(name)) {
                            if ("head".equals(name)) {
                                m16775OoO0OOoO0O(xmlPullParserNewPullParser, map, oooooooooo2, c0685oOoOoOoO, map2, map3);
                            } else {
                                try {
                                    oOOoooOOoo ooooooooooM16781OoOoOoOo = m16781OoOoOoOo(xmlPullParserNewPullParser, oooooooooo, map2, c6324oOooooOooo);
                                    arrayDeque.push(ooooooooooM16781OoOoOoOo);
                                    if (oooooooooo != null) {
                                        oooooooooo.m16769oOooOoOooO(ooooooooooM16781OoOoOoOo);
                                    }
                                } catch (SubtitleDecoderException e) {
                                    AbstractC6447O0oo0O0oo0.m17411O0OooO0Ooo("TtmlDecoder", "Suppressing parser error", e);
                                }
                            }
                            ooooooooooM16774Oo0oOOo0oO = oooooooooo2;
                            c0685oOoOoOoOM16785OooOoOooOo = c0685oOoOoOoO;
                            c6324oOooooOoooM16776OoO0oOoO0o = c6324oOooooOooo;
                        } else {
                            AbstractC6447O0oo0O0oo0.m17407O00ooO00oo("TtmlDecoder", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                        }
                        i2++;
                        ooooooooooM16774Oo0oOOo0oO = oooooooooo2;
                        c0685oOoOoOoOM16785OooOoOooOo = c0685oOoOoOoO;
                        c6324oOooooOoooM16776OoO0oOoO0o = c6324oOooooOooo;
                    } else if (eventType == 4) {
                        ((oOOoooOOoo) AbstractC6466oOooOoOooO.m17693O000oO000o(oooooooooo)).m16769oOooOoOooO(oOOoooOOoo.m16757oOOoooOOoo(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            o0OOoO0OOo = new O0OOoO0OOo((oOOoooOOoo) AbstractC6466oOooOoOooO.m17693O000oO000o((oOOoooOOoo) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i2++;
                } else if (eventType == 3) {
                    i2--;
                }
                xmlPullParserNewPullParser.next();
            }
            if (o0OOoO0OOo != null) {
                return o0OOoO0OOo;
            }
            throw new SubtitleDecoderException("No TTML subtitles found");
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw new SubtitleDecoderException("Unable to decode source", e3);
        }
    }
}
