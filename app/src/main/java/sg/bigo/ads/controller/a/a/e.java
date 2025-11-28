package sg.bigo.ads.controller.a.a;

import android.os.Parcel;
import android.webkit.URLUtil;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.common.n;
import sg.bigo.ads.common.utils.r;
import sg.bigo.ads.controller.a.k;

/* loaded from: classes6.dex */
public final class e extends g implements sg.bigo.ads.common.f {
    public static final long a = r.d.a(1);
    public static final long b = r.b.a(30);
    private long g;
    private long h;
    private List<a> f = c();
    private long d = a;
    private long e = b;

    private static List<a> c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a("google", "https://drive.google.com/uc?export=download&id=1ms4F7Cn_aInE9oFMMaZEiwMIuMKt1DZc", true));
        return arrayList;
    }

    @Override // sg.bigo.ads.controller.a.a.g
    @Nullable
    public final k a(String str) {
        a aVarA;
        synchronized (this) {
            try {
                if (sg.bigo.ads.common.utils.k.a((Collection) this.f) || ((aVarA = g.a((List<a>) sg.bigo.ads.common.utils.k.a(this.f, new Comparable<a>() { // from class: sg.bigo.ads.controller.a.a.e.1
                    @Override // java.lang.Comparable
                    public final /* bridge */ /* synthetic */ int compareTo(a aVar) {
                        a aVar2 = aVar;
                        return (aVar2 == null || !aVar2.d || aVar2.b) ? 0 : 1;
                    }
                }))) == null && (aVarA = g.a((List<a>) sg.bigo.ads.common.utils.k.a(this.f, new Comparable<a>() { // from class: sg.bigo.ads.controller.a.a.e.2
                    @Override // java.lang.Comparable
                    public final /* bridge */ /* synthetic */ int compareTo(a aVar) {
                        a aVar2 = aVar;
                        return (aVar2 != null && aVar2.d && aVar2.b) ? 1 : 0;
                    }
                }))) == null)) {
                    return null;
                }
                return aVarA;
            } finally {
            }
        }
    }

    public final void b() {
        this.g = System.currentTimeMillis();
        synchronized (this) {
            try {
                if (!sg.bigo.ads.common.utils.k.a((Collection) this.f)) {
                    Iterator<a> it = this.f.iterator();
                    while (it.hasNext()) {
                        it.next().d = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // sg.bigo.ads.common.f
    public final void a(@NonNull Parcel parcel) {
        synchronized (this) {
            parcel.writeLong(this.d);
            parcel.writeLong(this.e);
            n.a(parcel, this.f);
            parcel.writeLong(this.g);
            parcel.writeLong(this.h);
        }
    }

    @Override // sg.bigo.ads.common.f
    public final void b(@NonNull Parcel parcel) {
        synchronized (this) {
            try {
                this.d = n.a(parcel, a);
                this.e = n.a(parcel, b);
                List<a> listA = n.a(parcel, a.c);
                this.f = listA;
                if (sg.bigo.ads.common.utils.k.a((Collection) listA)) {
                    this.f = c();
                }
                this.g = n.a(parcel, 0L);
                this.h = n.a(parcel, 0L);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(@NonNull JSONObject jSONObject) {
        synchronized (this) {
            try {
                long jOptLong = jSONObject.optLong("suc_interval", a / 1000) * 1000;
                long j = g.c;
                long jMax = Math.max(jOptLong, j);
                long jMax2 = Math.max(jSONObject.optLong("fail_interval", b / 1000) * 1000, j);
                List<a> listC = c();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("urls");
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                        String strOptString = jSONObjectOptJSONObject.optString("name", "");
                        String strOptString2 = jSONObjectOptJSONObject.optString("url", "");
                        if (URLUtil.isNetworkUrl(strOptString2)) {
                            listC.add(new a(strOptString, strOptString2, false));
                        }
                    }
                }
                this.d = jMax;
                this.e = jMax2;
                this.f = listC;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // sg.bigo.ads.controller.a.a.g
    public final void a(boolean z) {
        super.a(z);
        if (z) {
            this.h = System.currentTimeMillis();
        }
    }

    public final boolean a() {
        long j = this.g;
        long j2 = this.h;
        if (j == j2) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        return j > j2 ? Math.abs(jCurrentTimeMillis - this.g) > this.e : Math.abs(jCurrentTimeMillis - this.h) > this.d;
    }
}
