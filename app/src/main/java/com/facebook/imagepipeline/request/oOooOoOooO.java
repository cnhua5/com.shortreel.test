package com.facebook.imagepipeline.request;

import android.net.Uri;
import android.os.Build;
import com.facebook.common.media.MediaUtils;
import com.facebook.imagepipeline.common.BytesRange;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.DownsampleMode;
import com.facebook.memory.helper.HashCode;
import com.ss.ttvideoengine.model.VideoThumbInfo;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;
import p215o0o0Oo0o0O.O0OOoO0OOo;
import p215o0o0Oo0o0O.oOOoooOOoo;
import p259oOOOOoOOOO.C6521oOooooOooo;
import p285oOoooOoo.InterfaceC6543oOooooOooo;

/* renamed from: com.facebook.imagepipeline.request.oOooOęoOooOၑę */
/* loaded from: classes4.dex */
public class oOooOoOooO {

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public static boolean f9261Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public static boolean f9262Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public static final oOOoooOOoo f9263Oo0oOOo0oO = new C0259oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š */
    public File f9264O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final boolean f9265O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final boolean f9266O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final boolean f9267O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final C6521oOooooOooo f9268O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final ResizeOptions f9269O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final RotationOptions f9270O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final BytesRange f9271O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public final Priority f9272O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public final oOoOoOoO f9273O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public int f9274O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų */
    public final boolean f9275O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public final boolean f9276O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ */
    public final InterfaceC6543oOooooOooo f9277O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ */
    public final Boolean f9278O0ooO0oo;

    /* renamed from: OOOoźOOOoօź */
    public final p274oOo0OoOo0O.oOoOoOoO f9279OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż */
    public final Boolean f9280OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ */
    public final DownsampleMode f9281OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ */
    public final String f9282Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public final int f9283Oo0OOOo0OO;

    /* renamed from: oOOooşoOOooವş */
    public final int f9284oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final Uri f9285oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public int f9286oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final oOooooOooo f9287oOooooOooo;

    /* renamed from: com.facebook.imagepipeline.request.oOooOęoOooOၑę$oOoOŞoOoO๓Ş */
    public enum oOoOoOoO {
        FULL_FETCH(1),
        DISK_CACHE(2),
        ENCODED_MEMORY_CACHE(3),
        BITMAP_MEMORY_CACHE(4);

        private int mValue;

        oOoOoOoO(int i) {
            this.mValue = i;
        }

        /* renamed from: oOooOęoOooOၑę */
        public static oOoOoOoO m7841oOooOoOooO(oOoOoOoO oooooooo, oOoOoOoO oooooooo2) {
            return oooooooo.m7842oOooooOooo() > oooooooo2.m7842oOooooOooo() ? oooooooo : oooooooo2;
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public int m7842oOooooOooo() {
            return this.mValue;
        }
    }

    /* renamed from: com.facebook.imagepipeline.request.oOooOęoOooOၑę$oOooOęoOooOၑę */
    public class C0259oOooOoOooO implements oOOoooOOoo {
    }

    /* renamed from: com.facebook.imagepipeline.request.oOooOęoOooOၑę$oOoooĚoOoooюĚ */
    public enum oOooooOooo {
        SMALL,
        DEFAULT,
        DYNAMIC
    }

