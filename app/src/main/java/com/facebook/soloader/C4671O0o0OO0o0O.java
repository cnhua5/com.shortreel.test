package com.facebook.soloader;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* renamed from: com.facebook.soloader.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4671O0o0OO0o0O implements Closeable {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final FileLock f9347O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final FileOutputStream f9348oOOoooOOoo;

    public C4671O0o0OO0o0O(File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        this.f9348oOOoooOOoo = fileOutputStream;
        try {
            FileLock fileLockLock = fileOutputStream.getChannel().lock();
            if (fileLockLock == null) {
                fileOutputStream.close();
            }
            this.f9347O000oO000o = fileLockLock;
        } catch (Throwable th) {
            this.f9348oOOoooOOoo.close();
            throw th;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static C4671O0o0OO0o0O m7915oOooooOooo(File file) {
        return new C4671O0o0OO0o0O(file);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            FileLock fileLock = this.f9347O000oO000o;
            if (fileLock != null) {
                fileLock.release();
            }
        } finally {
            this.f9348oOOoooOOoo.close();
        }
    }
}
