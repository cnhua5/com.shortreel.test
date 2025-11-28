package com.thinkup.core.common.no.m;

import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public final class no {
    private final String m0;
    private final boolean mm;
    private final boolean mn;
    private final String mo;
    private final boolean n0;
    private final boolean no;
    private final String om;
    private final long on;
    private final String oo;
    private static final Pattern o = Pattern.compile("(\\d{2,4})[^\\d]*");
    private static final Pattern m = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    private static final Pattern n = Pattern.compile("(\\d{1,2})[^\\d]*");
    private static final Pattern o0 = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    public static final class o {
        String m;
        boolean m0;
        boolean mo;
        String o;
        String o0;
        boolean om;
        boolean on;
        long n = 253402300799999L;
        String oo = "/";

        private o m(String str) {
            if (str == null) {
                throw new NullPointerException("value == null");
            }
            if (!str.trim().equals(str)) {
                throw new IllegalArgumentException("value is not trimmed");
            }
            this.m = str;
            return this;
        }

        private o n(String str) {
            return o(str, false);
        }

        private o o(String str) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (!str.trim().equals(str)) {
                throw new IllegalArgumentException("name is not trimmed");
            }
            this.o = str;
            return this;
        }

        private o o0(String str) {
            return o(str, true);
        }

        private o oo(String str) {
            if (!str.startsWith("/")) {
                throw new IllegalArgumentException("path must start with '/'");
            }
            this.oo = str;
            return this;
        }

        private no n() {
            return new no(this);
        }

        private o m() {
            this.on = true;
            return this;
        }

        private o o(long j) {
            if (j <= 0) {
                j = Long.MIN_VALUE;
            }
            if (j > 253402300799999L) {
                j = 253402300799999L;
            }
            this.n = j;
            this.m0 = true;
            return this;
        }

        private o o(String str, boolean z) {
            if (str != null) {
                String strO = com.thinkup.core.common.no.m.o.n.o(str);
                if (strO != null) {
                    this.o0 = strO;
                    this.mo = z;
                    return this;
                }
                throw new IllegalArgumentException("unexpected domain: ".concat(str));
            }
            throw new NullPointerException("domain == null");
        }

        private o o() {
            this.om = true;
            return this;
        }
    }

    private no(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.oo = str;
        this.om = str2;
        this.on = j;
        this.m0 = str3;
        this.mo = str4;
        this.mm = z;
        this.mn = z2;
        this.no = z3;
        this.n0 = z4;
    }

    private boolean m0() {
        return this.mn;
    }

    private String mm() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.oo);
        sb.append('=');
        sb.append(this.om);
        if (this.n0) {
            if (this.on == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(com.thinkup.core.common.no.m.o.n.o0.o(new Date(this.on)));
            }
        }
        if (!this.no) {
            sb.append("; domain=");
            sb.append(this.m0);
        }
        sb.append("; path=");
        sb.append(this.mo);
        if (this.mm) {
            sb.append("; secure");
        }
        if (this.mn) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    private boolean mo() {
        return this.mm;
    }

    private boolean n() {
        return this.n0;
    }

    private long o0() {
        return this.on;
    }

    private String om() {
        return this.m0;
    }

    private String on() {
        return this.mo;
    }

    private boolean oo() {
        return this.no;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof no)) {
            return false;
        }
        no noVar = (no) obj;
        return noVar.oo.equals(this.oo) && noVar.om.equals(this.om) && noVar.m0.equals(this.m0) && noVar.mo.equals(this.mo) && noVar.on == this.on && noVar.mm == this.mm && noVar.mn == this.mn && noVar.n0 == this.n0 && noVar.no == this.no;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.oo.hashCode() + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31) + this.om.hashCode()) * 31) + this.m0.hashCode()) * 31) + this.mo.hashCode()) * 31;
        long j = this.on;
        return ((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (!this.mm ? 1 : 0)) * 31) + (!this.mn ? 1 : 0)) * 31) + (!this.n0 ? 1 : 0)) * 31) + (!this.no ? 1 : 0);
    }

    public final String m() {
        return this.om;
    }

    public final String o() {
        return this.oo;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.oo);
        sb.append('=');
        sb.append(this.om);
        if (this.n0) {
            if (this.on == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(com.thinkup.core.common.no.m.o.n.o0.o(new Date(this.on)));
            }
        }
        if (!this.no) {
            sb.append("; domain=");
            sb.append(this.m0);
        }
        sb.append("; path=");
        sb.append(this.mo);
        if (this.mm) {
            sb.append("; secure");
        }
        if (this.mn) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    private static no m(oom oomVar, String str) {
        return o(System.currentTimeMillis(), oomVar, str);
    }

    private boolean o(oom oomVar) {
        if (!(this.no ? oomVar.no.equals(this.m0) : o(oomVar.no, this.m0))) {
            return false;
        }
        String str = this.mo;
        String strM0 = oomVar.m0();
        if (strM0.equals(str) || (strM0.startsWith(str) && (str.endsWith("/") || strM0.charAt(str.length()) == '/'))) {
            return !this.mm || oomVar.n();
        }
        return false;
    }

    private static String m(String str) {
        if (!str.endsWith(com.thinkup.core.common.n.mo.on0)) {
            if (str.startsWith(com.thinkup.core.common.n.mo.on0)) {
                str = str.substring(1);
            }
            String strO = com.thinkup.core.common.no.m.o.n.o(str);
            if (strO != null) {
                return strO;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    public no(o oVar) {
        String str = oVar.o;
        if (str != null) {
            String str2 = oVar.m;
            if (str2 != null) {
                String str3 = oVar.o0;
                if (str3 != null) {
                    this.oo = str;
                    this.om = str2;
                    this.on = oVar.n;
                    this.m0 = str3;
                    this.mo = oVar.oo;
                    this.mm = oVar.om;
                    this.mn = oVar.on;
                    this.n0 = oVar.m0;
                    this.no = oVar.mo;
                    return;
                }
                throw new NullPointerException("builder.domain == null");
            }
            throw new NullPointerException("builder.value == null");
        }
        throw new NullPointerException("builder.name == null");
    }

    private static boolean o(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !com.thinkup.core.common.no.m.o.n.n(str);
    }

    private static boolean o(oom oomVar, String str) {
        String strM0 = oomVar.m0();
        if (strM0.equals(str)) {
            return true;
        }
        if (strM0.startsWith(str)) {
            return str.endsWith("/") || strM0.charAt(str.length()) == '/';
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v13 */
    private static no o(long j, oom oomVar, String str) throws NumberFormatException {
        oom oomVar2;
        long j2;
        String strSubstring;
        int i;
        boolean z;
        int i2;
        int i3;
        int iIndexOf;
        String str2 = str;
        int length = str2.length();
        ?? r3 = 0;
        char c = ';';
        int iO = com.thinkup.core.common.no.m.o.n.o(str2, 0, length, ';');
        char c2 = '=';
        int iO2 = com.thinkup.core.common.no.m.o.n.o(str2, 0, iO, '=');
        String str3 = null;
        if (iO2 == iO) {
            return null;
        }
        String strN = com.thinkup.core.common.no.m.o.n.n(str2, 0, iO2);
        if (!strN.isEmpty()) {
            int i4 = -1;
            if (com.thinkup.core.common.no.m.o.n.m(strN) == -1) {
                boolean z2 = true;
                String strN2 = com.thinkup.core.common.no.m.o.n.n(str2, iO2 + 1, iO);
                if (com.thinkup.core.common.no.m.o.n.m(strN2) != -1) {
                    return null;
                }
                int i5 = iO + 1;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                String strSubstring2 = null;
                boolean z6 = true;
                long jO = -1;
                long timeInMillis = 253402300799999L;
                while (i5 < length) {
                    int iO3 = com.thinkup.core.common.no.m.o.n.o(str2, i5, length, c);
                    int iO4 = com.thinkup.core.common.no.m.o.n.o(str2, i5, iO3, c2);
                    String strN3 = com.thinkup.core.common.no.m.o.n.n(str2, i5, iO4);
                    if (iO4 < iO3) {
                        strSubstring = com.thinkup.core.common.no.m.o.n.n(str2, iO4 + 1, iO3);
                    } else {
                        strSubstring = "";
                    }
                    if (strN3.equalsIgnoreCase("expires")) {
                        try {
                            int length2 = strSubstring.length();
                            int iO5 = o(strSubstring, r3, length2, r3);
                            try {
                                Matcher matcher = o0.matcher(strSubstring);
                                int i6 = i4;
                                int i7 = i6;
                                int i8 = i7;
                                int i9 = i8;
                                int i10 = i9;
                                int i11 = i10;
                                while (iO5 < length2) {
                                    int iO6 = o(strSubstring, iO5 + 1, length2, z2);
                                    matcher.region(iO5, iO6);
                                    int i12 = i7;
                                    if (i12 != -1) {
                                        i2 = -1;
                                    } else if (matcher.usePattern(o0).matches()) {
                                        i12 = Integer.parseInt(matcher.group(1));
                                        i10 = Integer.parseInt(matcher.group(2));
                                        i11 = Integer.parseInt(matcher.group(3));
                                        iIndexOf = i8;
                                        i = length;
                                        try {
                                            i7 = i12;
                                            iO5 = o(strSubstring, iO6 + 1, length2, false);
                                            length = i;
                                            z2 = true;
                                            i8 = iIndexOf;
                                        } catch (IllegalArgumentException unused) {
                                            c = ';';
                                            z = true;
                                            i5 = iO3 + 1;
                                            str2 = str;
                                            z2 = z;
                                            length = i;
                                            r3 = 0;
                                            c2 = '=';
                                            i4 = -1;
                                        }
                                    } else {
                                        i2 = -1;
                                    }
                                    int i13 = i9;
                                    if (i13 != i2) {
                                        int i14 = length;
                                        i3 = i2;
                                        iIndexOf = i8;
                                        i = i14;
                                    } else if (matcher.usePattern(n).matches()) {
                                        i9 = Integer.parseInt(matcher.group(1));
                                        iIndexOf = i8;
                                        i = length;
                                        i7 = i12;
                                        iO5 = o(strSubstring, iO6 + 1, length2, false);
                                        length = i;
                                        z2 = true;
                                        i8 = iIndexOf;
                                    } else {
                                        iIndexOf = i8;
                                        i = length;
                                        i3 = -1;
                                    }
                                    if (iIndexOf == i3) {
                                        Pattern pattern = m;
                                        if (matcher.usePattern(pattern).matches()) {
                                            iIndexOf = pattern.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
                                            i9 = i13;
                                            i7 = i12;
                                            iO5 = o(strSubstring, iO6 + 1, length2, false);
                                            length = i;
                                            z2 = true;
                                            i8 = iIndexOf;
                                        } else {
                                            i3 = -1;
                                            if (i6 == i3 && matcher.usePattern(o).matches()) {
                                                i6 = Integer.parseInt(matcher.group(1));
                                            }
                                            i9 = i13;
                                            i7 = i12;
                                            iO5 = o(strSubstring, iO6 + 1, length2, false);
                                            length = i;
                                            z2 = true;
                                            i8 = iIndexOf;
                                        }
                                    } else {
                                        if (i6 == i3) {
                                            i6 = Integer.parseInt(matcher.group(1));
                                        }
                                        i9 = i13;
                                        i7 = i12;
                                        iO5 = o(strSubstring, iO6 + 1, length2, false);
                                        length = i;
                                        z2 = true;
                                        i8 = iIndexOf;
                                    }
                                }
                                int i15 = i7;
                                int i16 = i8;
                                int i17 = i9;
                                i = length;
                                if (i6 >= 70 && i6 <= 99) {
                                    i6 += MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_XHEAAC_SUPPORT;
                                }
                                if (i6 >= 0 && i6 <= 69) {
                                    i6 += 2000;
                                }
                                if (i6 < 1601) {
                                    throw new IllegalArgumentException();
                                }
                                if (i16 == -1) {
                                    throw new IllegalArgumentException();
                                }
                                if (i17 <= 0 || i17 > 31) {
                                    throw new IllegalArgumentException();
                                }
                                if (i15 < 0 || i15 > 23) {
                                    throw new IllegalArgumentException();
                                }
                                int i18 = i10;
                                c = ';';
                                if (i18 < 0 || i18 > 59) {
                                    throw new IllegalArgumentException();
                                }
                                int i19 = i11;
                                if (i19 >= 0 && i19 <= 59) {
                                    try {
                                        GregorianCalendar gregorianCalendar = new GregorianCalendar(com.thinkup.core.common.no.m.o.n.om);
                                        gregorianCalendar.setLenient(false);
                                        gregorianCalendar.set(1, i6);
                                        gregorianCalendar.set(2, i16 - 1);
                                        gregorianCalendar.set(5, i17);
                                        gregorianCalendar.set(11, i15);
                                        gregorianCalendar.set(12, i18);
                                        gregorianCalendar.set(13, i19);
                                        gregorianCalendar.set(14, 0);
                                        timeInMillis = gregorianCalendar.getTimeInMillis();
                                        z = true;
                                        z3 = true;
                                    } catch (NumberFormatException | IllegalArgumentException unused2) {
                                        z = true;
                                        i5 = iO3 + 1;
                                        str2 = str;
                                        z2 = z;
                                        length = i;
                                        r3 = 0;
                                        c2 = '=';
                                        i4 = -1;
                                    }
                                } else {
                                    throw new IllegalArgumentException();
                                }
                            } catch (IllegalArgumentException unused3) {
                                i = length;
                            }
                        } catch (IllegalArgumentException unused4) {
                            i = length;
                        }
                    } else {
                        i = length;
                        if (strN3.equalsIgnoreCase("max-age")) {
                            jO = o(strSubstring);
                            z = true;
                            z3 = true;
                        } else if (strN3.equalsIgnoreCase("domain")) {
                            if (!strSubstring.endsWith(com.thinkup.core.common.n.mo.on0)) {
                                if (strSubstring.startsWith(com.thinkup.core.common.n.mo.on0)) {
                                    z = true;
                                    try {
                                        strSubstring = strSubstring.substring(1);
                                    } catch (IllegalArgumentException unused5) {
                                        continue;
                                    }
                                } else {
                                    z = true;
                                }
                                String strO = com.thinkup.core.common.no.m.o.n.o(strSubstring);
                                if (strO == null) {
                                    throw new IllegalArgumentException();
                                }
                                str3 = strO;
                                z6 = false;
                            } else {
                                throw new IllegalArgumentException();
                            }
                        } else {
                            z = true;
                            if (strN3.equalsIgnoreCase("path")) {
                                strSubstring2 = strSubstring;
                            } else if (strN3.equalsIgnoreCase("secure")) {
                                z4 = true;
                            } else if (strN3.equalsIgnoreCase("httponly")) {
                                z5 = true;
                            }
                        }
                    }
                    i5 = iO3 + 1;
                    str2 = str;
                    z2 = z;
                    length = i;
                    r3 = 0;
                    c2 = '=';
                    i4 = -1;
                }
                if (jO == Long.MIN_VALUE) {
                    j2 = Long.MIN_VALUE;
                    oomVar2 = oomVar;
                } else if (jO != -1) {
                    long j3 = j + (jO <= 9223372036854775L ? jO * 1000 : Long.MAX_VALUE);
                    if (j3 < j || j3 > 253402300799999L) {
                        oomVar2 = oomVar;
                        j2 = 253402300799999L;
                    } else {
                        oomVar2 = oomVar;
                        j2 = j3;
                    }
                } else {
                    oomVar2 = oomVar;
                    j2 = timeInMillis;
                }
                String str4 = oomVar2.no;
                if (str3 == null) {
                    str3 = str4;
                } else if (!o(str4, str3)) {
                    return null;
                }
                if (str4.length() != str3.length() && com.thinkup.core.common.no.m.o.mo.o.o().o(str3) == null) {
                    return null;
                }
                if (strSubstring2 == null || !strSubstring2.startsWith("/")) {
                    String strM0 = oomVar2.m0();
                    int iLastIndexOf = strM0.lastIndexOf(47);
                    if (iLastIndexOf == 0) {
                        strSubstring2 = "/";
                    } else {
                        strSubstring2 = strM0.substring(0, iLastIndexOf);
                    }
                }
                return new no(strN, strN2, j2, str3, strSubstring2, z4, z5, z6, z3);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long o(java.lang.String r13, int r14) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.m.no.o(java.lang.String, int):long");
    }

    private static int o(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    private static long o(String str) throws NumberFormatException {
        try {
            long j = Long.parseLong(str);
            if (j <= 0) {
                return Long.MIN_VALUE;
            }
            return j;
        } catch (NumberFormatException e) {
            if (str.matches("-?\\d+")) {
                return str.startsWith("-") ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            throw e;
        }
    }

    public static List<no> o(oom oomVar, ooo oooVar) throws NumberFormatException {
        List<String> listM = oooVar.m("Set-Cookie");
        int size = listM.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            no noVarO = o(System.currentTimeMillis(), oomVar, listM.get(i));
            if (noVarO != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(noVarO);
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.EMPTY_LIST;
    }
}
