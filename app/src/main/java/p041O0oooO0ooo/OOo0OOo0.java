package p041O0oooO0ooo;

import android.util.Pair;
import com.google.android.exoplayer2.drm.DrmSession;
import java.util.Map;

/* renamed from: O0oooȭO0oooжȭ.OOo0ŻOOo0૭Ż, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class OOo0OOo0 {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static long m912oOooOoOooO(Map map, String str) {
        if (map == null) {
            return -9223372036854775807L;
        }
        try {
            String str2 = (String) map.get(str);
            if (str2 != null) {
                return Long.parseLong(str2);
            }
            return -9223372036854775807L;
        } catch (NumberFormatException unused) {
            return -9223372036854775807L;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Pair m913oOooooOooo(DrmSession drmSession) {
        Map mapQueryKeyStatus = drmSession.queryKeyStatus();
        if (mapQueryKeyStatus == null) {
            return null;
        }
        return new Pair(Long.valueOf(m912oOooOoOooO(mapQueryKeyStatus, "LicenseDurationRemaining")), Long.valueOf(m912oOooOoOooO(mapQueryKeyStatus, "PlaybackDurationRemaining")));
    }
}
