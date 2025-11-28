package p183o00Oo00O;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.google.common.base.O000oO000o;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p084OOoO0OOoO0.C1116oOooooOooo;
import p084OOoO0OOoO0.O0OOoO0OOo;
import p084OOoO0OOoO0.O0Oo0O0Oo0;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.O0ooO0oo;

/* renamed from: o00Oɒo00Oฝɒ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOooOoOooO extends O0OOoO0OOo {

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static final Pattern f16224O0oo0O0oo0 = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static final Pattern f16225O0ooO0oo = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final StringBuilder f16226O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final ArrayList f16227O0oOoO0oOo;

    public oOooOoOooO() {
        super("SubripDecoder");
        this.f16226O0oOOO0oOO = new StringBuilder();
        this.f16227O0oOoO0oOo = new ArrayList();
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    private Charset m16164Oo0OoOo0Oo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        Charset charsetM17521OoooOOoooO = c6454Oo0oOOo0oO.m17521OoooOOoooO();
        return charsetM17521OoooOOoooO != null ? charsetM17521OoooOOoooO : O000oO000o.f12351oOoOoOoO;
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public static float m16165Oo0o0Oo0o0(int i) {
        if (i == 0) {
            return 0.08f;
        }
        if (i == 1) {
            return 0.5f;
        }
        if (i == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public static long m16166Oo0oOOo0oO(Matcher matcher, int i) {
        String strGroup = matcher.group(i + 1);
        long j = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(i + 2))) * 60000) + (Long.parseLong((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(i + 3))) * 1000);
        String strGroup2 = matcher.group(i + 4);
        if (strGroup2 != null) {
            j += Long.parseLong(strGroup2);
        }
        return j * 1000;
    }

    @Override // p084OOoO0OOoO0.O0OOoO0OOo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public O0Oo0O0Oo0 mo1757OOoOOOoO(byte[] bArr, int i, boolean z) throws NumberFormatException {
        String str;
        ArrayList arrayList = new ArrayList();
        O0ooO0oo o0ooO0oo = new O0ooO0oo();
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(bArr, i);
        Charset charsetM16164Oo0OoOo0Oo = m16164Oo0OoOo0Oo(c6454Oo0oOOo0oO);
        while (true) {
            String strM17501OOOoOOOo = c6454Oo0oOOo0oO.m17501OOOoOOOo(charsetM16164Oo0OoOo0Oo);
            int i2 = 0;
            if (strM17501OOOoOOOo == null) {
                break;
            }
            if (strM17501OOOoOOOo.length() != 0) {
                try {
                    Integer.parseInt(strM17501OOOoOOOo);
                    String strM17501OOOoOOOo2 = c6454Oo0oOOo0oO.m17501OOOoOOOo(charsetM16164Oo0OoOo0Oo);
                    if (strM17501OOOoOOOo2 == null) {
                        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("SubripDecoder", "Unexpected end");
                        break;
                    }
                    Matcher matcher = f16224O0oo0O0oo0.matcher(strM17501OOOoOOOo2);
                    if (matcher.matches()) {
                        o0ooO0oo.m17418oOooOoOooO(m16166Oo0oOOo0oO(matcher, 1));
                        o0ooO0oo.m17418oOooOoOooO(m16166Oo0oOOo0oO(matcher, 6));
                        this.f16226O0oOOO0oOO.setLength(0);
                        this.f16227O0oOoO0oOo.clear();
                        for (String strM17501OOOoOOOo3 = c6454Oo0oOOo0oO.m17501OOOoOOOo(charsetM16164Oo0OoOo0Oo); !TextUtils.isEmpty(strM17501OOOoOOOo3); strM17501OOOoOOOo3 = c6454Oo0oOOo0oO.m17501OOOoOOOo(charsetM16164Oo0OoOo0Oo)) {
                            if (this.f16226O0oOOO0oOO.length() > 0) {
                                this.f16226O0oOOO0oOO.append("<br>");
                            }
                            this.f16226O0oOOO0oOO.append(m16168OoO0OoO0(strM17501OOOoOOOo3, this.f16227O0oOoO0oOo));
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.f16226O0oOOO0oOO.toString());
                        while (true) {
                            if (i2 >= this.f16227O0oOoO0oOo.size()) {
                                str = null;
                                break;
                            }
                            str = (String) this.f16227O0oOoO0oOo.get(i2);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            }
                            i2++;
                        }
                        arrayList.add(m16167Oo0OOOo0OO(spannedFromHtml, str));
                        arrayList.add(C1116oOooooOooo.f2290OOo0OOo0);
                    } else {
                        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("SubripDecoder", "Skipping invalid timing: " + strM17501OOOoOOOo2);
                    }
                } catch (NumberFormatException unused) {
                    AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("SubripDecoder", "Skipping invalid index: " + strM17501OOOoOOOo);
                }
            }
        }
        return new C6168oOooooOooo((C1116oOooooOooo[]) arrayList.toArray(new C1116oOooooOooo[0]), o0ooO0oo.m17416oOOoooOOoo());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b6  */
    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p084OOoO0OOoO0.C1116oOooooOooo m16167Oo0OOOo0OO(android.text.Spanned r14, java.lang.String r15) {
        /*
            r13 = this;
            OOoO0ɊOOoO0ͼɊ.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ r0 = new OOoO0ɊOOoO0ͼɊ.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ
            r0.<init>()
            OOoO0ɊOOoO0ͼɊ.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ r14 = r0.m1797O0oOOO0oOO(r14)
            if (r15 != 0) goto L10
            OOoO0ɊOOoO0ͼɊ.oOoooĚoOoooюĚ r14 = r14.m1804oOooOoOooO()
            return r14
        L10:
            int r0 = r15.hashCode()
            r1 = 2
            r2 = 1
            java.lang.String r3 = "{\\an1}"
            java.lang.String r4 = "{\\an2}"
            java.lang.String r5 = "{\\an3}"
            java.lang.String r6 = "{\\an4}"
            java.lang.String r7 = "{\\an5}"
            java.lang.String r8 = "{\\an6}"
            java.lang.String r9 = "{\\an7}"
            java.lang.String r10 = "{\\an8}"
            java.lang.String r11 = "{\\an9}"
            r12 = 0
            switch(r0) {
                case -685620710: goto L62;
                case -685620679: goto L5d;
                case -685620648: goto L53;
                case -685620617: goto L4c;
                case -685620586: goto L47;
                case -685620555: goto L40;
                case -685620524: goto L39;
                case -685620493: goto L34;
                case -685620462: goto L2d;
                default: goto L2c;
            }
        L2c:
            goto L6c
        L2d:
            boolean r0 = r15.equals(r11)
            if (r0 == 0) goto L6c
            goto L59
        L34:
            boolean r0 = r15.equals(r10)
            goto L6c
        L39:
            boolean r0 = r15.equals(r9)
            if (r0 == 0) goto L6c
            goto L68
        L40:
            boolean r0 = r15.equals(r8)
            if (r0 == 0) goto L6c
            goto L59
        L47:
            boolean r0 = r15.equals(r7)
            goto L6c
        L4c:
            boolean r0 = r15.equals(r6)
            if (r0 == 0) goto L6c
            goto L68
        L53:
            boolean r0 = r15.equals(r5)
            if (r0 == 0) goto L6c
        L59:
            r14.m1794O0o0OO0o0O(r1)
            goto L6f
        L5d:
            boolean r0 = r15.equals(r4)
            goto L6c
        L62:
            boolean r0 = r15.equals(r3)
            if (r0 == 0) goto L6c
        L68:
            r14.m1794O0o0OO0o0O(r12)
            goto L6f
        L6c:
            r14.m1794O0o0OO0o0O(r2)
        L6f:
            int r0 = r15.hashCode()
            switch(r0) {
                case -685620710: goto Lac;
                case -685620679: goto La5;
                case -685620648: goto L9e;
                case -685620617: goto L99;
                case -685620586: goto L94;
                case -685620555: goto L8f;
                case -685620524: goto L85;
                case -685620493: goto L7e;
                case -685620462: goto L77;
                default: goto L76;
            }
        L76:
            goto Lb6
        L77:
            boolean r15 = r15.equals(r11)
            if (r15 == 0) goto Lb6
            goto L8b
        L7e:
            boolean r15 = r15.equals(r10)
            if (r15 == 0) goto Lb6
            goto L8b
        L85:
            boolean r15 = r15.equals(r9)
            if (r15 == 0) goto Lb6
        L8b:
            r14.m1791O0Oo0O0Oo0(r12)
            goto Lb9
        L8f:
            boolean r15 = r15.equals(r8)
            goto Lb6
        L94:
            boolean r15 = r15.equals(r7)
            goto Lb6
        L99:
            boolean r15 = r15.equals(r6)
            goto Lb6
        L9e:
            boolean r15 = r15.equals(r5)
            if (r15 == 0) goto Lb6
            goto Lb2
        La5:
            boolean r15 = r15.equals(r4)
            if (r15 == 0) goto Lb6
            goto Lb2
        Lac:
            boolean r15 = r15.equals(r3)
            if (r15 == 0) goto Lb6
        Lb2:
            r14.m1791O0Oo0O0Oo0(r1)
            goto Lb9
        Lb6:
            r14.m1791O0Oo0O0Oo0(r2)
        Lb9:
            int r15 = r14.m1802oOOoooOOoo()
            float r15 = m16165Oo0o0Oo0o0(r15)
            OOoO0ɊOOoO0ͼɊ.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ r15 = r14.m1793O0o00O0o00(r15)
            int r14 = r14.m1803oOoOoOoO()
            float r14 = m16165Oo0o0Oo0o0(r14)
            OOoO0ɊOOoO0ͼɊ.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ r14 = r15.m1790O0OOoO0OOo(r14, r12)
            OOoO0ɊOOoO0ͼɊ.oOoooĚoOoooюĚ r14 = r14.m1804oOooOoOooO()
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: p183o00Oo00O.oOooOoOooO.m16167Oo0OOOo0OO(android.text.Spanned, java.lang.String):OOoO0ɊOOoO0ͼɊ.oOoooĚoOoooюĚ");
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public final String m16168OoO0OoO0(String str, ArrayList arrayList) {
        String strTrim = str.trim();
        StringBuilder sb = new StringBuilder(strTrim);
        Matcher matcher = f16225O0ooO0oo.matcher(strTrim);
        int i = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i;
            int length = strGroup.length();
            sb.replace(iStart, iStart + length, "");
            i += length;
        }
        return sb.toString();
    }
}
