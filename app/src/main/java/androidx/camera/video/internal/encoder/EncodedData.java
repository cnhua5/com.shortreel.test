package androidx.camera.video.internal.encoder;

import android.media.MediaCodec;
import com.google.common.util.concurrent.Oo00oOo00o;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface EncodedData extends AutoCloseable {
    @Override // java.lang.AutoCloseable
    void close();

    MediaCodec.BufferInfo getBufferInfo();

    ByteBuffer getByteBuffer();

    Oo00oOo00o getClosedFuture();

    long getPresentationTimeUs();

    boolean isKeyFrame();

    long size();
}
