package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.media3.common.PlaybackException;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: com.google.android.exoplayer2.drm.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOOoooOOoo {

    /* renamed from: com.google.android.exoplayer2.drm.oOOooşoOOooವş$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO {
        @DoNotInline
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static boolean m8688oOooOoOooO(@Nullable Throwable th) {
            return th instanceof MediaDrmResetException;
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {
        @DoNotInline
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static boolean m8689oOooOoOooO(@Nullable Throwable th) {
            return th instanceof DeniedByServerException;
        }

        @DoNotInline
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static boolean m8690oOooooOooo(@Nullable Throwable th) {
            return th instanceof NotProvisionedException;
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.oOOooşoOOooವş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C4820oOooooOooo {
        @DoNotInline
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static boolean m8691oOooOoOooO(@Nullable Throwable th) {
            return th instanceof MediaDrm.MediaDrmStateException;
        }

        @DoNotInline
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static int m8692oOooooOooo(Throwable th) {
            return AbstractC6462OooOoOooOo.m17620OooooOoooo(AbstractC6462OooOoOooOo.m17619OoooOOoooO(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m8687oOooOoOooO(Exception exc, int i) {
        int i2 = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
        if (i2 >= 21 && C4820oOooooOooo.m8691oOooOoOooO(exc)) {
            return C4820oOooooOooo.m8692oOooooOooo(exc);
        }
        if (i2 >= 23 && oOoOoOoO.m8688oOooOoOooO(exc)) {
            return PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR;
        }
        if (i2 >= 18 && oOooOoOooO.m8690oOooooOooo(exc)) {
            return 6002;
        }
        if (i2 >= 18 && oOooOoOooO.m8689oOooOoOooO(exc)) {
            return PlaybackException.ERROR_CODE_DRM_DEVICE_REVOKED;
        }
        if (exc instanceof UnsupportedDrmException) {
            return 6001;
        }
        if (exc instanceof DefaultDrmSessionManager.MissingSchemeDataException) {
            return 6003;
        }
        if (exc instanceof KeysExpiredException) {
            return PlaybackException.ERROR_CODE_DRM_LICENSE_EXPIRED;
        }
        if (i == 1) {
            return PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR;
        }
        if (i == 2) {
            return PlaybackException.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED;
        }
        if (i == 3) {
            return 6002;
        }
        throw new IllegalArgumentException();
    }
}
