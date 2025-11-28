package com.bytedance.sdk.openadsdk.core.mvp.kg;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.bytedance.sdk.component.tw.tw;
import com.bytedance.sdk.component.utils.ke;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.mvp.kg.fxn;
import com.bytedance.sdk.openadsdk.core.mvp.kg.kg;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class gff {
    private static final Map<String, kg> fxn = new ConcurrentHashMap();
    private static final AtomicBoolean kg = new AtomicBoolean(false);
    private boolean bh;
    private final String gff;
    private final boolean hm;
    private EnumC0199gff rb;

    /* renamed from: com.bytedance.sdk.openadsdk.core.mvp.kg.gff$1 */
    public static class AnonymousClass1 implements ke.fxn {
        @Override // com.bytedance.sdk.component.utils.ke.fxn
        public void fxn(Context context, Intent intent, boolean z, int i) {
            if (i == 0 || gff.fxn.size() <= 0) {
                return;
            }
            gff.kg();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.mvp.kg.gff$3 */
    public static class AnonymousClass3 extends tw {
        final /* synthetic */ String bh;
        final /* synthetic */ kg fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ boolean hm;
        final /* synthetic */ boolean kg;
        final /* synthetic */ String rb;

        /* renamed from: sg */
        final /* synthetic */ String f20157sg;
        final /* synthetic */ boolean tw;

        /* renamed from: com.bytedance.sdk.openadsdk.core.mvp.kg.gff$3$1 */
        public class AnonymousClass1 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
            final /* synthetic */ JSONObject fxn;

            public AnonymousClass1(JSONObject jSONObject) {
                jSONObject = jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() {
                if (!z) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("retry", true);
                    return jSONObject;
                } catch (Throwable unused) {
                    return null;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                return jSONObject;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, kg kgVar, boolean z, String str2, boolean z2, String str3, String str4, String str5, boolean z3) {
            super(str);
            kgVar = kgVar;
            z = z;
            str = str2;
            z = z2;
            str = str3;
            str = str4;
            str = str5;
            z = z3;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", kgVar.kg);
                jSONObject.put("success", z);
                jSONObject.put("url", str);
                if (z) {
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, str);
                    }
                    if (kgVar.gff >= 0.0f) {
                        jSONObject.put("progress", Math.round(r1 * 100.0f) / 100.0d);
                    }
                }
            } catch (Throwable unused) {
            }
            com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), kgVar.fxn, str, str, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.core.mvp.kg.gff.3.1
                final /* synthetic */ JSONObject fxn;

                public AnonymousClass1(JSONObject jSONObject2) {
                    jSONObject = jSONObject2;
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject fxn() {
                    if (!z) {
                        return null;
                    }
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("retry", true);
                        return jSONObject2;
                    } catch (Throwable unused2) {
                        return null;
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject gff() {
                    return jSONObject;
                }
            });
        }
    }

    public static class fxn {
        private final String fxn;
        private EnumC0199gff kg = EnumC0199gff.TRACKING_URL;
        private boolean gff = false;

        public fxn(String str) {
            this.fxn = str;
        }

        public fxn fxn(boolean z) {
            this.gff = z;
            return this;
        }

        public gff fxn() {
            return new gff(this.fxn, this.kg, Boolean.valueOf(this.gff));
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.mvp.kg.gff$gff */
    public enum EnumC0199gff {
        TRACKING_URL,
        QUARTILE_EVENT
    }

    public static class kg {
        final jz fxn;
        float gff;
        String kg;

        public kg(String str, jz jzVar) {
            this(str, jzVar, -1.0f);
        }

        public String toString() {
            return super.toString();
        }

        public kg(String str, jz jzVar, float f) {
            this.kg = str;
            this.fxn = jzVar;
            this.gff = f;
        }
    }

    static {
        ke.fxn(new ke.fxn() { // from class: com.bytedance.sdk.openadsdk.core.mvp.kg.gff.1
            @Override // com.bytedance.sdk.component.utils.ke.fxn
            public void fxn(Context context, Intent intent, boolean z, int i) {
                if (i == 0 || gff.fxn.size() <= 0) {
                    return;
                }
                gff.kg();
            }
        }, rmu.fxn());
    }

    public gff(String str, EnumC0199gff enumC0199gff, Boolean bool) {
        this.gff = str;
        this.rb = enumC0199gff;
        this.hm = bool.booleanValue();
    }

    public static List<com.bytedance.sdk.openadsdk.core.mvp.kg.fxn> gff(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new fxn.C0198fxn(jSONObjectOptJSONObject.optString("content"), jSONObjectOptJSONObject.optLong("trackingMilliseconds", 0L)).fxn());
                }
            }
        }
        return arrayList;
    }

    public static void kg(jz jzVar, @NonNull List<gff> list, @Nullable com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn fxnVar, @Nullable long j, @Nullable String str, String str2) {
        fxn(jzVar, list, fxnVar, j, str, null, str2);
    }

    public boolean hm() {
        return this.hm;
    }

    public void j_() {
        this.bh = true;
    }

    public boolean rb() {
        return this.bh;
    }

    public static List<String> fxn(jz jzVar, @NonNull List<gff> list, @Nullable com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn fxnVar, @Nullable long j, @Nullable String str, String str2) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (gff gffVar : list) {
            if (gffVar != null && (!gffVar.rb() || gffVar.hm())) {
                arrayList.add(gffVar.gff());
                gffVar.j_();
            }
        }
        return arrayList.isEmpty() ? arrayList : new com.bytedance.sdk.openadsdk.core.mvp.gff.gff(arrayList, jzVar).fxn(fxnVar).fxn(j).kg(str).fxn(str2).fxn();
    }

    public static void kg() {
        if (kg.compareAndSet(false, true)) {
            Map<String, kg> map = fxn;
            HashSet<Map.Entry> hashSet = new HashSet(map.entrySet());
            map.clear();
            for (Map.Entry entry : hashSet) {
                if (entry != null) {
                    fxn((String) entry.getKey(), (kg) entry.getValue(), true);
                }
            }
            kg.set(false);
        }
    }

    public String gff() {
        return this.gff;
    }

    public static void kg(boolean z, String str, String str2, kg kgVar, String str3, boolean z2) {
        jz jzVar;
        if (kgVar == null || (jzVar = kgVar.fxn) == null) {
            return;
        }
        boolean zEw = jzVar.ew();
        String str4 = zEw ? "dsp_track_link_result" : "track_link_result";
        com.bytedance.sdk.openadsdk.hm.gff.fxn(new tw(str4) { // from class: com.bytedance.sdk.openadsdk.core.mvp.kg.gff.3
            final /* synthetic */ String bh;
            final /* synthetic */ kg fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ boolean hm;
            final /* synthetic */ boolean kg;
            final /* synthetic */ String rb;

            /* renamed from: sg */
            final /* synthetic */ String f20157sg;
            final /* synthetic */ boolean tw;

            /* renamed from: com.bytedance.sdk.openadsdk.core.mvp.kg.gff$3$1 */
            public class AnonymousClass1 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
                final /* synthetic */ JSONObject fxn;

                public AnonymousClass1(JSONObject jSONObject2) {
                    jSONObject = jSONObject2;
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject fxn() {
                    if (!z) {
                        return null;
                    }
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("retry", true);
                        return jSONObject2;
                    } catch (Throwable unused2) {
                        return null;
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject gff() {
                    return jSONObject;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(String str42, kg kgVar2, boolean z3, String str32, boolean zEw2, String str5, String str22, String str422, boolean z22) {
                super(str422);
                kgVar = kgVar2;
                z = z3;
                str = str32;
                z = zEw2;
                str = str5;
                str = str22;
                str = str422;
                z = z22;
            }

            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("type", kgVar.kg);
                    jSONObject2.put("success", z);
                    jSONObject2.put("url", str);
                    if (z) {
                        if (!TextUtils.isEmpty(str)) {
                            jSONObject2.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, str);
                        }
                        if (kgVar.gff >= 0.0f) {
                            jSONObject2.put("progress", Math.round(r1 * 100.0f) / 100.0d);
                        }
                    }
                } catch (Throwable unused) {
                }
                com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), kgVar.fxn, str, str, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.core.mvp.kg.gff.3.1
                    final /* synthetic */ JSONObject fxn;

                    public AnonymousClass1(JSONObject jSONObject22) {
                        jSONObject = jSONObject22;
                    }

                    @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                    public JSONObject fxn() {
                        if (!z) {
                            return null;
                        }
                        try {
                            JSONObject jSONObject22 = new JSONObject();
                            jSONObject22.put("retry", true);
                            return jSONObject22;
                        } catch (Throwable unused2) {
                            return null;
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                    public JSONObject gff() {
                        return jSONObject;
                    }
                });
            }
        });
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.mvp.kg.gff$2 */
    public static class AnonymousClass2 extends com.bytedance.sdk.component.sg.fxn.fxn {
        final /* synthetic */ String gff;
        final /* synthetic */ boolean kg;

        public AnonymousClass2(boolean z, String str) {
            z = z;
            str = str;
        }

        @Override // com.bytedance.sdk.component.sg.fxn.fxn
        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar) {
            String str;
            boolean z;
            kg kgVar2 = kgVar;
            if (kgVar2 == null || kgVar2.fxn == null) {
                return;
            }
            String str2 = null;
            if (kgVar == null || !kgVar.bh()) {
                if (kgVar != null) {
                    str2 = kgVar.fxn() + ":" + kgVar.kg();
                    if (!z && (kgVar.fxn() <= 300 || kgVar.fxn() >= 400)) {
                        gff.fxn.put(str, kgVar);
                    }
                }
                str = str2;
                z = false;
            } else {
                str = null;
                z = true;
            }
            gff.kg(z, str, qhf.gff(kgVar.fxn.md()), kgVar, str, z);
            if (!z || gff.fxn.isEmpty()) {
                return;
            }
            gff.kg();
        }

        @Override // com.bytedance.sdk.component.sg.fxn.fxn
        public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
            jz jzVar;
            kg kgVar = kgVar;
            if (kgVar != null && (jzVar = kgVar.fxn) != null) {
                gff.kg(false, iOException != null ? iOException.getMessage() : null, qhf.gff(jzVar.md()), kgVar, str, z);
            }
            if (z || kgVar == null) {
                return;
            }
            gff.fxn.put(str, kgVar);
        }
    }

    public static List<com.bytedance.sdk.openadsdk.core.mvp.kg.kg> kg(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new kg.fxn(jSONObjectOptJSONObject.optString("content"), (float) jSONObjectOptJSONObject.optDouble("trackingFraction", AudioStats.AUDIO_AMPLITUDE_NONE)).fxn());
                }
            }
        }
        return arrayList;
    }

    public static boolean fxn(jz jzVar, @NonNull List<gff> list, @Nullable com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn fxnVar, @Nullable long j, @Nullable String str, kg kgVar, @Nullable String str2) {
        List<String> listFxn = fxn(jzVar, list, fxnVar, j, str, str2);
        fxn(listFxn, kgVar);
        return !listFxn.isEmpty();
    }

    public static void fxn(List<String> list, kg kgVar) {
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            if (!TextUtils.isEmpty(str)) {
                fxn(str, kgVar, false);
            }
        }
    }

    private static void fxn(String str, kg kgVar, boolean z) {
        com.bytedance.sdk.component.sg.kg.kg kgVarGff = com.bytedance.sdk.openadsdk.je.kg.kg().gff().gff();
        if (kgVarGff == null) {
            return;
        }
        kgVarGff.fxn(true);
        kgVarGff.kg(str);
        kgVarGff.fxn(new com.bytedance.sdk.component.sg.fxn.fxn() { // from class: com.bytedance.sdk.openadsdk.core.mvp.kg.gff.2
            final /* synthetic */ String gff;
            final /* synthetic */ boolean kg;

            public AnonymousClass2(boolean z2, String str2) {
                z = z2;
                str = str2;
            }

            @Override // com.bytedance.sdk.component.sg.fxn.fxn
            public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, com.bytedance.sdk.component.sg.kg kgVar2) {
                String str2;
                boolean z2;
                kg kgVar22 = kgVar;
                if (kgVar22 == null || kgVar22.fxn == null) {
                    return;
                }
                String str22 = null;
                if (kgVar2 == null || !kgVar2.bh()) {
                    if (kgVar2 != null) {
                        str22 = kgVar2.fxn() + ":" + kgVar2.kg();
                        if (!z && (kgVar2.fxn() <= 300 || kgVar2.fxn() >= 400)) {
                            gff.fxn.put(str, kgVar);
                        }
                    }
                    str2 = str22;
                    z2 = false;
                } else {
                    str2 = null;
                    z2 = true;
                }
                gff.kg(z2, str2, qhf.gff(kgVar.fxn.md()), kgVar, str, z);
                if (!z2 || gff.fxn.isEmpty()) {
                    return;
                }
                gff.kg();
            }

            @Override // com.bytedance.sdk.component.sg.fxn.fxn
            public void fxn(com.bytedance.sdk.component.sg.kg.gff gffVar, IOException iOException) {
                jz jzVar;
                kg kgVar2 = kgVar;
                if (kgVar2 != null && (jzVar = kgVar2.fxn) != null) {
                    gff.kg(false, iOException != null ? iOException.getMessage() : null, qhf.gff(jzVar.md()), kgVar, str, z);
                }
                if (z || kgVar == null) {
                    return;
                }
                gff.fxn.put(str, kgVar);
            }
        });
    }

    public static JSONArray fxn(List<gff> list) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            jSONArray.put(list.get(i).gff());
        }
        return jSONArray;
    }

    public static List<gff> fxn(JSONArray jSONArray) {
        return fxn(jSONArray, false);
    }

    public static List<gff> fxn(JSONArray jSONArray, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(new fxn(strOptString).fxn(z).fxn());
                }
            }
        }
        return arrayList;
    }
}
