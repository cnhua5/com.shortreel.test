package com.google.common.util.concurrent;

import com.google.common.collect.AbstractC5192Oo0oOOo0oO;
import java.util.Objects;

/* loaded from: classes5.dex */
public abstract class CycleDetectingLockFactory {

    public static final class PotentialDeadlockException extends oOooOoOooO {
        private final oOooOoOooO conflictingStackTrace;

        @Override // java.lang.Throwable
        public String getMessage() {
            String message = super.getMessage();
            Objects.requireNonNull(message);
            StringBuilder sb = new StringBuilder(message);
            for (Throwable cause = this.conflictingStackTrace; cause != null; cause = cause.getCause()) {
                sb.append(", ");
                sb.append(cause.getMessage());
            }
            return sb.toString();
        }
    }

    /* renamed from: com.google.common.util.concurrent.CycleDetectingLockFactory$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO extends IllegalStateException {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static final StackTraceElement[] f12584oOOoooOOoo = new StackTraceElement[0];

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final AbstractC5192Oo0oOOo0oO f12583O000oO000o = AbstractC5192Oo0oOOo0oO.m10951O0oooO0ooo(CycleDetectingLockFactory.class.getName(), oOooOoOooO.class.getName(), C5239oOooooOooo.class.getName());
    }

    /* renamed from: com.google.common.util.concurrent.CycleDetectingLockFactory$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C5239oOooooOooo {
    }
}
