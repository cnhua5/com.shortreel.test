package com.bytedance.sdk.openadsdk.ckl;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.tw.tw;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.ckl.fxn.hm;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.mvp;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.settings.rlu;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.io.File;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class gff {
    private static volatile gff fxn;

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$1 */
    public static class AnonymousClass1 implements kg {
        final /* synthetic */ long fxn;
        final /* synthetic */ jz kg;

        public AnonymousClass1(long j, jz jzVar) {
            j = j;
            jzVar = jzVar;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        @Nullable
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reveice_ts", j);
            if (jzVar.va() == 3) {
                jSONObject.put("is_icon_only", jzVar.ke() ? 1 : 0);
            }
            return hm.kg().fxn("bidding_receive").kg(jSONObject.toString());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$10 */
    public static class AnonymousClass10 implements kg {
        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            JSONObject jSONObject = new JSONObject();
            File file = new File(CacheDirFactory.getRootDir());
            long j = 0;
            if (file.exists() && file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    long jFxn = gff.fxn(file2);
                    j += jFxn;
                    jSONObject.put(file2.getName(), jFxn);
                }
            }
            if (j < 524288000) {
                return null;
            }
            return hm.kg().fxn("disk_log").kg(jSONObject.toString());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$11 */
    public static class AnonymousClass11 implements kg {
        final /* synthetic */ long fxn;

        public AnonymousClass11(long j) {
            j = j;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        @Nullable
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", j);
            return hm.kg().fxn("bidding_load").kg(jSONObject.toString());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$12 */
    public static class AnonymousClass12 implements kg {
        public AnonymousClass12() {
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            return hmVar;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$13 */
    public static class AnonymousClass13 implements kg {
        final /* synthetic */ long fxn;
        final /* synthetic */ long gff;
        final /* synthetic */ String hm;
        final /* synthetic */ long kg;
        final /* synthetic */ int rb;

        public AnonymousClass13(long j, long j2, long j3, String str, int i) {
            j = j;
            j = j2;
            j = j3;
            str = str;
            i = i;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", j);
            jSONObject.put("renderDuration", j);
            jSONObject.put("showToRenderDuration", j);
            jSONObject.put(ITTVideoEngineEventSource.KEY_TAG, str);
            jSONObject.put("renderType", i);
            return hm.kg().fxn("ad_show_cost_time").kg(jSONObject.toString());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$14 */
    public static class AnonymousClass14 implements kg<com.bytedance.sdk.openadsdk.ckl.fxn.gff> {
        final /* synthetic */ int fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ String hm;
        final /* synthetic */ int kg;

        public AnonymousClass14(int i, int i2, String str, String str2) {
            i = i;
            i = i2;
            str = str;
            str = str2;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        @Nullable
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            String str;
            JSONObject jSONObject = new JSONObject();
            int i = i;
            if (i == 1) {
                str = "success";
            } else if (i == -1) {
                jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                jSONObject.put("error_msg", str);
                str = "fail";
            } else {
                str = "start";
            }
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("url", str);
            }
            jSONObject.put("status", str);
            return hm.kg().fxn("ipv6_req").kg(jSONObject.toString());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$15 */
    public static class AnonymousClass15 implements kg {
        final /* synthetic */ boolean fxn;
        final /* synthetic */ String kg;

        public AnonymousClass15(boolean z, String str) {
            z = z;
            str = str;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        @Nullable
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("is_new", z ? 1 : 0);
                jSONObject.put("msg", str);
            } catch (Throwable unused) {
            }
            return hm.kg().fxn("img_error_param").kg(jSONObject.toString());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$16 */
    public static class AnonymousClass16 implements kg {
        final /* synthetic */ String kg;

        public AnonymousClass16(String str) {
            str = str;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        @Nullable
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            JSONObject jSONObjectGff = fxnVar.gff();
            if (jSONObjectGff == null) {
                jSONObjectGff = new JSONObject();
            }
            com.bytedance.sdk.openadsdk.hm.rb.kg.gff gffVarHm = fxnVar.hm();
            if (gffVarHm != null) {
                gffVarHm.fxn(jSONObjectGff);
            }
            return hm.kg().fxn(str).fxn(fxnVar.fxn().va()).kg(jSONObjectGff.toString());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$17 */
    public static class AnonymousClass17 implements kg {
        public AnonymousClass17() {
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        @Nullable
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", jzVar.rhk());
            jSONObject.put("channel_name", jzVar.wh());
            return hm.kg().fxn("download_gecko_start").fxn(jzVar.va()).kg(jSONObject.toString());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$18 */
    public static class AnonymousClass18 implements kg {
        final /* synthetic */ JSONObject kg;

        public AnonymousClass18(JSONObject jSONObject) {
            jSONObject = jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        @Nullable
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", jzVar.rhk());
            jSONObject.put("channel_name", jzVar.wh());
            jSONObject.put("data", jSONObject);
            return hm.kg().fxn("download_gecko_end").fxn(jzVar.va()).kg(jSONObject.toString());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$19 */
    public class AnonymousClass19 implements kg {
        final /* synthetic */ hm fxn;

        public AnonymousClass19(hm hmVar) {
            hmVar = hmVar;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            return hmVar;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$2 */
    public class AnonymousClass2 implements kg {
        final /* synthetic */ String fxn;

        public AnonymousClass2(String str) {
            str = str;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("playable_url", str);
            } catch (Throwable unused) {
            }
            return hm.kg().fxn("click_playable_test_tool").kg(jSONObject.toString());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$20 */
    public class AnonymousClass20 implements kg {
        final /* synthetic */ hm fxn;

        public AnonymousClass20(hm hmVar) {
            hmVar = hmVar;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            return hmVar;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$3 */
    public class AnonymousClass3 implements kg {
        final /* synthetic */ String fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ int kg;

        public AnonymousClass3(String str, int i, String str2) {
            str = str;
            i = i;
            str = str2;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("playable_url", str);
                jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                jSONObject.put("error_message", str);
            } catch (Throwable unused) {
            }
            return hm.kg().fxn("use_playable_test_tool_error").kg(jSONObject.toString());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$4 */
    public class AnonymousClass4 implements kg {
        final /* synthetic */ long fxn;
        final /* synthetic */ long gff;
        final /* synthetic */ long kg;

        public AnonymousClass4(long j, long j2, long j3) {
            j = j;
            j = j2;
            j = j3;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            int i = !zu.kg.get() ? 1 : 0;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("starttime", j);
                jSONObject.put("endtime", j);
                jSONObject.put("start_type", i);
            } catch (Throwable unused) {
            }
            return hm.kg().fxn("general_label").tw(String.valueOf(j)).kg(jSONObject.toString());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$5 */
    public static class AnonymousClass5 extends tw {
        public AnonymousClass5(String str) {
            super(str);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                gff.fxn().fxn("show_fail_log", new JSONObject());
            } catch (Throwable th) {
                dx.gff("StatsLogManager", th.getMessage());
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$6 */
    public class AnonymousClass6 implements kg {
        final /* synthetic */ String fxn;
        final /* synthetic */ JSONObject kg;

        public AnonymousClass6(String str, JSONObject jSONObject) {
            str = str;
            jSONObject = jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            return hm.kg().fxn(str).kg(jSONObject.toString());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$7 */
    public class AnonymousClass7 implements kg {
        final /* synthetic */ String fxn;
        final /* synthetic */ String kg;

        public AnonymousClass7(String str, String str2) {
            str = str;
            str = str2;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            return hm.kg().fxn(str).kg(str);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$8 */
    public class AnonymousClass8 implements kg {
        public AnonymousClass8() {
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            return hm.kg().fxn("blind_mode_status");
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.ckl.gff$9 */
    public class AnonymousClass9 implements kg {
        final /* synthetic */ JSONObject fxn;

        public AnonymousClass9(JSONObject jSONObject) {
            jSONObject = jSONObject;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.kg
        public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
            try {
                jSONObject.put("event", MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_REQ_FINSIH_TIME);
                jSONObject.put("uuid", mvp.gff(rmu.fxn()));
                String strFxn = "";
                try {
                    if (mvp.fxn(rmu.fxn()) != null) {
                        strFxn = mvp.fxn(rmu.fxn());
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
                jSONObject.put("device_id", strFxn);
                jSONObject.put("platform", "android");
                jSONObject.put("partner", "PangleSDK");
            } catch (Throwable th2) {
                th2.getMessage();
            }
            return hm.kg().fxn("ad_revenue").kg(jSONObject.toString());
        }
    }

    private gff() {
    }

    public static gff fxn() {
        if (fxn == null) {
            synchronized (gff.class) {
                try {
                    if (fxn == null) {
                        fxn = new gff();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    private boolean gff(hm hmVar) {
        return hmVar == null;
    }

    public static void hm() {
        fxn("disk_log", false, (kg) new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.10
            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                File file = new File(CacheDirFactory.getRootDir());
                long j = 0;
                if (file.exists() && file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        long jFxn = gff.fxn(file2);
                        j += jFxn;
                        jSONObject.put(file2.getName(), jFxn);
                    }
                }
                if (j < 524288000) {
                    return null;
                }
                return hm.kg().fxn("disk_log").kg(jSONObject.toString());
            }
        });
    }

    public static void kg(jz jzVar) {
        if (qhf.fxn(jzVar) == null || TextUtils.isEmpty(jzVar.wh())) {
            return;
        }
        fxn("download_gecko_start", false, (kg) new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.17
            public AnonymousClass17() {
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            @Nullable
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", jzVar.rhk());
                jSONObject.put("channel_name", jzVar.wh());
                return hm.kg().fxn("download_gecko_start").fxn(jzVar.va()).kg(jSONObject.toString());
            }
        });
    }

    public void gff() {
        fxn("blind_mode_status", true, (kg) new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.8
            public AnonymousClass8() {
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                return hm.kg().fxn("blind_mode_status");
            }
        });
    }

    public void kg(hm hmVar) {
        if (gff(hmVar)) {
            return;
        }
        hmVar.fxn("show_backup_endcard");
        rmu.rb().fxn(new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.20
            final /* synthetic */ hm fxn;

            public AnonymousClass20(hm hmVar2) {
                hmVar = hmVar2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                return hmVar;
            }
        });
    }

    public static void fxn(jz jzVar) {
        if (jzVar == null) {
            return;
        }
        fxn("bidding_receive", false, (kg) new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.1
            final /* synthetic */ long fxn;
            final /* synthetic */ jz kg;

            public AnonymousClass1(long j, jz jzVar2) {
                j = j;
                jzVar = jzVar2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            @Nullable
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("reveice_ts", j);
                if (jzVar.va() == 3) {
                    jSONObject.put("is_icon_only", jzVar.ke() ? 1 : 0);
                }
                return hm.kg().fxn("bidding_receive").kg(jSONObject.toString());
            }
        });
    }

    public static void kg() {
        yws.gff(new tw("showFailLog") { // from class: com.bytedance.sdk.openadsdk.ckl.gff.5
            public AnonymousClass5(String str) {
                super(str);
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    gff.fxn().fxn("show_fail_log", new JSONObject());
                } catch (Throwable th) {
                    dx.gff("StatsLogManager", th.getMessage());
                }
            }
        });
    }

    public static void kg(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                rmu.rb().fxn(new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.12
                    public AnonymousClass12() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.ckl.kg
                    public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                        return hmVar;
                    }
                }, false);
            }
        } catch (Throwable th) {
            dx.gff("StatsLogManager", th.getMessage());
        }
    }

    public static void fxn(jz jzVar, long j) {
        if (jzVar == null) {
            return;
        }
        fxn("bidding_load", false, (kg) new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.11
            final /* synthetic */ long fxn;

            public AnonymousClass11(long j2) {
                j = j2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            @Nullable
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", j);
                return hm.kg().fxn("bidding_load").kg(jSONObject.toString());
            }
        });
    }

    public static void fxn(String str, com.bytedance.sdk.openadsdk.hm.rb.kg.fxn fxnVar) {
        if (fxnVar == null) {
            return;
        }
        fxn(str, false, (kg) new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.16
            final /* synthetic */ String kg;

            public AnonymousClass16(String str2) {
                str = str2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            @Nullable
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObjectGff = fxnVar.gff();
                if (jSONObjectGff == null) {
                    jSONObjectGff = new JSONObject();
                }
                com.bytedance.sdk.openadsdk.hm.rb.kg.gff gffVarHm = fxnVar.hm();
                if (gffVarHm != null) {
                    gffVarHm.fxn(jSONObjectGff);
                }
                return hm.kg().fxn(str).fxn(fxnVar.fxn().va()).kg(jSONObjectGff.toString());
            }
        });
    }

    public static void fxn(jz jzVar, JSONObject jSONObject) {
        if (qhf.fxn(jzVar) == null || TextUtils.isEmpty(jzVar.wh())) {
            return;
        }
        fxn("download_gecko_end", false, (kg) new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.18
            final /* synthetic */ JSONObject kg;

            public AnonymousClass18(JSONObject jSONObject2) {
                jSONObject = jSONObject2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            @Nullable
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", jzVar.rhk());
                jSONObject2.put("channel_name", jzVar.wh());
                jSONObject2.put("data", jSONObject);
                return hm.kg().fxn("download_gecko_end").fxn(jzVar.va()).kg(jSONObject2.toString());
            }
        });
    }

    public void fxn(hm hmVar) {
        if (gff(hmVar)) {
            return;
        }
        hmVar.fxn("express_ad_render");
        rmu.rb().fxn(new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.19
            final /* synthetic */ hm fxn;

            public AnonymousClass19(hm hmVar2) {
                hmVar = hmVar2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                return hmVar;
            }
        });
    }

    public void fxn(String str) {
        fxn("click_playable_test_tool", false, (kg) new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.2
            final /* synthetic */ String fxn;

            public AnonymousClass2(String str2) {
                str = str2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                } catch (Throwable unused) {
                }
                return hm.kg().fxn("click_playable_test_tool").kg(jSONObject.toString());
            }
        });
    }

    public void fxn(String str, int i, String str2) {
        fxn("use_playable_test_tool_error", false, (kg) new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.3
            final /* synthetic */ String fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ int kg;

            public AnonymousClass3(String str3, int i2, String str22) {
                str = str3;
                i = i2;
                str = str22;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("playable_url", str);
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                    jSONObject.put("error_message", str);
                } catch (Throwable unused) {
                }
                return hm.kg().fxn("use_playable_test_tool_error").kg(jSONObject.toString());
            }
        });
    }

    public void fxn(long j, long j2) {
        fxn("general_label", false, (kg) new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.4
            final /* synthetic */ long fxn;
            final /* synthetic */ long gff;
            final /* synthetic */ long kg;

            public AnonymousClass4(long j3, long j22, long j32) {
                j = j3;
                j = j22;
                j = j32;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                int i = !zu.kg.get() ? 1 : 0;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("starttime", j);
                    jSONObject.put("endtime", j);
                    jSONObject.put("start_type", i);
                } catch (Throwable unused) {
                }
                return hm.kg().fxn("general_label").tw(String.valueOf(j)).kg(jSONObject.toString());
            }
        });
    }

    public void fxn(String str, JSONObject jSONObject) {
        if (str == null || jSONObject == null) {
            return;
        }
        fxn(str, false, (kg) new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.6
            final /* synthetic */ String fxn;
            final /* synthetic */ JSONObject kg;

            public AnonymousClass6(String str2, JSONObject jSONObject2) {
                str = str2;
                jSONObject = jSONObject2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                return hm.kg().fxn(str).kg(jSONObject.toString());
            }
        });
    }

    public void fxn(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        fxn(str, false, (kg) new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.7
            final /* synthetic */ String fxn;
            final /* synthetic */ String kg;

            public AnonymousClass7(String str3, String str22) {
                str = str3;
                str = str22;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                return hm.kg().fxn(str).kg(str);
            }
        });
    }

    public void fxn(JSONObject jSONObject) {
        if (jSONObject == null) {
            dx.fxn("adRevenuePangle", "You must pass adRevenue json to pangle");
            return;
        }
        Object objOpt = jSONObject.opt("device_ad_mediation_platform");
        if (!(objOpt instanceof String) || TextUtils.isEmpty((String) objOpt)) {
            dx.fxn("adRevenuePangle", "You must pass device_ad_mediation_platform to pangle");
        } else {
            dx.fxn("adRevenuePangle", "pangle", "You successfully passed the parameters to pangle. The parameters are:", jSONObject);
            fxn("ad_revenue", true, (kg) new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.9
                final /* synthetic */ JSONObject fxn;

                public AnonymousClass9(JSONObject jSONObject2) {
                    jSONObject = jSONObject2;
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.kg
                public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                    try {
                        jSONObject.put("event", MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_REQ_FINSIH_TIME);
                        jSONObject.put("uuid", mvp.gff(rmu.fxn()));
                        String strFxn = "";
                        try {
                            if (mvp.fxn(rmu.fxn()) != null) {
                                strFxn = mvp.fxn(rmu.fxn());
                            }
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                        jSONObject.put("device_id", strFxn);
                        jSONObject.put("platform", "android");
                        jSONObject.put("partner", "PangleSDK");
                    } catch (Throwable th2) {
                        th2.getMessage();
                    }
                    return hm.kg().fxn("ad_revenue").kg(jSONObject.toString());
                }
            });
        }
    }

    public static long fxn(File file) {
        if (file.isFile()) {
            return file.length();
        }
        long jFxn = 0;
        for (File file2 : file.listFiles()) {
            jFxn += fxn(file2);
        }
        return jFxn;
    }

    public static void fxn(String str, boolean z, kg kgVar) {
        fxn(str, z, 100, kgVar);
    }

    public static void fxn(String str, boolean z, int i, kg kgVar) {
        int iFxn = rlu.jt().fxn(str, i);
        if (TextUtils.isEmpty(str) || iFxn == 0 || kgVar == null) {
            return;
        }
        boolean z2 = iFxn == 100;
        if (!z2) {
            z2 = ((int) ((Math.random() * 100.0d) + 1.0d)) <= iFxn;
        }
        if (z2) {
            rmu.rb().fxn(kgVar, z);
        }
    }

    public static void fxn(long j, long j2, String str, int i) {
        if (j == 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        fxn("ad_show_cost_time", false, (kg) new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.13
            final /* synthetic */ long fxn;
            final /* synthetic */ long gff;
            final /* synthetic */ String hm;
            final /* synthetic */ long kg;
            final /* synthetic */ int rb;

            public AnonymousClass13(long j3, long j22, long j32, String str2, int i2) {
                j = j3;
                j = j22;
                j = j32;
                str = str2;
                i = i2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", j);
                jSONObject.put("renderDuration", j);
                jSONObject.put("showToRenderDuration", j);
                jSONObject.put(ITTVideoEngineEventSource.KEY_TAG, str);
                jSONObject.put("renderType", i);
                return hm.kg().fxn("ad_show_cost_time").kg(jSONObject.toString());
            }
        });
    }

    public static void fxn(int i, String str) {
        fxn(i, str, 0, (String) null);
    }

    public static void fxn(int i, String str, int i2, String str2) {
        fxn("ipv6_req", false, (kg) new kg<com.bytedance.sdk.openadsdk.ckl.fxn.gff>() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.14
            final /* synthetic */ int fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ String hm;
            final /* synthetic */ int kg;

            public AnonymousClass14(int i3, int i22, String str22, String str3) {
                i = i3;
                i = i22;
                str = str22;
                str = str3;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            @Nullable
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() throws Exception {
                String str3;
                JSONObject jSONObject = new JSONObject();
                int i3 = i;
                if (i3 == 1) {
                    str3 = "success";
                } else if (i3 == -1) {
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i);
                    jSONObject.put("error_msg", str);
                    str3 = "fail";
                } else {
                    str3 = "start";
                }
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("url", str);
                }
                jSONObject.put("status", str3);
                return hm.kg().fxn("ipv6_req").kg(jSONObject.toString());
            }
        });
    }

    public static void fxn(String str, boolean z) {
        fxn("img_error_param", false, (kg) new kg() { // from class: com.bytedance.sdk.openadsdk.ckl.gff.15
            final /* synthetic */ boolean fxn;
            final /* synthetic */ String kg;

            public AnonymousClass15(boolean z2, String str2) {
                z = z2;
                str = str2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.kg
            @Nullable
            public com.bytedance.sdk.openadsdk.ckl.fxn.gff getLogStats() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("is_new", z ? 1 : 0);
                    jSONObject.put("msg", str);
                } catch (Throwable unused) {
                }
                return hm.kg().fxn("img_error_param").kg(jSONObject.toString());
            }
        });
    }
}
