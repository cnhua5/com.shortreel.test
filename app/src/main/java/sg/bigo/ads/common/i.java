package sg.bigo.ads.common;

import android.graphics.Point;

/* loaded from: classes8.dex */
public final class i {
    public Point a;
    public Point b;

    public final String a() {
        if (this.a == null) {
            return "";
        }
        return this.a.x + "," + this.a.y;
    }

    public final String b() {
        if (this.b == null) {
            return "";
        }
        return this.b.x + "," + this.b.y;
    }
}
