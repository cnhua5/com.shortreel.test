package com.ss.texturerender;

@JNINamespace("UTILS")
/* loaded from: classes3.dex */
class ClassLoad {
    @CalledByNative
    public static Object getClassLoader() {
        return ClassLoad.class.getClassLoader();
    }
}
