package com.kwai.network.library.crash.model.message;

import androidx.annotation.Keep;
import com.kwai.network.a.z8;
import java.io.Serializable;

/* loaded from: classes6.dex */
public class AnrReason extends z8 implements Serializable {
    public String a;
    public String b;
    public String c;

    @Keep
    public AnrReason() {
    }

    public String toString() {
        return "mTag: " + this.a + "\nmShortMsg: " + this.b + "\nmLongMsg: " + this.c + '\n';
    }
}
