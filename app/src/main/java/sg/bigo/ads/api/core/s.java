package sg.bigo.ads.api.core;

import android.os.Parcel;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class s implements sg.bigo.ads.api.a.n {
    private int a = 0;
    private long b = 5000;
    private long c = com.thinkup.expressad.om.o.m.oo0m;

    @Override // sg.bigo.ads.common.f
    public final void a(@NonNull Parcel parcel) {
        parcel.writeString(this.a + "," + this.b + "," + this.c);
    }

    @Override // sg.bigo.ads.api.a.n
    public final long b() {
        return this.b;
    }

    @Override // sg.bigo.ads.api.a.n
    public final long c() {
        return this.c;
    }

    @Override // sg.bigo.ads.api.a.n
    public final void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.a = jSONObject.optInt("duration_on", 0);
            this.b = jSONObject.optLong("duration_valid_interval", 5000L);
            this.c = jSONObject.optLong("suspend_limit", com.thinkup.expressad.om.o.m.oo0m);
        }
    }

    @Override // sg.bigo.ads.common.f
    public final void b(@NonNull Parcel parcel) {
        if (parcel.dataAvail() > 0) {
            String string = parcel.readString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            String[] strArrSplit = string.split(",");
            if (strArrSplit.length >= 3) {
                this.a = sg.bigo.ads.common.utils.q.a(strArrSplit[0], 0);
                this.b = sg.bigo.ads.common.utils.q.a(strArrSplit[1], 5000L);
                this.c = sg.bigo.ads.common.utils.q.a(strArrSplit[2], com.thinkup.expressad.om.o.m.oo0m);
            }
        }
    }

    @Override // sg.bigo.ads.api.a.n
    public final boolean a() {
        return this.a == 1;
    }
}
