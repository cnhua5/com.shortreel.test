package com.facebook.common.media;

import androidx.media3.common.MimeTypes;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p227o0oOo0oO.oOooOoOooO;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u000bR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/facebook/common/media/MediaUtils;", "", "<init>", "()V", "", "mimeType", "", "oOoOŞoOoO๓Ş", "(Ljava/lang/String;)Z", "path", "oOoooĚoOoooюĚ", "(Ljava/lang/String;)Ljava/lang/String;", "oOooOęoOooOၑę", "", "Ljava/util/Map;", "ADDITIONAL_ALLOWED_MIME_TYPES", "fbcore_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class MediaUtils {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final MediaUtils f8521oOooOoOooO = new MediaUtils();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public static final Map ADDITIONAL_ALLOWED_MIME_TYPES = MapsKt.mapOf(TuplesKt.to("mkv", MimeTypes.VIDEO_MATROSKA), TuplesKt.to("glb", "model/gltf-binary"));

    private MediaUtils() {
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final boolean m7178oOoOoOoO(String mimeType) {
        if (mimeType != null) {
            return StringsKt.startsWith$default(mimeType, "video/", false, 2, (Object) null);
        }
        return false;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final String m7179oOooooOooo(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String strM7180oOooOoOooO = f8521oOooOoOooO.m7180oOooOoOooO(path);
        if (strM7180oOooOoOooO == null) {
            return null;
        }
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = strM7180oOooOoOooO.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase == null) {
            return null;
        }
        String strM17316oOooOoOooO = oOooOoOooO.m17316oOooOoOooO(lowerCase);
        return strM17316oOooOoOooO == null ? (String) ADDITIONAL_ALLOWED_MIME_TYPES.get(lowerCase) : strM17316oOooOoOooO;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String m7180oOooOoOooO(String path) {
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) path, '.', 0, false, 6, (Object) null);
        if (iLastIndexOf$default < 0 || iLastIndexOf$default == path.length() - 1) {
            return null;
        }
        String strSubstring = path.substring(iLastIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}
