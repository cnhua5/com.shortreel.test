package p186o00o0o00o0;

import com.bytedance.applog.util.HardwareUtils;
import com.bytedance.bdtracker.C2763oOooooOooo;
import java.util.Collections;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.OoOoƒOoOoतƒ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6231OoOoOoOo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C2763oOooooOooo f16627oOooOoOooO;

    public C6231OoOoOoOo(C2763oOooooOooo c2763oOooooOooo) {
        this.f16627oOooOoOooO = c2763oOooooOooo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m16501oOooOoOooO(OO0OOO0O oo0ooo0o) {
        try {
            JSONObject jSONObject = oo0ooo0o.f16489O0ooO0oo;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            if (this.f16627oOooOoOooO.f8293O0OOoO0OOo.f16918oOoOoOoO.isScreenOrientationEnabled()) {
                jSONObject.put("$screen_orientation", HardwareUtils.getScreenOrientation(this.f16627oOooOoOooO.f8292O0O0oO0O0o.f16548O0oO0O0oO0) == 2 ? "landscape" : "portrait");
            }
            C6315ooOooooOoo c6315ooOooooOoo = this.f16627oOooOoOooO.f8292O0O0oO0O0o.f16564OoO0OoO0;
            if (c6315ooOooooOoo != null) {
                jSONObject.put("$longitude", c6315ooOooooOoo.f16875oOooOoOooO);
                jSONObject.put("$latitude", c6315ooOooooOoo.f16876oOooooOooo);
                jSONObject.put("$geo_coordinate_system", c6315ooOooooOoo.f16874oOoOoOoO);
            }
            if (jSONObject.length() > 0) {
                oo0ooo0o.f16489O0ooO0oo = jSONObject;
            }
        } catch (Throwable th) {
            this.f16627oOooOoOooO.f8292O0O0oO0O0o.f16562OoO0OOoO0O.error(4, Collections.singletonList("LifeHook"), "Do beforeEventSave failed", th, new Object[0]);
        }
    }
}
