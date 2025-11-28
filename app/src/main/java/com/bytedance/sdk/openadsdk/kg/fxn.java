package com.bytedance.sdk.openadsdk.kg;

import com.bytedance.sdk.component.utils.sg;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes4.dex */
public abstract class fxn {
    protected boolean fxn = false;
    private final ExecutorService kg = Executors.newSingleThreadExecutor();

    /* renamed from: com.bytedance.sdk.openadsdk.kg.fxn$fxn, reason: collision with other inner class name */
    public class CallableC0222fxn implements Callable<Void> {
        private final File kg;

        @Override // java.util.concurrent.Callable
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            fxn.this.kg(this.kg);
            return null;
        }

        private CallableC0222fxn(File file) {
            this.kg = file;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg(File file) throws IOException {
        if (!this.fxn) {
            try {
                sg.kg(file);
            } catch (Throwable unused) {
            }
            fxn(sg.fxn(file.getParentFile()));
        } else {
            List<File> listFxn = sg.fxn(file);
            listFxn.toString();
            fxn(listFxn);
        }
    }

    public abstract void fxn(List<File> list);

    public abstract boolean fxn(long j, int i);

    public abstract boolean fxn(File file, long j, int i);

    public void fxn(File file) throws IOException {
        this.kg.submit(new CallableC0222fxn(file));
    }

    public long kg(List<File> list) {
        Iterator<File> it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += it.next().length();
        }
        return length;
    }
}
