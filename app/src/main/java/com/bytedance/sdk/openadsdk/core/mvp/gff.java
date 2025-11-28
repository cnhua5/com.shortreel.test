package com.bytedance.sdk.openadsdk.core.mvp;

import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.mvp.gff.fxn;
import com.bytedance.sdk.openadsdk.core.mvp.kg.gff;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class gff {
    protected List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> bh;
    protected int fxn;
    protected fxn.EnumC0197fxn gff;
    private String hie;
    protected fxn.kg hm;
    protected int kg;
    private jz mvp;
    protected String rb;

    /* renamed from: sg */
    protected List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> f20154sg;
    protected String tw;
    private final AtomicBoolean dgx = new AtomicBoolean(false);
    protected String jq = "endcard_click";

    /* renamed from: com.bytedance.sdk.openadsdk.core.mvp.gff$1 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] fxn;

        static {
            int[] iArr = new int[fxn.kg.values().length];
            fxn = iArr;
            try {
                iArr[fxn.kg.STATIC_RESOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                fxn[fxn.kg.HTML_RESOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                fxn[fxn.kg.IFRAME_RESOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public gff(int i, int i2, fxn.EnumC0197fxn enumC0197fxn, fxn.kg kgVar, String str, List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> list, List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> list2, String str2) {
        this.bh = new ArrayList();
        this.f20154sg = new ArrayList();
        this.fxn = i;
        this.kg = i2;
        this.gff = enumC0197fxn;
        this.hm = kgVar;
        this.rb = str;
        this.bh = list;
        this.f20154sg = list2;
        this.tw = str2;
    }

    public String bh() {
        return this.rb;
    }

    public void fxn(long j) {
        com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(null, this.bh, null, j, this.hie, new gff.kg(this.jq, this.mvp), null);
    }

    public int gff() {
        return this.kg;
    }

    public String hm() {
        int i = AnonymousClass1.fxn[this.hm.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return this.rb;
            }
            if (i != 3) {
                return null;
            }
            return "<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"" + this.fxn + "\" height=\"" + this.kg + "\" src=\"" + this.rb + "\"></iframe>";
        }
        fxn.EnumC0197fxn enumC0197fxn = this.gff;
        if (enumC0197fxn == fxn.EnumC0197fxn.IMAGE) {
            return "<html><head></head><body style=\"margin:0;padding:0\"><img src=\"" + this.rb + "\" width=\"100%\" style=\"max-width:100%;max-height:100%;\" /></body></html>";
        }
        if (enumC0197fxn != fxn.EnumC0197fxn.JAVASCRIPT) {
            return null;
        }
        return "<script src=\"" + this.rb + "\"></script>";
    }

    public int kg() {
        return this.fxn;
    }

    public String rb() {
        if (this.hm == fxn.kg.STATIC_RESOURCE && this.gff == fxn.EnumC0197fxn.IMAGE) {
            return this.rb;
        }
        return null;
    }

    public static float fxn(int i, int i2, int i3, int i4, fxn.kg kgVar, fxn.EnumC0197fxn enumC0197fxn) {
        if (i2 == 0 || i4 == 0) {
            return 0.0f;
        }
        float f = i;
        float f2 = i3;
        return fxn(kgVar, enumC0197fxn) / ((Math.abs((f / i2) - (f2 / i4)) + Math.abs((f - f2) / f)) + 1.0f);
    }

    public void kg(long j) {
        if (this.dgx.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.core.mvp.kg.gff.kg((jz) null, this.f20154sg, (com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn) null, j, this.hie, (String) null);
        }
    }

    public static gff kg(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("width");
        int iOptInt2 = jSONObject.optInt("height");
        String strOptString = jSONObject.optString("creativeType", fxn.EnumC0197fxn.NONE.toString());
        String strOptString2 = jSONObject.optString("resourceType", fxn.kg.HTML_RESOURCE.toString());
        String strOptString3 = jSONObject.optString("contentUrl");
        String strOptString4 = jSONObject.optString("clickThroughUri");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("clickTrackers");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("creativeViewTrackers");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            arrayList.add(new gff.fxn(jSONArrayOptJSONArray.optString(i)).fxn());
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
            arrayList2.add(new gff.fxn(jSONArrayOptJSONArray2.optString(i2)).fxn());
        }
        return new gff(iOptInt, iOptInt2, fxn.EnumC0197fxn.valueOf(strOptString), fxn.kg.valueOf(strOptString2), strOptString3, arrayList, arrayList2, strOptString4);
    }

    private static float fxn(fxn.kg kgVar, fxn.EnumC0197fxn enumC0197fxn) {
        int i = AnonymousClass1.fxn[kgVar.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return i != 3 ? 0.0f : 1.0f;
            }
            return 1.2f;
        }
        if (fxn.EnumC0197fxn.JAVASCRIPT.equals(enumC0197fxn)) {
            return 1.0f;
        }
        return fxn.EnumC0197fxn.IMAGE.equals(enumC0197fxn) ? 0.8f : 0.0f;
    }

    public void fxn(String str) {
        this.hie = str;
    }

    public JSONObject fxn() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", this.fxn);
        jSONObject.put("height", this.kg);
        jSONObject.put("creativeType", this.gff.toString());
        jSONObject.put("resourceType", this.hm.toString());
        jSONObject.put("contentUrl", this.rb);
        jSONObject.put("clickThroughUri", this.tw);
        jSONObject.put("clickTrackers", com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(this.bh));
        jSONObject.put("creativeViewTrackers", com.bytedance.sdk.openadsdk.core.mvp.kg.gff.fxn(this.f20154sg));
        return jSONObject;
    }

    public void fxn(jz jzVar) {
        this.mvp = jzVar;
    }
}
