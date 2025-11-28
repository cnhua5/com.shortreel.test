package com.kwai.network.a;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public interface bl {

    public interface a {
        @NonNull
        tl a();

        float b();

        @NonNull
        Rect c();
    }

    @Nullable
    default View a() {
        return null;
    }

    @NonNull
    a b();

    @Nullable
    a c();

    @Nullable
    View d();
}
