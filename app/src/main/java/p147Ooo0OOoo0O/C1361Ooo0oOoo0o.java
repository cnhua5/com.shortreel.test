package p147Ooo0OOoo0O;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaDataSource;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo;
import p118Oo0oOOo0oO.O0O0oO0O0o;
import p127OoO0oOoO0o.OOo0OOo0;

/* renamed from: Ooo0OƗOoo0OઘƗ.Ooo0oƘOoo0oฑƘ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1361Ooo0oOoo0o implements InterfaceC1193O0OooO0Ooo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O00ooO00oo f4334oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O000oO000o f4335oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final p126OoO0OOoO0O.oOOoooOOoo f4336oOooooOooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final p118Oo0oOOo0oO.O0O0oO0O0o f4333oOOoooOOoo = p118Oo0oOOo0oO.O0O0oO0O0o.m2622oOooOoOooO("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new C1362oOooOoOooO());

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final p118Oo0oOOo0oO.O0O0oO0O0o f4330O000oO000o = p118Oo0oOOo0oO.O0O0oO0O0o.m2622oOooOoOooO("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new C1363oOooooOooo());

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final O00ooO00oo f4331O00ooO00oo = new O00ooO00oo();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final List f4332O0O0oO0O0o = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));

    /* renamed from: Ooo0OƗOoo0OઘƗ.Ooo0oƘOoo0oฑƘ$O000oŠO000o͗Š, reason: invalid class name */
    public interface O000oO000o {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void mo3659oOooOoOooO(MediaExtractor mediaExtractor, Object obj);

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        void mo3660oOooooOooo(MediaMetadataRetriever mediaMetadataRetriever, Object obj);
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.Ooo0oƘOoo0oฑƘ$O00ooťO00ooӂť, reason: invalid class name */
    public static class O00ooO00oo {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public MediaMetadataRetriever m3661oOooOoOooO() {
            return new MediaMetadataRetriever();
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.Ooo0oƘOoo0oฑƘ$O0O0oŦO0O0oࢼŦ, reason: invalid class name */
    public static final class O0O0oO0O0o implements O000oO000o {
        @Override // p147Ooo0OOoo0O.C1361Ooo0oOoo0o.O000oO000o
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo3660oOooooOooo(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) throws IllegalArgumentException {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }

        @Override // p147Ooo0OOoo0O.C1361Ooo0oOoo0o.O000oO000o
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo3659oOooOoOooO(MediaExtractor mediaExtractor, ParcelFileDescriptor parcelFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.Ooo0oƘOoo0oฑƘ$O0OOoŨO0OOoચŨ, reason: invalid class name */
    public static final class O0OOoO0OOo extends RuntimeException {
        private static final long serialVersionUID = -2556382523004027815L;

        public O0OOoO0OOo() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.Ooo0oƘOoo0oฑƘ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements O000oO000o {
        public oOoOoOoO() {
        }

        @Override // p147Ooo0OOoo0O.C1361Ooo0oOoo0o.O000oO000o
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo3660oOooooOooo(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) throws IllegalArgumentException {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        @Override // p147Ooo0OOoo0O.C1361Ooo0oOoo0o.O000oO000o
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo3659oOooOoOooO(MediaExtractor mediaExtractor, AssetFileDescriptor assetFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        public /* synthetic */ oOoOoOoO(C1362oOooOoOooO c1362oOooOoOooO) {
            this();
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.Ooo0oƘOoo0oฑƘ$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class C1362oOooOoOooO implements O0O0oO0O0o.InterfaceC1192oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final ByteBuffer f4339oOooOoOooO = ByteBuffer.allocate(8);

        @Override // p118Oo0oOOo0oO.O0O0oO0O0o.InterfaceC1192oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo2627oOooOoOooO(byte[] bArr, Long l, MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f4339oOooOoOooO) {
                this.f4339oOooOoOooO.position(0);
                messageDigest.update(this.f4339oOooOoOooO.putLong(l.longValue()).array());
            }
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.Ooo0oƘOoo0oฑƘ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C1363oOooooOooo implements O0O0oO0O0o.InterfaceC1192oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final ByteBuffer f4340oOooOoOooO = ByteBuffer.allocate(4);

        @Override // p118Oo0oOOo0oO.O0O0oO0O0o.InterfaceC1192oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo2627oOooOoOooO(byte[] bArr, Integer num, MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f4340oOooOoOooO) {
                this.f4340oOooOoOooO.position(0);
                messageDigest.update(this.f4340oOooOoOooO.putInt(num.intValue()).array());
            }
        }
    }

    public C1361Ooo0oOoo0o(p126OoO0OOoO0O.oOOoooOOoo oooooooooo, O000oO000o o000oO000o) {
        this(oooooooooo, o000oO000o, f4331O00ooO00oo);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static Bitmap m3648O000oO000o(MediaMetadataRetriever mediaMetadataRetriever, Bitmap bitmap) {
        if (m3652O0OooO0Ooo()) {
            try {
                if (m3651O0Oo0O0Oo0(mediaMetadataRetriever)) {
                    if (Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) != 180) {
                        return bitmap;
                    }
                    if (Log.isLoggable("VideoDecoder", 3)) {
                        Log.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                    }
                    Matrix matrix = new Matrix();
                    matrix.postRotate(180.0f, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
                    return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                }
            } catch (NumberFormatException unused) {
                if (!Log.isLoggable("VideoDecoder", 3)) {
                    return bitmap;
                }
                Log.d("VideoDecoder", "Exception trying to extract HDR transfer function or rotation");
                return bitmap;
            }
        }
        return bitmap;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static Bitmap m3649O0O0oO0O0o(MediaMetadataRetriever mediaMetadataRetriever, long j, int i) {
        return mediaMetadataRetriever.getFrameAtTime(j, i);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static Bitmap m3650O0OOoO0OOo(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, AbstractC1340O0o0OO0o0O abstractC1340O0o0OO0o0O) {
        try {
            int i4 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i5 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i6 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i6 == 90 || i6 == 270) {
                i5 = i4;
                i4 = i5;
            }
            float fMo3542oOooooOooo = abstractC1340O0o0OO0o0O.mo3542oOooooOooo(i4, i5, i2, i3);
            return mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(i4 * fMo3542oOooooOooo), Math.round(fMo3542oOooooOooo * i5));
        } catch (Throwable th) {
            if (!Log.isLoggable("VideoDecoder", 3)) {
                return null;
            }
            Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th);
            return null;
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static boolean m3651O0Oo0O0Oo0(MediaMetadataRetriever mediaMetadataRetriever) throws NumberFormatException {
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(36);
        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(35);
        int i = Integer.parseInt(strExtractMetadata);
        return (i == 7 || i == 6) && Integer.parseInt(strExtractMetadata2) == 6;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static boolean m3652O0OooO0Ooo() {
        if (Build.MODEL.startsWith("Pixel") && Build.VERSION.SDK_INT == 33) {
            return m3653O0o00O0o00();
        }
        int i = Build.VERSION.SDK_INT;
        return i >= 30 && i < 33;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static boolean m3653O0o00O0o00() {
        Iterator it = f4332O0O0oO0O0o.iterator();
        while (it.hasNext()) {
            if (Build.ID.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static InterfaceC1193O0OooO0Ooo m3654O0o0oO0o0o(p126OoO0OOoO0O.oOOoooOOoo oooooooooo) {
        return new C1361Ooo0oOoo0o(oooooooooo, new O0O0oO0O0o());
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static InterfaceC1193O0OooO0Ooo m3655oOOoooOOoo(p126OoO0OOoO0O.oOOoooOOoo oooooooooo) {
        return new C1361Ooo0oOoo0o(oooooooooo, new oOOoooOOoo());
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static InterfaceC1193O0OooO0Ooo m3656oOoOoOoO(p126OoO0OOoO0O.oOOoooOOoo oooooooooo) {
        return new C1361Ooo0oOoo0o(oooooooooo, new oOoOoOoO(null));
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Bitmap m3657O00ooO00oo(Object obj, MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, AbstractC1340O0o0OO0o0O abstractC1340O0o0OO0o0O) {
        if (m3658O0o0OO0o0O(obj, mediaMetadataRetriever)) {
            throw new IllegalStateException("Cannot decode VP8 video on CrOS.");
        }
        Bitmap bitmapM3650O0OOoO0OOo = (Build.VERSION.SDK_INT < 27 || i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || abstractC1340O0o0OO0o0O == AbstractC1340O0o0OO0o0O.f4257O00ooO00oo) ? null : m3650O0OOoO0OOo(mediaMetadataRetriever, j, i, i2, i3, abstractC1340O0o0OO0o0O);
        if (bitmapM3650O0OOoO0OOo == null) {
            bitmapM3650O0OOoO0OOo = m3649O0O0oO0O0o(mediaMetadataRetriever, j, i);
        }
        Bitmap bitmapM3648O000oO000o = m3648O000oO000o(mediaMetadataRetriever, bitmapM3650O0OOoO0OOo);
        if (bitmapM3648O000oO000o != null) {
            return bitmapM3648O000oO000o;
        }
        throw new O0OOoO0OOo();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final boolean m3658O0o0OO0o0O(Object obj, MediaMetadataRetriever mediaMetadataRetriever) {
        String str = Build.DEVICE;
        if (str == null || !str.matches(".+_cheets|cheets_.+")) {
            return false;
        }
        MediaExtractor mediaExtractor = null;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (!"video/webm".equals(mediaMetadataRetriever.extractMetadata(12))) {
            return false;
        }
        MediaExtractor mediaExtractor2 = new MediaExtractor();
        try {
            this.f4335oOooOoOooO.mo3659oOooOoOooO(mediaExtractor2, obj);
            int trackCount = mediaExtractor2.getTrackCount();
            for (int i = 0; i < trackCount; i++) {
                if ("video/x-vnd.on2.vp8".equals(mediaExtractor2.getTrackFormat(i).getString("mime"))) {
                    mediaExtractor2.release();
                    return true;
                }
            }
            mediaExtractor2.release();
        } catch (Throwable th2) {
            th = th2;
            mediaExtractor = mediaExtractor2;
            try {
                if (Log.isLoggable("VideoDecoder", 3)) {
                    Log.d("VideoDecoder", "Exception trying to extract track info for a webm video on CrOS.", th);
                }
                return false;
            } finally {
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                }
            }
        }
        return false;
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
    /* renamed from: oOooOęoOooOၑę */
    public OOo0OOo0 mo2633oOooOoOooO(Object obj, int i, int i2, p118Oo0oOOo0oO.O0OOoO0OOo o0OOoO0OOo) throws Exception {
        long jLongValue = ((Long) o0OOoO0OOo.m2631oOoOoOoO(f4333oOOoooOOoo)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + jLongValue);
        }
        Integer num = (Integer) o0OOoO0OOo.m2631oOoOoOoO(f4330O000oO000o);
        if (num == null) {
            num = 2;
        }
        AbstractC1340O0o0OO0o0O abstractC1340O0o0OO0o0O = (AbstractC1340O0o0OO0o0O) o0OOoO0OOo.m2631oOoOoOoO(AbstractC1340O0o0OO0o0O.f4259O0OOoO0OOo);
        if (abstractC1340O0o0OO0o0O == null) {
            abstractC1340O0o0OO0o0O = AbstractC1340O0o0OO0o0O.f4258O0O0oO0O0o;
        }
        AbstractC1340O0o0OO0o0O abstractC1340O0o0OO0o0O2 = abstractC1340O0o0OO0o0O;
        MediaMetadataRetriever mediaMetadataRetrieverM3661oOooOoOooO = this.f4334oOoOoOoO.m3661oOooOoOooO();
        try {
            this.f4335oOooOoOooO.mo3660oOooooOooo(mediaMetadataRetrieverM3661oOooOoOooO, obj);
        } catch (Throwable th) {
            th = th;
        }
        try {
            Bitmap bitmapM3657O00ooO00oo = m3657O00ooO00oo(obj, mediaMetadataRetrieverM3661oOooOoOooO, jLongValue, num.intValue(), i, i2, abstractC1340O0o0OO0o0O2);
            if (Build.VERSION.SDK_INT >= 29) {
                androidx.camera.camera2.impl.O0OOoO0OOo.m4254oOooOoOooO(mediaMetadataRetrieverM3661oOooOoOooO);
            } else {
                mediaMetadataRetrieverM3661oOooOoOooO.release();
            }
            return p147Ooo0OOoo0O.O00ooO00oo.m3534oOoOoOoO(bitmapM3657O00ooO00oo, this.f4336oOooooOooo);
        } catch (Throwable th2) {
            th = th2;
            Throwable th3 = th;
            if (Build.VERSION.SDK_INT >= 29) {
                androidx.camera.camera2.impl.O0OOoO0OOo.m4254oOooOoOooO(mediaMetadataRetrieverM3661oOooOoOooO);
                throw th3;
            }
            mediaMetadataRetrieverM3661oOooOoOooO.release();
            throw th3;
        }
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo2634oOooooOooo(Object obj, p118Oo0oOOo0oO.O0OOoO0OOo o0OOoO0OOo) {
        return true;
    }

    public C1361Ooo0oOoo0o(p126OoO0OOoO0O.oOOoooOOoo oooooooooo, O000oO000o o000oO000o, O00ooO00oo o00ooO00oo) {
        this.f4336oOooooOooo = oooooooooo;
        this.f4335oOooOoOooO = o000oO000o;
        this.f4334oOoOoOoO = o00ooO00oo;
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.Ooo0oƘOoo0oฑƘ$oOOooşoOOooವş, reason: invalid class name */
    public static final class oOOoooOOoo implements O000oO000o {
        @Override // p147Ooo0OOoo0O.C1361Ooo0oOoo0o.O000oO000o
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo3660oOooooOooo(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) throws IllegalArgumentException {
            mediaMetadataRetriever.setDataSource(m3666oOoOoOoO(byteBuffer));
        }

        @Override // p147Ooo0OOoo0O.C1361Ooo0oOoo0o.O000oO000o
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo3659oOooOoOooO(MediaExtractor mediaExtractor, ByteBuffer byteBuffer) throws IOException {
            mediaExtractor.setDataSource(m3666oOoOoOoO(byteBuffer));
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final MediaDataSource m3666oOoOoOoO(ByteBuffer byteBuffer) {
            return new oOooOoOooO(byteBuffer);
        }

        /* renamed from: Ooo0OƗOoo0OઘƗ.Ooo0oƘOoo0oฑƘ$oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO extends MediaDataSource {

            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
            public final /* synthetic */ ByteBuffer f4338oOOoooOOoo;

            public oOooOoOooO(ByteBuffer byteBuffer) {
                this.f4338oOOoooOOoo = byteBuffer;
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return this.f4338oOOoooOOoo.limit();
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j, byte[] bArr, int i, int i2) {
                if (j >= this.f4338oOOoooOOoo.limit()) {
                    return -1;
                }
                this.f4338oOOoooOOoo.position((int) j);
                int iMin = Math.min(i2, this.f4338oOOoooOOoo.remaining());
                this.f4338oOOoooOOoo.get(bArr, i, iMin);
                return iMin;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }
        }
    }
}
