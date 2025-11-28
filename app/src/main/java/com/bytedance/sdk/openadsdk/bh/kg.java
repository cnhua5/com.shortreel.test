package com.bytedance.sdk.openadsdk.bh;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.tw;
import com.bytedance.sdk.openadsdk.ckl.fxn.gff;
import com.bytedance.sdk.openadsdk.ckl.fxn.hm;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.utils.rz;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg {
    private static volatile kg fxn;
    private final ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.xdg.fxn> kg = new ConcurrentHashMap<>();
    private com.bytedance.sdk.openadsdk.xdg.fxn gff = null;
    private volatile boolean hm = false;
    private volatile HandlerThread rb = null;
    private volatile Handler bh = null;

    /* renamed from: sg */
    private String f20062sg = "";
    private int tw = 0;
    private volatile long jq = 0;
    private final Runnable hie = new Runnable() { // from class: com.bytedance.sdk.openadsdk.bh.kg.6
        public AnonymousClass6() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    if (fxn.fxn().rb()) {
                        Set<String> setKeySet = kg.this.kg.keySet();
                        if (setKeySet.size() > kg.this.tw) {
                            kg.this.tw = setKeySet.size();
                        }
                        HashSet hashSet = new HashSet(5);
                        ArrayList arrayList = new ArrayList(setKeySet.size());
                        arrayList.addAll(kg.this.kg.values());
                        Collections.sort(arrayList);
                        for (int i = 0; i < arrayList.size() && i < 5; i++) {
                            hashSet.add(((com.bytedance.sdk.openadsdk.xdg.fxn) arrayList.get(i)).kg());
                        }
                        try {
                            for (String str : setKeySet) {
                                com.bytedance.sdk.openadsdk.xdg.fxn fxnVar = (com.bytedance.sdk.openadsdk.xdg.fxn) kg.this.kg.get(str);
                                if (fxnVar != null) {
                                    JSONObject jSONObjectFxn = fxnVar.fxn(jSONObject2);
                                    if (hashSet.contains(str)) {
                                        jSONObject.put(str, jSONObjectFxn);
                                    }
                                }
                            }
                            jSONObject.put("common", jSONObject2);
                        } catch (JSONException e) {
                            dx.gff(e.getMessage(), new Object[0]);
                        }
                    } else {
                        try {
                            if (kg.this.gff != null) {
                                jSONObject.put("common", kg.this.gff.fxn(jSONObject2));
                            }
                        } catch (JSONException e2) {
                            dx.gff(e2.getMessage(), new Object[0]);
                        }
                    }
                } catch (Throwable th) {
                    dx.gff(th.getMessage(), new Object[0]);
                }
                kg.this.f20062sg = jSONObject.toString();
                kg kgVar = kg.this;
                kgVar.fxn(kgVar.hie, fxn.fxn().hm());
            } catch (OutOfMemoryError e3) {
                dx.gff(e3.getMessage(), new Object[0]);
            }
        }
    };

    /* renamed from: com.bytedance.sdk.openadsdk.bh.kg$1 */
    public class AnonymousClass1 implements com.bytedance.sdk.openadsdk.ckl.kg {
        final /* synthetic */ long fxn;

        public AnonymousClass1(long j) {
            j = j;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        @Nullable
        public gff getLogStats() throws Exception {
            kg.this.jq = j;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("msg", String.valueOf(kg.this.tw));
            return hm.kg().fxn("track_feature_result").kg(jSONObject.toString());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.bh.kg$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ String fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ String kg;

        public AnonymousClass2(String str, String str2, String str3) {
            str = str;
            str = str2;
            str = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            kg.this.fxn(str, str, str);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.bh.kg$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ String fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ String kg;

        public AnonymousClass3(String str, String str2, String str3) {
            str = str;
            str = str2;
            str = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            kg.this.fxn(str, str, str);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.bh.kg$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ jz fxn;
        final /* synthetic */ String kg;

        public AnonymousClass4(jz jzVar, String str) {
            jzVar = jzVar;
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strEi = jzVar.ei();
            String strEtc = jzVar.etc();
            if (TextUtils.isEmpty(strEi)) {
                return;
            }
            kg.this.fxn(str, strEi, strEtc);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.bh.kg$5 */
    public class AnonymousClass5 implements Runnable {
        final /* synthetic */ jz fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ String kg;

        public AnonymousClass5(jz jzVar, String str, String str2) {
            jzVar = jzVar;
            str = str;
            str = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            jz jzVar = jzVar;
            if (jzVar == null || TextUtils.isEmpty(jzVar.ei())) {
                return;
            }
            kg.this.fxn(str, jzVar.ei(), jzVar.etc() + str);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.bh.kg$6 */
    public class AnonymousClass6 implements Runnable {
        public AnonymousClass6() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    if (fxn.fxn().rb()) {
                        Set<String> setKeySet = kg.this.kg.keySet();
                        if (setKeySet.size() > kg.this.tw) {
                            kg.this.tw = setKeySet.size();
                        }
                        HashSet hashSet = new HashSet(5);
                        ArrayList arrayList = new ArrayList(setKeySet.size());
                        arrayList.addAll(kg.this.kg.values());
                        Collections.sort(arrayList);
                        for (int i = 0; i < arrayList.size() && i < 5; i++) {
                            hashSet.add(((com.bytedance.sdk.openadsdk.xdg.fxn) arrayList.get(i)).kg());
                        }
                        try {
                            for (String str : setKeySet) {
                                com.bytedance.sdk.openadsdk.xdg.fxn fxnVar = (com.bytedance.sdk.openadsdk.xdg.fxn) kg.this.kg.get(str);
                                if (fxnVar != null) {
                                    JSONObject jSONObjectFxn = fxnVar.fxn(jSONObject2);
                                    if (hashSet.contains(str)) {
                                        jSONObject.put(str, jSONObjectFxn);
                                    }
                                }
                            }
                            jSONObject.put("common", jSONObject2);
                        } catch (JSONException e) {
                            dx.gff(e.getMessage(), new Object[0]);
                        }
                    } else {
                        try {
                            if (kg.this.gff != null) {
                                jSONObject.put("common", kg.this.gff.fxn(jSONObject2));
                            }
                        } catch (JSONException e2) {
                            dx.gff(e2.getMessage(), new Object[0]);
                        }
                    }
                } catch (Throwable th) {
                    dx.gff(th.getMessage(), new Object[0]);
                }
                kg.this.f20062sg = jSONObject.toString();
                kg kgVar = kg.this;
                kgVar.fxn(kgVar.hie, fxn.fxn().hm());
            } catch (OutOfMemoryError e3) {
                dx.gff(e3.getMessage(), new Object[0]);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.bh.kg$7 */
    public class AnonymousClass7 implements Runnable {
        public AnonymousClass7() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!fxn.fxn().rb()) {
                if (kg.this.gff != null) {
                    kg.this.gff.fxn();
                }
            } else {
                Iterator it = kg.this.kg.keySet().iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.openadsdk.xdg.fxn fxnVar = (com.bytedance.sdk.openadsdk.xdg.fxn) kg.this.kg.get((String) it.next());
                    if (fxnVar != null) {
                        fxnVar.fxn();
                    }
                }
            }
        }
    }

    private kg() {
    }

    private void rb() {
        if (this.hm) {
            return;
        }
        this.hm = true;
        fxn(this.hie, fxn.fxn().hm());
    }

    private Handler gff() {
        if (this.rb == null || !this.rb.isAlive()) {
            synchronized (zu.class) {
                try {
                    if (this.rb == null || !this.rb.isAlive()) {
                        this.rb = tw.fxn("csj_feature", -1);
                        this.bh = new Handler(this.rb.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (this.bh == null) {
            synchronized (zu.class) {
                try {
                    if (this.bh == null) {
                        this.bh = new Handler(this.rb.getLooper());
                    }
                } finally {
                }
            }
        }
        return this.bh;
    }

    private void hm() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.jq > 10000) {
            com.bytedance.sdk.openadsdk.ckl.gff.fxn("track_feature_result", false, (com.bytedance.sdk.openadsdk.ckl.kg) new com.bytedance.sdk.openadsdk.ckl.kg() { // from class: com.bytedance.sdk.openadsdk.bh.kg.1
                final /* synthetic */ long fxn;

                public AnonymousClass1(long jElapsedRealtime2) {
                    j = jElapsedRealtime2;
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.kg
                @Nullable
                public gff getLogStats() throws Exception {
                    kg.this.jq = j;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("msg", String.valueOf(kg.this.tw));
                    return hm.kg().fxn("track_feature_result").kg(jSONObject.toString());
                }
            });
        }
    }

    public void kg() {
        try {
            if (fxn.fxn().gff()) {
                fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.bh.kg.7
                    public AnonymousClass7() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!fxn.fxn().rb()) {
                            if (kg.this.gff != null) {
                                kg.this.gff.fxn();
                            }
                        } else {
                            Iterator it = kg.this.kg.keySet().iterator();
                            while (it.hasNext()) {
                                com.bytedance.sdk.openadsdk.xdg.fxn fxnVar = (com.bytedance.sdk.openadsdk.xdg.fxn) kg.this.kg.get((String) it.next());
                                if (fxnVar != null) {
                                    fxnVar.fxn();
                                }
                            }
                        }
                    }
                });
            }
        } catch (OutOfMemoryError e) {
            dx.gff(e.getMessage(), new Object[0]);
        }
    }

    private void fxn(Runnable runnable) {
        if (rz.fxn || runnable == null) {
            return;
        }
        try {
            gff().post(runnable);
        } catch (Throwable unused) {
        }
    }

    public void fxn(Runnable runnable, long j) {
        if (rz.fxn || runnable == null) {
            return;
        }
        try {
            gff().postDelayed(runnable, j);
        } catch (Throwable unused) {
        }
    }

    public static kg fxn() {
        if (fxn == null) {
            synchronized (com.bytedance.sdk.openadsdk.core.gff.class) {
                try {
                    if (fxn == null) {
                        fxn = new kg();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    public void fxn(JSONObject jSONObject) throws JSONException {
        if (fxn.fxn().gff()) {
            try {
                jSONObject.put("feature_data", this.f20062sg);
                hm();
            } catch (JSONException e) {
                dx.gff(e.getMessage(), new Object[0]);
            }
        }
    }

    public void fxn(@NonNull String str, @NonNull String str2, String str3) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && fxn.fxn().gff()) {
                rb();
                if (fxn.fxn().rb()) {
                    com.bytedance.sdk.openadsdk.xdg.fxn fxnVar = this.kg.get(str2);
                    if (fxnVar == null) {
                        fxnVar = new com.bytedance.sdk.openadsdk.xdg.fxn(str2);
                    }
                    fxnVar.fxn(str, str3);
                    this.kg.put(str2, fxnVar);
                    return;
                }
                if (this.gff == null) {
                    this.gff = new com.bytedance.sdk.openadsdk.xdg.fxn(str2);
                }
                this.gff.fxn(str, str3);
            }
        } catch (OutOfMemoryError e) {
            dx.gff(e.getMessage(), new Object[0]);
        }
    }

    public void fxn(@NonNull String str, @NonNull String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !fxn.fxn().gff()) {
            return;
        }
        if (!"show".equals(str) && !"click".equals(str) && !"dislike".equals(str)) {
            if (fxn.fxn().je()) {
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                if (!"rewarded_video".equals(str4) && !"fullscreen_interstitial_ad".equals(str4) && !"open_ad".equals(str4)) {
                    return;
                }
            }
            if ("feed_play".equals(str) || "feed_pause".equals(str) || "feed_continue".equals(str) || "feed_over".equals(str) || "feed_break".equals(str) || "play_error".equals(str)) {
                fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.bh.kg.3
                    final /* synthetic */ String fxn;
                    final /* synthetic */ String gff;
                    final /* synthetic */ String kg;

                    public AnonymousClass3(String str5, String str22, String str32) {
                        str = str5;
                        str = str22;
                        str = str32;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        kg.this.fxn(str, str, str);
                    }
                });
                return;
            }
            return;
        }
        fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.bh.kg.2
            final /* synthetic */ String fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ String kg;

            public AnonymousClass2(String str5, String str22, String str32) {
                str = str5;
                str = str22;
                str = str32;
            }

            @Override // java.lang.Runnable
            public void run() {
                kg.this.fxn(str, str, str);
            }
        });
    }

    public void fxn(@NonNull String str, jz jzVar) {
        if (!TextUtils.isEmpty(str) && fxn.fxn().gff() && jz.rb(jzVar)) {
            if (!fxn.fxn().je() || jzVar.va() == 8 || jzVar.va() == 7 || jzVar.va() == 3) {
                if ("videoPercent30".equals(str) || "videoForceBreak".equals(str)) {
                    fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.bh.kg.4
                        final /* synthetic */ jz fxn;
                        final /* synthetic */ String kg;

                        public AnonymousClass4(jz jzVar2, String str2) {
                            jzVar = jzVar2;
                            str = str2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            String strEi = jzVar.ei();
                            String strEtc = jzVar.etc();
                            if (TextUtils.isEmpty(strEi)) {
                                return;
                            }
                            kg.this.fxn(str, strEi, strEtc);
                        }
                    });
                }
            }
        }
    }

    public void fxn(@NonNull String str, jz jzVar, String str2) {
        if (TextUtils.isEmpty(str) || !fxn.fxn().gff()) {
            return;
        }
        if ("landingStart".equals(str) || "landingFinish".equals(str) || "landingContinue".equals(str) || "landingPause".equals(str)) {
            fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.bh.kg.5
                final /* synthetic */ jz fxn;
                final /* synthetic */ String gff;
                final /* synthetic */ String kg;

                public AnonymousClass5(jz jzVar2, String str3, String str22) {
                    jzVar = jzVar2;
                    str = str3;
                    str = str22;
                }

                @Override // java.lang.Runnable
                public void run() {
                    jz jzVar2 = jzVar;
                    if (jzVar2 == null || TextUtils.isEmpty(jzVar2.ei())) {
                        return;
                    }
                    kg.this.fxn(str, jzVar.ei(), jzVar.etc() + str);
                }
            });
        }
    }
}
