package com.bytedance.sdk.a.a;

import android.content.SharedPreferences;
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

/* loaded from: classes.dex */
public final class c {
    public b a;
    d b;
    public a c;
    private final String e = "StrategyCenter";
    int d = 0;
    private Runnable f = new Runnable() { // from class: com.bytedance.sdk.a.a.c.2
        @Override // java.lang.Runnable
        public final void run() {
            final c cVar = c.this;
            d dVar = cVar.b;
            if (dVar == null || dVar.e() == null || cVar.b.f() == null) {
                return;
            }
            cVar.b.a().execute(new Runnable() { // from class: com.bytedance.sdk.a.a.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    OutputStream outputStream;
                    c cVar2 = c.this;
                    cVar2.d++;
                    try {
                        a aVar = cVar2.c;
                        if (aVar != null) {
                            aVar.a();
                        }
                        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(c.this.b.e()).openConnection();
                        if (c.this.b.g() != null && c.this.b.g().size() > 0) {
                            for (Map.Entry<String, String> entry : c.this.b.g().entrySet()) {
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
                        try {
                            outputStream.write(c.this.b.f().toString().getBytes());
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
                                JSONObject jSONObjectA = c.this.b.a(new JSONObject(stringBuffer.toString()));
                                SharedPreferences sharedPreferencesA = c.this.a.a();
                                if (sharedPreferencesA != null) {
                                    SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                                    editorEdit.clear();
                                    editorEdit.commit();
                                }
                                c.this.a.a(jSONObjectA);
                                a aVar2 = c.this.c;
                                if (aVar2 != null) {
                                    aVar2.b();
                                }
                            } else {
                                a aVar3 = c.this.c;
                                if (aVar3 != null) {
                                    aVar3.a(responseCode, httpURLConnection.getResponseMessage());
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        Log.e("StrategyCenter", th3.getMessage() == null ? "error " : th3.getMessage());
                        a aVar4 = c.this.c;
                        if (aVar4 != null) {
                            aVar4.a(-1, th3.getMessage());
                        }
                    }
                    b bVar = c.this.a;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        SharedPreferences sharedPreferencesA2 = bVar.a();
                        if (sharedPreferencesA2 != null) {
                            SharedPreferences.Editor editorEdit2 = sharedPreferencesA2.edit();
                            editorEdit2.putLong("local_last_update_time", jCurrentTimeMillis);
                            editorEdit2.apply();
                        }
                    } catch (Throwable th4) {
                        Log.e("SPUnit", th4.getMessage());
                    }
                    c.this.a();
                }
            });
        }
    };

    public c(d dVar) {
        this.a = null;
        e eVar = new e(dVar);
        this.b = eVar;
        String strC = eVar.c();
        if (!TextUtils.isEmpty(strC) && !strC.startsWith("pag")) {
            strC = "pag_".concat(strC);
        }
        this.a = new b(this.b.b(), strC);
    }

    public final void a() {
        if (this.b != null) {
            b bVar = this.a;
            int i = Constants.ONE_HOUR;
            int iA = bVar.a("req_interval", Constants.ONE_HOUR);
            long jA = this.a.a("local_last_update_time");
            if (iA >= 600000 && iA <= 86400000) {
                i = iA;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - jA;
            Log.i("StrategyCenter", "before  realInterval=".concat(String.valueOf(jCurrentTimeMillis)));
            long j = 0;
            if (jCurrentTimeMillis >= 0) {
                long j2 = i;
                if (jCurrentTimeMillis <= j2) {
                    j = j2 - jCurrentTimeMillis;
                }
            }
            Log.i("StrategyCenter", "after  realInterval=".concat(String.valueOf(j)));
            this.b.d().removeCallbacks(this.f);
            if (this.d > 24) {
                return;
            }
            this.b.d().postDelayed(this.f, j);
        }
    }
}
