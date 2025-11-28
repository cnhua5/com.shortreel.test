package com.thinkup.basead.webtemplet;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.thinkup.basead.webtemplet.WTWebView;
import com.thinkup.basead.webtemplet.n0;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class WTWebContainerView extends FrameLayout {
    protected oon m;
    private volatile boolean m0;
    protected oom n;
    protected ooo o;
    o o0;
    private WTWebView om;
    private final List<mo> on;
    private final String oo;

    /* renamed from: com.thinkup.basead.webtemplet.WTWebContainerView$1 */
    public class AnonymousClass1 implements n0.o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.basead.webtemplet.n0.o
        public final void o() {
            WTWebContainerView.this.o();
        }

        @Override // com.thinkup.basead.webtemplet.n0.o
        public final void o(com.thinkup.basead.o0.om omVar) {
            o oVar = WTWebContainerView.this.o0;
            if (oVar != null) {
                oVar.o(omVar);
            }
        }
    }

    /* renamed from: com.thinkup.basead.webtemplet.WTWebContainerView$2 */
    public class AnonymousClass2 implements WTWebView.o {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.basead.webtemplet.WTWebView.o
        public final void o() {
            o oVar = WTWebContainerView.this.o0;
            if (oVar != null) {
                oVar.m();
            }
        }
    }

    public interface o {
        void m();

        void o();

        void o(com.thinkup.basead.o0.om omVar);
    }

    public WTWebContainerView(@NonNull Context context) {
        super(context);
        this.oo = WTWebContainerView.class.getSimpleName();
        this.on = Collections.synchronizedList(new ArrayList());
        this.m0 = false;
    }

    public Object getJsCommunicationObject() {
        WTWebView wTWebView = this.om;
        if (wTWebView != null) {
            return wTWebView.getJsCommunicationObject();
        }
        return null;
    }

    public void init(Object obj) {
        if (com.thinkup.basead.m.n.o0.o(this.o)) {
            o();
            return;
        }
        String strO = com.thinkup.core.common.res.o0.o(o0n.m().on()).o(this.o.o00m());
        String strO2 = com.thinkup.basead.m.n.o0.o((oom) null, this.o, 3);
        try {
            this.om = new WTWebView(o0n.m().on());
            n0.o(strO2, new File(strO).toURI().toString(), this.om, new n0.o() { // from class: com.thinkup.basead.webtemplet.WTWebContainerView.1
                public AnonymousClass1() {
                }

                @Override // com.thinkup.basead.webtemplet.n0.o
                public final void o() {
                    WTWebContainerView.this.o();
                }

                @Override // com.thinkup.basead.webtemplet.n0.o
                public final void o(com.thinkup.basead.o0.om omVar) {
                    o oVar = WTWebContainerView.this.o0;
                    if (oVar != null) {
                        oVar.o(omVar);
                    }
                }
            }, this.o, this.n, 2, obj);
        } catch (Throwable th) {
            o oVar = this.o0;
            if (oVar != null) {
                oVar.o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.m, "wtWebView create fail with " + th.getMessage()));
            }
        }
    }

    public void notifyInnerAdEvent(int i, Map<String, Object> map) {
        if (!this.m0) {
            synchronized (this.on) {
                this.on.add(new mo(i, map));
            }
        } else {
            WTWebView wTWebView = this.om;
            if (wTWebView != null) {
                wTWebView.notifyInnerAdEvent(i, map);
            }
        }
    }

    public void release() {
        WTWebView wTWebView = this.om;
        if (wTWebView != null) {
            wTWebView.release();
        }
    }

    public void o() {
        if (this.om == null) {
            this.om = com.thinkup.basead.m.n.o0.n(com.thinkup.basead.m.n.o0.o((oom) null, this.o, 3));
        }
        if (this.om != null) {
            this.m0 = true;
            synchronized (this.on) {
                try {
                    if (!this.on.isEmpty()) {
                        for (mo moVar : this.on) {
                            notifyInnerAdEvent(moVar.o, moVar.m);
                        }
                        this.on.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.om.prepare(new WTWebView.o() { // from class: com.thinkup.basead.webtemplet.WTWebContainerView.2
                public AnonymousClass2() {
                }

                @Override // com.thinkup.basead.webtemplet.WTWebView.o
                public final void o() {
                    o oVar = WTWebContainerView.this.o0;
                    if (oVar != null) {
                        oVar.m();
                    }
                }
            });
            this.om.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            addView(this.om);
        }
    }

    public WTWebContainerView(@NonNull Context context, ooo oooVar, oom oomVar, o oVar) {
        super(context);
        this.oo = WTWebContainerView.class.getSimpleName();
        this.on = Collections.synchronizedList(new ArrayList());
        this.m0 = false;
        this.o = oooVar;
        this.m = oomVar.nn;
        this.n = oomVar;
        this.o0 = oVar;
    }
}
