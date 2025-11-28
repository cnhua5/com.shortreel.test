package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.O0O0oO0O0o;
import com.bumptech.glide.load.data.oOOoooOOoo;
import java.io.FileNotFoundException;
import java.io.IOException;
import p118Oo0oOOo0oO.EnumC1195oOooOoOooO;
import p128OoO0OoO0.AbstractC1257oOooooOooo;

/* renamed from: com.bumptech.glide.load.data.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2746O0o0OO0o0O implements oOOoooOOoo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Uri f8062O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final ContentResolver f8063O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public Object f8064O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final boolean f8065oOOoooOOoo;

    public AbstractC2746O0o0OO0o0O(ContentResolver contentResolver, Uri uri, boolean z) {
        this.f8063O00ooO00oo = contentResolver;
        this.f8062O000oO000o = uri;
        this.f8065oOOoooOOoo = z;
    }

    /* renamed from: O000oŠO000o͗Š */
    public abstract Object mo6769O000oO000o(Uri uri, ContentResolver contentResolver);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public AssetFileDescriptor m6783O00ooO00oo(Uri uri) {
        return (this.f8065oOOoooOOoo && AbstractC1257oOooooOooo.m3077oOOoooOOoo(uri) && AbstractC1257oOooooOooo.m3078oOoOoOoO()) ? AbstractC1257oOooooOooo.m3076O0OOoO0OOo(uri, this.f8063O00ooO00oo) : this.f8063O00ooO00oo.openAssetFileDescriptor(uri, "r");
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    public void cancel() {
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    public EnumC1195oOooOoOooO getDataSource() {
        return EnumC1195oOooOoOooO.LOCAL;
    }

    /* renamed from: oOOooşoOOooವş */
    public abstract void mo6772oOOoooOOoo(Object obj);

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public final void mo3067oOoOoOoO(O0O0oO0O0o o0O0oO0O0o, oOOoooOOoo.oOooOoOooO oooooooooo) {
        try {
            Object objMo6769O000oO000o = mo6769O000oO000o(this.f8062O000oO000o, this.f8063O00ooO00oo);
            this.f8064O0O0oO0O0o = objMo6769O000oO000o;
            oooooooooo.mo3041oOOoooOOoo(objMo6769O000oO000o);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e);
            }
            oooooooooo.mo3040O000oO000o(e);
        }
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo3069oOooooOooo() {
        Object obj = this.f8064O0O0oO0O0o;
        if (obj != null) {
            try {
                mo6772oOOoooOOoo(obj);
            } catch (IOException unused) {
            }
        }
    }
}
