package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.ContactsContract;
import com.facebook.imagepipeline.request.oOooOoOooO;
import com.ss.ttvideoengine.model.VideoThumbInfo;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p230o0ooOo0ooO.oOoOoOoO;
import p273oOo00oOo00.O0OOoO0OOo;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/facebook/imagepipeline/producers/LocalContentUriFetchProducer;", "Lcom/facebook/imagepipeline/producers/O0OOoŨO0OOoચŨ;", "Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;", "imageRequest", "LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;", "oOoOŞoOoO๓Ş", "(Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;)LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;", "", "O000oŠO000o͗Š", "()Ljava/lang/String;", "Landroid/net/Uri;", VideoThumbInfo.KEY_URI, "O00ooťO00ooӂť", "(Landroid/net/Uri;)LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;", "Landroid/content/ContentResolver;", "Landroid/content/ContentResolver;", "contentResolver", "Companion", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LocalContentUriFetchProducer extends O0OOoO0OOo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final String[] f9169oOOoooOOoo = {"_id", "_data"};

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public final ContentResolver contentResolver;

    @Override // com.facebook.imagepipeline.producers.O0OOoO0OOo
    /* renamed from: O000oŠO000o͗Š */
    public String mo7717O000oO000o() {
        return "LocalContentUriFetchProducer";
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final O0OOoO0OOo m7722O00ooO00oo(Uri uri) throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.contentResolver.openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                throw new IllegalStateException("Required value was null.");
            }
            O0OOoO0OOo o0OOoO0OOoM7739oOOoooOOoo = m7739oOOoooOOoo(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), (int) parcelFileDescriptorOpenFileDescriptor.getStatSize());
            Intrinsics.checkNotNullExpressionValue(o0OOoO0OOoM7739oOOoooOOoo, "getEncodedImage(...)");
            parcelFileDescriptorOpenFileDescriptor.close();
            return o0OOoO0OOoM7739oOOoooOOoo;
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    @Override // com.facebook.imagepipeline.producers.O0OOoO0OOo
    /* renamed from: oOoOŞoOoO๓Ş */
    public O0OOoO0OOo mo7719oOoOoOoO(oOooOoOooO imageRequest) throws IOException {
        O0OOoO0OOo o0OOoO0OOoM7722O00ooO00oo;
        InputStream inputStreamCreateInputStream;
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        Uri uriM7833O0oooO0ooo = imageRequest.m7833O0oooO0ooo();
        Intrinsics.checkNotNullExpressionValue(uriM7833O0oooO0ooo, "getSourceUri(...)");
        if (!oOoOoOoO.m17349O00ooO00oo(uriM7833O0oooO0ooo)) {
            if (oOoOoOoO.m17348O000oO000o(uriM7833O0oooO0ooo) && (o0OOoO0OOoM7722O00ooO00oo = m7722O00ooO00oo(uriM7833O0oooO0ooo)) != null) {
                return o0OOoO0OOoM7722O00ooO00oo;
            }
            InputStream inputStreamOpenInputStream = this.contentResolver.openInputStream(uriM7833O0oooO0ooo);
            if (inputStreamOpenInputStream != null) {
                return m7739oOOoooOOoo(inputStreamOpenInputStream, -1);
            }
            throw new IllegalStateException("Required value was null.");
        }
        String string = uriM7833O0oooO0ooo.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (StringsKt.endsWith$default(string, "/photo", false, 2, (Object) null)) {
            inputStreamCreateInputStream = this.contentResolver.openInputStream(uriM7833O0oooO0ooo);
        } else {
            String string2 = uriM7833O0oooO0ooo.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            if (StringsKt.endsWith$default(string2, "/display_photo", false, 2, (Object) null)) {
                try {
                    AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.contentResolver.openAssetFileDescriptor(uriM7833O0oooO0ooo, "r");
                    if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    inputStreamCreateInputStream = assetFileDescriptorOpenAssetFileDescriptor.createInputStream();
                } catch (IOException unused) {
                    throw new IOException("Contact photo does not exist: " + uriM7833O0oooO0ooo);
                }
            } else {
                InputStream inputStreamOpenContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(this.contentResolver, uriM7833O0oooO0ooo);
                if (inputStreamOpenContactPhotoInputStream == null) {
                    throw new IOException("Contact photo does not exist: " + uriM7833O0oooO0ooo);
                }
                inputStreamCreateInputStream = inputStreamOpenContactPhotoInputStream;
            }
        }
        if (inputStreamCreateInputStream != null) {
            return m7739oOOoooOOoo(inputStreamCreateInputStream, -1);
        }
        throw new IllegalStateException("Required value was null.");
    }
}
