package com.shortreel.drama.work.play;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes6.dex */
public class TryUnlockDramaModel {
    public int action;
    public String adCode;
    public int adType;
    public int btCountDownTime;
    public String button;
    public String button2;
    public String desc;
    public int icon;
    public int likes;
    public boolean requireLogin;
    public String rmb;
    public boolean showAd;
    public int style;
    public int time;
    public String title;
    public int unlockCount;

    public String toString() {
        return "TryUnlockModel{showAd=" + this.showAd + ", adType=" + this.adType + ", adCode='" + this.adCode + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
