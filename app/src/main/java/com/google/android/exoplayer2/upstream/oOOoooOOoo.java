package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.O00ooO00oo;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOOoooOOoo implements O00ooO00oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f11957oOooOoOooO;

    public oOOoooOOoo() {
        this(-1);
    }

    @Override // com.google.android.exoplayer2.upstream.O00ooO00oo
    public int getMinimumLoadableRetryCount(int i) {
        int i2 = this.f11957oOooOoOooO;
        return i2 == -1 ? i == 7 ? 6 : 3 : i2;
    }

    @Override // com.google.android.exoplayer2.upstream.O00ooO00oo
    /* renamed from: oOooOęoOooOၑę */
    public long mo10055oOooOoOooO(O00ooO00oo.oOooOoOooO oooooooooo) {
        IOException iOException = oooooooooo.f11881oOoOoOoO;
        if ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource$CleartextNotPermittedException) || (iOException instanceof Loader.UnexpectedLoaderException) || DataSourceException.m10025oOooOoOooO(iOException)) {
            return -9223372036854775807L;
        }
        return Math.min((oooooooooo.f11880oOOoooOOoo - 1) * 1000, 5000);
    }

    public oOOoooOOoo(int i) {
        this.f11957oOooOoOooO = i;
    }
}
