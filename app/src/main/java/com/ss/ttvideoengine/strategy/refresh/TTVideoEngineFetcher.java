package com.ss.ttvideoengine.strategy.refresh;

import androidx.annotation.NonNull;

/* loaded from: classes7.dex */
public interface TTVideoEngineFetcher<Request, Result> {

    public interface Callback<R> {
        void onError(int i, String str);

        void onSuccess(@NonNull R r);
    }

    void cancel();

    void fetch(@NonNull Request request, @NonNull Callback<Result> callback);
}
