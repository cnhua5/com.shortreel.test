package com.bumptech.glide.load.data;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.data.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0OOoO0OOo extends AbstractC2750oOooooOooo {
    public O0OOoO0OOo(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.bumptech.glide.load.data.AbstractC2750oOooooOooo
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo6768oOOoooOOoo(AssetFileDescriptor assetFileDescriptor) throws IOException {
        assetFileDescriptor.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC2750oOooooOooo
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AssetFileDescriptor mo6765O000oO000o(AssetManager assetManager, String str) {
        return assetManager.openFd(str);
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public Class mo3068oOooOoOooO() {
        return AssetFileDescriptor.class;
    }
}
