package com.google.android.gms.internal.ads;

/* loaded from: classes5.dex */
final class zzgao extends RuntimeException {
    public zzgao(int i) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 3);
        sb.append("r: ");
        sb.append(i);
        super(sb.toString());
    }
}
