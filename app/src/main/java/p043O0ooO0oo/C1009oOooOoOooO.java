package p043O0ooO0oo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import p081OOo0OOo0.O000oO000o;

/* renamed from: O0ooŵO0ooॷŵ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1009oOooOoOooO implements oOOoooOOoo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final HttpURLConnection f1133oOOoooOOoo;

    public C1009oOooOoOooO(HttpURLConnection httpURLConnection) {
        this.f1133oOOoooOOoo = httpURLConnection;
    }

    @Override // p043O0ooO0oo.oOOoooOOoo
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public String mo934O0o0OO0o0O() {
        try {
            if (isSuccessful()) {
                return null;
            }
            return "Unable to fetch " + this.f1133oOOoooOOoo.getURL() + ". Failed with " + this.f1133oOOoooOOoo.getResponseCode() + "\n" + m939oOooooOooo(this.f1133oOOoooOOoo);
        } catch (IOException | NullPointerException e) {
            O000oO000o.m1625oOOoooOOoo("get error failed ", e);
            return e.getMessage();
        }
    }

    @Override // p043O0ooO0oo.oOOoooOOoo
    /* renamed from: O0oooŷO0oooـŷ */
    public String mo935O0oooO0ooo() {
        return this.f1133oOOoooOOoo.getContentType();
    }

    @Override // p043O0ooO0oo.oOOoooOOoo
    /* renamed from: OOoOŽOOoOࣗŽ */
    public InputStream mo936OOoOOOoO() {
        return this.f1133oOOoooOOoo.getInputStream();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f1133oOOoooOOoo.disconnect();
    }

    @Override // p043O0ooO0oo.oOOoooOOoo
    public boolean isSuccessful() {
        try {
            return this.f1133oOOoooOOoo.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String m939oOooooOooo(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                    sb.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb.toString();
    }
}
