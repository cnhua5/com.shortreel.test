package com.google.gson;

import com.google.gson.internal.ReflectionAccessFilterHelper;

/* loaded from: classes5.dex */
public interface ReflectionAccessFilter {
    public static final ReflectionAccessFilter BLOCK_INACCESSIBLE_JAVA = new C5298oOooOoOooO();
    public static final ReflectionAccessFilter BLOCK_ALL_JAVA = new C5299oOooooOooo();
    public static final ReflectionAccessFilter BLOCK_ALL_ANDROID = new oOoOoOoO();
    public static final ReflectionAccessFilter BLOCK_ALL_PLATFORM = new oOOoooOOoo();

    public enum FilterResult {
        ALLOW,
        INDECISIVE,
        BLOCK_INACCESSIBLE,
        BLOCK_ALL
    }

    /* renamed from: com.google.gson.ReflectionAccessFilter$oOOooşoOOooವş */
    public class oOOoooOOoo implements ReflectionAccessFilter {
        @Override // com.google.gson.ReflectionAccessFilter
        public FilterResult check(Class cls) {
            return ReflectionAccessFilterHelper.isAnyPlatformType(cls) ? FilterResult.BLOCK_ALL : FilterResult.INDECISIVE;
        }

        public String toString() {
            return "ReflectionAccessFilter#BLOCK_ALL_PLATFORM";
        }
    }

    /* renamed from: com.google.gson.ReflectionAccessFilter$oOoOŞoOoO๓Ş */
    public class oOoOoOoO implements ReflectionAccessFilter {
        @Override // com.google.gson.ReflectionAccessFilter
        public FilterResult check(Class cls) {
            return ReflectionAccessFilterHelper.isAndroidType((Class<?>) cls) ? FilterResult.BLOCK_ALL : FilterResult.INDECISIVE;
        }

        public String toString() {
            return "ReflectionAccessFilter#BLOCK_ALL_ANDROID";
        }
    }

    /* renamed from: com.google.gson.ReflectionAccessFilter$oOooOęoOooOၑę */
    public class C5298oOooOoOooO implements ReflectionAccessFilter {
        @Override // com.google.gson.ReflectionAccessFilter
        public FilterResult check(Class cls) {
            return ReflectionAccessFilterHelper.isJavaType((Class<?>) cls) ? FilterResult.BLOCK_INACCESSIBLE : FilterResult.INDECISIVE;
        }

        public String toString() {
            return "ReflectionAccessFilter#BLOCK_INACCESSIBLE_JAVA";
        }
    }

    /* renamed from: com.google.gson.ReflectionAccessFilter$oOoooĚoOoooюĚ */
    public class C5299oOooooOooo implements ReflectionAccessFilter {
        @Override // com.google.gson.ReflectionAccessFilter
        public FilterResult check(Class cls) {
            return ReflectionAccessFilterHelper.isJavaType((Class<?>) cls) ? FilterResult.BLOCK_ALL : FilterResult.INDECISIVE;
        }

        public String toString() {
            return "ReflectionAccessFilter#BLOCK_ALL_JAVA";
        }
    }

    FilterResult check(Class<?> cls);
}
