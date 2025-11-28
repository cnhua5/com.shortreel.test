package com.bumptech.glide.load.data;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.data.O000oO000o;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class ParcelFileDescriptorRewinder implements O000oO000o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InternalRewinder f8067oOooOoOooO;

    @RequiresApi(21)
    public static final class InternalRewinder {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final ParcelFileDescriptor f8068oOooOoOooO;

        public InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
            this.f8068oOooOoOooO = parcelFileDescriptor;
        }

        public ParcelFileDescriptor rewind() throws IOException, ErrnoException {
            try {
                Os.lseek(this.f8068oOooOoOooO.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.f8068oOooOoOooO;
            } catch (ErrnoException e) {
                throw new IOException(e);
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements O000oO000o.oOooOoOooO {
        @Override // com.bumptech.glide.load.data.O000oO000o.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public O000oO000o mo3680oOooooOooo(ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.data.O000oO000o.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public Class mo3679oOooOoOooO() {
            return ParcelFileDescriptor.class;
        }
    }

    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.f8067oOooOoOooO = new InternalRewinder(parcelFileDescriptor);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m6791oOoOoOoO() {
        return !"robolectric".equals(Build.FINGERPRINT);
    }

    @Override // com.bumptech.glide.load.data.O000oO000o
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ParcelFileDescriptor mo3676oOooOoOooO() {
        return this.f8067oOooOoOooO.rewind();
    }

    @Override // com.bumptech.glide.load.data.O000oO000o
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo3677oOooooOooo() {
    }
}
