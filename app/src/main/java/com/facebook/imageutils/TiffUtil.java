package com.facebook.imageutils;

import com.ss.ttm.player.MediaPlayer;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0014\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/facebook/imageutils/TiffUtil;", "", "<init>", "()V", "", "orientation", "oOooOęoOooOၑę", "(I)I", "Ljava/io/InputStream;", "stream", "length", "oOOooşoOOooವş", "(Ljava/io/InputStream;I)I", "Lcom/facebook/imageutils/TiffUtil$oOooOęoOooOၑę;", "tiffHeader", "O000oŠO000o͗Š", "(Ljava/io/InputStream;ILcom/facebook/imageutils/TiffUtil$oOooOęoOooOၑę;)I", "", "isLittleEndian", "tagToFind", "oOoOŞoOoO๓Ş", "(Ljava/io/InputStream;IZI)I", "oOoooĚoOoooюĚ", "(Ljava/io/InputStream;IZ)I", "Ljava/lang/Class;", "Ljava/lang/Class;", "TAG", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class TiffUtil {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final TiffUtil f9317oOooOoOooO = new TiffUtil();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public static final Class TAG = TiffUtil.class;

    /* renamed from: com.facebook.imageutils.TiffUtil$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public int f9319oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean f9320oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f9321oOooooOooo;

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final void m7882O000oO000o(int i) {
            this.f9319oOoOoOoO = i;
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final void m7883O00ooO00oo(boolean z) {
            this.f9320oOooOoOooO = z;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final void m7884oOOoooOOoo(int i) {
            this.f9321oOooooOooo = i;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final boolean m7885oOoOoOoO() {
            return this.f9320oOooOoOooO;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int m7886oOooOoOooO() {
            return this.f9321oOooooOooo;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int m7887oOooooOooo() {
            return this.f9319oOoOoOoO;
        }
    }

    private TiffUtil() {
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final int m7877oOOoooOOoo(InputStream stream, int length) throws IOException {
        Intrinsics.checkNotNullParameter(stream, "stream");
        oOooOoOooO oooooooooo = new oOooOoOooO();
        TiffUtil tiffUtil = f9317oOooOoOooO;
        int iM7879O000oO000o = tiffUtil.m7879O000oO000o(stream, length, oooooooooo);
        int iM7887oOooooOooo = oooooooooo.m7887oOooooOooo() - 8;
        if (iM7879O000oO000o == 0 || iM7887oOooooOooo > iM7879O000oO000o) {
            return 0;
        }
        stream.skip(iM7887oOooooOooo);
        return tiffUtil.m7881oOooooOooo(stream, tiffUtil.m7880oOoOoOoO(stream, iM7879O000oO000o - iM7887oOooooOooo, oooooooooo.m7885oOoOoOoO(), MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_RES_FINSIH_TIME), oooooooooo.m7885oOoOoOoO());
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final int m7878oOooOoOooO(int orientation) {
        if (orientation == 0 || orientation == 1) {
            return 0;
        }
        if (orientation == 3) {
            return 180;
        }
        if (orientation != 6) {
            return orientation != 8 ? 0 : 270;
        }
        return 90;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int m7879O000oO000o(InputStream stream, int length, oOooOoOooO tiffHeader) {
        if (length <= 8) {
            return 0;
        }
        tiffHeader.m7884oOOoooOOoo(StreamProcessor.m7876oOooOoOooO(stream, 4, false));
        if (tiffHeader.m7886oOooOoOooO() != 1229531648 && tiffHeader.m7886oOooOoOooO() != 1296891946) {
            p222o0oO0o0oO0.oOooOoOooO.m17246oOOoooOOoo(TAG, "Invalid TIFF header");
            return 0;
        }
        tiffHeader.m7883O00ooO00oo(tiffHeader.m7886oOooOoOooO() == 1229531648);
        tiffHeader.m7882O000oO000o(StreamProcessor.m7876oOooOoOooO(stream, 4, tiffHeader.m7885oOoOoOoO()));
        int i = length - 8;
        if (tiffHeader.m7887oOooooOooo() >= 8 && tiffHeader.m7887oOooooOooo() - 8 <= i) {
            return i;
        }
        p222o0oO0o0oO0.oOooOoOooO.m17246oOOoooOOoo(TAG, "Invalid offset");
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        return 0;
     */
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m7880oOoOoOoO(java.io.InputStream r7, int r8, boolean r9, int r10) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 14
            r1 = 0
            if (r8 >= r0) goto L6
            return r1
        L6:
            r0 = 2
            int r2 = com.facebook.imageutils.StreamProcessor.m7876oOooOoOooO(r7, r0, r9)
            int r8 = r8 + (-2)
        Ld:
            int r3 = r2 + (-1)
            if (r2 <= 0) goto L27
            r2 = 12
            if (r8 < r2) goto L27
            int r2 = com.facebook.imageutils.StreamProcessor.m7876oOooOoOooO(r7, r0, r9)
            int r4 = r8 + (-2)
            if (r2 != r10) goto L1e
            return r4
        L1e:
            r4 = 10
            r7.skip(r4)
            int r8 = r8 + (-12)
            r2 = r3
            goto Ld
        L27:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imageutils.TiffUtil.m7880oOoOoOoO(java.io.InputStream, int, boolean, int):int");
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int m7881oOooooOooo(InputStream stream, int length, boolean isLittleEndian) {
        if (length >= 10 && StreamProcessor.m7876oOooOoOooO(stream, 2, isLittleEndian) == 3 && StreamProcessor.m7876oOooOoOooO(stream, 4, isLittleEndian) == 1) {
            return StreamProcessor.m7876oOooOoOooO(stream, 2, isLittleEndian);
        }
        return 0;
    }
}
