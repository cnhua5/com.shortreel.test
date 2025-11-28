package com.bytedance.sdk.openadsdk.kg;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes4.dex */
public class kg extends fxn {
    private int gff;
    private volatile boolean hm;
    private int kg;

    public kg(int i, int i2) {
        this.kg = 15;
        this.gff = 3;
        if (i <= 0) {
            throw new IllegalArgumentException("Max count must be positive number!");
        }
        this.kg = i;
        this.gff = i2;
    }

    private void gff(List<File> list) {
        long jKg = kg(list);
        int size = list.size();
        if (fxn(jKg, size)) {
            return;
        }
        for (File file : list) {
            long length = file.length();
            if (file.delete()) {
                size--;
                jKg -= length;
            }
            if (fxn(file, jKg, size)) {
                return;
            }
        }
    }

    private void hm(List<File> list) {
        long jKg;
        int size;
        boolean zFxn;
        if (list != null) {
            try {
                if (list.size() != 0 && !(zFxn = fxn((jKg = kg(list)), (size = list.size())))) {
                    TreeMap treeMap = new TreeMap();
                    for (File file : list) {
                        treeMap.put(Long.valueOf(file.lastModified()), file);
                    }
                    for (Map.Entry entry : treeMap.entrySet()) {
                        if (entry != null && !zFxn) {
                            ((Long) entry.getKey()).getClass();
                            File file2 = (File) entry.getValue();
                            long length = file2.length();
                            if (file2.delete()) {
                                size--;
                                jKg -= length;
                            }
                            if (fxn(file2, jKg, size)) {
                                return;
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.kg.fxn
    public boolean fxn(long j, int i) {
        return i <= this.kg;
    }

    @Override // com.bytedance.sdk.openadsdk.kg.fxn
    public boolean fxn(File file, long j, int i) {
        return i <= this.gff;
    }

    @Override // com.bytedance.sdk.openadsdk.kg.fxn
    public void fxn(List<File> list) {
        if (this.hm) {
            hm(list);
            this.hm = false;
        } else {
            gff(list);
        }
    }

    public kg(int i, int i2, boolean z) {
        this.kg = 15;
        this.gff = 3;
        if (i > 0) {
            this.kg = i;
            this.gff = i2;
            this.hm = z;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }
}
