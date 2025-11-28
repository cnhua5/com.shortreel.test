package com.facebook.imageutils;

import com.thinkup.expressad.foundation.o0.on;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.UShort;
import kotlin.collections.ArraysKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\tJ%\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\tJ#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u000bJ\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u000bJ\u0013\u0010\u001b\u001a\u00020\u0007*\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/facebook/imageutils/WebpUtil;", "", "<init>", "()V", "Ljava/io/InputStream;", "stream", "Lkotlin/Pair;", "", "O00ooťO00ooӂť", "(Ljava/io/InputStream;)Lkotlin/Pair;", "oOoooĚoOoooюĚ", "(Ljava/io/InputStream;)I", "O0O0oŦO0O0oࢼŦ", "O0OOoŨO0OOoચŨ", "O0Oo0ũO0Oo0ಒũ", "", "what", "", "with", "", "oOooOęoOooOၑę", "([BLjava/lang/String;)Z", on.mm, "oOoOŞoOoO๓Ş", "([B)Ljava/lang/String;", "oOOooşoOOooವş", "O0OooūO0Oooېū", "O000oŠO000o͗Š", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWebpUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebpUtil.kt\ncom/facebook/imageutils/WebpUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,182:1\n2632#2,3:183\n*S KotlinDebug\n*F\n+ 1 WebpUtil.kt\ncom/facebook/imageutils/WebpUtil\n*L\n144#1:183,3\n*E\n"})
/* loaded from: classes4.dex */
public final class WebpUtil {

    /* renamed from: oOooOęoOooOၑę */
    public static final WebpUtil f9322oOooOoOooO = new WebpUtil();

    private WebpUtil() {
    }

    /* renamed from: O00ooťO00ooӂť */
    public static final Pair m7888O00ooO00oo(InputStream stream) throws IOException {
        WebpUtil webpUtil;
        Pair pairM7891O0O0oO0O0o;
        Intrinsics.checkNotNullParameter(stream, "stream");
        byte[] bArr = new byte[4];
        try {
            try {
                stream.read(bArr);
                webpUtil = f9322oOooOoOooO;
            } catch (IOException e) {
                e.printStackTrace();
            }
            if (webpUtil.m7897oOooOoOooO(bArr, "RIFF")) {
                webpUtil.m7895oOOoooOOoo(stream);
                stream.read(bArr);
                if (webpUtil.m7897oOooOoOooO(bArr, "WEBP")) {
                    stream.read(bArr);
                    String strM7896oOoOoOoO = webpUtil.m7896oOoOoOoO(bArr);
                    int iHashCode = strM7896oOoOoOoO.hashCode();
                    if (iHashCode == 2640674) {
                        if (strM7896oOoOoOoO.equals("VP8 ")) {
                            pairM7891O0O0oO0O0o = webpUtil.m7891O0O0oO0O0o(stream);
                            stream.close();
                            return pairM7891O0O0oO0O0o;
                        }
                        stream.close();
                        return null;
                    }
                    if (iHashCode == 2640718) {
                        if (!strM7896oOoOoOoO.equals("VP8L")) {
                            stream.close();
                            return null;
                        }
                        pairM7891O0O0oO0O0o = webpUtil.m7892O0OOoO0OOo(stream);
                        stream.close();
                        return pairM7891O0O0oO0O0o;
                    }
                    if (iHashCode != 2640730 || !strM7896oOoOoOoO.equals("VP8X")) {
                        try {
                            stream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        return null;
                    }
                    pairM7891O0O0oO0O0o = webpUtil.m7893O0Oo0O0Oo0(stream);
                    try {
                        stream.close();
                        return pairM7891O0O0oO0O0o;
                    } catch (IOException e3) {
                        e3.printStackTrace();
                        return pairM7891O0O0oO0O0o;
                    }
                }
            }
            try {
                return null;
            } catch (IOException e4) {
                return null;
            }
        } finally {
            try {
                stream.close();
            } catch (IOException e42) {
                e42.printStackTrace();
            }
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static final int m7889oOooooOooo(InputStream stream) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        WebpUtil webpUtil = f9322oOooOoOooO;
        return (webpUtil.m7890O000oO000o(stream) << 8) | webpUtil.m7890O000oO000o(stream);
    }

    /* renamed from: O000oŠO000o͗Š */
    public final int m7890O000oO000o(InputStream inputStream) {
        return inputStream.read() & 255;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final Pair m7891O0O0oO0O0o(InputStream stream) throws IOException {
        stream.skip(7L);
        int iM7890O000oO000o = m7890O000oO000o(stream);
        int iM7890O000oO000o2 = m7890O000oO000o(stream);
        int iM7890O000oO000o3 = m7890O000oO000o(stream);
        if (iM7890O000oO000o == 157 && iM7890O000oO000o2 == 1 && iM7890O000oO000o3 == 42) {
            return new Pair(Integer.valueOf(m7889oOooooOooo(stream)), Integer.valueOf(m7889oOooooOooo(stream)));
        }
        return null;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final Pair m7892O0OOoO0OOo(InputStream stream) throws IOException {
        m7895oOOoooOOoo(stream);
        if (m7890O000oO000o(stream) != 47) {
            return null;
        }
        int i = stream.read() & 255;
        int i2 = stream.read();
        return new Pair(Integer.valueOf((i | ((i2 & 63) << 8)) + 1), Integer.valueOf((((stream.read() & 15) << 10) | ((stream.read() & 255) << 2) | ((i2 & 192) >> 6)) + 1));
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final Pair m7893O0Oo0O0Oo0(InputStream stream) throws IOException {
        stream.skip(8L);
        return new Pair(Integer.valueOf(m7894O0OooO0Ooo(stream) + 1), Integer.valueOf(m7894O0OooO0Ooo(stream) + 1));
    }

    /* renamed from: O0OooūO0Oooېū */
    public final int m7894O0OooO0Ooo(InputStream stream) {
        return (m7890O000oO000o(stream) << 16) | (m7890O000oO000o(stream) << 8) | m7890O000oO000o(stream);
    }

    /* renamed from: oOOooşoOOooವş */
    public final int m7895oOOoooOOoo(InputStream stream) {
        int iM7890O000oO000o = m7890O000oO000o(stream);
        int iM7890O000oO000o2 = m7890O000oO000o(stream);
        return (m7890O000oO000o(stream) << 24) | (m7890O000oO000o(stream) << 16) | (iM7890O000oO000o2 << 8) | iM7890O000oO000o;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final String m7896oOoOoOoO(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append((char) (UShort.m14281constructorimpl(b) & UShort.MAX_VALUE));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: oOooOęoOooOၑę */
    public final boolean m7897oOooOoOooO(byte[] what, String with) {
        if (what.length != with.length()) {
            return false;
        }
        Iterable indices = ArraysKt.getIndices(what);
        if ((indices instanceof Collection) && ((Collection) indices).isEmpty()) {
            return true;
        }
        Iterator it = indices.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            if (((byte) with.charAt(iNextInt)) != what[iNextInt]) {
                return false;
            }
        }
        return true;
    }
}
