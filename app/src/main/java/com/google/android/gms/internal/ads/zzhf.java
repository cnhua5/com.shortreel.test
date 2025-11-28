package com.google.android.gms.internal.ads;

/* loaded from: classes5.dex */
public final class zzhf extends IllegalStateException {
    public zzhf(int i, int i2) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21 + String.valueOf(i2).length() + 1);
        sb.append("Buffer too small (");
        sb.append(i);
        sb.append(" < ");
        sb.append(i2);
        sb.append(")");
        super(sb.toString());
    }
}
