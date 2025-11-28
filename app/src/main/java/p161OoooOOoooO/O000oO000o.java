package p161OoooOOoooO;

import android.content.Context;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.kuaishou.weapon.p0.g;
import p161OoooOOoooO.InterfaceC1438oOooooOooo;

/* renamed from: OoooOƟOoooOˡƟ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes3.dex */
public class O000oO000o implements oOoOoOoO {
    @Override // p161OoooOOoooO.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public InterfaceC1438oOooooOooo mo4027oOooOoOooO(Context context, InterfaceC1438oOooooOooo.oOooOoOooO oooooooooo) {
        boolean z = ContextCompat.checkSelfPermission(context, g.b) == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        return z ? new oOOoooOOoo(context, oooooooooo) : new C1429O0oO0O0oO0();
    }
}
