package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.data.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C2747O0o0oO0o0o extends AbstractC2750oOooooOooo {
    public C2747O0o0oO0o0o(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.bumptech.glide.load.data.AbstractC2750oOooooOooo
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo6768oOOoooOOoo(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC2750oOooooOooo
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InputStream mo6765O000oO000o(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public Class mo3068oOooOoOooO() {
        return InputStream.class;
    }
}
