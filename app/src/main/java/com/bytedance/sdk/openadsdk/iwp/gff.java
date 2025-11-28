package com.bytedance.sdk.openadsdk.iwp;

import android.text.TextUtils;
import android.util.Log;
import androidx.browser.trusted.sharing.ShareTarget;
import com.adjust.sdk.Constants;
import com.thinkup.core.common.n0.o;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class gff {
    private hm gff;
    private fxn hm;
    private kg kg;
    private final String fxn = "StrategyCenter";
    private int rb = 0;
    private Runnable bh = new Runnable() { // from class: com.bytedance.sdk.openadsdk.iwp.gff.2
        @Override // java.lang.Runnable
        public void run() {
            gff.this.kg();
        }
    };

    public gff(hm hmVar) {
        this.kg = null;
        rb rbVar = new rb(hmVar);
        this.gff = rbVar;
        String strGff = rbVar.gff();
        if (!TextUtils.isEmpty(strGff) && !strGff.startsWith("pag")) {
            strGff = "pag_".concat(strGff);
        }
        this.kg = new kg(this.gff.kg(), strGff);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg() {
        hm hmVar = this.gff;
        if (hmVar == null || hmVar.rb() == null || this.gff.bh() == null) {
            return;
        }
        this.gff.fxn().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.iwp.gff.1
            @Override // java.lang.Runnable
            public void run() {
                HttpURLConnection httpURLConnection;
                OutputStream outputStream;
                gff.this.rb++;
                try {
                    if (gff.this.hm != null) {
                        gff.this.hm.fxn();
                    }
                    httpURLConnection = (HttpURLConnection) new URL(gff.this.gff.rb()).openConnection();
                    if (gff.this.gff.sg() != null && gff.this.gff.sg().size() > 0) {
                        for (Map.Entry<String, String> entry : gff.this.gff.sg().entrySet()) {
                            httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                        }
                    }
                    httpURLConnection.setRequestMethod(ShareTarget.METHOD_POST);
                    httpURLConnection.setRequestProperty("Content-Type", o.o0o);
                    try {
                        outputStream = httpURLConnection.getOutputStream();
                    } catch (Throwable th) {
                        th = th;
                        outputStream = null;
                    }
                } catch (Throwable th2) {
                    Log.e("StrategyCenter", th2.getMessage() == null ? "error " : th2.getMessage());
                    if (gff.this.hm != null) {
                        gff.this.hm.fxn(-1, th2.getMessage());
                    }
                }
                try {
                    outputStream.write(gff.this.gff.bh().toString().getBytes());
                    outputStream.close();
                    int responseCode = httpURLConnection.getResponseCode();
                    Log.i("StrategyCenter", "executing strategy fetch");
                    if (responseCode == 200) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        StringBuffer stringBuffer = new StringBuffer();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            } else {
                                stringBuffer.append(line);
                            }
                        }
                        bufferedReader.close();
                        JSONObject jSONObjectFxn = gff.this.gff.fxn(new JSONObject(stringBuffer.toString()));
                        gff.this.kg.fxn();
                        gff.this.kg.fxn(jSONObjectFxn);
                        if (gff.this.hm != null) {
                            gff.this.hm.kg();
                        }
                    } else if (gff.this.hm != null) {
                        gff.this.hm.fxn(responseCode, httpURLConnection.getResponseMessage());
                    }
                    gff.this.kg.fxn("local_last_update_time", System.currentTimeMillis());
                    gff.this.fxn();
                } catch (Throwable th3) {
                    th = th3;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    throw th;
                }
            }
        });
    }

    public void fxn(fxn fxnVar) {
        this.hm = fxnVar;
    }

    public void fxn() {
        if (this.gff != null) {
            kg kgVar = this.kg;
            int i = Constants.ONE_HOUR;
            int iFxn = kgVar.fxn("req_interval", Constants.ONE_HOUR);
            long j = 0;
            long jKg = this.kg.kg("local_last_update_time", 0L);
            if (iFxn >= 600000 && iFxn <= 86400000) {
                i = iFxn;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - jKg;
            Log.i("StrategyCenter", "before  realInterval=".concat(String.valueOf(jCurrentTimeMillis)));
            if (jCurrentTimeMillis >= 0) {
                long j2 = i;
                if (jCurrentTimeMillis <= j2) {
                    j = j2 - jCurrentTimeMillis;
                }
            }
            Log.i("StrategyCenter", "after  realInterval=".concat(String.valueOf(j)));
            this.gff.hm().removeCallbacks(this.bh);
            if (this.rb > 24) {
                return;
            }
            this.gff.hm().postDelayed(this.bh, j);
        }
    }

    public int fxn(String str, int i) {
        kg kgVar = this.kg;
        return kgVar == null ? i : kgVar.fxn(str, i);
    }

    public String fxn(String str, String str2) {
        kg kgVar = this.kg;
        return kgVar == null ? str2 : kgVar.fxn(str, str2);
    }

    public boolean fxn(String str, boolean z) {
        kg kgVar = this.kg;
        return kgVar == null ? z : kgVar.fxn(str, z);
    }
}
