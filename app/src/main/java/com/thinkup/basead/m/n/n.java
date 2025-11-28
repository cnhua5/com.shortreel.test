package com.thinkup.basead.m.n;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import com.thinkup.basead.m.n.oo;
import com.thinkup.basead.mraid.MraidWebView;
import com.thinkup.basead.mraid.mo;
import com.thinkup.basead.webtemplet.WTWebView;
import com.thinkup.basead.webtemplet.n0;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.o00;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.nn;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.o.o;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes7.dex */
public class n implements oo.o {
    public static final String o = "n";
    ooo m;
    private int m0;
    private List<String> mm;
    private m mn;
    private String mo;
    oon n;
    private com.thinkup.basead.m.o.oo<Void, com.thinkup.basead.o0.om> n0;
    private volatile boolean no;
    oom o0;
    private String om;
    private boolean on;
    com.thinkup.core.common.o0n.m oo = new com.thinkup.core.common.o0n.m() { // from class: com.thinkup.basead.m.n.n.1
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            n.this.o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.o0, com.thinkup.basead.o0.on.oom));
        }
    };
    private boolean nm = false;
    private boolean nn = false;
    private boolean o00 = false;

    /* renamed from: com.thinkup.basead.m.n.n$1 */
    public class AnonymousClass1 implements com.thinkup.core.common.o0n.m {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            n.this.o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.o0, com.thinkup.basead.o0.on.oom));
        }
    }

    /* renamed from: com.thinkup.basead.m.n.n$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() throws IOException {
            String strOn0 = n.this.m.on0();
            com.thinkup.core.common.oo0.m.o();
            String strO = com.thinkup.core.common.oo0.m.o(n.this.o0);
            com.thinkup.core.common.oo0.m.o().o(strO).o0 = System.currentTimeMillis();
            n.o(n.this, strOn0);
            com.thinkup.core.common.oo0.m.o().o(strO).oo = System.currentTimeMillis();
            n.this.m.nom();
            n.this.m.non();
            com.thinkup.core.common.oo0.m.o().o(strO).o();
            n.this.o(3);
        }
    }

    /* renamed from: com.thinkup.basead.m.n.n$3 */
    public class AnonymousClass3 implements Runnable {

        /* renamed from: com.thinkup.basead.m.n.n$3$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ ExecutorService o;

            public AnonymousClass1(ExecutorService executorService) {
                executorService = executorService;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    String strN = com.thinkup.core.common.res.o0.o(o0n.m().on()).n(4, nn.o(n.this.m.onn()));
                    if (new File(strN).exists()) {
                        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                        String str = n.o;
                        mediaMetadataRetriever.setDataSource(strN);
                        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                        String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
                        mediaMetadataRetriever.release();
                        n.this.m.mn(Integer.parseInt(strExtractMetadata));
                        n.this.m.n0(Integer.parseInt(strExtractMetadata2));
                        n.this.m.o(Long.parseLong(strExtractMetadata3));
                        com.thinkup.core.common.oo0.m.o();
                        String strO = com.thinkup.core.common.oo0.m.o(n.this.o0);
                        com.thinkup.core.common.oo0.m.o().o(strO).on = System.currentTimeMillis();
                        com.thinkup.core.common.oo0.m.o().o(strO).m();
                    } else {
                        String str2 = n.o;
                    }
                    synchronized (executorService) {
                        executorService.notifyAll();
                    }
                } catch (Throwable unused) {
                    n.this.o(4);
                }
            }
        }

        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2);
            executorServiceNewFixedThreadPool.submit(new Runnable() { // from class: com.thinkup.basead.m.n.n.3.1
                final /* synthetic */ ExecutorService o;

                public AnonymousClass1(ExecutorService executorServiceNewFixedThreadPool2) {
                    executorService = executorServiceNewFixedThreadPool2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        String strN = com.thinkup.core.common.res.o0.o(o0n.m().on()).n(4, nn.o(n.this.m.onn()));
                        if (new File(strN).exists()) {
                            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                            String str = n.o;
                            mediaMetadataRetriever.setDataSource(strN);
                            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                            String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                            String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
                            mediaMetadataRetriever.release();
                            n.this.m.mn(Integer.parseInt(strExtractMetadata));
                            n.this.m.n0(Integer.parseInt(strExtractMetadata2));
                            n.this.m.o(Long.parseLong(strExtractMetadata3));
                            com.thinkup.core.common.oo0.m.o();
                            String strO = com.thinkup.core.common.oo0.m.o(n.this.o0);
                            com.thinkup.core.common.oo0.m.o().o(strO).on = System.currentTimeMillis();
                            com.thinkup.core.common.oo0.m.o().o(strO).m();
                        } else {
                            String str2 = n.o;
                        }
                        synchronized (executorService) {
                            executorService.notifyAll();
                        }
                    } catch (Throwable unused) {
                        n.this.o(4);
                    }
                }
            });
            try {
                synchronized (executorServiceNewFixedThreadPool2) {
                    executorServiceNewFixedThreadPool2.wait(2000L);
                }
                executorServiceNewFixedThreadPool2.shutdownNow();
                String str = n.o;
                n.this.o(4);
            } catch (Throwable unused) {
                n.this.o(4);
            }
        }
    }

    /* renamed from: com.thinkup.basead.m.n.n$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ String o;

        /* renamed from: com.thinkup.basead.m.n.n$4$1 */
        public class AnonymousClass1 implements mo.o {
            public AnonymousClass1() {
            }

            @Override // com.thinkup.basead.mraid.mo.o
            public final void o() {
                n.this.o(2);
            }

            @Override // com.thinkup.basead.mraid.mo.o
            public final void o(com.thinkup.basead.o0.om omVar) {
                n.this.o(omVar);
            }
        }

        public AnonymousClass4(String str, String str2) {
            this.o = str;
            this.m = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                String str = this.o;
                String str2 = this.m;
                MraidWebView mraidWebView = new MraidWebView(o0n.m().on());
                AnonymousClass1 anonymousClass1 = new mo.o() { // from class: com.thinkup.basead.m.n.n.4.1
                    public AnonymousClass1() {
                    }

                    @Override // com.thinkup.basead.mraid.mo.o
                    public final void o() {
                        n.this.o(2);
                    }

                    @Override // com.thinkup.basead.mraid.mo.o
                    public final void o(com.thinkup.basead.o0.om omVar) {
                        n.this.o(omVar);
                    }
                };
                n nVar = n.this;
                mo.o(str, str2, mraidWebView, anonymousClass1, nVar.m, nVar.o0, 5, false);
            } catch (Throwable th) {
                n.this.o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mom, com.thinkup.basead.o0.on.mnn + th.getMessage()));
            }
        }
    }

    /* renamed from: com.thinkup.basead.m.n.n$5 */
    public class AnonymousClass5 implements m.o {
        public AnonymousClass5() {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
            String str3 = n.o;
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, Bitmap bitmap) {
        }
    }

    /* renamed from: com.thinkup.basead.m.n.n$6 */
    public class AnonymousClass6 implements o.InterfaceC0557o {
        final /* synthetic */ long m;
        final /* synthetic */ boolean n;
        final /* synthetic */ long o;
        private volatile boolean oo = false;
        private com.thinkup.core.common.o0n.m om = new com.thinkup.core.common.o0n.m() { // from class: com.thinkup.basead.m.n.n.6.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass6.this.o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.non, "h5 template load timeout"), 7, "h5 template load timeout", 0L);
            }
        };

        /* renamed from: com.thinkup.basead.m.n.n$6$1 */
        public class AnonymousClass1 implements com.thinkup.core.common.o0n.m {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass6.this.o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.non, "h5 template load timeout"), 7, "h5 template load timeout", 0L);
            }
        }

        /* renamed from: com.thinkup.basead.m.n.n$6$2 */
        public class AnonymousClass2 implements Runnable {
            final /* synthetic */ String m;
            final /* synthetic */ long n;
            final /* synthetic */ String o;

            /* renamed from: com.thinkup.basead.m.n.n$6$2$1 */
            public class AnonymousClass1 implements n0.o {
                public AnonymousClass1() {
                }

                @Override // com.thinkup.basead.webtemplet.n0.o
                public final void o() {
                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                    AnonymousClass6.this.o(true, str, j);
                }

                @Override // com.thinkup.basead.webtemplet.n0.o
                public final void o(com.thinkup.basead.o0.om omVar) {
                    AnonymousClass6.this.o(omVar, TextUtils.equals(omVar.o(), com.thinkup.basead.o0.on.ooo) ? 5 : 4, omVar.n(), j);
                }
            }

            public AnonymousClass2(String str, String str2, long j) {
                str = str;
                str = str2;
                j = j;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    WTWebView wTWebView = new WTWebView(o0n.m().on());
                    try {
                        int i = n.this.o0.mm;
                        Object oVar = (i == 1 || i == 3) ? new com.thinkup.basead.webtemplet.adformat.intestitial.o() : i != 4 ? null : new com.thinkup.basead.webtemplet.adformat.splash.o();
                        String str = str;
                        String string = new File(str).toURI().toString();
                        AnonymousClass1 anonymousClass1 = new n0.o() { // from class: com.thinkup.basead.m.n.n.6.2.1
                            public AnonymousClass1() {
                            }

                            @Override // com.thinkup.basead.webtemplet.n0.o
                            public final void o() {
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                AnonymousClass6.this.o(true, str, j);
                            }

                            @Override // com.thinkup.basead.webtemplet.n0.o
                            public final void o(com.thinkup.basead.o0.om omVar) {
                                AnonymousClass6.this.o(omVar, TextUtils.equals(omVar.o(), com.thinkup.basead.o0.on.ooo) ? 5 : 4, omVar.n(), j);
                            }
                        };
                        n nVar = n.this;
                        n0.o(str, string, wTWebView, anonymousClass1, nVar.m, nVar.o0, 1, oVar);
                    } catch (Throwable th) {
                        AnonymousClass6.this.o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mom, com.thinkup.basead.o0.on.nom + th.getMessage()), 6, com.thinkup.basead.o0.on.mnn + th.getMessage(), 0L);
                    }
                } catch (Throwable th2) {
                    AnonymousClass6.this.o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mom, com.thinkup.basead.o0.on.nom + th2.getMessage()), 6, com.thinkup.basead.o0.on.mnn + th2.getMessage(), 0L);
                }
            }
        }

        public AnonymousClass6(long j, long j2, boolean z) {
            this.o = j;
            this.m = j2;
            this.n = z;
            com.thinkup.core.common.o0n.o0.o().o(this.om, j, false);
        }

        private void m() {
            com.thinkup.core.common.o0n.o0.o().m(this.om);
        }

        private void o() {
            com.thinkup.core.common.o0n.o0.o().o(this.om, this.o, false);
        }

        @Override // com.thinkup.core.common.res.o.o.InterfaceC0557o
        public final void o(String str, String str2, long j) {
            if (TextUtils.isEmpty(str) || !TextUtils.equals(n.this.m.o00m(), str)) {
                return;
            }
            if (n.this.n.m0oo() == 1) {
                o0n.m().m(new Runnable() { // from class: com.thinkup.basead.m.n.n.6.2
                    final /* synthetic */ String m;
                    final /* synthetic */ long n;
                    final /* synthetic */ String o;

                    /* renamed from: com.thinkup.basead.m.n.n$6$2$1 */
                    public class AnonymousClass1 implements n0.o {
                        public AnonymousClass1() {
                        }

                        @Override // com.thinkup.basead.webtemplet.n0.o
                        public final void o() {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            AnonymousClass6.this.o(true, str, j);
                        }

                        @Override // com.thinkup.basead.webtemplet.n0.o
                        public final void o(com.thinkup.basead.o0.om omVar) {
                            AnonymousClass6.this.o(omVar, TextUtils.equals(omVar.o(), com.thinkup.basead.o0.on.ooo) ? 5 : 4, omVar.n(), j);
                        }
                    }

                    public AnonymousClass2(String str3, String str22, long j2) {
                        str = str3;
                        str = str22;
                        j = j2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            WTWebView wTWebView = new WTWebView(o0n.m().on());
                            try {
                                int i = n.this.o0.mm;
                                Object oVar = (i == 1 || i == 3) ? new com.thinkup.basead.webtemplet.adformat.intestitial.o() : i != 4 ? null : new com.thinkup.basead.webtemplet.adformat.splash.o();
                                String str3 = str;
                                String string = new File(str).toURI().toString();
                                AnonymousClass1 anonymousClass1 = new n0.o() { // from class: com.thinkup.basead.m.n.n.6.2.1
                                    public AnonymousClass1() {
                                    }

                                    @Override // com.thinkup.basead.webtemplet.n0.o
                                    public final void o() {
                                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                        AnonymousClass6.this.o(true, str, j);
                                    }

                                    @Override // com.thinkup.basead.webtemplet.n0.o
                                    public final void o(com.thinkup.basead.o0.om omVar) {
                                        AnonymousClass6.this.o(omVar, TextUtils.equals(omVar.o(), com.thinkup.basead.o0.on.ooo) ? 5 : 4, omVar.n(), j);
                                    }
                                };
                                n nVar = n.this;
                                n0.o(str3, string, wTWebView, anonymousClass1, nVar.m, nVar.o0, 1, oVar);
                            } catch (Throwable th) {
                                AnonymousClass6.this.o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mom, com.thinkup.basead.o0.on.nom + th.getMessage()), 6, com.thinkup.basead.o0.on.mnn + th.getMessage(), 0L);
                            }
                        } catch (Throwable th2) {
                            AnonymousClass6.this.o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mom, com.thinkup.basead.o0.on.nom + th2.getMessage()), 6, com.thinkup.basead.o0.on.mnn + th2.getMessage(), 0L);
                        }
                    }
                });
            } else {
                o(false, (String) null, j2);
            }
        }

        @Override // com.thinkup.core.common.res.o.o.InterfaceC0557o
        public final void o(String str, int i, String str2) {
            if (TextUtils.equals(n.this.m.o00m(), str)) {
                o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.non, com.thinkup.basead.o0.on.non.concat(String.valueOf(str2))), i, str2, 0L);
            }
        }

        public void o(boolean z, String str, long j) {
            if (this.oo && z && !TextUtils.isEmpty(str)) {
                o0.oo(str);
            }
            o(true, (com.thinkup.basead.o0.om) null, 0, "", j);
        }

        public void o(com.thinkup.basead.o0.om omVar, int i, String str, long j) {
            o(false, omVar, i, str, j);
        }

        private void o(boolean z, com.thinkup.basead.o0.om omVar, int i, String str, long j) {
            if (this.oo) {
                return;
            }
            this.oo = true;
            m();
            if (!z) {
                n nVar = n.this;
                com.thinkup.core.common.oo0.oo.o(nVar.m, nVar.o0, false, System.currentTimeMillis() - this.m, i, str, 0L);
                if (this.n) {
                    n.this.o(5);
                    return;
                } else {
                    n.this.o(omVar);
                    return;
                }
            }
            n nVar2 = n.this;
            com.thinkup.core.common.oo0.oo.o(nVar2.m, nVar2.o0, System.currentTimeMillis() - this.m, j);
            n.this.o(5);
        }
    }

    public interface m {
        void o();

        void o(com.thinkup.basead.o0.om omVar);
    }

    /* renamed from: com.thinkup.basead.m.n.n$n */
    public static final class C0488n {
        static final int m = 2;
        static final int n = 3;
        static final int o = 1;
        static final int o0 = 4;
        static final int oo = 5;

        private C0488n() {
        }
    }

    public class o implements com.thinkup.basead.m.o.o0<Void, com.thinkup.basead.o0.om> {
        private o() {
        }

        private void m() {
            if (n.this.mn != null) {
                String unused = n.this.mo;
                n.this.mn.o();
            }
            n.n(n.this);
        }

        @Override // com.thinkup.basead.m.o.o0
        public final /* synthetic */ void o(com.thinkup.basead.o0.om omVar) {
            com.thinkup.basead.o0.om omVar2 = omVar;
            if (n.this.mn != null) {
                String unused = n.this.mo;
                n.this.mn.o(omVar2);
            }
            n.n(n.this);
        }

        public /* synthetic */ o(n nVar, byte b) {
            this();
        }

        /* renamed from: o */
        private void o2(com.thinkup.basead.o0.om omVar) {
            if (n.this.mn != null) {
                String unused = n.this.mo;
                n.this.mn.o(omVar);
            }
            n.n(n.this);
        }

        @Override // com.thinkup.basead.m.o.o0
        public final /* synthetic */ void o() {
            if (n.this.mn != null) {
                String unused = n.this.mo;
                n.this.mn.o();
            }
            n.n(n.this);
        }
    }

    public n(String str, boolean z, ooo oooVar, oom oomVar) {
        this.om = str;
        this.on = z;
        this.m = oooVar;
        this.o0 = oomVar;
        oon oonVar = oomVar.nn;
        this.n = oonVar;
        this.m0 = oonVar.oon();
        com.thinkup.basead.m.n.m mVar = new com.thinkup.basead.m.n.m();
        this.n0 = mVar;
        mVar.o((com.thinkup.basead.m.o.o0) new o(this, (byte) 0));
    }

    private void m0() {
        com.thinkup.core.common.o0n.o0.o().o(this.oo, this.m0, false);
    }

    private void mm() {
        String strO00m = this.m.o00m();
        if (TextUtils.isEmpty(strO00m)) {
            o(5);
            return;
        }
        com.thinkup.core.common.res.o.o.o(o0n.m().on()).o(strO00m, new AnonymousClass6(this.n.m0n0(), System.currentTimeMillis(), this.n.m0om() == 1));
    }

    private void mo() {
        int iMin;
        oom oomVar = this.o0;
        if (oomVar != null && oomVar.nn != null) {
            Context contextOn = o0n.m().on();
            try {
                iMin = Math.min(contextOn.getResources().getDisplayMetrics().widthPixels, contextOn.getResources().getDisplayMetrics().heightPixels) / 2;
            } catch (Throwable unused) {
                iMin = 0;
            }
            if (String.valueOf(this.o0.mm).equals("1") && !this.m.mom() && this.o0.nn.o00m() != 1) {
                com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(contextOn).m(o0n.m().o00());
                int iO00n = this.o0.nn.o00n();
                List<String> listO00 = iO00n != 2 ? iO00n != 3 ? iO00n != 5 ? null : mVarM.o00() : mVarM.o0o() : mVarM.nn();
                if (listO00 != null && listO00.size() > 0) {
                    for (String str : listO00) {
                        if (!TextUtils.isEmpty(str) && !o0.m(str, 3)) {
                            com.thinkup.core.common.res.m.o(contextOn).o(new com.thinkup.core.common.res.oo(3, str), iMin, iMin, null);
                        }
                    }
                }
            }
            if (this.o0.nn.mnn() == 1 && !TextUtils.isEmpty(this.o0.nn.om())) {
                com.thinkup.core.common.res.m.o(contextOn).o(new com.thinkup.core.common.res.oo(3, this.o0.nn.om()), iMin, iMin, null);
            }
            if (this.o0.nn.oono() == 4 && !TextUtils.isEmpty(this.o0.nn.omm0()) && !com.thinkup.core.common.res.o0.o(contextOn).m(3, nn.o(this.o0.nn.omm0()))) {
                this.o0.nn.omm0();
                new com.thinkup.basead.m.n.o(this.o0.nn.omm0()).o0();
            }
        }
        List<String> listOo = this.m.oo((ooo) this.n);
        if (listOo.isEmpty()) {
            return;
        }
        for (String str2 : listOo) {
            if (!TextUtils.isEmpty(str2)) {
                o0.m(str2, 3);
                if (!o0.m(str2, 3)) {
                    com.thinkup.core.common.res.m.o(o0n.m().on()).o(new com.thinkup.core.common.res.oo(3, str2), new m.o() { // from class: com.thinkup.basead.m.n.n.5
                        public AnonymousClass5() {
                        }

                        @Override // com.thinkup.core.common.res.m.o
                        public final void onFail(String str3, String str22) {
                            String str32 = n.o;
                        }

                        @Override // com.thinkup.core.common.res.m.o
                        public final void onSuccess(String str3, Bitmap bitmap) {
                        }
                    });
                }
            }
        }
    }

    private boolean n() {
        oom oomVar = this.o0;
        if (!oomVar.o0o || !String.valueOf(oomVar.mm).equals("0")) {
            return false;
        }
        ooo oooVar = this.m;
        return (((oooVar instanceof o00) && !TextUtils.isEmpty(((o00) oooVar).o0())) || this.o0.o00 || TextUtils.isEmpty(this.m.on0())) ? false : true;
    }

    private void o0() {
        if (this.m.nom() <= 0 && this.m.non() <= 0) {
            com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.basead.m.n.n.2
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    String strOn0 = n.this.m.on0();
                    com.thinkup.core.common.oo0.m.o();
                    String strO = com.thinkup.core.common.oo0.m.o(n.this.o0);
                    com.thinkup.core.common.oo0.m.o().o(strO).o0 = System.currentTimeMillis();
                    n.o(n.this, strOn0);
                    com.thinkup.core.common.oo0.m.o().o(strO).oo = System.currentTimeMillis();
                    n.this.m.nom();
                    n.this.m.non();
                    com.thinkup.core.common.oo0.m.o().o(strO).o();
                    n.this.o(3);
                }
            }, 4);
            return;
        }
        this.m.nom();
        this.m.non();
        o(3);
    }

    private void om() {
        if (!o0.o(this.m, this.n)) {
            o(4);
            return;
        }
        if (this.m.n00() > 0 && this.m.n0o() > 0) {
            this.m.n00();
            this.m.n0o();
            o(4);
        } else {
            com.thinkup.core.common.oo0.m.o();
            String strO = com.thinkup.core.common.oo0.m.o(this.o0);
            com.thinkup.core.common.oo0.m.o().o(strO).om = System.currentTimeMillis();
            com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.basead.m.n.n.3

                /* renamed from: com.thinkup.basead.m.n.n$3$1 */
                public class AnonymousClass1 implements Runnable {
                    final /* synthetic */ ExecutorService o;

                    public AnonymousClass1(ExecutorService executorServiceNewFixedThreadPool2) {
                        executorService = executorServiceNewFixedThreadPool2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            String strN = com.thinkup.core.common.res.o0.o(o0n.m().on()).n(4, nn.o(n.this.m.onn()));
                            if (new File(strN).exists()) {
                                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                                String str = n.o;
                                mediaMetadataRetriever.setDataSource(strN);
                                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                                String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
                                mediaMetadataRetriever.release();
                                n.this.m.mn(Integer.parseInt(strExtractMetadata));
                                n.this.m.n0(Integer.parseInt(strExtractMetadata2));
                                n.this.m.o(Long.parseLong(strExtractMetadata3));
                                com.thinkup.core.common.oo0.m.o();
                                String strO = com.thinkup.core.common.oo0.m.o(n.this.o0);
                                com.thinkup.core.common.oo0.m.o().o(strO).on = System.currentTimeMillis();
                                com.thinkup.core.common.oo0.m.o().o(strO).m();
                            } else {
                                String str2 = n.o;
                            }
                            synchronized (executorService) {
                                executorService.notifyAll();
                            }
                        } catch (Throwable unused) {
                            n.this.o(4);
                        }
                    }
                }

                public AnonymousClass3() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ExecutorService executorServiceNewFixedThreadPool2 = Executors.newFixedThreadPool(2);
                    executorServiceNewFixedThreadPool2.submit(new Runnable() { // from class: com.thinkup.basead.m.n.n.3.1
                        final /* synthetic */ ExecutorService o;

                        public AnonymousClass1(ExecutorService executorServiceNewFixedThreadPool22) {
                            executorService = executorServiceNewFixedThreadPool22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                String strN = com.thinkup.core.common.res.o0.o(o0n.m().on()).n(4, nn.o(n.this.m.onn()));
                                if (new File(strN).exists()) {
                                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                                    String str = n.o;
                                    mediaMetadataRetriever.setDataSource(strN);
                                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                                    String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                                    String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
                                    mediaMetadataRetriever.release();
                                    n.this.m.mn(Integer.parseInt(strExtractMetadata));
                                    n.this.m.n0(Integer.parseInt(strExtractMetadata2));
                                    n.this.m.o(Long.parseLong(strExtractMetadata3));
                                    com.thinkup.core.common.oo0.m.o();
                                    String strO2 = com.thinkup.core.common.oo0.m.o(n.this.o0);
                                    com.thinkup.core.common.oo0.m.o().o(strO2).on = System.currentTimeMillis();
                                    com.thinkup.core.common.oo0.m.o().o(strO2).m();
                                } else {
                                    String str2 = n.o;
                                }
                                synchronized (executorService) {
                                    executorService.notifyAll();
                                }
                            } catch (Throwable unused) {
                                n.this.o(4);
                            }
                        }
                    });
                    try {
                        synchronized (executorServiceNewFixedThreadPool22) {
                            executorServiceNewFixedThreadPool22.wait(2000L);
                        }
                        executorServiceNewFixedThreadPool22.shutdownNow();
                        String str = n.o;
                        n.this.o(4);
                    } catch (Throwable unused) {
                        n.this.o(4);
                    }
                }
            }, 2);
        }
    }

    private void on() {
        oo.o().m(this);
        com.thinkup.core.common.o0n.o0.o().m(this.oo);
    }

    private boolean oo() {
        if (!this.m.mom() || !String.valueOf(this.o0.mm).equals("0")) {
            return false;
        }
        ooo oooVar = this.m;
        if (((oooVar instanceof o00) && !TextUtils.isEmpty(((o00) oooVar).o0())) || this.o0.o00) {
            return false;
        }
        o0.o(this.m, this.n);
        return true;
    }

    private void m() {
        List<String> listM = this.m.m(this.n);
        listM.size();
        if (listM.size() > 0) {
            for (int i = 0; i < listM.size(); i++) {
                String str = listM.get(i);
                if (!o0.om(str)) {
                    new om(this.om, this.on, this.m, str).o0();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(com.thinkup.basead.m.n.n.m r13) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.m.n.n.o(com.thinkup.basead.m.n.n$m):void");
    }

    public static /* synthetic */ void n(n nVar) {
        oo.o().m(nVar);
        com.thinkup.core.common.o0n.o0.o().m(nVar.oo);
    }

    private void o() {
        List<String> listO = this.m.o((ooo) this.n);
        if (listO == null) {
            o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.no, "Incomplete resource allocation! MissResource: ".concat(String.valueOf(this.m.o()))));
            return;
        }
        int size = listO.size();
        if (size == 0) {
            m();
            o(1);
            return;
        }
        this.mm = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = listO.get(i);
            if (!TextUtils.isEmpty(str)) {
                if (this.m.m0n(str)) {
                    if (!o0.o(this.m, this.n) && !this.mm.contains(str)) {
                        this.n.noo();
                        this.mm.add(str);
                    }
                } else if (!o0.om(str) && !this.mm.contains(str)) {
                    this.mm.add(str);
                }
            }
        }
        if (com.thinkup.basead.m.oo.n(this.m, this.o0) && this.m.mom() && o0.o(this.m, this.n) && !TextUtils.isEmpty(this.m.on0())) {
            this.mm.remove(this.m.on0());
        }
        int size2 = this.mm.size();
        if (size2 == 0) {
            m();
            o(1);
            return;
        }
        synchronized (this) {
            try {
                oo.o().o(this);
                ArrayList arrayList = new ArrayList(this.mm);
                for (int i2 = 0; i2 < size2; i2++) {
                    String str2 = (String) arrayList.get(i2);
                    boolean zM0n = this.m.m0n(str2);
                    int iNoo = this.n.noo();
                    if (zM0n) {
                        if (o0.o(this.m, this.n)) {
                            oo.o().o(str2, iNoo);
                        } else {
                            new on(this.om, this.m, this.n, this.o0).o();
                        }
                    } else if (!o0.o(str2)) {
                        if (o0.om(str2)) {
                            o0.o(str2, 100);
                            oo.o().o(str2, 100);
                        } else {
                            o0.o(str2, 0);
                            new om(this.om, this.on, this.m, str2).o0();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m();
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(java.lang.String r6) throws java.io.IOException {
        /*
            r5 = this;
            r0 = 0
            r1 = 0
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> L3c
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L3c
            java.net.URLConnection r6 = r2.openConnection()     // Catch: java.lang.Throwable -> L3c
            r2 = 2000(0x7d0, float:2.803E-42)
            r6.setConnectTimeout(r2)     // Catch: java.lang.Throwable -> L3c
            r2 = 5000(0x1388, float:7.006E-42)
            r6.setReadTimeout(r2)     // Catch: java.lang.Throwable -> L3c
            java.io.InputStream r6 = r6.getInputStream()     // Catch: java.lang.Throwable -> L3c
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Throwable -> L38
            r2.<init>()     // Catch: java.lang.Throwable -> L38
            r3 = 1
            r2.inJustDecodeBounds = r3     // Catch: java.lang.Throwable -> L38
            android.graphics.BitmapFactory.decodeStream(r6, r1, r2)     // Catch: java.lang.Throwable -> L38
            int r1 = r2.outWidth     // Catch: java.lang.Throwable -> L38
            int r2 = r2.outHeight     // Catch: java.lang.Throwable -> L33
            if (r6 == 0) goto L50
            r6.close()     // Catch: java.io.IOException -> L2e
            goto L50
        L2e:
            r6 = move-exception
            r6.printStackTrace()
            goto L50
        L33:
            r2 = move-exception
            r4 = r1
            r1 = r6
            r6 = r4
            goto L3e
        L38:
            r2 = move-exception
            r1 = r6
        L3a:
            r6 = r0
            goto L3e
        L3c:
            r2 = move-exception
            goto L3a
        L3e:
            r2.getMessage()     // Catch: java.lang.Throwable -> L62
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L62
            if (r1 == 0) goto L4e
            r1.close()     // Catch: java.io.IOException -> L4a
            goto L4e
        L4a:
            r1 = move-exception
            r1.printStackTrace()
        L4e:
            r1 = r6
            r2 = r0
        L50:
            if (r1 >= 0) goto L53
            r1 = r0
        L53:
            if (r2 >= 0) goto L56
            goto L57
        L56:
            r0 = r2
        L57:
            com.thinkup.core.common.on.ooo r6 = r5.m
            r6.nm(r1)
            com.thinkup.core.common.on.ooo r6 = r5.m
            r6.nn(r0)
            return
        L62:
            r6 = move-exception
            if (r1 == 0) goto L6d
            r1.close()     // Catch: java.io.IOException -> L69
            goto L6d
        L69:
            r0 = move-exception
            r0.printStackTrace()
        L6d:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.m.n.n.o(java.lang.String):void");
    }

    private void o(boolean z) {
        String strO = mo.o(this.o0, this.m);
        if (TextUtils.isEmpty(strO)) {
            o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mom, com.thinkup.basead.o0.on.mn0));
        } else if (!z) {
            o(2);
        } else {
            o0n.m().m(new AnonymousClass4(o0.m(this.o0, this.m), strO));
        }
    }

    @Override // com.thinkup.basead.m.n.oo.o
    public final void o(String str, int i) {
        this.mm.size();
        synchronized (this) {
            try {
                o0.o(str, i);
                List<String> list = this.mm;
                if (list != null && list.contains(str) && (!this.m.m0n(str) || this.n.noo() <= i)) {
                    this.mm.remove(str);
                    if (this.m.m0n(str)) {
                        m0.o(this.m, this.n);
                    }
                    if (this.mm.isEmpty()) {
                        o(1);
                        return;
                    }
                    if (com.thinkup.basead.m.oo.n(this.m, this.o0)) {
                        String strOn0 = this.m.on0();
                        if (TextUtils.equals(String.valueOf(this.o0.nn.onm()), "2")) {
                            strOn0 = this.m.o0((ooo) this.n);
                        }
                        if (this.m.m0n(str) && !TextUtils.isEmpty(strOn0)) {
                            this.mm.remove(strOn0);
                            if (this.mm.isEmpty()) {
                                o(1);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x00a8 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:76:0x000a, B:78:0x0011, B:81:0x0018, B:83:0x0021, B:85:0x002b, B:86:0x0036, B:87:0x0046, B:89:0x004b, B:97:0x0066, B:99:0x0080, B:100:0x0088, B:102:0x0090, B:104:0x0096, B:107:0x009d, B:108:0x00a0, B:110:0x00a2, B:112:0x00a8, B:113:0x00ab, B:115:0x00ad, B:117:0x00b5, B:119:0x00bd, B:120:0x00c0, B:122:0x00c2, B:124:0x00c6, B:126:0x00d2, B:128:0x00e0, B:129:0x00e3, B:92:0x0054, B:133:0x00ed, B:95:0x005e, B:131:0x00e5, B:134:0x00f1, B:136:0x00f9), top: B:141:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00ad A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:76:0x000a, B:78:0x0011, B:81:0x0018, B:83:0x0021, B:85:0x002b, B:86:0x0036, B:87:0x0046, B:89:0x004b, B:97:0x0066, B:99:0x0080, B:100:0x0088, B:102:0x0090, B:104:0x0096, B:107:0x009d, B:108:0x00a0, B:110:0x00a2, B:112:0x00a8, B:113:0x00ab, B:115:0x00ad, B:117:0x00b5, B:119:0x00bd, B:120:0x00c0, B:122:0x00c2, B:124:0x00c6, B:126:0x00d2, B:128:0x00e0, B:129:0x00e3, B:92:0x0054, B:133:0x00ed, B:95:0x005e, B:131:0x00e5, B:134:0x00f1, B:136:0x00f9), top: B:141:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0080 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:76:0x000a, B:78:0x0011, B:81:0x0018, B:83:0x0021, B:85:0x002b, B:86:0x0036, B:87:0x0046, B:89:0x004b, B:97:0x0066, B:99:0x0080, B:100:0x0088, B:102:0x0090, B:104:0x0096, B:107:0x009d, B:108:0x00a0, B:110:0x00a2, B:112:0x00a8, B:113:0x00ab, B:115:0x00ad, B:117:0x00b5, B:119:0x00bd, B:120:0x00c0, B:122:0x00c2, B:124:0x00c6, B:126:0x00d2, B:128:0x00e0, B:129:0x00e3, B:92:0x0054, B:133:0x00ed, B:95:0x005e, B:131:0x00e5, B:134:0x00f1, B:136:0x00f9), top: B:141:0x000a }] */
    @Override // com.thinkup.basead.m.n.oo.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(java.lang.String r5, com.thinkup.basead.o0.om r6) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.m.n.n.o(java.lang.String, com.thinkup.basead.o0.om):void");
    }

    public void o(int i) {
        boolean z = this.nn;
        if (i == 1 && !this.nm) {
            this.nm = true;
            if (z) {
                o0();
            }
            if (this.o00) {
                om();
            }
        }
        com.thinkup.basead.m.o.oo<Void, com.thinkup.basead.o0.om> ooVar = this.n0;
        if (ooVar != null) {
            ooVar.o(i);
        }
    }

    public void o(com.thinkup.basead.o0.om omVar) {
        omVar.n();
        this.no = true;
        com.thinkup.basead.m.o.oo<Void, com.thinkup.basead.o0.om> ooVar = this.n0;
        if (ooVar != null) {
            ooVar.o((com.thinkup.basead.m.o.oo<Void, com.thinkup.basead.o0.om>) omVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void o(com.thinkup.basead.m.n.n r5, java.lang.String r6) throws java.io.IOException {
        /*
            r0 = 0
            r1 = 0
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> L3c
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L3c
            java.net.URLConnection r6 = r2.openConnection()     // Catch: java.lang.Throwable -> L3c
            r2 = 2000(0x7d0, float:2.803E-42)
            r6.setConnectTimeout(r2)     // Catch: java.lang.Throwable -> L3c
            r2 = 5000(0x1388, float:7.006E-42)
            r6.setReadTimeout(r2)     // Catch: java.lang.Throwable -> L3c
            java.io.InputStream r6 = r6.getInputStream()     // Catch: java.lang.Throwable -> L3c
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Throwable -> L38
            r2.<init>()     // Catch: java.lang.Throwable -> L38
            r3 = 1
            r2.inJustDecodeBounds = r3     // Catch: java.lang.Throwable -> L38
            android.graphics.BitmapFactory.decodeStream(r6, r1, r2)     // Catch: java.lang.Throwable -> L38
            int r1 = r2.outWidth     // Catch: java.lang.Throwable -> L38
            int r2 = r2.outHeight     // Catch: java.lang.Throwable -> L33
            if (r6 == 0) goto L50
            r6.close()     // Catch: java.io.IOException -> L2e
            goto L50
        L2e:
            r6 = move-exception
            r6.printStackTrace()
            goto L50
        L33:
            r2 = move-exception
            r4 = r1
            r1 = r6
            r6 = r4
            goto L3e
        L38:
            r2 = move-exception
            r1 = r6
        L3a:
            r6 = r0
            goto L3e
        L3c:
            r2 = move-exception
            goto L3a
        L3e:
            r2.getMessage()     // Catch: java.lang.Throwable -> L62
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L62
            if (r1 == 0) goto L4e
            r1.close()     // Catch: java.io.IOException -> L4a
            goto L4e
        L4a:
            r1 = move-exception
            r1.printStackTrace()
        L4e:
            r1 = r6
            r2 = r0
        L50:
            if (r1 >= 0) goto L53
            r1 = r0
        L53:
            if (r2 >= 0) goto L56
            goto L57
        L56:
            r0 = r2
        L57:
            com.thinkup.core.common.on.ooo r6 = r5.m
            r6.nm(r1)
            com.thinkup.core.common.on.ooo r5 = r5.m
            r5.nn(r0)
            return
        L62:
            r5 = move-exception
            if (r1 == 0) goto L6d
            r1.close()     // Catch: java.io.IOException -> L69
            goto L6d
        L69:
            r6 = move-exception
            r6.printStackTrace()
        L6d:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.m.n.n.o(com.thinkup.basead.m.n.n, java.lang.String):void");
    }
}
