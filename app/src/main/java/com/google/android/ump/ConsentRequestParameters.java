package com.google.android.ump;

import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* loaded from: classes5.dex */
public class ConsentRequestParameters {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final ConsentDebugSettings f12340oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final boolean f12341oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f12342oOooooOooo;

    public static final class Builder {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public ConsentDebugSettings f12343oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean f12344oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public String f12345oOooooOooo;

        @RecentlyNonNull
        public ConsentRequestParameters build() {
            return new ConsentRequestParameters(this, null);
        }

        @RecentlyNonNull
        @KeepForSdk
        public Builder setAdMobAppId(@Nullable String str) {
            this.f12345oOooooOooo = str;
            return this;
        }

        @RecentlyNonNull
        public Builder setConsentDebugSettings(@Nullable ConsentDebugSettings consentDebugSettings) {
            this.f12343oOoOoOoO = consentDebugSettings;
            return this;
        }

        @RecentlyNonNull
        public Builder setTagForUnderAgeOfConsent(boolean z) {
            this.f12344oOooOoOooO = z;
            return this;
        }
    }

    public /* synthetic */ ConsentRequestParameters(Builder builder, zzb zzbVar) {
        this.f12341oOooOoOooO = builder.f12344oOooOoOooO;
        this.f12342oOooooOooo = builder.f12345oOooooOooo;
        this.f12340oOoOoOoO = builder.f12343oOoOoOoO;
    }

    @RecentlyNullable
    public ConsentDebugSettings getConsentDebugSettings() {
        return this.f12340oOoOoOoO;
    }

    public boolean isTagForUnderAgeOfConsent() {
        return this.f12341oOooOoOooO;
    }

    @RecentlyNullable
    public final String zza() {
        return this.f12342oOooooOooo;
    }
}
