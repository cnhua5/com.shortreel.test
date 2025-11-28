package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Map;

/* loaded from: classes6.dex */
public class nr {

    @NonNull
    public String a;

    @NonNull
    public String b = "";

    public nr(@NonNull String str) {
        this.a = str;
    }

    @NonNull
    public String a() {
        return TextUtils.isEmpty(this.b) ? this.a : this.b;
    }

    public synchronized void a(@NonNull Map<String, String> map) {
        try {
            String strA = a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    String str = "#(" + entry.getKey() + ")";
                    if (strA.contains(str)) {
                        strA = strA.replace(str, entry.getValue());
                    }
                }
            }
            if (strA != null) {
                this.b = strA;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
