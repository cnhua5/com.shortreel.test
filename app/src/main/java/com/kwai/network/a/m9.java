package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public abstract class m9 {
    public static final String i = UUID.randomUUID().toString();
    public static File j;
    public i9 a;
    public AtomicInteger b = new AtomicInteger();
    public File c;
    public File d;
    public File e;
    public File f;
    public File g;
    public v9 h;

    public class a implements FileFilter {
        public a(m9 m9Var) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return file.getName().endsWith(".dump");
        }
    }

    public void a() throws InterruptedException {
        File[] fileArrListFiles = this.c.listFiles(new a(this));
        if (fileArrListFiles == null || fileArrListFiles.length <= 2) {
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(fileArrListFiles.length);
        a(fileArrListFiles, countDownLatch);
        try {
            countDownLatch.await(5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            nd.d(e);
        }
    }

    public abstract void a(@NonNull File[] fileArr, @Nullable CountDownLatch countDownLatch);

    public void a(File file) throws Throwable {
        File file2 = j;
        if (file2 == null) {
            return;
        }
        if (!file2.exists()) {
            j.mkdirs();
        }
        try {
            l8.a(file.getParentFile().getParentFile(), j);
        } catch (IOException e) {
            nd.d(e);
        }
    }
}