    public oOooOoOooO(ImageRequestBuilder imageRequestBuilder) {
        this.f9287oOooooOooo = imageRequestBuilder.m7816oOOoooOOoo();
        Uri uriM7790O0ooO0oo = imageRequestBuilder.m7790O0ooO0oo();
        this.f9285oOoOoOoO = uriM7790O0ooO0oo;
        this.f9284oOOoooOOoo = m7819OOo0OOo0(uriM7790O0ooO0oo);
        this.f9265O00ooO00oo = imageRequestBuilder.m7794Oo00oOo00o();
        this.f9266O0O0oO0O0o = imageRequestBuilder.m7792OOo0OOo0();
        this.f9267O0OOoO0OOo = imageRequestBuilder.m7782O0OooO0Ooo();
        this.f9268O0Oo0O0Oo0 = imageRequestBuilder.m7781O0Oo0O0Oo0();
        this.f9269O0OooO0Ooo = imageRequestBuilder.m7787O0oOOO0oOO();
        this.f9270O0o00O0o00 = imageRequestBuilder.m7789O0oo0O0oo0() == null ? RotationOptions.m7534oOooooOooo() : imageRequestBuilder.m7789O0oo0O0oo0();
        this.f9271O0o0OO0o0O = imageRequestBuilder.m7817oOoOoOoO();
        this.f9272O0o0oO0o0o = imageRequestBuilder.m7786O0oO0O0oO0();
        this.f9273O0oO0O0oO0 = imageRequestBuilder.m7783O0o00O0o00();
        boolean zM7791OOOoOOOo = imageRequestBuilder.m7791OOOoOOOo();
        this.f9275O0oOoO0oOo = zM7791OOOoOOOo;
        int iM7777O000oO000o = imageRequestBuilder.m7777O000oO000o();
        this.f9274O0oOOO0oOO = zM7791OOOoOOOo ? iM7777O000oO000o : iM7777O000oO000o | 48;
        this.f9276O0oo0O0oo0 = imageRequestBuilder.m7793OOoOOOoO();
        this.f9278O0ooO0oo = imageRequestBuilder.m7815o000o000();
        this.f9277O0oooO0ooo = imageRequestBuilder.m7784O0o0OO0o0O();
        this.f9279OOOoOOOo = imageRequestBuilder.m7785O0o0oO0o0o();
        this.f9280OOo0OOo0 = imageRequestBuilder.m7788O0oOoO0oOo();
        this.f9281OOoOOOoO = imageRequestBuilder.m7780O0OOoO0OOo();
        this.f9283Oo0OOOo0OO = imageRequestBuilder.m7778O00ooO00oo();
        this.f9282Oo00oOo00o = imageRequestBuilder.m7779O0O0oO0O0o();
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public static int m7819OOo0OOo0(Uri uri) {
        if (uri == null) {
            return -1;
        }
        if (p230o0ooOo0ooO.oOoOoOoO.m17353O0OooO0Ooo(uri)) {
            return 0;
        }
        if (uri.getPath() != null && p230o0ooOo0ooO.oOoOoOoO.m17351O0OOoO0OOo(uri)) {
            return MediaUtils.m7178oOoOoOoO(MediaUtils.m7179oOooooOooo(uri.getPath())) ? 2 : 3;
        }
        if (p230o0ooOo0ooO.oOoOoOoO.m17350O0O0oO0O0o(uri)) {
            return 4;
        }
        if (p230o0ooOo0ooO.oOoOoOoO.m17355oOOoooOOoo(uri)) {
            return 5;
        }
        if (p230o0ooOo0ooO.oOoOoOoO.m17352O0Oo0O0Oo0(uri)) {
            return 6;
        }
        if (p230o0ooOo0ooO.oOoOoOoO.m17356oOoOoOoO(uri)) {
            return 7;
        }
        return p230o0ooOo0ooO.oOoOoOoO.m17354O0o00O0o00(uri) ? 8 : -1;
    }

    /* renamed from: O000oŠO000o͗Š */
    public String m7820O000oO000o() {
        return this.f9282Oo00oOo00o;
    }

    /* renamed from: O00ooťO00ooӂť */
    public DownsampleMode m7821O00ooO00oo() {
        return this.f9281OOoOOOoO;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public C6521oOooooOooo m7822O0O0oO0O0o() {
        return this.f9268O0Oo0O0Oo0;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public boolean m7823O0OOoO0OOo() {
        return Build.VERSION.SDK_INT >= 29 && this.f9267O0OOoO0OOo;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public boolean m7824O0Oo0O0Oo0() {
        return this.f9266O0O0oO0O0o;
    }

    /* renamed from: O0OooūO0Oooېū */
    public oOoOoOoO m7825O0OooO0Ooo() {
        return this.f9273O0oO0O0oO0;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public InterfaceC6543oOooooOooo m7826O0o00O0o00() {
        return this.f9277O0oooO0ooo;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public Priority m7827O0o0OO0o0O() {
        return this.f9272O0o0oO0o0o;
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public boolean m7828O0o0oO0o0o() {
        return this.f9265O00ooO00oo;
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public p274oOo0OoOo0O.oOoOoOoO m7829O0oO0O0oO0() {
        return this.f9279OOOoOOOo;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public ResizeOptions m7830O0oOOO0oOO() {
        return this.f9269O0OooO0Ooo;
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public Boolean m7831O0oOoO0oOo() {
        return this.f9280OOo0OOo0;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public RotationOptions m7832O0oo0O0oo0() {
        return this.f9270O0o00O0o00;
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public Uri m7833O0oooO0ooo() {
        return this.f9285oOoOoOoO;
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public synchronized File m7834O0ooO0oo() {
        try {
            if (this.f9264O000oO000o == null) {
                AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(this.f9285oOoOoOoO.getPath());
                this.f9264O000oO000o = new File(this.f9285oOoOoOoO.getPath());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f9264O000oO000o;
    }

    /* renamed from: OOOoźOOOoօź */
    public int m7835OOOoOOOo() {
        return this.f9284oOOoooOOoo;
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public Boolean m7836OOoOOOoO() {
        return this.f9278O0ooO0oo;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof oOooOoOooO)) {
            return false;
        }
        oOooOoOooO oooooooooo = (oOooOoOooO) obj;
        if (f9261Oo0OoOo0Oo) {
            int i = this.f9286oOooOoOooO;
            int i2 = oooooooooo.f9286oOooOoOooO;
            if (i != 0 && i2 != 0 && i != i2) {
                return false;
            }
        }
        if (this.f9266O0O0oO0O0o == oooooooooo.f9266O0O0oO0O0o && this.f9275O0oOoO0oOo == oooooooooo.f9275O0oOoO0oOo && this.f9276O0oo0O0oo0 == oooooooooo.f9276O0oo0O0oo0 && O0OOoO0OOo.m17018oOooOoOooO(this.f9285oOoOoOoO, oooooooooo.f9285oOoOoOoO) && O0OOoO0OOo.m17018oOooOoOooO(this.f9287oOooooOooo, oooooooooo.f9287oOooooOooo) && O0OOoO0OOo.m17018oOooOoOooO(this.f9282Oo00oOo00o, oooooooooo.f9282Oo00oOo00o) && O0OOoO0OOo.m17018oOooOoOooO(this.f9264O000oO000o, oooooooooo.f9264O000oO000o) && O0OOoO0OOo.m17018oOooOoOooO(this.f9271O0o0OO0o0O, oooooooooo.f9271O0o0OO0o0O) && O0OOoO0OOo.m17018oOooOoOooO(this.f9268O0Oo0O0Oo0, oooooooooo.f9268O0Oo0O0Oo0) && O0OOoO0OOo.m17018oOooOoOooO(this.f9269O0OooO0Ooo, oooooooooo.f9269O0OooO0Ooo) && O0OOoO0OOo.m17018oOooOoOooO(this.f9272O0o0oO0o0o, oooooooooo.f9272O0o0oO0o0o) && O0OOoO0OOo.m17018oOooOoOooO(this.f9273O0oO0O0oO0, oooooooooo.f9273O0oO0O0oO0) && O0OOoO0OOo.m17018oOooOoOooO(Integer.valueOf(this.f9274O0oOOO0oOO), Integer.valueOf(oooooooooo.f9274O0oOOO0oOO)) && O0OOoO0OOo.m17018oOooOoOooO(this.f9278O0ooO0oo, oooooooooo.f9278O0ooO0oo) && O0OOoO0OOo.m17018oOooOoOooO(this.f9280OOo0OOo0, oooooooooo.f9280OOo0OOo0) && O0OOoO0OOo.m17018oOooOoOooO(this.f9281OOoOOOoO, oooooooooo.f9281OOoOOOoO) && O0OOoO0OOo.m17018oOooOoOooO(this.f9270O0o00O0o00, oooooooooo.f9270O0o00O0o00) && this.f9267O0OOoO0OOo == oooooooooo.f9267O0OOoO0OOo) {
            InterfaceC6543oOooooOooo interfaceC6543oOooooOooo = this.f9277O0oooO0ooo;
            p208o0Oooo0Ooo.oOooOoOooO cacheKey = interfaceC6543oOooooOooo != null ? interfaceC6543oOooooOooo.getCacheKey() : null;
            InterfaceC6543oOooooOooo interfaceC6543oOooooOooo2 = oooooooooo.f9277O0oooO0ooo;
            if (O0OOoO0OOo.m17018oOooOoOooO(cacheKey, interfaceC6543oOooooOooo2 != null ? interfaceC6543oOooooOooo2.getCacheKey() : null) && this.f9283Oo0OOOo0OO == oooooooooo.f9283Oo0OOOo0OO) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        boolean z = f9262Oo0o0Oo0o0;
        int i = z ? this.f9286oOooOoOooO : 0;
        if (i != 0) {
            return i;
        }
        InterfaceC6543oOooooOooo interfaceC6543oOooooOooo = this.f9277O0oooO0ooo;
        int iM7899oOooOoOooO = HashCode.m7899oOooOoOooO(HashCode.m7899oOooOoOooO(HashCode.m7899oOooOoOooO(HashCode.m7899oOooOoOooO(HashCode.m7899oOooOoOooO(HashCode.m7899oOooOoOooO(HashCode.m7899oOooOoOooO(HashCode.m7899oOooOoOooO(HashCode.m7899oOooOoOooO(HashCode.m7899oOooOoOooO(HashCode.m7899oOooOoOooO(HashCode.m7899oOooOoOooO(HashCode.m7899oOooOoOooO(HashCode.m7899oOooOoOooO(HashCode.m7899oOooOoOooO(HashCode.m7899oOooOoOooO(HashCode.m7899oOooOoOooO(HashCode.m7899oOooOoOooO(0, this.f9287oOooooOooo), this.f9285oOoOoOoO), Boolean.valueOf(this.f9266O0O0oO0O0o)), this.f9271O0o0OO0o0O), this.f9272O0o0oO0o0o), this.f9273O0oO0O0oO0), Integer.valueOf(this.f9274O0oOOO0oOO)), Boolean.valueOf(this.f9275O0oOoO0oOo)), Boolean.valueOf(this.f9276O0oo0O0oo0)), this.f9268O0Oo0O0Oo0), this.f9278O0ooO0oo), this.f9269O0OooO0Ooo), this.f9270O0o00O0o00), interfaceC6543oOooooOooo != null ? interfaceC6543oOooooOooo.getCacheKey() : null), this.f9280OOo0OOo0), this.f9281OOoOOOoO), Integer.valueOf(this.f9283Oo0OOOo0OO)), Boolean.valueOf(this.f9267O0OOoO0OOo));
        if (z) {
            this.f9286oOooOoOooO = iM7899oOooOoOooO;
        }
        return iM7899oOooOoOooO;
    }

    /* renamed from: oOOooşoOOooವş */
    public int m7837oOOoooOOoo() {
        return this.f9283Oo0OOOo0OO;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public int m7838oOoOoOoO() {
        return this.f9274O0oOOO0oOO;
    }

    /* renamed from: oOooOęoOooOၑę */
    public BytesRange m7839oOooOoOooO() {
        return this.f9271O0o0OO0o0O;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public oOooooOooo m7840oOooooOooo() {
        return this.f9287oOooooOooo;
    }

    public String toString() {
        return O0OOoO0OOo.m17019oOooooOooo(this).m17024oOooooOooo(VideoThumbInfo.KEY_URI, this.f9285oOoOoOoO).m17024oOooooOooo("cacheChoice", this.f9287oOooooOooo).m17024oOooooOooo("decodeOptions", this.f9268O0Oo0O0Oo0).m17024oOooooOooo("postprocessor", this.f9277O0oooO0ooo).m17024oOooooOooo(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, this.f9272O0o0oO0o0o).m17024oOooooOooo("resizeOptions", this.f9269O0OooO0Ooo).m17024oOooooOooo("rotationOptions", this.f9270O0o00O0o00).m17024oOooooOooo("bytesRange", this.f9271O0o0OO0o0O).m17024oOooooOooo("resizingAllowedOverride", this.f9280OOo0OOo0).m17024oOooooOooo("downsampleOverride", this.f9281OOoOOOoO).m17022oOoOoOoO("progressiveRenderingEnabled", this.f9265O00ooO00oo).m17022oOoOoOoO("localThumbnailPreviewsEnabled", this.f9266O0O0oO0O0o).m17022oOoOoOoO("loadThumbnailOnly", this.f9267O0OOoO0OOo).m17024oOooooOooo("lowestPermittedRequestLevel", this.f9273O0oO0O0oO0).m17023oOooOoOooO("cachesDisabled", this.f9274O0oOOO0oOO).m17022oOoOoOoO("isDiskCacheEnabled", this.f9275O0oOoO0oOo).m17022oOoOoOoO("isMemoryCacheEnabled", this.f9276O0oo0O0oo0).m17024oOooooOooo("decodePrefetches", this.f9278O0ooO0oo).m17023oOooOoOooO("delayMs", this.f9283Oo0OOOo0OO).toString();
    }
}
