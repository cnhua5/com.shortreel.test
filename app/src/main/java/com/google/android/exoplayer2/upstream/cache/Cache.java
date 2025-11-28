package com.google.android.exoplayer2.upstream.cache;

import java.io.File;
import java.io.IOException;
import p121Oo0oOo0o.C1218O0OooO0Ooo;
import p121Oo0oOo0o.O000oO000o;
import p121Oo0oOo0o.O0Oo0O0Oo0;

/* loaded from: classes4.dex */
public interface Cache {

    public static class CacheException extends IOException {
        public CacheException(String str) {
            super(str);
        }

        public CacheException(Throwable th) {
            super(th);
        }

        public CacheException(String str, Throwable th) {
            super(str, th);
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.cache.Cache$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        void onSpanAdded(Cache cache, O000oO000o o000oO000o);

        void onSpanRemoved(Cache cache, O000oO000o o000oO000o);

        void onSpanTouched(Cache cache, O000oO000o o000oO000o, O000oO000o o000oO000o2);
    }

    void commitFile(File file, long j);

    long getCachedBytes(String str, long j, long j2);

    long getCachedLength(String str, long j, long j2);

    O0Oo0O0Oo0 getContentMetadata(String str);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    void mo10057oOoOoOoO(O000oO000o o000oO000o);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    void mo10058oOooOoOooO(String str, C1218O0OooO0Ooo c1218O0OooO0Ooo);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    void mo10059oOooooOooo(O000oO000o o000oO000o);

    void removeResource(String str);

    File startFile(String str, long j, long j2);

    O000oO000o startReadWrite(String str, long j, long j2);

    O000oO000o startReadWriteNonBlocking(String str, long j, long j2);
}
