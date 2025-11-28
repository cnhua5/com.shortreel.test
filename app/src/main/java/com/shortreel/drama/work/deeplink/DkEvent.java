package com.shortreel.drama.work.deeplink;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes6.dex */
public class DkEvent {
    public String action;
    public String from;
    public String param0;
    public String param1;
    public String param2;
    public String path;

    public DkEvent(String str, String str2) {
        this.path = str;
        this.action = str2;
    }
}
