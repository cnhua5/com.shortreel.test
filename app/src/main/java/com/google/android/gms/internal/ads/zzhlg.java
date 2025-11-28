package com.google.android.gms.internal.ads;

/* loaded from: classes5.dex */
final class zzhlg extends IllegalArgumentException {
    public zzhlg(int i, int i2) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 32 + String.valueOf(i2).length());
        sb.append("Unpaired surrogate at index ");
        sb.append(i);
        sb.append(" of ");
        sb.append(i2);
        super(sb.toString());
    }
}
