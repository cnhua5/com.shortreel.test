package com.facebook.soloader;

import android.content.Context;
import com.facebook.soloader.AbstractC4681OoO0OoO0;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: com.facebook.soloader.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O0o00O0o00 extends AbstractC4681OoO0OoO0 {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final File f9339O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final String f9340O0O0oO0O0o;

    /* renamed from: com.facebook.soloader.O0o00ŬO0o00̹Ŭ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends AbstractC4681OoO0OoO0.oOoOoOoO implements Comparable {

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final ZipEntry f9341O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final int f9342O0O0oO0O0o;

        public oOooOoOooO(String str, ZipEntry zipEntry, int i) {
            super(str, String.valueOf(zipEntry.getCrc()));
            this.f9341O00ooO00oo = zipEntry;
            this.f9342O0O0oO0O0o = i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && oOooOoOooO.class == obj.getClass()) {
                oOooOoOooO oooooooooo = (oOooOoOooO) obj;
                if (this.f9341O00ooO00oo.equals(oooooooooo.f9341O00ooO00oo) && this.f9342O0O0oO0O0o == oooooooooo.f9342O0O0oO0O0o) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f9342O0O0oO0O0o * 31) + this.f9341O00ooO00oo.hashCode();
        }

        @Override // java.lang.Comparable
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(oOooOoOooO oooooooooo) {
            return this.f9367oOOoooOOoo.compareTo(oooooooooo.f9367oOOoooOOoo);
        }
    }

    /* renamed from: com.facebook.soloader.O0o00ŬO0o00̹Ŭ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C4670oOooooOooo extends AbstractC4681OoO0OoO0.O000oO000o {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final ZipFile f9343O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final AbstractC4681OoO0OoO0 f9344O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public oOooOoOooO[] f9346oOOoooOOoo;

        public C4670oOooooOooo(AbstractC4681OoO0OoO0 abstractC4681OoO0OoO0) {
            this.f9343O000oO000o = new ZipFile(O0o00O0o00.this.f9339O00ooO00oo);
            this.f9344O00ooO00oo = abstractC4681OoO0OoO0;
        }

        @Override // com.facebook.soloader.AbstractC4681OoO0OoO0.O000oO000o
        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public void mo7910O0Oo0O0Oo0(File file) throws IOException {
            byte[] bArr = new byte[32768];
            for (oOooOoOooO oooooooooo : mo7914O0o00O0o00()) {
                InputStream inputStream = this.f9343O000oO000o.getInputStream(oooooooooo.f9341O00ooO00oo);
                try {
                    AbstractC4681OoO0OoO0.oOOoooOOoo oooooooooo2 = new AbstractC4681OoO0OoO0.oOOoooOOoo(oooooooooo, inputStream);
                    inputStream = null;
                    try {
                        m7966oOooooOooo(oooooooooo2, bArr, file);
                        oooooooooo2.close();
                    } finally {
                    }
                } catch (Throwable th) {
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            }
        }

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public oOooOoOooO[] m7913O0OooO0Ooo() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            HashMap map = new HashMap();
            Pattern patternCompile = Pattern.compile(O0o00O0o00.this.f9340O0O0oO0O0o);
            String[] strArrM7997O0OooO0Ooo = SysUtil.m7997O0OooO0Ooo();
            Enumeration<? extends ZipEntry> enumerationEntries = this.f9343O000oO000o.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                Matcher matcher = patternCompile.matcher(zipEntryNextElement.getName());
                if (matcher.matches()) {
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    int iM7992O000oO000o = SysUtil.m7992O000oO000o(strArrM7997O0OooO0Ooo, strGroup);
                    if (iM7992O000oO000o >= 0) {
                        linkedHashSet.add(strGroup);
                        oOooOoOooO oooooooooo = (oOooOoOooO) map.get(strGroup2);
                        if (oooooooooo == null || iM7992O000oO000o < oooooooooo.f9342O0O0oO0O0o) {
                            map.put(strGroup2, new oOooOoOooO(strGroup2, zipEntryNextElement, iM7992O000oO000o));
                        }
                    }
                }
            }
            this.f9344O00ooO00oo.m7964O0oooO0ooo((String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]));
            oOooOoOooO[] ooooooooooArr = (oOooOoOooO[]) map.values().toArray(new oOooOoOooO[map.size()]);
            Arrays.sort(ooooooooooArr);
            return ooooooooooArr;
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public abstract oOooOoOooO[] mo7914O0o00O0o00();

        @Override // com.facebook.soloader.AbstractC4681OoO0OoO0.O000oO000o, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f9343O000oO000o.close();
        }

        @Override // com.facebook.soloader.AbstractC4681OoO0OoO0.O000oO000o
        /* renamed from: oOOooşoOOooವş */
        public final AbstractC4681OoO0OoO0.oOoOoOoO[] mo7911oOOoooOOoo() {
            return mo7914O0o00O0o00();
        }
    }

    public O0o00O0o00(Context context, String str, File file, String str2) {
        super(context, str);
        this.f9339O00ooO00oo = file;
        this.f9340O0O0oO0O0o = str2;
    }
}
