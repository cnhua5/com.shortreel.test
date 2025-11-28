package com.bytedance.sdk.openadsdk.core.mvp.gff;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.vungle.ads.internal.Constants;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public class gff {
    private static SimpleDateFormat fxn = null;
    private static boolean hm = false;

    @NonNull
    private final Map<kg, String> gff;

    @NonNull
    private final List<String> kg;

    public gff(@NonNull List<String> list, jz jzVar) {
        int iMd;
        this.kg = list;
        HashMap map = new HashMap();
        this.gff = map;
        map.put(kg.CACHEBUSTING, gff());
        map.put(kg.TIMESTAMP, kg());
        map.put(kg.APPBUNDLE, rmu.fxn().getPackageName());
        kg kgVar = kg.PLAYERSTATE;
        map.put(kgVar, "");
        if (jzVar != null && ((iMd = jzVar.md()) == 3 || iMd == 7 || iMd == 8)) {
            map.put(kgVar, Constants.TEMPLATE_TYPE_FULLSCREEN);
        }
        map.put(kg.SERVERSIDE, "0");
    }

    @NonNull
    private String gff() {
        return String.format(Locale.US, "%08d", Long.valueOf(Math.round(Math.random() * 1.0E8d)));
    }

    private String kg() {
        if (fxn == null) {
            fxn = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSX", Locale.getDefault());
        }
        String str = fxn.format(new Date());
        if (!hm) {
            return str;
        }
        int iUhw = qhf.uhw();
        if (iUhw < 0) {
            if (iUhw <= -10) {
                return str + iUhw;
            }
            return str + "-0" + (-iUhw);
        }
        if (iUhw < 10) {
            return str + "+0" + iUhw;
        }
        return str + "+" + iUhw;
    }

    @NonNull
    public List<String> fxn() {
        ArrayList arrayList = new ArrayList();
        for (String strReplaceAll : this.kg) {
            if (!TextUtils.isEmpty(strReplaceAll)) {
                for (kg kgVar : kg.values()) {
                    String str = this.gff.get(kgVar);
                    if (str == null) {
                        str = "";
                    }
                    strReplaceAll = kgVar == kg.__MRC_IMPRESSION_ID__ ? strReplaceAll.replaceAll(kgVar.name(), str) : strReplaceAll.replaceAll("\\[" + kgVar.name() + "\\]", str);
                }
                arrayList.add(strReplaceAll);
            }
        }
        return arrayList;
    }

    @NonNull
    public gff kg(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = URLEncoder.encode(str, "UTF-8");
            } catch (Throwable unused) {
            }
            this.gff.put(kg.ASSETURI, str);
        }
        return this;
    }

    @NonNull
    public gff fxn(@Nullable com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn fxnVar) {
        if (fxnVar != null) {
            this.gff.put(kg.ERRORCODE, fxnVar.fxn());
        }
        return this;
    }

    @NonNull
    public gff fxn(@Nullable long j) {
        if (j >= 0) {
            String strKg = kg(j);
            if (!TextUtils.isEmpty(strKg)) {
                this.gff.put(kg.CONTENTPLAYHEAD, strKg);
            }
        }
        return this;
    }

    @NonNull
    private String kg(long j) {
        Locale locale = Locale.getDefault();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return String.format(locale, "%02d:%02d:%02d.%03d", Long.valueOf(timeUnit.toHours(j)), Long.valueOf(timeUnit.toMinutes(j) % TimeUnit.HOURS.toMinutes(1L)), Long.valueOf(timeUnit.toSeconds(j) % TimeUnit.MINUTES.toSeconds(1L)), Long.valueOf(j % 1000));
    }

    public gff fxn(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.gff.put(kg.__MRC_IMPRESSION_ID__, str);
        }
        return this;
    }
}
