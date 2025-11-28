package com.thinkup.core.common.res.o;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.nn;
import com.thinkup.core.common.res.o.m;
import com.thinkup.core.common.res.o0;
import com.thinkup.core.common.res.oo;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class o {
    private static final String m = "H5TemplateLoader";
    private static volatile o n;
    Context o;
    private final ConcurrentHashMap<String, List<InterfaceC0557o>> o0 = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Long> oo = new ConcurrentHashMap<>();

    public static class m {
        public static final int m = 2;
        public static final int n = 3;
        public static final int o = 1;
        public static final int o0 = 4;
        public static final int om = 6;
        public static final int on = 7;
        public static final int oo = 5;
    }

    /* renamed from: com.thinkup.core.common.res.o.o$o, reason: collision with other inner class name */
    public interface InterfaceC0557o {
        void o(String str, int i, String str2);

        void o(String str, String str2, long j);
    }

    private o(Context context) {
        if (context != null) {
            this.o = context.getApplicationContext();
        } else {
            this.o = o0n.m().on();
        }
    }

    private void m(String str) {
        String strO = o0.o(this.o).o(str);
        if (TextUtils.isEmpty(strO)) {
            o(str, 3, "h5temp html file not exist");
        } else {
            o(str, strO);
        }
    }

    /* renamed from: com.thinkup.core.common.res.o.o$3, reason: invalid class name */
    public class AnonymousClass3 implements m.o {
        final /* synthetic */ oo o;

        public AnonymousClass3(oo ooVar) {
            this.o = ooVar;
        }

        @Override // com.thinkup.core.common.res.o.m.o
        public final void o(oo ooVar) throws NoSuchAlgorithmException {
            String str = ooVar.m0;
            o.this.o(this.o.m0);
        }

        @Override // com.thinkup.core.common.res.o.m.o
        public final void o(oo ooVar, String str) {
            o.this.o(ooVar.m0, 1, str);
        }
    }

    public static o o(Context context) {
        if (n == null) {
            synchronized (o.class) {
                try {
                    if (n == null) {
                        n = new o(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return n;
    }

    private void o(String str, String str2) {
        LinkedList linkedList;
        final String str3;
        final String str4;
        synchronized (this.o0) {
            File file = new File(o0.o(this.o).n(5, nn.o(str)));
            if (file.exists()) {
                file.delete();
            }
            try {
                linkedList = (LinkedList) this.o0.remove(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (linkedList != null) {
                Long l = this.oo.get(str);
                final long jCurrentTimeMillis = l != null ? System.currentTimeMillis() - l.longValue() : 0L;
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    final InterfaceC0557o interfaceC0557o = (InterfaceC0557o) it.next();
                    if (interfaceC0557o != null) {
                        str3 = str;
                        str4 = str2;
                        o0n.m().m(new Runnable() { // from class: com.thinkup.core.common.res.o.o.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (TextUtils.isEmpty(str4)) {
                                    interfaceC0557o.o(str3, 3, "H5Template load fail:h5TemplateFilePath is empty");
                                } else {
                                    interfaceC0557o.o(str3, str4, jCurrentTimeMillis);
                                }
                            }
                        });
                    } else {
                        str3 = str;
                        str4 = str2;
                    }
                    str2 = str4;
                    str = str3;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(String str, int i, String str2) {
        final String str3;
        final int i2;
        final String str4;
        synchronized (this.o0) {
            try {
                String strO = nn.o(str);
                File file = new File(o0.o(this.o).n(5, strO));
                if (file.exists()) {
                    file.delete();
                }
                File file2 = new File(o0.o(this.o).n(6, strO));
                if (file2.exists()) {
                    file2.delete();
                }
                LinkedList linkedList = (LinkedList) this.o0.remove(str);
                if (linkedList != null) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        final InterfaceC0557o interfaceC0557o = (InterfaceC0557o) it.next();
                        if (interfaceC0557o != null) {
                            str3 = str;
                            i2 = i;
                            str4 = str2;
                            o0n.m().m(new Runnable() { // from class: com.thinkup.core.common.res.o.o.2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    interfaceC0557o.o(str3, i2, str4);
                                }
                            });
                        } else {
                            str3 = str;
                            i2 = i;
                            str4 = str2;
                        }
                        str = str3;
                        i = i2;
                        str2 = str4;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(String str, InterfaceC0557o interfaceC0557o) {
        if (TextUtils.isEmpty(str)) {
            interfaceC0557o.o(str, 1, "No url info.");
            return;
        }
        if (!str.endsWith(".zip")) {
            interfaceC0557o.o(str, 1, "Not zip file url");
            return;
        }
        String strO = o0.o(o0n.m().on()).o(str);
        if (!TextUtils.isEmpty(strO)) {
            interfaceC0557o.o(str, strO, 0L);
            return;
        }
        synchronized (this.o0) {
            try {
                if (!this.oo.contains(str)) {
                    this.oo.put(str, Long.valueOf(System.currentTimeMillis()));
                }
                if (!this.o0.containsKey(str)) {
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(interfaceC0557o);
                    this.o0.put(str, linkedList);
                    if (o0.o(o0n.m().on()).m(5, nn.o(str))) {
                        o(str);
                    } else {
                        oo ooVar = new oo(5, str);
                        com.thinkup.core.common.res.o.m mVar = new com.thinkup.core.common.res.o.m(ooVar);
                        mVar.m = new AnonymousClass3(ooVar);
                        mVar.o0();
                    }
                    return;
                }
                LinkedList linkedList2 = (LinkedList) this.o0.get(str);
                if (linkedList2 != null && !linkedList2.contains(interfaceC0557o)) {
                    linkedList2.add(interfaceC0557o);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o(oo ooVar) {
        com.thinkup.core.common.res.o.m mVar = new com.thinkup.core.common.res.o.m(ooVar);
        mVar.m = new AnonymousClass3(ooVar);
        mVar.o0();
    }

    private void o() {
        try {
            ConcurrentHashMap<String, List<InterfaceC0557o>> concurrentHashMap = this.o0;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(String str) throws NoSuchAlgorithmException {
        String strO = nn.o(str);
        String strN = o0.o(this.o).n(5, strO);
        String strN2 = o0.o(this.o).n(6, strO);
        File file = new File(strN2);
        if (file.exists()) {
            file.delete();
        }
        new com.thinkup.core.common.ooo.o();
        if (com.thinkup.core.common.ooo.o.o(strN, strN2) == 0) {
            m(str);
        } else {
            o(str, 2, "H5temp url unzip fail");
        }
    }
}
