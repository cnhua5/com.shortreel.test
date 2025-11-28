package com.google.android.exoplayer2.upstream;

import com.google.common.base.AbstractC5168oOoOoOoO;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import p211o0Ooo0Oo.O0o00O0o00;

/* loaded from: classes4.dex */
public class HttpDataSource$HttpDataSourceException extends DataSourceException {
    public final O0o00O0o00 dataSpec;
    public final int type;

    public HttpDataSource$HttpDataSourceException(O0o00O0o00 o0o00O0o00, int i, int i2) {
        super(m10031oOooooOooo(i, i2));
        this.dataSpec = o0o00O0o00;
        this.type = i2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static HttpDataSource$HttpDataSourceException m10030oOoOoOoO(final IOException iOException, final O0o00O0o00 o0o00O0o00, int i) {
        String message = iOException.getMessage();
        int i2 = iOException instanceof SocketTimeoutException ? 2002 : iOException instanceof InterruptedIOException ? 1004 : (message == null || !AbstractC5168oOoOoOoO.m10735O000oO000o(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        return i2 == 2007 ? new HttpDataSource$HttpDataSourceException(iOException, o0o00O0o00) { // from class: com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException
        } : new HttpDataSource$HttpDataSourceException(iOException, o0o00O0o00, i2, i);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m10031oOooooOooo(int i, int i2) {
        if (i == 2000 && i2 == 1) {
            return 2001;
        }
        return i;
    }

    public HttpDataSource$HttpDataSourceException(String str, O0o00O0o00 o0o00O0o00, int i, int i2) {
        super(str, m10031oOooooOooo(i, i2));
        this.dataSpec = o0o00O0o00;
        this.type = i2;
    }

    public HttpDataSource$HttpDataSourceException(IOException iOException, O0o00O0o00 o0o00O0o00, int i, int i2) {
        super(iOException, m10031oOooooOooo(i, i2));
        this.dataSpec = o0o00O0o00;
        this.type = i2;
    }

    public HttpDataSource$HttpDataSourceException(String str, IOException iOException, O0o00O0o00 o0o00O0o00, int i, int i2) {
        super(str, iOException, m10031oOooooOooo(i, i2));
        this.dataSpec = o0o00O0o00;
        this.type = i2;
    }
}
