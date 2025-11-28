package com.google.firebase.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.atomic.AtomicBoolean;
import p256oOO0oOO0.AbstractC6515O0o0OO0o0O;
import p256oOO0oOO0.O000oO000o;

/* loaded from: classes5.dex */
public class FirebaseInitProvider extends ContentProvider {

    /* renamed from: oOOooşoOOooವş */
    public static AbstractC6515O0o0OO0o0O f12743oOOoooOOoo = AbstractC6515O0o0OO0o0O.m18046O000oO000o();

    /* renamed from: O000oŠO000o͗Š */
    public static AtomicBoolean f12742O000oO000o = new AtomicBoolean(false);

    /* renamed from: oOoOŞoOoO๓Ş */
    public static boolean m11435oOoOoOoO() {
        return f12742O000oO000o.get();
    }

    /* renamed from: oOooOęoOooOၑę */
    public static void m11436oOooOoOooO(ProviderInfo providerInfo) {
        Preconditions.checkNotNull(providerInfo, "FirebaseInitProvider ProviderInfo cannot be null.");
        if ("com.google.firebase.firebaseinitprovider".equals(providerInfo.authority)) {
            throw new IllegalStateException("Incorrect provider authority in manifest. Most likely due to a missing applicationId variable in application's build.gradle.");
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static AbstractC6515O0o0OO0o0O m11437oOooooOooo() {
        return f12743oOOoooOOoo;
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        m11436oOooOoOooO(providerInfo);
        super.attachInfo(context, providerInfo);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        try {
            f12742O000oO000o.set(true);
            if (O000oO000o.m18016O0oooO0ooo(getContext()) == null) {
                Log.i("FirebaseInitProvider", "FirebaseApp initialization unsuccessful");
            } else {
                Log.i("FirebaseInitProvider", "FirebaseApp initialization successful");
            }
            f12742O000oO000o.set(false);
            return false;
        } catch (Throwable th) {
            f12742O000oO000o.set(false);
            throw th;
        }
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
