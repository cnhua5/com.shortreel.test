package com.thinkup.expressad.foundation.o.o;

import android.content.Context;
import android.content.SharedPreferences;
import com.thinkup.expressad.foundation.m.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class o {
    private static volatile o n = null;
    public static final String o = "o";
    SharedPreferences m;

    private o() {
    }

    private int m(String str, int i) {
        try {
            Context contextOo = m.n().oo();
            if (contextOo == null) {
                return i;
            }
            if (this.m == null) {
                this.m = contextOo.getSharedPreferences(com.thinkup.expressad.foundation.on.o.o0n, 0);
            }
            return this.m.getInt(str, i);
        } catch (Exception e) {
            e.printStackTrace();
            return i;
        }
    }

    private int n(String str) {
        try {
            Context contextOo = m.n().oo();
            if (contextOo == null) {
                return 0;
            }
            if (this.m == null) {
                this.m = contextOo.getSharedPreferences(com.thinkup.expressad.foundation.on.o.o0n, 0);
            }
            return this.m.getInt(str, 0);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static o o() {
        if (n == null) {
            synchronized (o.class) {
                try {
                    if (n == null) {
                        n = new o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return n;
    }

    private Long o0(String str) {
        try {
            Context contextOo = m.n().oo();
            if (contextOo == null) {
                return 0L;
            }
            if (this.m == null) {
                this.m = contextOo.getSharedPreferences(com.thinkup.expressad.foundation.on.o.o0n, 0);
            }
            return Long.valueOf(this.m.getLong(str, 0L));
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    private List<String> m() {
        ArrayList arrayList = new ArrayList();
        Context contextOo = m.n().oo();
        if (contextOo == null) {
            return null;
        }
        if (this.m == null) {
            this.m = contextOo.getSharedPreferences(com.thinkup.expressad.foundation.on.o.o0n, 0);
        }
        Iterator<Map.Entry<String, ?>> it = this.m.getAll().entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getKey());
        }
        return arrayList;
    }

    public final void o(String str, String str2) {
        try {
            Context contextOo = m.n().oo();
            if (contextOo == null) {
                return;
            }
            if (this.m == null) {
                this.m = contextOo.getSharedPreferences(com.thinkup.expressad.foundation.on.o.o0n, 0);
            }
            SharedPreferences.Editor editorEdit = this.m.edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void m(String str) {
        Context contextOo = m.n().oo();
        if (contextOo == null) {
            return;
        }
        if (this.m == null) {
            this.m = contextOo.getSharedPreferences(com.thinkup.expressad.foundation.on.o.o0n, 0);
        }
        this.m.edit().remove(str).apply();
    }

    private void o(String str, int i) {
        try {
            Context contextOo = m.n().oo();
            if (contextOo == null) {
                return;
            }
            if (this.m == null) {
                this.m = contextOo.getSharedPreferences(com.thinkup.expressad.foundation.on.o.o0n, 0);
            }
            SharedPreferences.Editor editorEdit = this.m.edit();
            editorEdit.putInt(str, i);
            editorEdit.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void o(String str, long j) {
        try {
            Context contextOo = m.n().oo();
            if (contextOo == null) {
                return;
            }
            if (this.m == null) {
                this.m = contextOo.getSharedPreferences(com.thinkup.expressad.foundation.on.o.o0n, 0);
            }
            SharedPreferences.Editor editorEdit = this.m.edit();
            editorEdit.putLong(str, j);
            editorEdit.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final String o(String str) {
        try {
            Context contextOo = m.n().oo();
            if (contextOo == null) {
                return null;
            }
            if (this.m == null) {
                this.m = contextOo.getSharedPreferences(com.thinkup.expressad.foundation.on.o.o0n, 0);
            }
            return this.m.getString(str, "");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
