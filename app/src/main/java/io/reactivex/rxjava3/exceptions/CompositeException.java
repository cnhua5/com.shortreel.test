package io.reactivex.rxjava3.exceptions;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes8.dex */
public final class CompositeException extends RuntimeException {
    private static final long serialVersionUID = 3026362227162912146L;
    private Throwable cause;
    private final List<Throwable> exceptions;
    private final String message;

    /* renamed from: io.reactivex.rxjava3.exceptions.CompositeException$oOOooşoOOooವş, reason: invalid class name */
    public static final class oOOoooOOoo extends AbstractC5896oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final PrintWriter f15479oOooOoOooO;

        public oOOoooOOoo(PrintWriter printWriter) {
            this.f15479oOooOoOooO = printWriter;
        }

        @Override // io.reactivex.rxjava3.exceptions.CompositeException.AbstractC5896oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public oOOoooOOoo mo13838oOooOoOooO(Object obj) {
            this.f15479oOooOoOooO.print(obj);
            return this;
        }
    }

    /* renamed from: io.reactivex.rxjava3.exceptions.CompositeException$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO extends AbstractC5896oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final PrintStream f15480oOooOoOooO;

        public oOoOoOoO(PrintStream printStream) {
            this.f15480oOooOoOooO = printStream;
        }

        @Override // io.reactivex.rxjava3.exceptions.CompositeException.AbstractC5896oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public oOoOoOoO mo13838oOooOoOooO(Object obj) {
            this.f15480oOooOoOooO.print(obj);
            return this;
        }
    }

    /* renamed from: io.reactivex.rxjava3.exceptions.CompositeException$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public static final class C5895oOooOoOooO extends RuntimeException {
        private static final long serialVersionUID = 3875212506787802066L;

        public C5895oOooOoOooO(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* renamed from: io.reactivex.rxjava3.exceptions.CompositeException$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static abstract class AbstractC5896oOooooOooo {
        /* renamed from: oOooOęoOooOၑę */
        public abstract AbstractC5896oOooooOooo mo13838oOooOoOooO(Object obj);
    }

    public CompositeException(Throwable... thArr) {
        this(thArr == null ? Collections.singletonList(new NullPointerException("exceptions was null")) : Arrays.asList(thArr));
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        int i;
        try {
            if (this.cause == null) {
                String property = System.getProperty("line.separator");
                if (this.exceptions.size() > 1) {
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    StringBuilder sb = new StringBuilder();
                    sb.append("Multiple exceptions (");
                    sb.append(this.exceptions.size());
                    sb.append(")");
                    sb.append(property);
                    for (Throwable cause : this.exceptions) {
                        int i2 = 0;
                        while (true) {
                            if (cause != null) {
                                for (int i3 = 0; i3 < i2; i3++) {
                                    sb.append("  ");
                                }
                                sb.append("|-- ");
                                sb.append(cause.getClass().getCanonicalName());
                                sb.append(": ");
                                String message = cause.getMessage();
                                if (message == null || !message.contains(property)) {
                                    sb.append(message);
                                    sb.append(property);
                                } else {
                                    sb.append(property);
                                    for (String str : message.split(property)) {
                                        for (int i4 = 0; i4 < i2 + 2; i4++) {
                                            sb.append("  ");
                                        }
                                        sb.append(str);
                                        sb.append(property);
                                    }
                                }
                                int i5 = 0;
                                while (true) {
                                    i = i2 + 2;
                                    if (i5 >= i) {
                                        break;
                                    }
                                    sb.append("  ");
                                    i5++;
                                }
                                StackTraceElement[] stackTrace = cause.getStackTrace();
                                if (stackTrace.length > 0) {
                                    sb.append("at ");
                                    sb.append(stackTrace[0]);
                                    sb.append(property);
                                }
                                if (identityHashMap.containsKey(cause)) {
                                    Throwable cause2 = cause.getCause();
                                    if (cause2 != null) {
                                        for (int i6 = 0; i6 < i; i6++) {
                                            sb.append("  ");
                                        }
                                        sb.append("|-- ");
                                        sb.append("(cause not expanded again) ");
                                        sb.append(cause2.getClass().getCanonicalName());
                                        sb.append(": ");
                                        sb.append(cause2.getMessage());
                                        sb.append(property);
                                    }
                                } else {
                                    identityHashMap.put(cause, Boolean.TRUE);
                                    cause = cause.getCause();
                                    i2++;
                                }
                            }
                        }
                    }
                    this.cause = new C5895oOooOoOooO(sb.toString().trim());
                } else {
                    this.cause = this.exceptions.get(0);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.cause;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m13835oOoOoOoO(AbstractC5896oOooooOooo abstractC5896oOooooOooo) {
        abstractC5896oOooooOooo.mo13838oOooOoOooO(this).mo13838oOooOoOooO("\n");
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            abstractC5896oOooooOooo.mo13838oOooOoOooO("\tat ").mo13838oOooOoOooO(stackTraceElement).mo13838oOooOoOooO("\n");
        }
        int i = 1;
        for (Throwable th : this.exceptions) {
            abstractC5896oOooooOooo.mo13838oOooOoOooO("  ComposedException ").mo13838oOooOoOooO(Integer.valueOf(i)).mo13838oOooOoOooO(" :\n");
            m13836oOooOoOooO(abstractC5896oOooooOooo, th, "\t");
            i++;
        }
        abstractC5896oOooooOooo.mo13838oOooOoOooO("\n");
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m13836oOooOoOooO(AbstractC5896oOooooOooo abstractC5896oOooooOooo, Throwable th, String str) {
        abstractC5896oOooooOooo.mo13838oOooOoOooO(str).mo13838oOooOoOooO(th).mo13838oOooOoOooO('\n');
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            abstractC5896oOooooOooo.mo13838oOooOoOooO("\t\tat ").mo13838oOooOoOooO(stackTraceElement).mo13838oOooOoOooO('\n');
        }
        if (th.getCause() != null) {
            abstractC5896oOooooOooo.mo13838oOooOoOooO("\tCaused by: ");
            m13836oOooOoOooO(abstractC5896oOooooOooo, th.getCause(), "");
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public List m13837oOooooOooo() {
        return this.exceptions;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        m13835oOoOoOoO(new oOoOoOoO(printStream));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        m13835oOoOoOoO(new oOOoooOOoo(printWriter));
    }

    public CompositeException(Iterable iterable) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                Throwable th = (Throwable) it.next();
                if (th instanceof CompositeException) {
                    linkedHashSet.addAll(((CompositeException) th).m13837oOooooOooo());
                } else if (th != null) {
                    linkedHashSet.add(th);
                } else {
                    linkedHashSet.add(new NullPointerException("Throwable was null!"));
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException("errors was null"));
        }
        if (!linkedHashSet.isEmpty()) {
            List<Throwable> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(linkedHashSet));
            this.exceptions = listUnmodifiableList;
            this.message = listUnmodifiableList.size() + " exceptions occurred. ";
            return;
        }
        throw new IllegalArgumentException("errors is empty");
    }
}
