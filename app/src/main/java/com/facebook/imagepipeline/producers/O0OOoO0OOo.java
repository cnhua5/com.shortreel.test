package com.facebook.imagepipeline.producers;

import java.io.InputStream;
import java.util.concurrent.Executor;
import p215o0o0Oo0o0O.AbstractC6393oOooooOooo;
import p224o0oOOo0oOO.O00ooO00oo;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;

/* renamed from: com.facebook.imagepipeline.producers.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O0OOoO0OOo implements Producer {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Executor f9197oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O00ooO00oo f9198oOooooOooo;

    /* renamed from: com.facebook.imagepipeline.producers.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends StatefulProducerRunnable {

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public final /* synthetic */ com.facebook.imagepipeline.request.oOooOoOooO f9199O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public final /* synthetic */ O0Oo0O0Oo0 f9200O0OooO0Ooo;

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public final /* synthetic */ ProducerContext f9201O0o00O0o00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public oOooOoOooO(oOOoooOOoo oooooooooo, O0Oo0O0Oo0 o0Oo0O0Oo0, ProducerContext producerContext, String str, com.facebook.imagepipeline.request.oOooOoOooO oooooooooo2, O0Oo0O0Oo0 o0Oo0O0Oo02, ProducerContext producerContext2) {
            super(oooooooooo, o0Oo0O0Oo0, producerContext, str);
            this.f9199O0Oo0O0Oo0 = oooooooooo2;
            this.f9200O0OooO0Ooo = o0Oo0O0Oo02;
            this.f9201O0o00O0o00 = producerContext2;
        }

        @Override // p217o0o0o0o0.AbstractRunnableC6397oOooooOooo
        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo7744oOooooOooo(p273oOo00oOo00.O0OOoO0OOo o0OOoO0OOo) {
            p273oOo00oOo00.O0OOoO0OOo.m18121O0Oo0O0Oo0(o0OOoO0OOo);
        }

        @Override // p217o0o0o0o0.AbstractRunnableC6397oOooooOooo
        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public p273oOo00oOo00.O0OOoO0OOo mo7743oOoOoOoO() {
            p273oOo00oOo00.O0OOoO0OOo o0OOoO0OOoMo7719oOoOoOoO = O0OOoO0OOo.this.mo7719oOoOoOoO(this.f9199O0Oo0O0Oo0);
            if (o0OOoO0OOoMo7719oOoOoOoO == null) {
                this.f9200O0OooO0Ooo.mo7620oOooOoOooO(this.f9201O0o00O0o00, O0OOoO0OOo.this.mo7717O000oO000o(), false);
                this.f9201O0o00O0o00.mo7748OOOoOOOo("local", "fetch");
                return null;
            }
            o0OOoO0OOoMo7719oOoOoOoO.m18142OooooOoooo();
            this.f9200O0OooO0Ooo.mo7620oOooOoOooO(this.f9201O0o00O0o00, O0OOoO0OOo.this.mo7717O000oO000o(), true);
            this.f9201O0o00O0o00.mo7748OOOoOOOo("local", "fetch");
            this.f9201O0o00O0o00.mo7399O0Oo0O0Oo0("image_color_space", o0OOoO0OOoMo7719oOoOoOoO.m18128O0ooO0oo());
            return o0OOoO0OOoMo7719oOoOoOoO;
        }
    }

    /* renamed from: com.facebook.imagepipeline.producers.O0OOoŨO0OOoચŨ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C4662oOooooOooo extends BaseProducerContextCallbacks {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ StatefulProducerRunnable f9203oOooOoOooO;

        public C4662oOooooOooo(StatefulProducerRunnable statefulProducerRunnable) {
            this.f9203oOooOoOooO = statefulProducerRunnable;
        }

        @Override // com.facebook.imagepipeline.producers.BaseProducerContextCallbacks, com.facebook.imagepipeline.producers.ProducerContextCallbacks
        /* renamed from: oOooOęoOooOၑę */
        public void mo7682oOooOoOooO() {
            this.f9203oOooOoOooO.m17073oOooOoOooO();
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public abstract String mo7717O000oO000o();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public p273oOo00oOo00.O0OOoO0OOo m7739oOOoooOOoo(InputStream inputStream, int i) {
        return m7740oOooooOooo(inputStream, i);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public abstract p273oOo00oOo00.O0OOoO0OOo mo7719oOoOoOoO(com.facebook.imagepipeline.request.oOooOoOooO oooooooooo);

    @Override // com.facebook.imagepipeline.producers.Producer
    /* renamed from: oOooOęoOooOၑę */
    public void mo7690oOooOoOooO(oOOoooOOoo oooooooooo, ProducerContext producerContext) {
        O0Oo0O0Oo0 o0Oo0O0Oo0Mo7745O0OooO0Ooo = producerContext.mo7745O0OooO0Ooo();
        com.facebook.imagepipeline.request.oOooOoOooO ooooooooooMo7746O0o00O0o00 = producerContext.mo7746O0o00O0o00();
        producerContext.mo7748OOOoOOOo("local", "fetch");
        oOooOoOooO oooooooooo2 = new oOooOoOooO(oooooooooo, o0Oo0O0Oo0Mo7745O0OooO0Ooo, producerContext, mo7717O000oO000o(), ooooooooooMo7746O0o00O0o00, o0Oo0O0Oo0Mo7745O0OooO0Ooo, producerContext);
        producerContext.mo7747O0ooO0oo(new C4662oOooooOooo(oooooooooo2));
        this.f9197oOooOoOooO.execute(oooooooooo2);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public p273oOo00oOo00.O0OOoO0OOo m7740oOooooOooo(InputStream inputStream, int i) {
        AbstractC6435oOooOoOooO abstractC6435oOooOoOooOM17339Oo00oOo00o = null;
        try {
            abstractC6435oOooOoOooOM17339Oo00oOo00o = i <= 0 ? AbstractC6435oOooOoOooO.m17339Oo00oOo00o(this.f9198oOooooOooo.mo7663oOooOoOooO(inputStream)) : AbstractC6435oOooOoOooO.m17339Oo00oOo00o(this.f9198oOooooOooo.mo7664oOooooOooo(inputStream, i));
            p273oOo00oOo00.O0OOoO0OOo o0OOoO0OOo = new p273oOo00oOo00.O0OOoO0OOo(abstractC6435oOooOoOooOM17339Oo00oOo00o);
            AbstractC6393oOooooOooo.m17040oOooooOooo(inputStream);
            AbstractC6435oOooOoOooO.m17337O0o00O0o00(abstractC6435oOooOoOooOM17339Oo00oOo00o);
            return o0OOoO0OOo;
        } catch (Throwable th) {
            AbstractC6393oOooooOooo.m17040oOooooOooo(inputStream);
            AbstractC6435oOooOoOooO.m17337O0o00O0o00(abstractC6435oOooOoOooOM17339Oo00oOo00o);
            throw th;
        }
    }
}
