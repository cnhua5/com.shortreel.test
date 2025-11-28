package p273oOo00oOo00;

import android.graphics.ColorSpace;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imageformat.ImageFormatChecker;
import com.facebook.imagepipeline.common.BytesRange;
import com.facebook.imageutils.BitmapUtil;
import com.facebook.imageutils.HeifExifUtil;
import com.facebook.imageutils.ImageMetaData;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.WebpUtil;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Pair;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;
import p215o0o0Oo0o0O.InterfaceC6390O0o0OO0o0O;
import p224o0oOOo0oOO.O0O0oO0O0o;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;

/* renamed from: oOo00ǦoOo00ႎǦ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0OOoO0OOo implements Closeable {

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static boolean f18201O0oo0O0oo0;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final InterfaceC6390O0o0OO0o0O f18202O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public ImageFormat f18203O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f18204O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f18205O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f18206O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f18207O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public int f18208O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public int f18209O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public BytesRange f18210O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public ColorSpace f18211O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public String f18212O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public boolean f18213O0oOoO0oOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final AbstractC6435oOooOoOooO f18214oOOoooOOoo;

    public O0OOoO0OOo(AbstractC6435oOooOoOooO abstractC6435oOooOoOooO) {
        this.f18203O00ooO00oo = ImageFormat.f8967oOoOoOoO;
        this.f18204O0O0oO0O0o = -1;
        this.f18205O0OOoO0OOo = 0;
        this.f18206O0Oo0O0Oo0 = -1;
        this.f18207O0OooO0Ooo = -1;
        this.f18208O0o00O0o00 = 1;
        this.f18209O0o0OO0o0O = -1;
        AbstractC6389O0OooO0Ooo.m17031oOooOoOooO(Boolean.valueOf(AbstractC6435oOooOoOooO.m17338OOOoOOOo(abstractC6435oOooOoOooO)));
        this.f18214oOOoooOOoo = abstractC6435oOooOoOooO.clone();
        this.f18202O000oO000o = null;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static void m18121O0Oo0O0Oo0(O0OOoO0OOo o0OOoO0OOo) {
        if (o0OOoO0OOo != null) {
            o0OOoO0OOo.close();
        }
    }

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public static boolean m18122OooOoOooOo(O0OOoO0OOo o0OOoO0OOo) {
        return o0OOoO0OOo.f18204O0O0oO0O0o >= 0 && o0OOoO0OOo.f18206O0Oo0O0Oo0 >= 0 && o0OOoO0OOo.f18207O0OooO0Ooo >= 0;
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public static boolean m18123OoooOooo(O0OOoO0OOo o0OOoO0OOo) {
        return o0OOoO0OOo != null && o0OOoO0OOo.m18140Oooo0Oooo0();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static O0OOoO0OOo m18124oOOoooOOoo(O0OOoO0OOo o0OOoO0OOo) {
        if (o0OOoO0OOo != null) {
            return o0OOoO0OOo.m18147oOooooOooo();
        }
        return null;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m18125O0OooO0Ooo(O0OOoO0OOo o0OOoO0OOo) {
        this.f18203O00ooO00oo = o0OOoO0OOo.m18131Oo0OOOo0OO();
        this.f18206O0Oo0O0Oo0 = o0OOoO0OOo.getWidth();
        this.f18207O0OooO0Ooo = o0OOoO0OOo.getHeight();
        this.f18204O0O0oO0O0o = o0OOoO0OOo.m18134OoO0OOoO0O();
        this.f18205O0OOoO0OOo = o0OOoO0OOo.m18129OOOoOOOo();
        this.f18208O0o00O0o00 = o0OOoO0OOo.m18135OoOO0OoOO0();
        this.f18209O0o0OO0o0O = o0OOoO0OOo.m18136OoOooOoOoo();
        this.f18210O0o0oO0o0o = o0OOoO0OOo.m18127O0oO0O0oO0();
        this.f18211O0oO0O0oO0 = o0OOoO0OOo.m18128O0ooO0oo();
        this.f18213O0oOoO0oOo = o0OOoO0OOo.m18138Ooo0OOoo0O();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public AbstractC6435oOooOoOooO m18126O0o00O0o00() {
        return AbstractC6435oOooOoOooO.m17336O0OooO0Ooo(this.f18214oOOoooOOoo);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public BytesRange m18127O0oO0O0oO0() {
        return this.f18210O0o0oO0o0o;
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public ColorSpace m18128O0ooO0oo() {
        m18141OoooOOoooO();
        return this.f18211O0oO0O0oO0;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public int m18129OOOoOOOo() {
        m18141OoooOOoooO();
        return this.f18205O0OOoO0OOo;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public String m18130Oo00oOo00o(int i) {
        AbstractC6435oOooOoOooO abstractC6435oOooOoOooOM18126O0o00O0o00 = m18126O0o00O0o00();
        if (abstractC6435oOooOoOooOM18126O0o00O0o00 == null) {
            return "";
        }
        int iMin = Math.min(m18136OoOooOoOoo(), i);
        byte[] bArr = new byte[iMin];
        try {
            PooledByteBuffer pooledByteBuffer = (PooledByteBuffer) abstractC6435oOooOoOooOM18126O0o00O0o00.m17344O0oO0O0oO0();
            if (pooledByteBuffer == null) {
                return "";
            }
            pooledByteBuffer.m7186OOo0OOo0(0, bArr, 0, iMin);
            abstractC6435oOooOoOooOM18126O0o00O0o00.close();
            StringBuilder sb = new StringBuilder(iMin * 2);
            for (int i2 = 0; i2 < iMin; i2++) {
                sb.append(String.format("%02X", Byte.valueOf(bArr[i2])));
            }
            return sb.toString();
        } finally {
            abstractC6435oOooOoOooOM18126O0o00O0o00.close();
        }
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public ImageFormat m18131Oo0OOOo0OO() {
        m18141OoooOOoooO();
        return this.f18203O00ooO00oo;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public InputStream m18132Oo0OoOo0Oo() {
        InterfaceC6390O0o0OO0o0O interfaceC6390O0o0OO0o0O = this.f18202O000oO000o;
        if (interfaceC6390O0o0OO0o0O != null) {
            return (InputStream) interfaceC6390O0o0OO0o0O.get();
        }
        AbstractC6435oOooOoOooO abstractC6435oOooOoOooOM17336O0OooO0Ooo = AbstractC6435oOooOoOooO.m17336O0OooO0Ooo(this.f18214oOOoooOOoo);
        if (abstractC6435oOooOoOooOM17336O0OooO0Ooo == null) {
            return null;
        }
        try {
            return new O0O0oO0O0o((PooledByteBuffer) abstractC6435oOooOoOooOM17336O0OooO0Ooo.m17344O0oO0O0oO0());
        } finally {
            AbstractC6435oOooOoOooO.m17337O0o00O0o00(abstractC6435oOooOoOooOM17336O0OooO0Ooo);
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public InputStream m18133Oo0oOOo0oO() {
        return (InputStream) AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(m18132Oo0OoOo0Oo());
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public int m18134OoO0OOoO0O() {
        m18141OoooOOoooO();
        return this.f18204O0O0oO0O0o;
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public int m18135OoOO0OoOO0() {
        return this.f18208O0o00O0o00;
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public int m18136OoOooOoOoo() {
        AbstractC6435oOooOoOooO abstractC6435oOooOoOooO = this.f18214oOOoooOOoo;
        return (abstractC6435oOooOoOooO == null || abstractC6435oOooOoOooO.m17344O0oO0O0oO0() == null) ? this.f18209O0o0OO0o0O : ((PooledByteBuffer) this.f18214oOOoooOOoo.m17344O0oO0O0oO0()).size();
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public String m18137Ooo00Ooo00() {
        return this.f18212O0oOOO0oOO;
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public boolean m18138Ooo0OOoo0O() {
        return this.f18213O0oOoO0oOo;
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public final void m18139Ooo0oOoo0o() {
        ImageFormat imageFormatM7512oOOoooOOoo = ImageFormatChecker.m7512oOOoooOOoo(m18132Oo0OoOo0Oo());
        this.f18203O00ooO00oo = imageFormatM7512oOOoooOOoo;
        Pair pairM18146o000o000 = DefaultImageFormats.m7509oOooooOooo(imageFormatM7512oOOoooOOoo) ? m18146o000o000() : m18143o0000o0000().getDimensions();
        if (imageFormatM7512oOOoooOOoo == DefaultImageFormats.JPEG && this.f18204O0O0oO0O0o == -1) {
            if (pairM18146o000o000 != null) {
                int iM7873oOooooOooo = JfifUtil.m7873oOooooOooo(m18132Oo0OoOo0Oo());
                this.f18205O0OOoO0OOo = iM7873oOooooOooo;
                this.f18204O0O0oO0O0o = JfifUtil.m7872oOooOoOooO(iM7873oOooooOooo);
                return;
            }
            return;
        }
        if (imageFormatM7512oOOoooOOoo == DefaultImageFormats.HEIF && this.f18204O0O0oO0O0o == -1) {
            int iM7868oOooOoOooO = HeifExifUtil.m7868oOooOoOooO(m18132Oo0OoOo0Oo());
            this.f18205O0OOoO0OOo = iM7868oOooOoOooO;
            this.f18204O0O0oO0O0o = JfifUtil.m7872oOooOoOooO(iM7868oOooOoOooO);
        } else if (this.f18204O0O0oO0O0o == -1) {
            this.f18204O0O0oO0O0o = 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0012  */
    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean m18140Oooo0Oooo0() {
        /*
            r1 = this;
            monitor-enter(r1)
            o0oo0ǅo0oo0࣪ǅ.oOooOęoOooOၑę r0 = r1.f18214oOOoooOOoo     // Catch: java.lang.Throwable -> L10
            boolean r0 = p229o0oo0o0oo0.AbstractC6435oOooOoOooO.m17338OOOoOOOo(r0)     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L12
            o0o0Oƾo0o0Oĉƾ.O0o0OŮO0o0OࢎŮ r0 = r1.f18202O000oO000o     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Le
            goto L12
        Le:
            r0 = 0
            goto L13
        L10:
            r0 = move-exception
            goto L15
        L12:
            r0 = 1
        L13:
            monitor-exit(r1)
            return r0
        L15:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p273oOo00oOo00.O0OOoO0OOo.m18140Oooo0Oooo0():boolean");
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public final void m18141OoooOOoooO() {
        if (this.f18206O0Oo0O0Oo0 < 0 || this.f18207O0OooO0Ooo < 0) {
            m18142OooooOoooo();
        }
    }

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public void m18142OooooOoooo() {
        if (!f18201O0oo0O0oo0) {
            m18139Ooo0oOoo0o();
        } else {
            if (this.f18213O0oOoO0oOo) {
                return;
            }
            m18139Ooo0oOoo0o();
            this.f18213O0oOoO0oOo = true;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC6435oOooOoOooO.m17337O0o00O0o00(this.f18214oOOoooOOoo);
    }

    public int getHeight() {
        m18141OoooOOoooO();
        return this.f18207O0OooO0Ooo;
    }

    public int getWidth() {
        m18141OoooOOoooO();
        return this.f18206O0Oo0O0Oo0;
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public final ImageMetaData m18143o0000o0000() throws Throwable {
        InputStream inputStreamM18132Oo0OoOo0Oo;
        try {
            inputStreamM18132Oo0OoOo0Oo = m18132Oo0OoOo0Oo();
            try {
                ImageMetaData imageMetaDataM7860oOOoooOOoo = BitmapUtil.m7860oOOoooOOoo(inputStreamM18132Oo0OoOo0Oo);
                this.f18211O0oO0O0oO0 = imageMetaDataM7860oOOoooOOoo.getColorSpace();
                Pair dimensions = imageMetaDataM7860oOOoooOOoo.getDimensions();
                if (dimensions != null) {
                    this.f18206O0Oo0O0Oo0 = ((Integer) dimensions.component1()).intValue();
                    this.f18207O0OooO0Ooo = ((Integer) dimensions.component2()).intValue();
                }
                if (inputStreamM18132Oo0OoOo0Oo != null) {
                    try {
                        inputStreamM18132Oo0OoOo0Oo.close();
                    } catch (IOException unused) {
                    }
                }
                return imageMetaDataM7860oOOoooOOoo;
            } catch (Throwable th) {
                th = th;
                if (inputStreamM18132Oo0OoOo0Oo != null) {
                    try {
                        inputStreamM18132Oo0OoOo0Oo.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamM18132Oo0OoOo0Oo = null;
        }
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public void m18144o000Oo000O(int i) {
        this.f18208O0o00O0o00 = i;
    }

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public void m18145o000oo000o(String str) {
        this.f18212O0oOOO0oOO = str;
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public final Pair m18146o000o000() throws IOException {
        InputStream inputStreamM18132Oo0OoOo0Oo = m18132Oo0OoOo0Oo();
        if (inputStreamM18132Oo0OoOo0Oo == null) {
            return null;
        }
        Pair pairM7888O00ooO00oo = WebpUtil.m7888O00ooO00oo(inputStreamM18132Oo0OoOo0Oo);
        if (pairM7888O00ooO00oo != null) {
            this.f18206O0Oo0O0Oo0 = ((Integer) pairM7888O00ooO00oo.component1()).intValue();
            this.f18207O0OooO0Ooo = ((Integer) pairM7888O00ooO00oo.component2()).intValue();
        }
        return pairM7888O00ooO00oo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public O0OOoO0OOo m18147oOooooOooo() {
        O0OOoO0OOo o0OOoO0OOo;
        InterfaceC6390O0o0OO0o0O interfaceC6390O0o0OO0o0O = this.f18202O000oO000o;
        if (interfaceC6390O0o0OO0o0O != null) {
            o0OOoO0OOo = new O0OOoO0OOo(interfaceC6390O0o0OO0o0O, this.f18209O0o0OO0o0O);
        } else {
            AbstractC6435oOooOoOooO abstractC6435oOooOoOooOM17336O0OooO0Ooo = AbstractC6435oOooOoOooO.m17336O0OooO0Ooo(this.f18214oOOoooOOoo);
            if (abstractC6435oOooOoOooOM17336O0OooO0Ooo == null) {
                o0OOoO0OOo = null;
            } else {
                try {
                    o0OOoO0OOo = new O0OOoO0OOo(abstractC6435oOooOoOooOM17336O0OooO0Ooo);
                } finally {
                    AbstractC6435oOooOoOooO.m17337O0o00O0o00(abstractC6435oOooOoOooOM17336O0OooO0Ooo);
                }
            }
        }
        if (o0OOoO0OOo != null) {
            o0OOoO0OOo.m18125O0OooO0Ooo(this);
        }
        return o0OOoO0OOo;
    }

    public O0OOoO0OOo(InterfaceC6390O0o0OO0o0O interfaceC6390O0o0OO0o0O) {
        this.f18203O00ooO00oo = ImageFormat.f8967oOoOoOoO;
        this.f18204O0O0oO0O0o = -1;
        this.f18205O0OOoO0OOo = 0;
        this.f18206O0Oo0O0Oo0 = -1;
        this.f18207O0OooO0Ooo = -1;
        this.f18208O0o00O0o00 = 1;
        this.f18209O0o0OO0o0O = -1;
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(interfaceC6390O0o0OO0o0O);
        this.f18214oOOoooOOoo = null;
        this.f18202O000oO000o = interfaceC6390O0o0OO0o0O;
    }

    public O0OOoO0OOo(InterfaceC6390O0o0OO0o0O interfaceC6390O0o0OO0o0O, int i) {
        this(interfaceC6390O0o0OO0o0O);
        this.f18209O0o0OO0o0O = i;
    }
}
