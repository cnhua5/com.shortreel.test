package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.O0O0oO0O0o;
import com.bumptech.glide.load.data.oOOoooOOoo;
import java.io.IOException;
import p118Oo0oOOo0oO.EnumC1195oOooOoOooO;

/* renamed from: com.bumptech.glide.load.data.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2750oOooooOooo implements oOOoooOOoo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final AssetManager f8073O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public Object f8074O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String f8075oOOoooOOoo;

    public AbstractC2750oOooooOooo(AssetManager assetManager, String str) {
        this.f8073O000oO000o = assetManager;
        this.f8075oOOoooOOoo = str;
    }

    /* renamed from: O000oŠO000o͗Š */
    public abstract Object mo6765O000oO000o(AssetManager assetManager, String str);

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    public void cancel() {
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    public EnumC1195oOooOoOooO getDataSource() {
        return EnumC1195oOooOoOooO.LOCAL;
    }

    /* renamed from: oOOooşoOOooವş */
    public abstract void mo6768oOOoooOOoo(Object obj);

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo3067oOoOoOoO(O0O0oO0O0o o0O0oO0O0o, oOOoooOOoo.oOooOoOooO oooooooooo) {
        try {
            Object objMo6765O000oO000o = mo6765O000oO000o(this.f8073O000oO000o, this.f8075oOOoooOOoo);
            this.f8074O00ooO00oo = objMo6765O000oO000o;
            oooooooooo.mo3041oOOoooOOoo(objMo6765O000oO000o);
        } catch (IOException e) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
            }
            oooooooooo.mo3040O000oO000o(e);
        }
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo3069oOooooOooo() {
        Object obj = this.f8074O00ooO00oo;
        if (obj == null) {
            return;
        }
        try {
            mo6768oOOoooOOoo(obj);
        } catch (IOException unused) {
        }
    }
}
