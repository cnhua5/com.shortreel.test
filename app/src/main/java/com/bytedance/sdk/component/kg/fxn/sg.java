package com.bytedance.sdk.component.kg.fxn;

import androidx.webkit.ProxyConfig;
import com.thinkup.core.common.n.mo;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.UByte;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class sg {
    private static final char[] hm = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private final String bh;
    final String fxn;
    final int gff;
    private final String hie;
    private final String jq;
    final String kg;
    private final String rb;

    /* renamed from: sg, reason: collision with root package name */
    private final List<String> f20016sg;
    private final List<String> tw;

    public static final class fxn {
        final List<String> bh;
        String fxn;
        String hm;

        /* renamed from: sg, reason: collision with root package name */
        List<String> f20017sg;
        String tw;
        String kg = "";
        String gff = "";
        int rb = -1;

        /* renamed from: com.bytedance.sdk.component.kg.fxn.sg$fxn$fxn, reason: collision with other inner class name */
        public enum EnumC0160fxn {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public fxn() {
            ArrayList arrayList = new ArrayList();
            this.bh = arrayList;
            arrayList.add("");
        }

        private boolean bh(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private boolean rb(String str) {
            return str.equals(mo.on0) || str.equalsIgnoreCase("%2e");
        }

        public fxn fxn(String str) {
            if (str == null) {
                throw new NullPointerException("scheme == null");
            }
            if (str.equalsIgnoreCase(ProxyConfig.MATCH_HTTP)) {
                this.fxn = ProxyConfig.MATCH_HTTP;
                return this;
            }
            if (!str.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str));
            }
            this.fxn = "https";
            return this;
        }

        public fxn gff(String str) {
            if (str != null) {
                return fxn(str, true);
            }
            throw new NullPointerException("encodedPathSegments == null");
        }

        public fxn hm(String str) {
            this.f20017sg = str != null ? sg.kg(sg.fxn(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        public fxn kg(String str) {
            if (str == null) {
                throw new NullPointerException("host == null");
            }
            String strRb = rb(str, 0, str.length());
            if (strRb == null) {
                throw new IllegalArgumentException("unexpected host: ".concat(str));
            }
            this.hm = strRb;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.fxn);
            sb.append("://");
            if (!this.kg.isEmpty() || !this.gff.isEmpty()) {
                sb.append(this.kg);
                if (!this.gff.isEmpty()) {
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(this.gff);
                }
                sb.append('@');
            }
            if (this.hm.indexOf(58) != -1) {
                sb.append(AbstractJsonLexerKt.BEGIN_LIST);
                sb.append(this.hm);
                sb.append(AbstractJsonLexerKt.END_LIST);
            } else {
                sb.append(this.hm);
            }
            int iFxn = fxn();
            if (iFxn != sg.fxn(this.fxn)) {
                sb.append(AbstractJsonLexerKt.COLON);
                sb.append(iFxn);
            }
            sg.fxn(sb, this.bh);
            if (this.f20017sg != null) {
                sb.append('?');
                sg.kg(sb, this.f20017sg);
            }
            if (this.tw != null) {
                sb.append('#');
                sb.append(this.tw);
            }
            return sb.toString();
        }

        private static String rb(String str, int i, int i2) {
            return com.bytedance.sdk.component.kg.fxn.kg.jq.fxn(sg.fxn(str, i, i2, false));
        }

        private void gff() {
            if (this.bh.remove(r0.size() - 1).isEmpty() && !this.bh.isEmpty()) {
                this.bh.set(r0.size() - 1, "");
            } else {
                this.bh.add("");
            }
        }

        private static int hm(String str, int i, int i2) {
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt == ':') {
                    return i;
                }
                if (cCharAt == '[') {
                    do {
                        i++;
                        if (i < i2) {
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        private static int bh(String str, int i, int i2) throws NumberFormatException {
            int i3;
            try {
                i3 = Integer.parseInt(sg.fxn(str, i, i2, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (i3 <= 0 || i3 > 65535) {
                return -1;
            }
            return i3;
        }

        public sg kg() {
            if (this.fxn != null) {
                if (this.hm != null) {
                    return new sg(this);
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        private static int gff(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        public int fxn() {
            int i = this.rb;
            return i != -1 ? i : sg.fxn(this.fxn);
        }

        private fxn fxn(String str, boolean z) {
            boolean z2;
            fxn fxnVar;
            String str2;
            boolean z3;
            int i = 0;
            while (true) {
                int iFxn = com.bytedance.sdk.component.kg.fxn.kg.jq.fxn(str, i, str.length(), "/\\");
                if (iFxn < str.length()) {
                    z2 = true;
                    str2 = str;
                    z3 = z;
                    fxnVar = this;
                } else {
                    z2 = false;
                    fxnVar = this;
                    str2 = str;
                    z3 = z;
                }
                fxnVar.fxn(str2, i, iFxn, z2, z3);
                i = iFxn + 1;
                if (i > str2.length()) {
                    return fxnVar;
                }
                str = str2;
                z = z3;
            }
        }

        private static int kg(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i);
            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i);
                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        public fxn fxn(String str, String str2) {
            if (str != null) {
                if (this.f20017sg == null) {
                    this.f20017sg = new ArrayList();
                }
                this.f20017sg.add(sg.fxn(str, " \"'<>#&=", true, false, true, true));
                this.f20017sg.add(str2 != null ? sg.fxn(str2, " \"'<>#&=", true, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        public EnumC0160fxn fxn(sg sgVar, String str) throws NumberFormatException {
            int iFxn;
            String str2;
            int i;
            String str3;
            String str4 = str;
            int iFxn2 = com.bytedance.sdk.component.kg.fxn.kg.jq.fxn(str4, 0, str4.length());
            int iKg = com.bytedance.sdk.component.kg.fxn.kg.jq.kg(str4, iFxn2, str4.length());
            if (kg(str4, iFxn2, iKg) != -1) {
                if (str4.regionMatches(true, iFxn2, "https:", 0, 6)) {
                    this.fxn = "https";
                    iFxn2 += 6;
                    str4 = str;
                } else {
                    str4 = str;
                    if (str4.regionMatches(true, iFxn2, "http:", 0, 5)) {
                        this.fxn = ProxyConfig.MATCH_HTTP;
                        iFxn2 += 5;
                    } else {
                        return EnumC0160fxn.UNSUPPORTED_SCHEME;
                    }
                }
            } else if (sgVar != null) {
                this.fxn = sgVar.fxn;
            } else {
                return EnumC0160fxn.MISSING_SCHEME;
            }
            int iGff = gff(str4, iFxn2, iKg);
            char c = '#';
            if (iGff < 2 && sgVar != null && sgVar.fxn.equals(this.fxn)) {
                this.kg = sgVar.kg();
                this.gff = sgVar.gff();
                this.hm = sgVar.kg;
                this.rb = sgVar.gff;
                this.bh.clear();
                this.bh.addAll(sgVar.hm());
                if (iFxn2 == iKg || str4.charAt(iFxn2) == '#') {
                    hm(sgVar.rb());
                }
                str2 = str4;
            } else {
                int i2 = iFxn2 + iGff;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    iFxn = com.bytedance.sdk.component.kg.fxn.kg.jq.fxn(str4, i2, iKg, "@/\\?#");
                    char cCharAt = iFxn != iKg ? str4.charAt(iFxn) : (char) 65535;
                    if (cCharAt == 65535 || cCharAt == c || cCharAt == '/' || cCharAt == '\\' || cCharAt == '?') {
                        break;
                    }
                    if (cCharAt == '@') {
                        if (!z) {
                            int iFxn3 = com.bytedance.sdk.component.kg.fxn.kg.jq.fxn(str4, i2, iFxn, AbstractJsonLexerKt.COLON);
                            String strFxn = sg.fxn(str, i2, iFxn3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                strFxn = this.kg + "%40" + strFxn;
                            }
                            this.kg = strFxn;
                            if (iFxn3 != iFxn) {
                                i = iFxn;
                                this.gff = sg.fxn(str, iFxn3 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            } else {
                                i = iFxn;
                            }
                            str3 = str;
                            z2 = true;
                        } else {
                            i = iFxn;
                            StringBuilder sb = new StringBuilder();
                            sb.append(this.gff);
                            sb.append("%40");
                            str3 = str;
                            sb.append(sg.fxn(str3, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null));
                            this.gff = sb.toString();
                        }
                        i2 = i + 1;
                        str4 = str3;
                        c = '#';
                    }
                }
                str2 = str4;
                int i3 = i2;
                int iHm = hm(str2, i3, iFxn);
                int i4 = iHm + 1;
                if (i4 < iFxn) {
                    this.hm = rb(str2, i3, iHm);
                    int iBh = bh(str2, i4, iFxn);
                    this.rb = iBh;
                    if (iBh == -1) {
                        return EnumC0160fxn.INVALID_PORT;
                    }
                } else {
                    this.hm = rb(str2, i3, iHm);
                    this.rb = sg.fxn(this.fxn);
                }
                if (this.hm == null) {
                    return EnumC0160fxn.INVALID_HOST;
                }
                iFxn2 = iFxn;
            }
            int iFxn4 = com.bytedance.sdk.component.kg.fxn.kg.jq.fxn(str2, iFxn2, iKg, "?#");
            fxn(str2, iFxn2, iFxn4);
            if (iFxn4 < iKg && str2.charAt(iFxn4) == '?') {
                int iFxn5 = com.bytedance.sdk.component.kg.fxn.kg.jq.fxn(str2, iFxn4, iKg, '#');
                this.f20017sg = sg.kg(sg.fxn(str2, iFxn4 + 1, iFxn5, " \"'<>#", true, false, true, true, null));
                iFxn4 = iFxn5;
            }
            if (iFxn4 < iKg && str2.charAt(iFxn4) == '#') {
                this.tw = sg.fxn(str2, iFxn4 + 1, iKg, "", true, false, false, false, null);
            }
            return EnumC0160fxn.SUCCESS;
        }

        private void fxn(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt != '/' && cCharAt != '\\') {
                List<String> list = this.bh;
                list.set(list.size() - 1, "");
            } else {
                this.bh.clear();
                this.bh.add("");
                i++;
            }
            int i3 = i;
            while (i3 < i2) {
                int iFxn = com.bytedance.sdk.component.kg.fxn.kg.jq.fxn(str, i3, i2, "/\\");
                boolean z = iFxn < i2;
                String str2 = str;
                fxn(str2, i3, iFxn, z, true);
                if (z) {
                    iFxn++;
                }
                i3 = iFxn;
                str = str2;
            }
        }

        private void fxn(String str, int i, int i2, boolean z, boolean z2) {
            String strFxn = sg.fxn(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (rb(strFxn)) {
                return;
            }
            if (bh(strFxn)) {
                gff();
                return;
            }
            if (this.bh.get(r11.size() - 1).isEmpty()) {
                this.bh.set(r11.size() - 1, strFxn);
            } else {
                this.bh.add(strFxn);
            }
            if (z) {
                this.bh.add("");
            }
        }
    }

    public sg(fxn fxnVar) {
        this.fxn = fxnVar.fxn;
        this.rb = fxn(fxnVar.kg, false);
        this.bh = fxn(fxnVar.gff, false);
        this.kg = fxnVar.hm;
        this.gff = fxnVar.fxn();
        this.f20016sg = fxn(fxnVar.bh, false);
        List<String> list = fxnVar.f20017sg;
        this.tw = list != null ? fxn(list, true) : null;
        String str = fxnVar.tw;
        this.jq = str != null ? fxn(str, false) : null;
        this.hie = fxnVar.toString();
    }

    public boolean equals(Object obj) {
        return (obj instanceof sg) && ((sg) obj).hie.equals(this.hie);
    }

    public URL fxn() {
        try {
            return new URL(this.hie);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public String gff() {
        if (this.bh.isEmpty()) {
            return "";
        }
        return this.hie.substring(this.hie.indexOf(58, this.fxn.length() + 3) + 1, this.hie.indexOf(64));
    }

    public int hashCode() {
        return this.hie.hashCode();
    }

    public List<String> hm() {
        int iIndexOf = this.hie.indexOf(47, this.fxn.length() + 3);
        String str = this.hie;
        int iFxn = com.bytedance.sdk.component.kg.fxn.kg.jq.fxn(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iFxn) {
            int i = iIndexOf + 1;
            int iFxn2 = com.bytedance.sdk.component.kg.fxn.kg.jq.fxn(this.hie, i, iFxn, '/');
            arrayList.add(this.hie.substring(i, iFxn2));
            iIndexOf = iFxn2;
        }
        return arrayList;
    }

    public String kg() {
        if (this.rb.isEmpty()) {
            return "";
        }
        int length = this.fxn.length() + 3;
        String str = this.hie;
        return this.hie.substring(length, com.bytedance.sdk.component.kg.fxn.kg.jq.fxn(str, length, str.length(), ":@"));
    }

    public String rb() {
        if (this.tw == null) {
            return null;
        }
        int iIndexOf = this.hie.indexOf(63) + 1;
        String str = this.hie;
        return this.hie.substring(iIndexOf, com.bytedance.sdk.component.kg.fxn.kg.jq.fxn(str, iIndexOf, str.length(), '#'));
    }

    public String toString() {
        return this.hie;
    }

    public static int fxn(String str) {
        if (str.equals(ProxyConfig.MATCH_HTTP)) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public static void fxn(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append(list.get(i));
        }
    }

    public static sg gff(String str) {
        fxn fxnVar = new fxn();
        if (fxnVar.fxn((sg) null, str) == fxn.EnumC0160fxn.SUCCESS) {
            return fxnVar.kg();
        }
        return null;
    }

    public static void kg(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append(Typography.amp);
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    public static String fxn(String str, boolean z) {
        return fxn(str, 0, str.length(), z);
    }

    private List<String> fxn(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? fxn(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static List<String> kg(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 != -1 && iIndexOf2 <= iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            } else {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    public static String fxn(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                com.bytedance.sdk.component.kg.fxn.kg.fxn fxnVar = new com.bytedance.sdk.component.kg.fxn.kg.fxn();
                fxnVar.fxn(str, i, i3);
                fxn(fxnVar, str, i3, i2, z);
                return fxnVar.gff();
            }
        }
        return str.substring(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void fxn(com.bytedance.sdk.component.kg.fxn.kg.fxn r5, java.lang.String r6, int r7, int r8, boolean r9) {
        /*
        L0:
            if (r7 >= r8) goto L42
            int r0 = r6.codePointAt(r7)
            r1 = 37
            if (r0 != r1) goto L2d
            int r1 = r7 + 2
            if (r1 >= r8) goto L2d
            int r2 = r7 + 1
            char r2 = r6.charAt(r2)
            int r2 = com.bytedance.sdk.component.kg.fxn.kg.jq.fxn(r2)
            char r3 = r6.charAt(r1)
            int r3 = com.bytedance.sdk.component.kg.fxn.kg.jq.fxn(r3)
            r4 = -1
            if (r2 == r4) goto L39
            if (r3 == r4) goto L39
            int r7 = r2 << 4
            int r7 = r7 + r3
            r5.kg(r7)
            r7 = r1
            goto L3c
        L2d:
            r1 = 43
            if (r0 != r1) goto L39
            if (r9 == 0) goto L39
            r1 = 32
            r5.kg(r1)
            goto L3c
        L39:
            r5.fxn(r0)
        L3c:
            int r0 = java.lang.Character.charCount(r0)
            int r7 = r7 + r0
            goto L0
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.kg.fxn.sg.fxn(com.bytedance.sdk.component.kg.fxn.kg.fxn, java.lang.String, int, int, boolean):void");
    }

    public static boolean fxn(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && com.bytedance.sdk.component.kg.fxn.kg.jq.fxn(str.charAt(i + 1)) != -1 && com.bytedance.sdk.component.kg.fxn.kg.jq.fxn(str.charAt(i3)) != -1;
    }

    public static String fxn(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && ((iCodePointAt < 128 || !z4) && str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z && (!z2 || fxn(str, iCharCount, i2)))) && (iCodePointAt != 43 || !z3)))) {
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                com.bytedance.sdk.component.kg.fxn.kg.fxn fxnVar = new com.bytedance.sdk.component.kg.fxn.kg.fxn();
                fxnVar.fxn(str, i, iCharCount);
                fxn(fxnVar, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
                return fxnVar.gff();
            }
        }
        return str.substring(i, i2);
    }

    public static void fxn(com.bytedance.sdk.component.kg.fxn.kg.fxn fxnVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        com.bytedance.sdk.component.kg.fxn.kg.fxn fxnVar2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z3) {
                    fxnVar.fxn(z ? "+" : "%2B");
                } else if (iCodePointAt >= 32 && iCodePointAt != 127 && ((iCodePointAt < 128 || !z4) && str2.indexOf(iCodePointAt) == -1 && (iCodePointAt != 37 || (z && (!z2 || fxn(str, i, i2)))))) {
                    fxnVar.fxn(iCodePointAt);
                } else {
                    if (fxnVar2 == null) {
                        fxnVar2 = new com.bytedance.sdk.component.kg.fxn.kg.fxn();
                    }
                    if (charset != null && !charset.equals(com.bytedance.sdk.component.kg.fxn.kg.jq.fxn)) {
                        fxnVar2.fxn(str, i, Character.charCount(iCodePointAt) + i, charset);
                    } else {
                        fxnVar2.fxn(iCodePointAt);
                    }
                    while (!fxnVar2.fxn()) {
                        byte bKg = fxnVar2.kg();
                        int i3 = bKg & UByte.MAX_VALUE;
                        fxnVar.kg(37);
                        char[] cArr = hm;
                        fxnVar.kg((int) cArr[(i3 >> 4) & 15]);
                        fxnVar.kg((int) cArr[bKg & 15]);
                    }
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    public static String fxn(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return fxn(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
