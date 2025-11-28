package com.kuaishou.security.kste.logic.base;

/* loaded from: classes3.dex */
public class KSTEContext {
    public static boolean bInterpLoadStatus = false;
    public static boolean bNeedUpdateBitcode = true;

    public enum Mode {
        SYNC(0),
        ASYNC(1);

        public final int value;

        Mode(int i) {
            this.value = i;
        }

        public int getIntValue() {
            return this.value;
        }
    }
}
