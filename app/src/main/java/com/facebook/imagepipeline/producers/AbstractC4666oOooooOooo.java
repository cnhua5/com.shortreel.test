package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.core.ImagePipelineConfigInterface;
import com.facebook.imagepipeline.request.oOooOoOooO;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p215o0o0Oo0o0O.O0O0oO0O0o;

/* renamed from: com.facebook.imagepipeline.producers.oOoooĚoOoooюĚ */
/* loaded from: classes4.dex */
public abstract class AbstractC4666oOooooOooo implements ProducerContext {

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static final Set f9226O0oo0O0oo0 = O0O0oO0O0o.m17017oOooOoOooO("id", "uri_source");

    /* renamed from: O0ooŵO0ooॷŵ */
    public static final Object f9227O0ooO0oo = new Object();

    /* renamed from: O000oŠO000o͗Š */
    public final String f9228O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final String f9229O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final O0Oo0O0Oo0 f9230O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final Object f9231O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final oOooOoOooO.oOoOoOoO f9232O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final Map f9233O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public boolean f9234O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public Priority f9235O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public boolean f9236O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public boolean f9237O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public final List f9238O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų */
    public final ImagePipelineConfigInterface f9239O0oOoO0oOo;

    /* renamed from: oOOooşoOOooವş */
    public final oOooOoOooO f9240oOOoooOOoo;

    public AbstractC4666oOooooOooo(oOooOoOooO oooooooooo, String str, String str2, Map map, O0Oo0O0Oo0 o0Oo0O0Oo0, Object obj, oOooOoOooO.oOoOoOoO oooooooo, boolean z, boolean z2, Priority priority, ImagePipelineConfigInterface imagePipelineConfigInterface) {
        this.f9240oOOoooOOoo = oooooooooo;
        this.f9228O000oO000o = str;
        HashMap map2 = new HashMap();
        this.f9233O0OooO0Ooo = map2;
        map2.put("id", str);
        map2.put("uri_source", oooooooooo == null ? "null-request" : oooooooooo.m7833O0oooO0ooo());
        mo7400O0oO0O0oO0(map);
        this.f9229O00ooO00oo = str2;
        this.f9230O0O0oO0O0o = o0Oo0O0Oo0;
        this.f9231O0OOoO0OOo = obj == null ? f9227O0ooO0oo : obj;
        this.f9232O0Oo0O0Oo0 = oooooooo;
        this.f9234O0o00O0o00 = z;
        this.f9235O0o0OO0o0O = priority;
        this.f9236O0o0oO0o0o = z2;
        this.f9237O0oO0O0oO0 = false;
        this.f9238O0oOOO0oOO = new ArrayList();
        this.f9239O0oOoO0oOo = imagePipelineConfigInterface;
    }

    @Override // com.facebook.fresco.middleware.HasExtraData
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo7399O0Oo0O0Oo0(String str, Object obj) {
        if (f9226O0oo0O0oo0.contains(str)) {
            return;
        }
        this.f9233O0OooO0Ooo.put(str, obj);
    }

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    /* renamed from: O0OooūO0Oooېū */
    public O0Oo0O0Oo0 mo7745O0OooO0Ooo() {
        return this.f9230O0O0oO0O0o;
    }

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public oOooOoOooO mo7746O0o00O0o00() {
        return this.f9240oOOoooOOoo;
    }

    @Override // com.facebook.fresco.middleware.HasExtraData
    /* renamed from: O0oO0űO0oO0ƙű */
    public void mo7400O0oO0O0oO0(Map map) {
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            mo7399O0Oo0O0Oo0((String) entry.getKey(), entry.getValue());
        }
    }

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    /* renamed from: O0ooŵO0ooॷŵ */
    public void mo7747O0ooO0oo(ProducerContextCallbacks producerContextCallbacks) {
        boolean z;
        synchronized (this) {
            this.f9238O0oOOO0oOO.add(producerContextCallbacks);
            z = this.f9237O0oO0O0oO0;
        }
        if (z) {
            producerContextCallbacks.mo7682oOooOoOooO();
        }
    }

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    /* renamed from: OOOoźOOOoօź */
    public void mo7748OOOoOOOo(String str, String str2) {
        this.f9233O0OooO0Ooo.put("origin", str);
        this.f9233O0OooO0Ooo.put("origin_sub", str2);
    }

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    /* renamed from: Oo00oƀOo00oરƀ */
    public synchronized boolean mo7749Oo00oOo00o() {
        return this.f9236O0o0oO0o0o;
    }

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public synchronized boolean mo7750Oo0OOOo0OO() {
        return this.f9234O0o00O0o00;
    }

    @Override // com.facebook.fresco.middleware.HasExtraData
    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public Object mo7401Oo0OoOo0Oo(String str) {
        return this.f9233O0OooO0Ooo.get(str);
    }

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public oOooOoOooO.oOoOoOoO mo7751Oo0oOOo0oO() {
        return this.f9232O0Oo0O0Oo0;
    }

    @Override // com.facebook.fresco.middleware.HasExtraData
    public Map getExtras() {
        return this.f9233O0OooO0Ooo;
    }

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    public String getId() {
        return this.f9228O000oO000o;
    }

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    /* renamed from: oOOooşoOOooವş */
    public ImagePipelineConfigInterface mo7752oOOoooOOoo() {
        return this.f9239O0oOoO0oOo;
    }

    @Override // com.facebook.imagepipeline.producers.ProducerContext
    /* renamed from: oOoooĚoOoooюĚ */
    public Object mo7753oOooooOooo() {
        return this.f9231O0OOoO0OOo;
    }
}
