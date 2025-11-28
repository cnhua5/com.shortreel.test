package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwai.network.a.dm;
import com.kwai.network.a.gl;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class vm<T extends gl, R extends dm<T>> extends pm<T, R> {
    @Override // com.kwai.network.a.pm
    public void a(@NonNull Context context, @NonNull cl clVar, @NonNull tl tlVar, @NonNull b3 b3Var, @NonNull wl wlVar, @NonNull Map map) {
        aa.a((in) ((fn) clVar).a(in.class), "key = " + b3Var.b + " item transformSpecificPbData执行");
    }
}
