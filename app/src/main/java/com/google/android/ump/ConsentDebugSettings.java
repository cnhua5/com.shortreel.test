package com.google.android.ump;

import android.content.Context;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.consent_sdk.zzcm;
import com.google.android.gms.internal.consent_sdk.zzcu;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class ConsentDebugSettings {

    /* renamed from: oOooOęoOooOၑę */
    public final boolean f12333oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final int f12334oOooooOooo;

    public static class Builder {

        /* renamed from: oOOooşoOOooವş */
        public boolean f12335oOOoooOOoo;

        /* renamed from: oOoooĚoOoooюĚ */
        public final Context f12338oOooooOooo;

        /* renamed from: oOooOęoOooOၑę */
        public final List f12337oOooOoOooO = new ArrayList();

        /* renamed from: oOoOŞoOoO๓Ş */
        public int f12336oOoOoOoO = 0;

        public Builder(@RecentlyNonNull Context context) {
            this.f12338oOooooOooo = context.getApplicationContext();
        }

        @RecentlyNonNull
        public Builder addTestDeviceHashedId(@RecentlyNonNull String str) {
            this.f12337oOooOoOooO.add(str);
            return this;
        }

        @RecentlyNonNull
        public ConsentDebugSettings build() {
            boolean z = true;
            if (!zzcu.zza(true) && !this.f12337oOooOoOooO.contains(zzcm.zza(this.f12338oOooooOooo)) && !this.f12335oOOoooOOoo) {
                z = false;
            }
            return new ConsentDebugSettings(z, this, null);
        }

        @RecentlyNonNull
        public Builder setDebugGeography(int i) {
            this.f12336oOoOoOoO = i;
            return this;
        }

        @RecentlyNonNull
        @KeepForSdk
        public Builder setForceTesting(boolean z) {
            this.f12335oOOoooOOoo = z;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DebugGeography {
        public static final int DEBUG_GEOGRAPHY_DISABLED = 0;
        public static final int DEBUG_GEOGRAPHY_EEA = 1;

        @Deprecated
        public static final int DEBUG_GEOGRAPHY_NOT_EEA = 2;
        public static final int DEBUG_GEOGRAPHY_OTHER = 4;
        public static final int DEBUG_GEOGRAPHY_REGULATED_US_STATE = 3;
    }

    public /* synthetic */ ConsentDebugSettings(boolean z, Builder builder, zza zzaVar) {
        this.f12333oOooOoOooO = z;
        this.f12334oOooooOooo = builder.f12336oOoOoOoO;
    }

    public int getDebugGeography() {
        return this.f12334oOooooOooo;
    }

    public boolean isTestDevice() {
        return this.f12333oOooOoOooO;
    }
}
