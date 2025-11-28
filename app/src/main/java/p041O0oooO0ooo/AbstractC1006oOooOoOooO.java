package p041O0oooO0ooo;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: O0oooȭO0oooжȭ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1006oOooOoOooO {
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static String m914oOOoooOOoo(String str) {
        return str.replace('-', '+').replace('_', '/');
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static String m915oOoOoOoO(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static byte[] m916oOooOoOooO(byte[] bArr) {
        return AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 27 ? bArr : AbstractC6462OooOoOooOo.m17635o0OOOo0OOO(m915oOoOoOoO(AbstractC6462OooOoOooOo.m17606Oo0oOOo0oO(bArr)));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static byte[] m917oOooooOooo(byte[] bArr) throws JSONException {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(AbstractC6462OooOoOooOo.m17606Oo0oOOo0oO(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (i != 0) {
                    sb.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                sb.append("{\"k\":\"");
                sb.append(m914oOOoooOOoo(jSONObject2.getString("k")));
                sb.append("\",\"kid\":\"");
                sb.append(m914oOOoooOOoo(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return AbstractC6462OooOoOooOo.m17635o0OOOo0OOO(sb.toString());
        } catch (JSONException e) {
            AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("ClearKeyUtil", "Failed to adjust response data: " + AbstractC6462OooOoOooOo.m17606Oo0oOOo0oO(bArr), e);
            return bArr;
        }
    }
}
