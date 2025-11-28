package com.kwai.network.library.crash.model.message;

import androidx.annotation.Keep;
import com.kwai.network.a.a9;
import com.kwai.network.a.f;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class DiskInfo implements a9, Serializable {
    public double a;
    public double b;
    public double c;
    public double d;

    @Keep
    public DiskInfo() {
    }

    @Override // com.kwai.network.a.a9
    public void parseJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.a = jSONObject.optDouble("mDataTotalGB");
        this.b = jSONObject.optDouble("mDataAvailableGB");
        this.c = jSONObject.optDouble("mExternalStorageTotalGB");
        this.d = jSONObject.optDouble("mExternalStorageAvailableGB");
    }

    @Override // com.kwai.network.a.a9
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        f.a(jSONObject, "mDataTotalGB", this.a);
        f.a(jSONObject, "mDataAvailableGB", this.b);
        f.a(jSONObject, "mExternalStorageTotalGB", this.c);
        f.a(jSONObject, "mExternalStorageAvailableGB", this.d);
        return jSONObject;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\t总存储空间: ");
        sb.append(this.a);
        sb.append(" (GB)\n");
        sb.append("\t可用存储空间: ");
        sb.append(this.b);
        sb.append(" (GB)\n");
        sb.append("\t总SD卡空间: ");
        sb.append(this.c);
        sb.append(" (GB)\n");
        sb.append("\t可用SD卡空间: ");
        sb.append(this.d);
        sb.append(" (GB)\n");
        return sb.substring(0);
    }
}
