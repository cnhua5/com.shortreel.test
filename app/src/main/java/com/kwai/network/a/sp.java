package com.kwai.network.a;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public interface sp {

    public interface a {
        void a(float f, float f2, int i, int i2);
    }

    void a(int i);

    default void a(@NonNull dk dkVar, View view) {
    }

    void a(@NonNull a aVar);

    @Nullable
    View b(int i);

    @CallSuper
    default void b() {
        nd.a("ADBrowserLogger", i() + "ADScene.ADLifecycle onDidDisappear");
    }

    @NonNull
    View c();

    @Nullable
    bl c(int i);

    default void d() {
    }

    @CallSuper
    default void e() {
        nd.a("ADBrowserLogger", i() + "ADScene.ADLifecycle onWillDisappear");
    }

    int f();

    @Nullable
    default b3 g() {
        return null;
    }

    @Nullable
    View h();

    default String i() {
        return String.valueOf(k());
    }

    @Nullable
    default dk j() {
        return null;
    }

    int k();

    @CallSuper
    default void l() {
        nd.a("ADBrowserLogger", i() + "ADScene.ADLifecycle onDidLoad");
    }

    @CallSuper
    default void m() {
        nd.a("ADBrowserLogger", i() + "ADScene.ADLifecycle onDidUnload");
    }

    @CallSuper
    default void n() {
        nd.a("ADBrowserLogger", i() + "ADScene.ADLifecycle onDidAppear");
    }

    int o();

    @CallSuper
    default void a() {
        nd.a("ADBrowserLogger", i() + "ADScene.ADLifecycle onWillAppear");
    }
}
