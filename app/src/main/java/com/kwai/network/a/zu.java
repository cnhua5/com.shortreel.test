package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes6.dex */
public class zu<T> implements xu<T> {
    public final ConcurrentLinkedQueue<T> a = new ConcurrentLinkedQueue<>();

    @Override // com.kwai.network.a.xu
    public List<T> a(int i) {
        return Collections.EMPTY_LIST;
    }

    @Override // com.kwai.network.a.xu
    public void add(@NonNull T t) {
        this.a.add(t);
    }

    @Override // com.kwai.network.a.xu
    public void b(List<String> list) {
    }

    @Override // com.kwai.network.a.xu
    public synchronized void clear() {
        this.a.clear();
    }

    @Override // com.kwai.network.a.xu
    public synchronized List<T> remove(int i) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            T tPoll = this.a.poll();
            if (tPoll == null) {
                break;
            }
            arrayList.add(tPoll);
        }
        return arrayList;
    }

    @Override // com.kwai.network.a.xu
    public long size() {
        long size = this.a.size();
        nd.a("MemReportCache", "size() = " + size);
        return size;
    }

    @Override // com.kwai.network.a.xu
    public void a(List<T> list) {
        this.a.addAll(list);
    }
}
