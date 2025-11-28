package p074OOOoOOOo;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;

/* renamed from: OOOoźOOOoօź.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class oOoOoOoO implements Closeable {

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final String[] f2112O0OooO0Ooo = new String[128];

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int[] f2113O000oO000o = new int[32];

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public String[] f2114O00ooO00oo = new String[32];

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int[] f2115O0O0oO0O0o = new int[32];

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f2116O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f2117O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f2118oOOoooOOoo;

    /* renamed from: OOOoźOOOoօź.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String[] f2119oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final Options f2120oOooooOooo;

        public oOooOoOooO(String[] strArr, Options options) {
            this.f2119oOooOoOooO = strArr;
            this.f2120oOooooOooo = options;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static oOooOoOooO m1569oOooOoOooO(String... strArr) {
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                Buffer buffer = new Buffer();
                for (int i = 0; i < strArr.length; i++) {
                    oOoOoOoO.m1565Ooo0oOoo0o(buffer, strArr[i]);
                    buffer.readByte();
                    byteStringArr[i] = buffer.readByteString();
                }
                return new oOooOoOooO((String[]) strArr.clone(), Options.of(byteStringArr));
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }
    }

    /* renamed from: OOOoźOOOoօź.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public enum EnumC1091oOooooOooo {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i = 0; i <= 31; i++) {
            f2112O0OooO0Ooo[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = f2112O0OooO0Ooo;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public static oOoOoOoO m1564Oo0oOOo0oO(BufferedSource bufferedSource) {
        return new O000oO000o(bufferedSource);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m1565Ooo0oOoo0o(okio.BufferedSink r7, java.lang.String r8) throws java.io.IOException {
        /*
            java.lang.String[] r0 = p074OOOoOOOo.oOoOoOoO.f2112O0OooO0Ooo
            r1 = 34
            r7.writeByte(r1)
            int r2 = r8.length()
            r3 = 0
            r4 = r3
        Ld:
            if (r3 >= r2) goto L36
            char r5 = r8.charAt(r3)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 >= r6) goto L1c
            r5 = r0[r5]
            if (r5 != 0) goto L29
            goto L33
        L1c:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L23
            java.lang.String r5 = "\\u2028"
            goto L29
        L23:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L33
            java.lang.String r5 = "\\u2029"
        L29:
            if (r4 >= r3) goto L2e
            r7.writeUtf8(r8, r4, r3)
        L2e:
            r7.writeUtf8(r5)
            int r4 = r3 + 1
        L33:
            int r3 = r3 + 1
            goto Ld
        L36:
            if (r4 >= r2) goto L3b
            r7.writeUtf8(r8, r4, r2)
        L3b:
            r7.writeByte(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p074OOOoOOOo.oOoOoOoO.m1565Ooo0oOoo0o(okio.BufferedSink, java.lang.String):void");
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public abstract void mo1535O0Oo0O0Oo0();

    /* renamed from: O0OooūO0Oooېū */
    public abstract void mo1536O0OooO0Ooo();

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public abstract void mo1537O0o00O0o00();

    /* renamed from: O0oO0űO0oO0ƙű */
    public abstract boolean mo1538O0oO0O0oO0();

    /* renamed from: O0ooŵO0ooॷŵ */
    public abstract boolean mo1539O0ooO0oo();

    /* renamed from: OOOoźOOOoօź */
    public abstract double mo1540OOOoOOOo();

    /* renamed from: Oo00oƀOo00oરƀ */
    public abstract int mo1541Oo00oOo00o();

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public abstract String mo1542Oo0OOOo0OO();

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public abstract String mo1543Oo0OoOo0Oo();

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public abstract EnumC1091oOooooOooo mo1544OoO0OOoO0O();

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public final void m1567OoOO0OoOO0(int i) {
        int i2 = this.f2118oOOoooOOoo;
        int[] iArr = this.f2113O000oO000o;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                throw new C1092oOooOoOooO("Nesting too deep at " + getPath());
            }
            this.f2113O000oO000o = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f2114O00ooO00oo;
            this.f2114O00ooO00oo = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f2115O0O0oO0O0o;
            this.f2115O0O0oO0O0o = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f2113O000oO000o;
        int i3 = this.f2118oOOoooOOoo;
        this.f2118oOOoooOOoo = i3 + 1;
        iArr3[i3] = i;
    }

    /* renamed from: OoOooƔOoOooғƔ */
    public abstract int mo1545OoOooOoOoo(oOooOoOooO oooooooooo);

    /* renamed from: Ooo00ƕOoo00ชƕ */
    public abstract void mo1546Ooo00Ooo00();

    /* renamed from: Ooo0OƗOoo0OઘƗ */
    public abstract void mo1547Ooo0OOoo0O();

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public final C1093oOooooOooo m1568OooOoOooOo(String str) throws C1093oOooooOooo {
        throw new C1093oOooooOooo(str + " at path " + getPath());
    }

    public final String getPath() {
        return oOOoooOOoo.m1563oOooOoOooO(this.f2118oOOoooOOoo, this.f2113O000oO000o, this.f2114O00ooO00oo, this.f2115O0O0oO0O0o);
    }

    /* renamed from: oOOooşoOOooವş */
    public abstract void mo1562oOOoooOOoo();
}
