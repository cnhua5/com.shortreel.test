package com.google.android.exoplayer2.drm;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p211o0Ooo0Oo.O0o00O0o00;

/* loaded from: classes4.dex */
public final class MediaDrmCallbackException extends IOException {
    public final long bytesLoaded;
    public final O0o00O0o00 dataSpec;
    public final Map<String, List<String>> responseHeaders;
    public final Uri uriAfterRedirects;

    public MediaDrmCallbackException(O0o00O0o00 o0o00O0o00, Uri uri, Map map, long j, Throwable th) {
        super(th);
        this.dataSpec = o0o00O0o00;
        this.uriAfterRedirects = uri;
        this.responseHeaders = map;
        this.bytesLoaded = j;
    }
}
