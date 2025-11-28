package com.shortreel.base.util.basic;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.shortreel.base.util.utils.EventBusRegisterUtil;
import com.shortreel.base.util.utils.ProcessTimeUtils;
import com.shortreel.base.util.utils.activityManager.PageUtil;
import com.shortreel.base.util.utils.statusView.StatusVIewConfig;
import com.shortreel.base.util.utils.statusView.StatusViewUtils;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p112Oo0OOo0O.O000oO000o;
import p219o0o0o0o0.O0O0oO0O0o;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J;\u0010\u0016\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0018\u0010\u0019\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0018¢\u0006\u0004\b\u0016\u0010\u001aJE\u0010\u001d\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0018\u0010\u0019\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0018H\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010$\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010\u0013H\u0004¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b(\u0010'J\u0017\u0010)\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b)\u0010'J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0014¢\u0006\u0004\b,\u0010-R\"\u00104\u001a\u00020\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010;\u001a\u0004\u0018\u00010\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010/¨\u0006>"}, d2 = {"Lcom/shortreel/base/util/basic/MCommonActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onRestart", "onResume", "onPause", "onStop", "onDestroy", "Landroid/content/Intent;", "intent", "startActivity", "(Landroid/content/Intent;)V", "", "event", "action", "report", "(Ljava/lang/String;Ljava/lang/String;)V", "", "context", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "", "useTime", "O0Oo0ũO0Oo0ಒũ", "(Ljava/lang/String;Ljava/lang/String;JLjava/util/Map;)V", "Landroidx/fragment/app/Fragment;", "fragment", "", "contentId", ITTVideoEngineEventSource.KEY_TAG, "O0OOoŨO0OOoચŨ", "(Landroidx/fragment/app/Fragment;ILjava/lang/String;)V", "removeFragment", "(Landroidx/fragment/app/Fragment;)V", "hideFragment", "showFragment", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "oOOooşoOOooವş", "J", "getPageSession", "()J", "setPageSession", "(J)V", "pageSession", "O000oŠO000o͗Š", "Ljava/lang/String;", "getRefer", "()Ljava/lang/String;", "setRefer", "(Ljava/lang/String;)V", TTEDPEventConstants.EDP_EVENT_PROPERTY_REFER, "O00ooťO00ooӂť", "resumeTime", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public class MCommonActivity extends AppCompatActivity {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public long resumeTime;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public long pageSession = ProcessTimeUtils.m12250oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public String refer = "";

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m12207O0OOoO0OOo(Fragment fragment, int contentId, String tag) {
        if (fragment == null) {
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (fragment.isAdded() || supportFragmentManager.isDestroyed()) {
            showFragment(fragment);
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(contentId, fragment, tag);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        supportFragmentManager.executePendingTransactions();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m12208O0Oo0O0Oo0(String event, String action, long useTime, Map context) {
        O000oO000o.m2521O0OOoO0OOo(getClass().getName(), this.refer, this.pageSession, ProcessTimeUtils.m12250oOooOoOooO(), event, action, useTime, context);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(O0O0oO0O0o.m17090oOooOoOooO(newBase));
    }

    public final void hideFragment(@Nullable Fragment fragment) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (fragment == null || !fragment.isAdded() || supportFragmentManager.isDestroyed() || !PageUtil.m12268oOooOoOooO(this)) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.hide(fragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(savedInstanceState);
        report("onCreate", "", null);
        if (getIntent() != null && getIntent().hasExtra(TTEDPEventConstants.EDP_EVENT_PROPERTY_REFER)) {
            this.refer = getIntent().getStringExtra(TTEDPEventConstants.EDP_EVENT_PROPERTY_REFER);
        }
        StatusVIewConfig statusVIewConfig = new StatusVIewConfig.Builder().getAndroidx.constraintlayout.core.motion.utils.TypedValues.AttributesType.S_TARGET java.lang.String();
        if (statusVIewConfig.getTranslucent()) {
            StatusViewUtils statusViewUtils = StatusViewUtils.f13921oOooOoOooO;
            statusViewUtils.m12326O0Oo0O0Oo0(this);
            StatusViewUtils.m12320oOOoooOOoo(this, statusVIewConfig.getDarkTheme());
            if (statusVIewConfig.getFitsSystemWindows()) {
                statusViewUtils.m12329oOoOoOoO(this, true);
                statusViewUtils.m12323O00ooO00oo(this, statusVIewConfig.getStatusBarColor());
            } else if (statusVIewConfig.getWrapStatusBar()) {
                statusViewUtils.m12327O0OooO0Ooo(this, statusVIewConfig.getStatusBarColor());
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBusRegisterUtil.f13858oOooOoOooO.m12230oOooooOooo(this);
        report("onDestroy", "", null);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m12208O0Oo0O0Oo0("pause", "", SystemClock.elapsedRealtime() - this.resumeTime, null);
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        report("restart", "", null);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.resumeTime = SystemClock.elapsedRealtime();
        report("resume", "", null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.pageSession = ProcessTimeUtils.m12250oOooOoOooO();
        report("start", "", null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        report("stop", "", null);
        O000oO000o.m2524O0o00O0o00();
    }

    public final void removeFragment(@Nullable Fragment fragment) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (fragment == null || !fragment.isAdded() || supportFragmentManager.isDestroyed() || !PageUtil.m12268oOooOoOooO(this)) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.remove(fragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        supportFragmentManager.executePendingTransactions();
    }

    public final void report(@NotNull String event, @NotNull String action) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(action, "action");
        report(event, action, null);
    }

    public final void showFragment(@Nullable Fragment fragment) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (fragment == null || !fragment.isAdded() || supportFragmentManager.isDestroyed() || !PageUtil.m12268oOooOoOooO(this)) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.show(fragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(@Nullable Intent intent) {
        if (intent != null) {
            intent.putExtra(TTEDPEventConstants.EDP_EVENT_PROPERTY_REFER, getClass().getSimpleName());
            intent.addFlags(65536);
        }
        super.startActivity(intent);
    }

    public final void report(@Nullable String event, @Nullable String action, @Nullable Map<String, String> context) {
        O000oO000o.m2522O0Oo0O0Oo0(getClass().getName(), this.refer, this.pageSession, ProcessTimeUtils.m12250oOooOoOooO(), event, action, context);
    }
}
