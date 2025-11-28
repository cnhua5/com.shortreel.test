package com.kwai.network.a;

import com.kwai.network.library.crash.model.message.ThreadInfo;
import java.util.Comparator;

/* loaded from: classes6.dex */
public final class ea implements Comparator<ThreadInfo> {
    @Override // java.util.Comparator
    public int compare(ThreadInfo threadInfo, ThreadInfo threadInfo2) {
        return threadInfo.a.compareTo(threadInfo2.a);
    }
}
