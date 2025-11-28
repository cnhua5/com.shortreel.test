package com.kwai.network.a;

import android.graphics.BitmapFactory;

/* loaded from: classes6.dex */
public class yc {
    public final String a;
    public final String b;
    public final pc c;
    public final oc d;
    public final sc e;
    public final bd f;
    public final Object g;
    public final boolean h;
    public final BitmapFactory.Options i;
    public final ob j;

    public yc(String str, String str2, String str3, pc pcVar, sc scVar, bd bdVar, dc dcVar, ob obVar) {
        this.a = str;
        this.b = str2;
        this.c = pcVar;
        this.d = dcVar.d();
        this.e = scVar;
        this.f = bdVar;
        this.g = dcVar.c();
        this.h = dcVar.e();
        BitmapFactory.Options options = new BitmapFactory.Options();
        this.i = options;
        this.j = obVar;
        a(dcVar.a(), options);
    }

    public final void a(BitmapFactory.Options options, BitmapFactory.Options options2) {
        options2.inDensity = options.inDensity;
        options2.inDither = options.inDither;
        options2.inInputShareable = options.inInputShareable;
        options2.inJustDecodeBounds = options.inJustDecodeBounds;
        options2.inPreferredConfig = options.inPreferredConfig;
        options2.inPurgeable = options.inPurgeable;
        options2.inSampleSize = options.inSampleSize;
        options2.inScaled = options.inScaled;
        options2.inScreenDensity = options.inScreenDensity;
        options2.inTargetDensity = options.inTargetDensity;
        options2.inTempStorage = options.inTempStorage;
        options2.inPreferQualityOverSpeed = options.inPreferQualityOverSpeed;
        options2.inBitmap = options.inBitmap;
        options2.inMutable = options.inMutable;
    }
}
