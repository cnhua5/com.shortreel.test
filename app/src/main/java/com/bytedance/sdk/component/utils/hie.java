package com.bytedance.sdk.component.utils;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes3.dex */
public class hie {
    public static void fxn(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }
}
