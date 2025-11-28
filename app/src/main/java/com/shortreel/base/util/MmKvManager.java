package com.shortreel.base.util;

import android.app.Application;
import com.tencent.mmkv.MMKV;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0019H\u0007¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\"H\u0007¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\"2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\"H\u0007¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020'H\u0007¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020'2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b.\u0010\u0015R\u0014\u00102\u001a\u00020/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/shortreel/base/util/MmKvManager;", "", "<init>", "()V", "Landroid/app/Application;", "application", "", "O0OooūO0Oooېū", "(Landroid/app/Application;)V", "", "key", "string", "O0oOOŲO0oOOࢲŲ", "(Ljava/lang/String;Ljava/lang/String;)V", "O0Oo0ũO0Oo0ಒũ", "(Ljava/lang/String;)Ljava/lang/String;", "", "aBoolean", "O0o00ŬO0o00̹Ŭ", "(Ljava/lang/String;Z)V", "oOoooĚoOoooюĚ", "(Ljava/lang/String;)Z", "default", "oOoOŞoOoO๓Ş", "(Ljava/lang/String;Z)Z", "", "value", "O0o0OŮO0o0OࢎŮ", "(Ljava/lang/String;F)V", "oOOooşoOOooವş", "(Ljava/lang/String;)F", "defaultValue", "O000oŠO000o͗Š", "(Ljava/lang/String;F)F", "", "O0o0oůO0o0oͻů", "(Ljava/lang/String;I)V", "O00ooťO00ooӂť", "(Ljava/lang/String;I)I", "", "O0oO0űO0oO0ƙű", "(Ljava/lang/String;J)V", "O0O0oŦO0O0oࢼŦ", "(Ljava/lang/String;)J", "O0oOoųO0oOoৈų", "(Ljava/lang/String;)V", "oOooOęoOooOၑę", "Lcom/tencent/mmkv/MMKV;", "O0OOoŨO0OOoચŨ", "()Lcom/tencent/mmkv/MMKV;", "mMKV", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MmKvManager {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final MmKvManager f13844oOooOoOooO = new MmKvManager();

    private MmKvManager() {
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final float m12187O000oO000o(String key, float defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return f13844oOooOoOooO.m12202O0OOoO0OOo().m13277O000oO000o(key, defaultValue);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final int m12188O00ooO00oo(String key, int defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return f13844oOooOoOooO.m12202O0OOoO0OOo().m13278O00ooO00oo(key, defaultValue);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final long m12189O0O0oO0O0o(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return f13844oOooOoOooO.m12202O0OOoO0OOo().m13279O0O0oO0O0o(key);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final String m12190O0Oo0O0Oo0(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return f13844oOooOoOooO.m12202O0OOoO0OOo().m13280O0OOoO0OOo(key, "");
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final void m12191O0OooO0Ooo(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        MMKV.m13270OOo0OOo0(application);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final void m12192O0o00O0o00(String key, boolean aBoolean) {
        Intrinsics.checkNotNullParameter(key, "key");
        f13844oOooOoOooO.m12202O0OOoO0OOo().m13288OOOoOOOo(key, aBoolean);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final void m12193O0o0OO0o0O(String key, float value) {
        Intrinsics.checkNotNullParameter(key, "key");
        f13844oOooOoOooO.m12202O0OOoO0OOo().m13283O0oOOO0oOO(key, value);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final void m12194O0o0oO0o0o(String key, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        f13844oOooOoOooO.m12202O0OOoO0OOo().m13284O0oOoO0oOo(key, value);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static final void m12195O0oO0O0oO0(String key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        f13844oOooOoOooO.m12202O0OOoO0OOo().m13285O0oo0O0oo0(key, value);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static final void m12196O0oOOO0oOO(String key, String string) {
        Intrinsics.checkNotNullParameter(key, "key");
        f13844oOooOoOooO.m12202O0OOoO0OOo().m13287O0ooO0oo(key, string);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static final void m12197O0oOoO0oOo(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        f13844oOooOoOooO.m12202O0OOoO0OOo().m13289Oo0o0Oo0o0(key);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final float m12198oOOoooOOoo(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return f13844oOooOoOooO.m12202O0OOoO0OOo().m13290oOOoooOOoo(key);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final boolean m12199oOoOoOoO(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        return f13844oOooOoOooO.m12202O0OOoO0OOo().m13291oOoOoOoO(key, z);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final boolean m12200oOooOoOooO(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return f13844oOooOoOooO.m12202O0OOoO0OOo().m13292oOooooOooo(key);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final boolean m12201oOooooOooo(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return f13844oOooOoOooO.m12202O0OOoO0OOo().m13291oOoOoOoO(key, false);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final MMKV m12202O0OOoO0OOo() {
        MMKV mmkvM13266O0o00O0o00 = MMKV.m13266O0o00O0o00();
        Intrinsics.checkNotNullExpressionValue(mmkvM13266O0o00O0o00, "defaultMMKV(...)");
        return mmkvM13266O0o00O0o00;
    }
}
