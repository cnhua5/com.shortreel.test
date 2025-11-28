package com.facebook.soloader;

import android.content.Context;

/* renamed from: com.facebook.soloader.Oo00oƀOo00oરƀ, reason: invalid class name */
/* loaded from: classes4.dex */
public class Oo00oOo00o extends Oo0OOOo0OO {
    public Oo00oOo00o(String str, String str2) {
        super(str, str2);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Oo00oOo00o m7948oOooooOooo(String str, Context context, Oo0o0Oo0o0[] oo0o0Oo0o0Arr) {
        StringBuilder sb = new StringBuilder("couldn't find DSO to load: ");
        sb.append(str);
        sb.append("\n\texisting SO sources: ");
        for (int i = 0; i < oo0o0Oo0o0Arr.length; i++) {
            sb.append("\n\t\tSoSource ");
            sb.append(i);
            sb.append(": ");
            sb.append(oo0o0Oo0o0Arr[i].toString());
        }
        if (context != null) {
            sb.append("\n\tNative lib dir: ");
            sb.append(context.getApplicationInfo().nativeLibraryDir);
            sb.append("\n");
        }
        return new Oo00oOo00o(str, sb.toString());
    }
}
