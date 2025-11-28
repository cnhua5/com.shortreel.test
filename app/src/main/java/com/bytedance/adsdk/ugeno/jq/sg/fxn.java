package com.bytedance.adsdk.ugeno.jq.sg;

import android.content.Context;
import org.json.JSONException;

/* loaded from: classes3.dex */
public abstract class fxn extends com.bytedance.adsdk.ugeno.kg.fxn<com.bytedance.adsdk.ugeno.jq.kg.fxn> {
    public fxn(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public void fxn(String str, String str2) {
        super.fxn(str, str2);
        str.getClass();
        switch (str) {
            case "onVideoProgress":
            case "onVideoFinish":
            case "onVideoPlay":
            case "onVideoResume":
            case "onVideoPause":
                kg(str, str2);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kg.fxn, com.bytedance.adsdk.ugeno.kg.gff
    public void kg() throws JSONException {
        super.kg();
    }
}
