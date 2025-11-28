package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.SniffFailure;
import com.google.common.collect.Oo00oOo00o;
import java.util.List;

@UnstableApi
/* loaded from: classes3.dex */
public class UnrecognizedInputFormatException extends ParserException {
    public final Oo00oOo00o sniffFailures;
    public final Uri uri;

    @Deprecated
    public UnrecognizedInputFormatException(String str, Uri uri) {
        this(str, uri, Oo00oOo00o.m10882O0oooO0ooo());
    }

    public UnrecognizedInputFormatException(String str, Uri uri, List<? extends SniffFailure> list) {
        super(str, null, false, 1);
        this.uri = uri;
        this.sniffFailures = Oo00oOo00o.m10879O0oO0O0oO0(list);
    }
}
