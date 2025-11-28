package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p118Oo0oOOo0oO.EnumC1195oOooOoOooO;
import p118Oo0oOOo0oO.O000oO000o;

/* loaded from: classes3.dex */
public final class GlideException extends Exception {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final StackTraceElement[] f8076oOOoooOOoo = new StackTraceElement[0];
    private static final long serialVersionUID = 1;
    private final List<Throwable> causes;
    private Class<?> dataClass;
    private EnumC1195oOooOoOooO dataSource;
    private String detailMessage;

    @Nullable
    private Exception exception;
    private O000oO000o key;

    public GlideException(String str) {
        this(str, Collections.EMPTY_LIST);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m6798oOOoooOOoo(Throwable th, Appendable appendable) throws IOException {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m6799oOoOoOoO(List list, Appendable appendable) throws IOException {
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            appendable.append("Cause (").append(String.valueOf(i2)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = (Throwable) list.get(i);
            if (th instanceof GlideException) {
                ((GlideException) th).m6804O0OOoO0OOo(appendable);
            } else {
                m6798oOOoooOOoo(th, appendable);
            }
            i = i2;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m6800oOooooOooo(List list, Appendable appendable) {
        try {
            m6799oOoOoOoO(list, appendable);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public List m6801O000oO000o() {
        return this.causes;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public List m6802O00ooO00oo() {
        ArrayList arrayList = new ArrayList();
        m6808oOooOoOooO(this, arrayList);
        return arrayList;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m6803O0O0oO0O0o(String str) {
        List listM6802O00ooO00oo = m6802O00ooO00oo();
        int size = listM6802O00ooO00oo.size();
        int i = 0;
        while (i < size) {
            StringBuilder sb = new StringBuilder();
            sb.append("Root cause (");
            int i2 = i + 1;
            sb.append(i2);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            Log.i(str, sb.toString(), (Throwable) listM6802O00ooO00oo.get(i));
            i = i2;
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m6804O0OOoO0OOo(Appendable appendable) throws IOException {
        m6798oOOoooOOoo(this, appendable);
        m6800oOooooOooo(m6801O000oO000o(), new oOooOoOooO(appendable));
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m6805O0Oo0O0Oo0(O000oO000o o000oO000o, EnumC1195oOooOoOooO enumC1195oOooOoOooO) {
        m6806O0OooO0Ooo(o000oO000o, enumC1195oOooOoOooO, null);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m6806O0OooO0Ooo(O000oO000o o000oO000o, EnumC1195oOooOoOooO enumC1195oOooOoOooO, Class cls) {
        this.key = o000oO000o;
        this.dataSource = enumC1195oOooOoOooO;
        this.dataClass = cls;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m6807O0o00O0o00(Exception exc) {
        this.exception = exc;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.detailMessage);
        sb.append(this.dataClass != null ? ", " + this.dataClass : "");
        sb.append(this.dataSource != null ? ", " + this.dataSource : "");
        sb.append(this.key != null ? ", " + this.key : "");
        List<Throwable> listM6802O00ooO00oo = m6802O00ooO00oo();
        if (listM6802O00ooO00oo.isEmpty()) {
            return sb.toString();
        }
        if (listM6802O00ooO00oo.size() == 1) {
            sb.append("\nThere was 1 root cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(listM6802O00ooO00oo.size());
            sb.append(" root causes:");
        }
        for (Throwable th : listM6802O00ooO00oo) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m6808oOooOoOooO(Throwable th, List list) {
        if (th instanceof GlideException) {
            Iterator it = ((GlideException) th).m6801O000oO000o().iterator();
            while (it.hasNext()) {
                m6808oOooOoOooO((Throwable) it.next(), list);
            }
        } else if (th != null) {
            list.add(th);
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace() throws IOException {
        printStackTrace(System.err);
    }

    public GlideException(String str, Throwable th) {
        this(str, Collections.singletonList(th));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) throws IOException {
        m6804O0OOoO0OOo(printStream);
    }

    public GlideException(String str, List list) {
        this.detailMessage = str;
        setStackTrace(f8076oOOoooOOoo);
        this.causes = list;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) throws IOException {
        m6804O0OOoO0OOo(printWriter);
    }

    /* renamed from: com.bumptech.glide.load.engine.GlideException$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements Appendable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public boolean f8077O000oO000o = true;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Appendable f8078oOOoooOOoo;

        public oOooOoOooO(Appendable appendable) {
            this.f8078oOOoooOOoo = appendable;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c) throws IOException {
            if (this.f8077O000oO000o) {
                this.f8077O000oO000o = false;
                this.f8078oOOoooOOoo.append("  ");
            }
            this.f8077O000oO000o = c == '\n';
            this.f8078oOOoooOOoo.append(c);
            return this;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final CharSequence m6809oOooOoOooO(CharSequence charSequence) {
            return charSequence == null ? "" : charSequence;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) {
            CharSequence charSequenceM6809oOooOoOooO = m6809oOooOoOooO(charSequence);
            return append(charSequenceM6809oOooOoOooO, 0, charSequenceM6809oOooOoOooO.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i, int i2) throws IOException {
            CharSequence charSequenceM6809oOooOoOooO = m6809oOooOoOooO(charSequence);
            boolean z = false;
            if (this.f8077O000oO000o) {
                this.f8077O000oO000o = false;
                this.f8078oOOoooOOoo.append("  ");
            }
            if (charSequenceM6809oOooOoOooO.length() > 0 && charSequenceM6809oOooOoOooO.charAt(i2 - 1) == '\n') {
                z = true;
            }
            this.f8077O000oO000o = z;
            this.f8078oOOoooOOoo.append(charSequenceM6809oOooOoOooO, i, i2);
            return this;
        }
    }
}
