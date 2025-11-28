package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class FilterWord {
    private String fxn;
    private boolean gff;
    private List<FilterWord> hm;
    private String kg;

    public FilterWord(String str, String str2) {
        this.fxn = str;
        this.kg = str2;
    }

    public void addOption(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        if (this.hm == null) {
            this.hm = new ArrayList();
        }
        this.hm.add(filterWord);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof FilterWord)) {
            return false;
        }
        FilterWord filterWord = (FilterWord) obj;
        return filterWord.getId().equals(getId()) && filterWord.getName().equals(getName());
    }

    public String getId() {
        return this.fxn;
    }

    public boolean getIsSelected() {
        return this.gff;
    }

    public String getName() {
        return this.kg;
    }

    public List<FilterWord> getOptions() {
        return this.hm;
    }

    public boolean hasSecondOptions() {
        List<FilterWord> list = this.hm;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public boolean isValid() {
        return (TextUtils.isEmpty(this.fxn) || TextUtils.isEmpty(this.kg)) ? false : true;
    }

    public void setId(String str) {
        this.fxn = str;
    }

    public void setIsSelected(boolean z) {
        this.gff = z;
    }

    public void setName(String str) {
        this.kg = str;
    }

    public FilterWord() {
    }
}
