package com.kwai.network.a;

import android.util.Log;
import androidx.annotation.NonNull;
import com.kwai.network.a.v;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public abstract class s<T extends v, O, R> implements t<T, R> {
    public r<T, u<R>> a;

    public s() {
        this(null, 1);
    }

    @Override // com.kwai.network.a.t
    public void a(@NonNull @NotNull sw context, @NonNull @NotNull p callback) throws Throwable {
        Object objM14000constructorimpl;
        Object objM14000constructorimpl2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Log.d(a(), "start processing.");
        r<T, u<R>> rVar = new r<>(callback);
        this.a = rVar;
        try {
            Result.Companion companion = Result.INSTANCE;
            Intrinsics.checkNotNull(rVar);
            a(context, (r) rVar);
            objM14000constructorimpl = Result.m14000constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM14000constructorimpl = Result.m14000constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(objM14000constructorimpl);
        if (thM14003exceptionOrNullimpl != null) {
            if (thM14003exceptionOrNullimpl instanceof AssertionError) {
                throw thM14003exceptionOrNullimpl;
            }
            Log.e(a(), "processing error. " + thM14003exceptionOrNullimpl);
            try {
                a(thM14003exceptionOrNullimpl);
                objM14000constructorimpl2 = Result.m14000constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.INSTANCE;
                objM14000constructorimpl2 = Result.m14000constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM14003exceptionOrNullimpl2 = Result.m14003exceptionOrNullimpl(objM14000constructorimpl2);
            if (thM14003exceptionOrNullimpl2 != null) {
                Log.e(a(), String.valueOf(thM14003exceptionOrNullimpl2));
            }
            callback.a();
        }
        if (Result.m14007isSuccessimpl(objM14000constructorimpl)) {
            Log.i(a(), a() + "  processed.");
        }
    }

    public abstract void a(@NonNull @NotNull sw swVar, @NonNull @NotNull r rVar);

    public abstract void a(@Nullable Throwable th);

    public s(@Nullable O o) {
    }

    public /* synthetic */ s(Object obj, int i) {
        this((i & 1) != 0 ? null : obj);
    }
}
