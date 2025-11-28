package com.thinkup.expressad.foundation.on.o0;

import android.content.Context;
import android.graphics.Bitmap;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.m0.ooo;
import com.thinkup.expressad.foundation.on.o0.o0;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public final class m {
    private static final int m = 1;
    private static final int n = 2;
    private static final String o = "ImageLoader";
    private static final String o0 = "message_key";
    private static final String om = "message_message";
    private static m on = null;
    private static final String oo = "message_bitmap";
    private com.thinkup.expressad.foundation.on.m0.n m0;
    private final LinkedHashMap<String, List<n>> mm = new LinkedHashMap<>();
    private com.thinkup.expressad.foundation.on.o.oo<String, Bitmap> mo = new com.thinkup.expressad.foundation.on.o.n(((int) Runtime.getRuntime().maxMemory()) / 5);

    /* renamed from: com.thinkup.expressad.foundation.on.o0.m$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ String n;
        final /* synthetic */ String o;
        final /* synthetic */ n o0;
        final /* synthetic */ boolean oo = false;

        public AnonymousClass1(String str, String str2, String str3, n nVar) {
            this.o = str;
            this.m = str2;
            this.n = str3;
            this.o0 = nVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            File file = new File(this.o);
            Bitmap bitmapO = m.this.o(this.m);
            if (bitmapO != null && !bitmapO.isRecycled()) {
                m.o(m.this, this.n, bitmapO, this.o0);
                return;
            }
            if (file.length() <= 0) {
                m.o(m.this, this.n, this.m, this.o, false, this.o0);
                return;
            }
            Bitmap bitmapO2 = o.o(this.o);
            if (bitmapO2 == null || bitmapO2.isRecycled()) {
                m.o(m.this, this.n, this.m, this.o, true, this.o0);
            } else {
                m.this.o(this.m, bitmapO2);
                m.o(m.this, this.n, bitmapO2, this.o0);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.foundation.on.o0.m$2 */
    public class AnonymousClass2 implements o0.o {
        final /* synthetic */ String o;

        /* renamed from: com.thinkup.expressad.foundation.on.o0.m$2$1 */
        public class AnonymousClass1 extends com.thinkup.core.common.ooo.m.o0 {
            final /* synthetic */ String m;
            final /* synthetic */ String o;

            public AnonymousClass1(String str, String str2) {
                str = str;
                str = str2;
            }

            @Override // com.thinkup.core.common.ooo.m.o0
            public final void o() {
                synchronized (m.this.mm) {
                    try {
                        Bitmap bitmapO = o.o(str);
                        m.this.o(str, bitmapO);
                        LinkedList linkedList = (LinkedList) m.this.mm.remove(str);
                        if (linkedList != null) {
                            Iterator it = linkedList.iterator();
                            while (it.hasNext()) {
                                n nVar = (n) it.next();
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                m.o(m.this, anonymousClass2.o, bitmapO, nVar);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        /* renamed from: com.thinkup.expressad.foundation.on.o0.m$2$2 */
        public class C05732 extends com.thinkup.core.common.ooo.m.o0 {
            final /* synthetic */ String m;
            final /* synthetic */ String o;

            public C05732(String str, String str2) {
                str = str;
                str = str2;
            }

            @Override // com.thinkup.core.common.ooo.m.o0
            public final void o() {
                synchronized (m.this.mm) {
                    try {
                        LinkedList linkedList = (LinkedList) m.this.mm.remove(str);
                        if (linkedList != null) {
                            Iterator it = linkedList.iterator();
                            while (it.hasNext()) {
                                n nVar = (n) it.next();
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                m mVar = m.this;
                                String str = anonymousClass2.o;
                                o0n.m().m(mVar.new AnonymousClass4(nVar, str, str));
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public AnonymousClass2(String str) {
            this.o = str;
        }

        @Override // com.thinkup.expressad.foundation.on.o0.o0.o
        public final void m(String str, String str2) {
            com.thinkup.core.common.ooo.m.m.o().o(new com.thinkup.core.common.ooo.m.o0() { // from class: com.thinkup.expressad.foundation.on.o0.m.2.2
                final /* synthetic */ String m;
                final /* synthetic */ String o;

                public C05732(String str3, String str22) {
                    str = str3;
                    str = str22;
                }

                @Override // com.thinkup.core.common.ooo.m.o0
                public final void o() {
                    synchronized (m.this.mm) {
                        try {
                            LinkedList linkedList = (LinkedList) m.this.mm.remove(str);
                            if (linkedList != null) {
                                Iterator it = linkedList.iterator();
                                while (it.hasNext()) {
                                    n nVar = (n) it.next();
                                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                    m mVar = m.this;
                                    String str3 = anonymousClass2.o;
                                    o0n.m().m(mVar.new AnonymousClass4(nVar, str, str3));
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        }

        @Override // com.thinkup.expressad.foundation.on.o0.o0.o
        public final void o(String str, String str2) {
            com.thinkup.core.common.ooo.m.m.o().o(new com.thinkup.core.common.ooo.m.o0() { // from class: com.thinkup.expressad.foundation.on.o0.m.2.1
                final /* synthetic */ String m;
                final /* synthetic */ String o;

                public AnonymousClass1(String str22, String str3) {
                    str = str22;
                    str = str3;
                }

                @Override // com.thinkup.core.common.ooo.m.o0
                public final void o() {
                    synchronized (m.this.mm) {
                        try {
                            Bitmap bitmapO = o.o(str);
                            m.this.o(str, bitmapO);
                            LinkedList linkedList = (LinkedList) m.this.mm.remove(str);
                            if (linkedList != null) {
                                Iterator it = linkedList.iterator();
                                while (it.hasNext()) {
                                    n nVar = (n) it.next();
                                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                    m.o(m.this, anonymousClass2.o, bitmapO, nVar);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        }
    }

    /* renamed from: com.thinkup.expressad.foundation.on.o0.m$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ Bitmap m;
        final /* synthetic */ String n;
        final /* synthetic */ n o;

        public AnonymousClass3(n nVar, Bitmap bitmap, String str) {
            this.o = nVar;
            this.m = bitmap;
            this.n = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.o != null) {
                Bitmap bitmap = this.m;
                if (bitmap == null || bitmap.isRecycled()) {
                    this.o.o("bitmap no available", this.n);
                } else {
                    this.o.o(this.m, this.n);
                }
            }
        }
    }

    /* renamed from: com.thinkup.expressad.foundation.on.o0.m$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ String n;
        final /* synthetic */ n o;

        public AnonymousClass4(n nVar, String str, String str2) {
            this.o = nVar;
            this.m = str;
            this.n = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            n nVar = this.o;
            if (nVar != null) {
                nVar.o(this.m, this.n);
            }
        }
    }

    private m(Context context) {
        this.m0 = new com.thinkup.expressad.foundation.on.m0.n(context);
    }

    private void m() {
        this.mo.m();
        LinkedHashMap<String, List<n>> linkedHashMap = this.mm;
        if (linkedHashMap != null) {
            linkedHashMap.clear();
        }
    }

    private Bitmap o0(String str) {
        Bitmap bitmapO;
        if (oom.o(str)) {
            return null;
        }
        String strO = ooo.o(str);
        File file = new File(strO);
        if (o(str) != null) {
            return o(str);
        }
        if (!file.exists() || (bitmapO = o.o(strO)) == null) {
            return null;
        }
        o(str, bitmapO);
        return bitmapO;
    }

    public final void n(String str) {
        try {
            com.thinkup.expressad.foundation.on.o.oo<String, Bitmap> ooVar = this.mo;
            if (ooVar == null || !ooVar.o().contains(str)) {
                return;
            }
            this.mo.o(str);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void o(String str, Bitmap bitmap) {
        if (o(str) != null || bitmap == null) {
            return;
        }
        this.mo.o(str, bitmap);
    }

    public final boolean m(String str) {
        if (oom.o(str)) {
            return false;
        }
        return o(str) != null || new File(ooo.o(str)).exists();
    }

    public final Bitmap o(String str) {
        return this.mo.m(str);
    }

    private void n() {
        com.thinkup.expressad.foundation.on.o.oo<String, Bitmap> ooVar = this.mo;
        if (ooVar != null) {
            ooVar.m();
        }
    }

    public static m o(Context context) {
        if (on == null) {
            on = new m(context);
        }
        return on;
    }

    public static void o() {
        com.thinkup.expressad.foundation.on.o.oo<String, Bitmap> ooVar = on.mo;
        if (ooVar != null) {
            ooVar.m();
        }
    }

    public final void o(String str, n nVar) {
        String strO = ooo.o(str);
        if (oom.o(str) || oom.o(str) || oom.o(strO)) {
            return;
        }
        com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass1(strO, str, str, nVar));
    }

    private void o(String str, String str2, String str3, n nVar) {
        if (oom.o(str) || oom.o(str2) || oom.o(str3)) {
            return;
        }
        com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass1(str3, str2, str, nVar));
    }

    private void o(String str, String str2, String str3, boolean z, n nVar) {
        synchronized (this.mm) {
            try {
                if (!this.mm.containsKey(str2)) {
                    if (nVar != null) {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(nVar);
                        this.mm.put(str2, linkedList);
                    }
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(str);
                    o0 o0Var = new o0(str, str2, str3);
                    o0Var.o(z);
                    o0Var.o(anonymousClass2);
                    this.m0.o(o0Var);
                } else {
                    LinkedList linkedList2 = (LinkedList) this.mm.get(str2);
                    if (linkedList2 != null && nVar != null && !linkedList2.contains(nVar)) {
                        linkedList2.add(nVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private o0 o(String str, String str2, String str3, boolean z) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(str);
        o0 o0Var = new o0(str, str2, str3);
        o0Var.o(z);
        o0Var.o(anonymousClass2);
        return o0Var;
    }

    private void o(String str, Bitmap bitmap, n nVar) {
        o0n.m().m(new AnonymousClass3(nVar, bitmap, str));
    }

    private void o(String str, String str2, n nVar) {
        o0n.m().m(new AnonymousClass4(nVar, str2, str));
    }

    public static /* synthetic */ void o(m mVar, String str, Bitmap bitmap, n nVar) {
        o0n.m().m(mVar.new AnonymousClass3(nVar, bitmap, str));
    }

    public static /* synthetic */ void o(m mVar, String str, String str2, String str3, boolean z, n nVar) {
        synchronized (mVar.mm) {
            try {
                if (!mVar.mm.containsKey(str2)) {
                    if (nVar != null) {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(nVar);
                        mVar.mm.put(str2, linkedList);
                    }
                    AnonymousClass2 anonymousClass2 = mVar.new AnonymousClass2(str);
                    o0 o0Var = new o0(str, str2, str3);
                    o0Var.o(z);
                    o0Var.o(anonymousClass2);
                    mVar.m0.o(o0Var);
                } else {
                    LinkedList linkedList2 = (LinkedList) mVar.mm.get(str2);
                    if (linkedList2 != null && nVar != null && !linkedList2.contains(nVar)) {
                        linkedList2.add(nVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
