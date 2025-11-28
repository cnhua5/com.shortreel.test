package com.bytedance.sdk.component.rb.gff.fxn;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import androidx.media3.exoplayer.DefaultLoadControl;
import com.unity3d.services.core.di.ServiceProvider;
import java.io.File;

/* loaded from: classes3.dex */
public class fxn implements com.bytedance.sdk.component.rb.kg, Cloneable {
    private static volatile com.bytedance.sdk.component.rb.kg bh;
    private long fxn;
    private boolean gff;
    private boolean hm;
    private int kg;
    private File rb;

    public fxn(int i, long j, File file) {
        this(i, j, i != 0, j != 0, file);
    }

    private static long dgx() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    public static com.bytedance.sdk.component.rb.kg hie() {
        return bh;
    }

    @Override // com.bytedance.sdk.component.rb.kg
    public boolean bh() {
        return false;
    }

    @Override // com.bytedance.sdk.component.rb.kg
    public long fxn() {
        return this.fxn;
    }

    @Override // com.bytedance.sdk.component.rb.kg
    public int gff() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.rb.kg
    public int hm() {
        return 0;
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
        return this.gff;
    }

    @Override // com.bytedance.sdk.component.rb.kg
    public boolean sg() {
        return this.hm;
    }

    @Override // com.bytedance.sdk.component.rb.kg
    public File tw() {
        return this.rb;
    }

    public fxn(int i, long j, boolean z, boolean z2, File file) {
        this.fxn = j;
        this.kg = i;
        this.gff = z;
        this.hm = z2;
        this.rb = file;
    }

    public static void fxn(Context context, com.bytedance.sdk.component.rb.kg kgVar) {
        if (kgVar != null) {
            bh = kgVar;
        } else {
            bh = fxn(new File(context.getCacheDir(), "image"));
        }
    }

    public static com.bytedance.sdk.component.rb.kg fxn(File file) {
        int iMin;
        long jMin;
        file.mkdirs();
        if (bh == null) {
            iMin = Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 31457280);
            jMin = Math.min(dgx() / 16, 41943040L);
        } else {
            iMin = Math.min(bh.kg() / 2, 31457280);
            jMin = Math.min(bh.fxn() / 2, 41943040L);
        }
        return new fxn(Math.max(iMin, DefaultLoadControl.DEFAULT_IMAGE_BUFFER_SIZE), Math.max(jMin, ServiceProvider.HTTP_CACHE_DISK_SIZE), file);
    }
}
