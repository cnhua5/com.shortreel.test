package com.applovin.impl;

import android.text.TextUtils;
import android.webkit.WebView;
import com.applovin.impl.sdk.utils.StringUtils;
import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.CreativeType;
import com.iab.omid.library.applovin.adsession.ImpressionType;
import com.iab.omid.library.applovin.adsession.Owner;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.adsession.media.InteractionType;
import com.iab.omid.library.applovin.adsession.media.MediaEvents;
import com.iab.omid.library.applovin.adsession.media.Position;
import com.iab.omid.library.applovin.adsession.media.VastProperties;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class i4 extends c4 {
    static final /* synthetic */ boolean p = true;
    private final l7 h;
    private final AtomicBoolean i;
    private MediaEvents j;
    private final VastProperties k;
    private final AtomicBoolean l;
    private final AtomicBoolean m;
    private final AtomicBoolean n;
    private final AtomicBoolean o;

    public i4(l7 l7Var) {
        super(l7Var);
        this.i = new AtomicBoolean();
        this.l = new AtomicBoolean();
        this.m = new AtomicBoolean();
        this.n = new AtomicBoolean();
        this.o = new AtomicBoolean();
        this.h = l7Var;
        float fY1 = l7Var.y1();
        if (l7Var.y1() == -1) {
            this.k = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        } else {
            this.k = VastProperties.createVastPropertiesForSkippableMedia(fY1, true, Position.STANDALONE);
        }
    }

    public /* synthetic */ void k() {
        this.j.bufferFinish();
    }

    public /* synthetic */ void l() {
        this.j.bufferStart();
    }

    public /* synthetic */ void m() throws JSONException {
        this.j.adUserInteraction(InteractionType.CLICK);
    }

    public /* synthetic */ void n() {
        this.j.complete();
    }

    public /* synthetic */ void o() {
        this.j.firstQuartile();
    }

    public /* synthetic */ void p() {
        this.g.loaded(this.k);
    }

    public /* synthetic */ void q() {
        this.j.midpoint();
    }

    public /* synthetic */ void r() {
        this.j.pause();
    }

    public /* synthetic */ void s() {
        this.j.resume();
    }

    public /* synthetic */ void t() {
        this.j.skipped();
    }

    public /* synthetic */ void u() {
        this.j.thirdQuartile();
    }

    public void A() {
        b("track resumed", new Runnable() { // from class: com.applovin.impl.o00ooƬo00ooญƬ
            @Override // java.lang.Runnable
            public final void run() {
                this.f7619oOOoooOOoo.s();
            }
        });
    }

    public void B() {
        b("track skipped", new Runnable() { // from class: com.applovin.impl.o0Ooƹo0Ooൕƹ
            @Override // java.lang.Runnable
            public final void run() {
                this.f7642oOOoooOOoo.t();
            }
        });
    }

    public void C() {
        if (this.o.compareAndSet(false, true)) {
            b("track third quartile", new Runnable() { // from class: com.applovin.impl.oo000ưoo000ວư
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7724oOOoooOOoo.u();
                }
            });
        }
    }

    @Override // com.applovin.impl.c4
    public AdSessionContext a(WebView webView) {
        if (!p && this.h.r1() == null) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList();
        for (m7 m7Var : this.h.r1().b()) {
            List<s7> listC = m7Var.c();
            if (listC.isEmpty()) {
                x7.a(m7Var.b(), q7.FAILED_TO_LOAD_RESOURCE, this.b);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (s7 s7Var : listC) {
                    if ("omid".equalsIgnoreCase(s7Var.b())) {
                        arrayList2.add(s7Var);
                    }
                }
                if (arrayList2.isEmpty()) {
                    x7.a(m7Var.b(), q7.API_FRAMEWORK_OR_LANGUAGE_TYPE_NOT_SUPPORTED, this.b);
                } else {
                    ArrayList<URL> arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList3.add(new URL(((s7) it.next()).c()));
                        } catch (Throwable th) {
                            if (com.applovin.impl.sdk.o.a()) {
                                this.c.a(this.d, "Failed to parse JavaScript resource url", th);
                            }
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        x7.a(m7Var.b(), q7.FAILED_TO_LOAD_RESOURCE, this.b);
                    } else {
                        String strE = m7Var.e();
                        String strD = m7Var.d();
                        if (!StringUtils.isValidString(strE) || StringUtils.isValidString(strD)) {
                            for (URL url : arrayList3) {
                                arrayList.add(StringUtils.isValidString(strE) ? VerificationScriptResource.createVerificationScriptResourceWithParameters(strD, url, strE) : VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url));
                            }
                        } else {
                            x7.a(m7Var.b(), q7.FAILED_TO_LOAD_RESOURCE, this.b);
                        }
                    }
                }
            }
        }
        String strA = this.b.e0().a();
        if (TextUtils.isEmpty(strA)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.b(this.d, "JavaScript SDK content not loaded successfully");
            }
            return null;
        }
        try {
            return AdSessionContext.createNativeAdSessionContext(this.b.e0().b(), strA, arrayList, this.h.getOpenMeasurementContentUrl(), this.h.getOpenMeasurementCustomReferenceData());
        } catch (Throwable th2) {
            if (!com.applovin.impl.sdk.o.a()) {
                return null;
            }
            this.c.a(this.d, "Failed to create ad session context", th2);
            return null;
        }
    }

    public void b(final float f, final boolean z) {
        if (this.l.compareAndSet(false, true)) {
            b("track started", new Runnable() { // from class: com.applovin.impl.o0OOoƷo0OOoݡƷ
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.f7633oOOoooOOoo.a(f, z);
                }
            });
        }
    }

    @Override // com.applovin.impl.c4
    public void h() {
        b("track loaded", new Runnable() { // from class: com.applovin.impl.o0o00Ƽo0o00ҸƼ
            @Override // java.lang.Runnable
            public final void run() {
                this.f7647oOOoooOOoo.p();
            }
        });
    }

    public void i() {
        if (this.i.compareAndSet(true, false)) {
            b("buffer finished", new Runnable() { // from class: com.applovin.impl.o0Oo0Ƹo0Oo0۝Ƹ
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7638oOOoooOOoo.k();
                }
            });
        }
    }

    public void j() {
        if (this.i.compareAndSet(false, true)) {
            b("buffer started", new Runnable() { // from class: com.applovin.impl.o0OOƵo0OOཱྀƵ
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7634oOOoooOOoo.l();
                }
            });
        }
    }

    public void v() {
        b("track clicked", new Runnable() { // from class: com.applovin.impl.o0OOOƶo0OOOདƶ
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.f7630oOOoooOOoo.m();
            }
        });
    }

    public void w() {
        b("track completed", new Runnable() { // from class: com.applovin.impl.o0OoOƺo0OoOပƺ
            @Override // java.lang.Runnable
            public final void run() {
                this.f7639oOOoooOOoo.n();
            }
        });
    }

    public void x() {
        if (this.m.compareAndSet(false, true)) {
            b("track first quartile", new Runnable() { // from class: com.applovin.impl.o0OO0ƴo0OO0आƴ
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7629oOOoooOOoo.o();
                }
            });
        }
    }

    public void y() {
        if (this.n.compareAndSet(false, true)) {
            b("track midpoint", new Runnable() { // from class: com.applovin.impl.o0O0OƱo0O0OĦƱ
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7623oOOoooOOoo.q();
                }
            });
        }
    }

    public void z() {
        b("track paused", new Runnable() { // from class: com.applovin.impl.o0O0oƲo0O0oၜƲ
            @Override // java.lang.Runnable
            public final void run() {
                this.f7624oOOoooOOoo.r();
            }
        });
    }

    public void b(final boolean z) {
        b("track volume changed", new Runnable() { // from class: com.applovin.impl.o0Oooƻo0OooԹƻ
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.f7641oOOoooOOoo.a(z);
            }
        });
    }

    @Override // com.applovin.impl.c4
    public AdSessionConfiguration a() {
        try {
            CreativeType creativeType = CreativeType.VIDEO;
            ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
            Owner owner = Owner.NATIVE;
            return AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, owner, false);
        } catch (Throwable th) {
            if (!com.applovin.impl.sdk.o.a()) {
                return null;
            }
            this.c.a(this.d, "Failed to create ad session configuration", th);
            return null;
        }
    }

    @Override // com.applovin.impl.c4
    public void a(AdSession adSession) {
        try {
            this.j = MediaEvents.createMediaEvents(adSession);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.d, "Failed to create media events", th);
            }
        }
    }

    public /* synthetic */ void a(float f, boolean z) throws JSONException {
        this.j.start(f, z ? 0.0f : 1.0f);
    }

    public /* synthetic */ void a(boolean z) throws JSONException {
        this.j.volumeChange(z ? 0.0f : 1.0f);
    }
}
