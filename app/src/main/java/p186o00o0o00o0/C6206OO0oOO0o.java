package p186o00o0o00o0;

import com.bytedance.bdtracker.C2762oOooOoOooO;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.OO0oȽOO0oݨȽ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6206OO0oOO0o extends C2762oOooOoOooO {

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public String f16518Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public String f16519Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public String f16520Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public ArrayList f16521OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public String f16522OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public String f16523OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public ArrayList f16524OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public int f16525OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public int f16526OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public int f16527OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public int f16528Ooo00Ooo00;

    public C6206OO0oOO0o(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, int i4, ArrayList arrayList, ArrayList arrayList2) {
        super(null, "bav2b_click", true, null);
        this.f16518Oo0OoOo0Oo = str;
        this.f16519Oo0o0Oo0o0 = str2;
        this.f16520Oo0oOOo0oO = str3;
        this.f16523OoO0OoO0 = str4;
        this.f16522OoO0oOoO0o = str5;
        this.f16521OoO0OOoO0O = arrayList;
        this.f16524OoOO0OoOO0 = arrayList2;
        this.f16527OoOoOoOo = i;
        this.f16525OoOoOOoOoO = i2;
        this.f16526OoOooOoOoo = i3;
        this.f16528Ooo00Ooo00 = i4;
    }

    @Override // com.bytedance.bdtracker.C2762oOooOoOooO
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo6950OOoOOOoO() throws JSONException {
        if (this.f8287OOoOOOoO == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element_path", this.f16520Oo0oOOo0oO);
            jSONObject.put("page_key", this.f16518Oo0OoOo0Oo);
            ArrayList arrayList = this.f16524OoOO0OoOO0;
            if (arrayList != null && arrayList.size() > 0) {
                jSONObject.put("positions", new JSONArray((Collection) this.f16524OoOO0OoOO0));
            }
            ArrayList arrayList2 = this.f16521OoO0OOoO0O;
            if (arrayList2 != null && arrayList2.size() > 0) {
                jSONObject.put("texts", new JSONArray((Collection) this.f16521OoO0OOoO0O));
            }
            jSONObject.put("element_width", this.f16527OoOoOoOo);
            jSONObject.put("element_height", this.f16525OoOoOOoOoO);
            jSONObject.put("touch_x", this.f16526OoOooOoOoo);
            jSONObject.put("touch_y", this.f16528Ooo00Ooo00);
            jSONObject.put("page_title", this.f16519Oo0o0Oo0o0);
            jSONObject.put("element_id", this.f16523OoO0OoO0);
            jSONObject.put("element_type", this.f16522OoO0oOoO0o);
            this.f8287OOoOOOoO = jSONObject.toString();
        }
    }
}
