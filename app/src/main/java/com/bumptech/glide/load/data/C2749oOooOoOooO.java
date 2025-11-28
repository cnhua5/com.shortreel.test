package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.data.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2749oOooOoOooO extends AbstractC2746O0o0OO0o0O {
    public C2749oOooOoOooO(ContentResolver contentResolver, Uri uri, boolean z) {
        super(contentResolver, uri, z);
    }

    @Override // com.bumptech.glide.load.data.AbstractC2746O0o0OO0o0O
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo6772oOOoooOOoo(AssetFileDescriptor assetFileDescriptor) throws IOException {
        assetFileDescriptor.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC2746O0o0OO0o0O
    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AssetFileDescriptor mo6769O000oO000o(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorM6783O00ooO00oo = m6783O00ooO00oo(uri);
        if (assetFileDescriptorM6783O00ooO00oo != null) {
            return assetFileDescriptorM6783O00ooO00oo;
        }
        throw new FileNotFoundException("FileDescriptor is null for: " + uri);
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public Class mo3068oOooOoOooO() {
        return AssetFileDescriptor.class;
    }
}
