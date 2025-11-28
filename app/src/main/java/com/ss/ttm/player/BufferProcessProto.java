package com.ss.ttm.player;

import com.ss.ttm.player.BufferProcessCallback;
import java.nio.ByteBuffer;

@JNINamespace("PLAYER")
/* loaded from: classes7.dex */
public class BufferProcessProto extends TraitObject {
    private static final int Version0 = 0;
    private BufferProcessCallback mBufferProcessCallback;
    private BufferProcessCallback.ProcessBufferResult mBufferResult;

    public BufferProcessProto(BufferProcessCallback bufferProcessCallback) {
        super(8, 0, 0L);
        this.mBufferResult = null;
        this.mBufferProcessCallback = bufferProcessCallback;
    }

    private void clearRemainBuffer(String str) {
        BufferProcessCallback bufferProcessCallback = this.mBufferProcessCallback;
        if (bufferProcessCallback != null) {
            bufferProcessCallback.clearRemainBuffer(str);
        }
    }

    private void closed(String str, int i) {
        BufferProcessCallback bufferProcessCallback = this.mBufferProcessCallback;
        if (bufferProcessCallback != null) {
            bufferProcessCallback.closed(str, i);
        }
    }

    private String getProtoName() {
        BufferProcessCallback bufferProcessCallback = this.mBufferProcessCallback;
        if (bufferProcessCallback == null) {
            return null;
        }
        return bufferProcessCallback.getProtoName();
    }

    private boolean isChunk(String str) {
        BufferProcessCallback bufferProcessCallback = this.mBufferProcessCallback;
        if (bufferProcessCallback == null) {
            return false;
        }
        return bufferProcessCallback.isChunk(str);
    }

    private void opened(String str, int i) {
        BufferProcessCallback bufferProcessCallback = this.mBufferProcessCallback;
        if (bufferProcessCallback != null) {
            bufferProcessCallback.opened(str, i);
        }
    }

    private void readed(String str, int i) {
        BufferProcessCallback bufferProcessCallback = this.mBufferProcessCallback;
        if (bufferProcessCallback != null) {
            bufferProcessCallback.readed(str, i);
        }
    }

    private ByteBuffer receiveProcessedBuffer(String str) {
        return this.mBufferResult.buffer;
    }

    private void seeked(String str, long j, int i) {
        BufferProcessCallback bufferProcessCallback = this.mBufferProcessCallback;
        if (bufferProcessCallback != null) {
            bufferProcessCallback.seeked(str, j, i);
        }
    }

    private int sendProcessBuffer(String str, ByteBuffer byteBuffer) {
        BufferProcessCallback bufferProcessCallback = this.mBufferProcessCallback;
        if (bufferProcessCallback == null) {
            return Integer.MIN_VALUE;
        }
        BufferProcessCallback.ProcessBufferResult processBufferResultProcessBuffer = bufferProcessCallback.processBuffer(str, byteBuffer);
        this.mBufferResult = processBufferResultProcessBuffer;
        if (processBufferResultProcessBuffer == null) {
            return Integer.MIN_VALUE;
        }
        return processBufferResultProcessBuffer.ret;
    }

    @CalledByNative
    public void native_clearRemainBuffer(String str) {
        clearRemainBuffer(str);
    }

    @CalledByNative
    public void native_closed(String str, int i) {
        closed(str, i);
    }

    @CalledByNative
    public String native_getProtoName() {
        return getProtoName();
    }

    @CalledByNative
    public boolean native_isChunk(String str) {
        return isChunk(str);
    }

    @CalledByNative
    public void native_opened(String str, int i) {
        opened(str, i);
    }

    @CalledByNative
    public void native_readed(String str, int i) {
        readed(str, i);
    }

    @CalledByNative
    public ByteBuffer native_receive_process_buffer(String str) {
        return receiveProcessedBuffer(str);
    }

    @CalledByNative
    public void native_seeked(String str, long j, int i) {
        seeked(str, j, i);
    }

    @CalledByNative
    public int native_send_process_buffer(String str, ByteBuffer byteBuffer) {
        return sendProcessBuffer(str, byteBuffer);
    }
}
