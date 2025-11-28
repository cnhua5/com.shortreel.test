package com.google.common.util.concurrent;

import java.util.logging.Logger;

/* renamed from: com.google.common.util.concurrent.OOoOŽOOoOࣗŽ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C5253OOoOOOoO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public volatile Logger f12618oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Object f12619oOooOoOooO = new Object();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f12620oOooooOooo;

    public C5253OOoOOOoO(Class cls) {
        this.f12620oOooooOooo = cls.getName();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Logger m11249oOooOoOooO() {
        Logger logger = this.f12618oOoOoOoO;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f12619oOooOoOooO) {
            try {
                Logger logger2 = this.f12618oOoOoOoO;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f12620oOooooOooo);
                this.f12618oOoOoOoO = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
