package com.shortreel.drama.work.mainP;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes6.dex */
public class TabModel {
    public String bottomTabColor;
    public boolean isDefault;
    public String name;
    public String type;

    public TabModel(String str) {
        this.type = str;
    }

    public TabModel(String str, boolean z) {
        this.type = str;
        this.isDefault = z;
    }

    public TabModel(String str, boolean z, String str2) {
        this.type = str;
        this.isDefault = z;
        this.bottomTabColor = str2;
    }
}
