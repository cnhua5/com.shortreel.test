package androidx.media3.common.util;

import android.net.Uri;
import androidx.media3.common.MediaMetadata;
import com.google.common.util.concurrent.Oo00oOo00o;

/* loaded from: classes.dex */
public interface BitmapLoader {
    Oo00oOo00o decodeBitmap(byte[] bArr);

    Oo00oOo00o loadBitmap(Uri uri);

    default Oo00oOo00o loadBitmapFromMetadata(MediaMetadata mediaMetadata) {
        byte[] bArr = mediaMetadata.artworkData;
        if (bArr != null) {
            return decodeBitmap(bArr);
        }
        Uri uri = mediaMetadata.artworkUri;
        if (uri != null) {
            return loadBitmap(uri);
        }
        return null;
    }

    boolean supportsMimeType(String str);
}
