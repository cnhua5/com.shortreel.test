package com.kwai.network.a;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;

/* loaded from: classes6.dex */
public class ed implements cd {
    public final String a;
    public final pc b;
    public final sc c;

    public ed(String str, pc pcVar, sc scVar) {
        if (pcVar == null) {
            throw new IllegalArgumentException("imageSize must not be null");
        }
        if (scVar == null) {
            throw new IllegalArgumentException("scaleType must not be null");
        }
        this.a = str;
        this.b = pcVar;
        this.c = scVar;
    }

    @Override // com.kwai.network.a.cd
    public boolean a() {
        return false;
    }

    @Override // com.kwai.network.a.cd
    public int b() {
        return TextUtils.isEmpty(this.a) ? super.hashCode() : this.a.hashCode();
    }

    @Override // com.kwai.network.a.cd
    public sc c() {
        return this.c;
    }

    @Override // com.kwai.network.a.cd
    public View d() {
        return null;
    }

    @Override // com.kwai.network.a.cd
    public int e() {
        return this.b.a;
    }

    @Override // com.kwai.network.a.cd
    public int f() {
        return this.b.b;
    }

    @Override // com.kwai.network.a.cd
    public boolean a(Bitmap bitmap) {
        return true;
    }

    @Override // com.kwai.network.a.cd
    public boolean a(Drawable drawable) {
        return true;
    }
}
