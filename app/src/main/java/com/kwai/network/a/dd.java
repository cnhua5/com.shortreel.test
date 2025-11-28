package com.kwai.network.a;

import android.view.View;
import android.widget.ImageView;

/* loaded from: classes6.dex */
public class dd extends fd {
    public dd(ImageView imageView) {
        super(imageView);
    }

    @Override // com.kwai.network.a.cd
    public sc c() {
        ImageView imageView = (ImageView) this.a.get();
        return imageView != null ? sc.a(imageView) : sc.CROP;
    }

    @Override // com.kwai.network.a.fd, com.kwai.network.a.cd
    public View d() {
        return (ImageView) super.d();
    }

    @Override // com.kwai.network.a.fd, com.kwai.network.a.cd
    public int e() {
        ImageView imageView;
        int iIntValue;
        int iE = super.e();
        if (iE > 0 || (imageView = (ImageView) this.a.get()) == null) {
            return iE;
        }
        try {
            iIntValue = ((Integer) n8.a(imageView, "mMaxWidth")).intValue();
        } catch (Exception unused) {
        }
        if (iIntValue <= 0 || iIntValue >= Integer.MAX_VALUE) {
            return 0;
        }
        return iIntValue;
    }

    @Override // com.kwai.network.a.fd, com.kwai.network.a.cd
    public int f() {
        ImageView imageView;
        int iIntValue;
        int iF = super.f();
        if (iF > 0 || (imageView = (ImageView) this.a.get()) == null) {
            return iF;
        }
        try {
            iIntValue = ((Integer) n8.a(imageView, "mMaxHeight")).intValue();
        } catch (Exception unused) {
        }
        if (iIntValue <= 0 || iIntValue >= Integer.MAX_VALUE) {
            return 0;
        }
        return iIntValue;
    }
}
