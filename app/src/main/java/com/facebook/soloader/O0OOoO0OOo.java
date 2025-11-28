package com.facebook.soloader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* renamed from: com.facebook.soloader.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0OOoO0OOo implements O0O0oO0O0o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public FileInputStream f9327O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public FileChannel f9328O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public File f9329oOOoooOOoo;

    public O0OOoO0OOo(File file) {
        this.f9329oOOoooOOoo = file;
        m7907oOooooOooo();
    }

    @Override // com.facebook.soloader.O0O0oO0O0o
    /* renamed from: O00ooťO00ooӂť */
    public int mo7906O00ooO00oo(ByteBuffer byteBuffer, long j) {
        return this.f9328O00ooO00oo.read(byteBuffer, j);
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f9327O000oO000o.close();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f9328O00ooO00oo.isOpen();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m7907oOooooOooo() {
        FileInputStream fileInputStream = new FileInputStream(this.f9329oOOoooOOoo);
        this.f9327O000oO000o = fileInputStream;
        this.f9328O00ooO00oo = fileInputStream.getChannel();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return this.f9328O00ooO00oo.read(byteBuffer);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        return this.f9328O00ooO00oo.write(byteBuffer);
    }
}
