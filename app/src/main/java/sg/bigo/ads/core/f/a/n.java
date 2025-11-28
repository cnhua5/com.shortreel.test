package sg.bigo.ads.core.f.a;

import androidx.annotation.NonNull;

/* loaded from: classes7.dex */
public class n {
    private boolean a;
    public final String b;
    public boolean c;
    public boolean d;

    public n(@NonNull String str) {
        this.d = false;
        this.a = true;
        this.b = str;
    }

    public String toString() {
        return "{\"Content\":\"" + this.b + "\"}";
    }

    public n(@NonNull String str, byte b) {
        this(str);
        this.d = true;
    }
}
