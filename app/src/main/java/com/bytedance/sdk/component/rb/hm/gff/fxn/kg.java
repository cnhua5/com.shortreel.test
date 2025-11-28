package com.bytedance.sdk.component.rb.hm.gff.fxn;

import android.content.Context;
import java.io.File;

/* loaded from: classes3.dex */
public class kg implements com.bytedance.sdk.component.rb.kg, Cloneable {
    private static volatile com.bytedance.sdk.component.rb.kg jq;
    private boolean bh;
    private long fxn;
    private int gff;
    private int hm;
    private int kg;
    private boolean rb;

    /* renamed from: sg, reason: collision with root package name */
    private boolean f20028sg;
    private File tw;

    public kg(int i, int i2, int i3, long j, File file) {
        this(i, i2, i3, j, i2 != 0, j != 0, file);
    }

    public static com.bytedance.sdk.component.rb.kg hie() {
        return jq;
    }

    @Override // com.bytedance.sdk.component.rb.kg
    public boolean bh() {
        return this.f20028sg;
    }

    @Override // com.bytedance.sdk.component.rb.kg
    public long fxn() {
        return this.fxn;
    }

    @Override // com.bytedance.sdk.component.rb.kg
    public int gff() {
        return this.gff;
    }

    @Override // com.bytedance.sdk.component.rb.kg
    public int hm() {
        return this.hm;
    }

    @Override // com.bytedance.sdk.component.rb.kg
    public boolean jq() {
        return true;
    }

    @Override // com.bytedance.sdk.component.rb.kg
    public int kg() {
        return this.kg;
    }

    @Override // com.bytedance.sdk.component.rb.kg
    public boolean rb() {
        return this.rb;
    }

    @Override // com.bytedance.sdk.component.rb.kg
    public boolean sg() {
        return this.bh;
    }

    @Override // com.bytedance.sdk.component.rb.kg
    public File tw() {
        return this.tw;
    }

    public kg(int i, int i2, int i3, long j, boolean z, boolean z2, File file) {
        this.fxn = j;
        this.kg = i;
        this.gff = i2;
        this.hm = i3;
        this.rb = z;
        this.bh = z2;
        this.tw = file;
        this.f20028sg = i3 != 0;
    }

    public static void fxn(Context context, com.bytedance.sdk.component.rb.kg kgVar) {
        if (kgVar != null) {
            jq = kgVar;
        } else {
            jq = fxn(new File(context.getCacheDir(), "image"));
        }
    }

    public static com.bytedance.sdk.component.rb.kg fxn(File file) {
        long jFxn;
        int iGff;
        int iHm;
        file.mkdirs();
        if (jq == null) {
            iGff = 10;
            iHm = 14;
            jFxn = 20;
        } else {
            jFxn = jq.fxn();
            iGff = jq.gff();
            iHm = jq.hm();
        }
        return new kg(0, iGff, iHm, jFxn, file);
    }
}
