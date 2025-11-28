package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.provider.ContactsContract;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p128OoO0OoO0.AbstractC1257oOooooOooo;

/* renamed from: com.bumptech.glide.load.data.O0oO0űO0oO0ƙű, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C2748O0oO0O0oO0 extends AbstractC2746O0o0OO0o0O {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final UriMatcher f8066O0OOoO0OOo;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f8066O0OOoO0OOo = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        uriMatcher.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    public C2748O0oO0O0oO0(ContentResolver contentResolver, Uri uri, boolean z) {
        super(contentResolver, uri, z);
    }

    @Override // com.bumptech.glide.load.data.AbstractC2746O0o0OO0o0O
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo6772oOOoooOOoo(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC2746O0o0OO0o0O
    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InputStream mo6769O000oO000o(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        InputStream inputStreamM6788O0Oo0O0Oo0 = m6788O0Oo0O0Oo0(uri, contentResolver);
        if (inputStreamM6788O0Oo0O0Oo0 != null) {
            return inputStreamM6788O0Oo0O0Oo0;
        }
        throw new FileNotFoundException("InputStream is null for " + uri);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final InputStream m6788O0Oo0O0Oo0(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        int iMatch = f8066O0OOoO0OOo.match(uri);
        if (iMatch != 1) {
            if (iMatch == 3) {
                return m6789O0OooO0Ooo(contentResolver, uri);
            }
            if (iMatch != 5) {
                return (this.f8065oOOoooOOoo && AbstractC1257oOooooOooo.m3077oOOoooOOoo(uri) && AbstractC1257oOooooOooo.m3078oOoOoOoO()) ? m6790O0o00O0o00(uri, contentResolver) : contentResolver.openInputStream(uri);
            }
        }
        Uri uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
        if (uriLookupContact != null) {
            return m6789O0OooO0Ooo(contentResolver, uriLookupContact);
        }
        throw new FileNotFoundException("Contact cannot be found");
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final InputStream m6789O0OooO0Ooo(ContentResolver contentResolver, Uri uri) {
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final InputStream m6790O0o00O0o00(Uri uri, ContentResolver contentResolver) throws IOException {
        AssetFileDescriptor assetFileDescriptorM3076O0OOoO0OOo = AbstractC1257oOooooOooo.m3076O0OOoO0OOo(uri, contentResolver);
        if (assetFileDescriptorM3076O0OOoO0OOo != null) {
            try {
                return assetFileDescriptorM3076O0OOoO0OOo.createInputStream();
            } catch (IOException e) {
                try {
                    assetFileDescriptorM3076O0OOoO0OOo.close();
                } catch (Exception unused) {
                }
                throw ((FileNotFoundException) new FileNotFoundException("Unable to create stream").initCause(e));
            }
        }
        throw new FileNotFoundException("FileDescriptor is null for: " + uri);
    }

    @Override // com.bumptech.glide.load.data.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public Class mo3068oOooOoOooO() {
        return InputStream.class;
    }
}
