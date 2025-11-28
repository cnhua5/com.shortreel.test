package p292oo00ooo00o;

import com.facebook.soloader.AbstractC4672O0o0oO0o0o;
import java.io.File;

/* renamed from: oo00oǰoo00o݂ǰ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C6587oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String[] f18522oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f18523oOooooOooo;

    public C6587oOooOoOooO(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException();
        }
        this.f18522oOooOoOooO = new String[i];
        this.f18523oOooooOooo = 0;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public synchronized int m18551oOoOoOoO() {
        return this.f18523oOooooOooo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized boolean m18552oOooOoOooO(String str) {
        for (String str2 : this.f18522oOooOoOooO) {
            if (str.equals(str2)) {
                return false;
            }
        }
        StringBuilder sb = new StringBuilder("Recording new base apk path: ");
        sb.append(str);
        sb.append("\n");
        m18553oOooooOooo(sb);
        AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("SoLoader", sb.toString());
        String[] strArr = this.f18522oOooOoOooO;
        int i = this.f18523oOooooOooo;
        strArr[i % strArr.length] = str;
        this.f18523oOooooOooo = i + 1;
        return true;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized void m18553oOooooOooo(StringBuilder sb) {
        try {
            sb.append("Previously recorded ");
            sb.append(this.f18523oOooooOooo);
            sb.append(" base apk paths.");
            if (this.f18523oOooooOooo > 0) {
                sb.append(" Most recent ones:");
            }
            int i = 0;
            while (true) {
                String[] strArr = this.f18522oOooOoOooO;
                if (i < strArr.length) {
                    int i2 = (this.f18523oOooooOooo - i) - 1;
                    if (i2 >= 0) {
                        String str = strArr[i2 % strArr.length];
                        sb.append("\n");
                        sb.append(str);
                        sb.append(" (");
                        sb.append(new File(str).exists() ? "exists" : "does not exist");
                        sb.append(")");
                    }
                    i++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
