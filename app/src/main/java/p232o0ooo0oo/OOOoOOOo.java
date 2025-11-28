package p232o0ooo0oo;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.List;
import p184o00Oo00O.C6181oOoOoOoO;

/* renamed from: o0ooɜo0ooșɜ.OOOoźOOOoօź, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class OOOoOOOo {
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static void m17420O000oO000o(MediaFormat mediaFormat, List list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer("csd-" + i, ByteBuffer.wrap((byte[]) list.get(i)));
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m17421oOOoooOOoo(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m17422oOoOoOoO(MediaFormat mediaFormat, String str, float f) {
        if (f != -1.0f) {
            mediaFormat.setFloat(str, f);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m17423oOooOoOooO(MediaFormat mediaFormat, String str, byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m17424oOooooOooo(MediaFormat mediaFormat, C6181oOoOoOoO c6181oOoOoOoO) {
        if (c6181oOoOoOoO != null) {
            m17421oOOoooOOoo(mediaFormat, "color-transfer", c6181oOoOoOoO.f16372O00ooO00oo);
            m17421oOOoooOOoo(mediaFormat, "color-standard", c6181oOoOoOoO.f16375oOOoooOOoo);
            m17421oOOoooOOoo(mediaFormat, "color-range", c6181oOoOoOoO.f16371O000oO000o);
            m17423oOooOoOooO(mediaFormat, "hdr-static-info", c6181oOoOoOoO.f16373O0O0oO0O0o);
        }
    }
}
