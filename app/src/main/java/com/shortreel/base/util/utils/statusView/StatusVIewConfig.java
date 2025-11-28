package com.shortreel.base.util.utils.statusView;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0005\u0010\b\"\u0004\b\u0014\u0010\nR\"\u0010\u0017\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\r\u0010\b\"\u0004\b\u0016\u0010\nR\"\u0010\u001a\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/shortreel/base/util/utils/statusView/StatusVIewConfig;", "", "<init>", "()V", "", "oOooOęoOooOၑę", "Z", "oOOooşoOOooವş", "()Z", "O0Oo0ũO0Oo0ಒũ", "(Z)V", "translucent", "", "oOoooĚoOoooюĚ", "I", "oOoOŞoOoO๓Ş", "()I", "O0OOoŨO0OOoચŨ", "(I)V", "statusBarColor", "O00ooťO00ooӂť", "darkTheme", "O0O0oŦO0O0oࢼŦ", "fitsSystemWindows", "O000oŠO000o͗Š", "O0OooūO0Oooېū", "wrapStatusBar", "Builder", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class StatusVIewConfig {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public boolean wrapStatusBar;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public boolean fitsSystemWindows;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public boolean darkTheme;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public boolean translucent;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public int statusBarColor;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0007J\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0007J\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0007J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/shortreel/base/util/utils/statusView/StatusVIewConfig$Builder;", "", "<init>", "()V", "", "translucent", "O000oŠO000o͗Š", "(Z)Lcom/shortreel/base/util/utils/statusView/StatusVIewConfig$Builder;", "", "statusBarColor", "oOOooşoOOooವş", "(I)Lcom/shortreel/base/util/utils/statusView/StatusVIewConfig$Builder;", "darkTheme", "oOoooĚoOoooюĚ", "wrapStatusBar", "O00ooťO00ooӂť", "fitsSystemWindows", "oOoOŞoOoO๓Ş", "Lcom/shortreel/base/util/utils/statusView/StatusVIewConfig;", "oOooOęoOooOၑę", "()Lcom/shortreel/base/util/utils/statusView/StatusVIewConfig;", "Lcom/shortreel/base/util/utils/statusView/StatusVIewConfig;", "getTarget", "setTarget", "(Lcom/shortreel/base/util/utils/statusView/StatusVIewConfig;)V", TypedValues.AttributesType.S_TARGET, "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
        public StatusVIewConfig target = new StatusVIewConfig(null);

        public Builder() {
            m12319oOooooOooo(true);
            m12316oOOoooOOoo(0);
            m12315O00ooO00oo(false);
            m12317oOoOoOoO(true);
            m12314O000oO000o(true);
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final Builder m12314O000oO000o(boolean translucent) {
            this.target.m12308O0Oo0O0Oo0(translucent);
            return this;
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final Builder m12315O00ooO00oo(boolean wrapStatusBar) {
            this.target.m12309O0OooO0Ooo(wrapStatusBar);
            return this;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Builder m12316oOOoooOOoo(int statusBarColor) {
            this.target.m12307O0OOoO0OOo(statusBarColor);
            return this;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final Builder m12317oOoOoOoO(boolean fitsSystemWindows) {
            this.target.m12306O0O0oO0O0o(fitsSystemWindows);
            return this;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from getter */
        public final StatusVIewConfig getTarget() {
            return this.target;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final Builder m12319oOooooOooo(boolean darkTheme) {
            this.target.m12305O00ooO00oo(darkTheme);
            return this;
        }
    }

    public /* synthetic */ StatusVIewConfig(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from getter */
    public final boolean getWrapStatusBar() {
        return this.wrapStatusBar;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m12305O00ooO00oo(boolean z) {
        this.darkTheme = z;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m12306O0O0oO0O0o(boolean z) {
        this.fitsSystemWindows = z;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m12307O0OOoO0OOo(int i) {
        this.statusBarColor = i;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m12308O0Oo0O0Oo0(boolean z) {
        this.translucent = z;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m12309O0OooO0Ooo(boolean z) {
        this.wrapStatusBar = z;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from getter */
    public final boolean getTranslucent() {
        return this.translucent;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from getter */
    public final int getStatusBarColor() {
        return this.statusBarColor;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from getter */
    public final boolean getDarkTheme() {
        return this.darkTheme;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from getter */
    public final boolean getFitsSystemWindows() {
        return this.fitsSystemWindows;
    }

    private StatusVIewConfig() {
    }
}
