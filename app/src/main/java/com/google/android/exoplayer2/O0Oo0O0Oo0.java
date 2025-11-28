package com.google.android.exoplayer2;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.common.collect.Oo00oOo00o;
import java.util.List;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.O0Oo0ũO0Oo0ಒũ */
/* loaded from: classes4.dex */
public final class O0Oo0O0Oo0 extends Binder {

    /* renamed from: O000oŠO000o͗Š */
    public static final int f9951O000oO000o;

    /* renamed from: oOOooşoOOooವş */
    public final Oo00oOo00o f9952oOOoooOOoo;

    static {
        f9951O000oO000o = AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    public O0Oo0O0Oo0(List list) {
        this.f9952oOOoooOOoo = Oo00oOo00o.m10879O0oO0O0oO0(list);
    }

    /* renamed from: oOooOęoOooOၑę */
    public static Oo00oOo00o m8295oOooOoOooO(IBinder iBinder) {
        int i;
        Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooOM10875O0OooO0Ooo = Oo00oOo00o.m10875O0OooO0Ooo();
        int i2 = 0;
        int i3 = 1;
        while (i3 != 0) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInt(i2);
                try {
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    while (true) {
                        i = parcelObtain2.readInt();
                        if (i == 1) {
                            c5186oOooOoOooOM10875O0OooO0Ooo.mo10872oOooOoOooO((Bundle) AbstractC6466oOooOoOooO.m17693O000oO000o(parcelObtain2.readBundle()));
                            i2++;
                        }
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    i3 = i;
                } catch (RemoteException e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        }
        return c5186oOooOoOooOM10875O0OooO0Ooo.m10898O0o0oO0o0o();
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        if (parcel2 == null) {
            return false;
        }
        int size = this.f9952oOOoooOOoo.size();
        int i3 = parcel.readInt();
        while (i3 < size && parcel2.dataSize() < f9951O000oO000o) {
            parcel2.writeInt(1);
            parcel2.writeBundle((Bundle) this.f9952oOOoooOOoo.get(i3));
            i3++;
        }
        parcel2.writeInt(i3 < size ? 2 : 0);
        return true;
    }
}
