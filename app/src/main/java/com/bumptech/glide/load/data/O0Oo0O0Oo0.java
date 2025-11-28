package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.data.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0Oo0O0Oo0 extends AbstractC2746O0o0OO0o0O {
    public O0Oo0O0Oo0(ContentResolver contentResolver, Uri uri, boolean z) {
        super(contentResolver, uri, z);
    }

    @Override // com.bumptech.glide.load.data.AbstractC2746O0o0OO0o0O
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo6772oOOoooOOoo(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
        parcelFileDescriptor.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC2746O0o0OO0o0O
    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ParcelFileDescriptor mo6769O000oO000o(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorM6783O00ooO00oo = m6783O00ooO00oo(uri);
        if (assetFileDescriptorM6783O00ooO00oo != null) {
            return assetFileDescriptorM6783O00ooO00oo.getParcelFileDescriptor();
        }
        throw new FileNotFoundException("FileDescriptor is null for: " + uri);
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public Class mo3068oOooOoOooO() {
        return ParcelFileDescriptor.class;
    }
}
