package com.facebook.imagepipeline.listener;

import com.facebook.imagepipeline.producers.ProducerContext;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p274oOo0OoOo0O.InterfaceC6531oOooooOooo;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ!\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J?\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0015J'\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/facebook/imagepipeline/listener/BaseRequestListener2;", "LoOo0OǨoOo0OకǨ/oOoooĚoOoooюĚ;", "<init>", "()V", "Lcom/facebook/imagepipeline/producers/ProducerContext;", "producerContext", "", "oOoOŞoOoO๓Ş", "(Lcom/facebook/imagepipeline/producers/ProducerContext;)V", "O000oŠO000o͗Š", "", "throwable", "O0O0oŦO0O0oࢼŦ", "(Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/Throwable;)V", "", "producerName", "oOoooĚoOoooюĚ", "(Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/String;)V", "", "extraMap", "O0OOoŨO0OOoચŨ", "(Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/String;Ljava/util/Map;)V", IVideoEventLogger.LOG_CALLBACK_TIME, "O0Oo0ũO0Oo0ಒũ", "(Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V", "oOOooşoOOooವş", "", "successful", "oOooOęoOooOၑę", "(Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/String;Z)V", "O00ooťO00ooӂť", "(Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/String;)Z", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public class BaseRequestListener2 implements InterfaceC6531oOooooOooo {
    @Override // p274oOo0OoOo0O.InterfaceC6531oOooooOooo
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void mo7613O000oO000o(ProducerContext producerContext) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
    }

    @Override // com.facebook.imagepipeline.producers.O0Oo0O0Oo0
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean mo7614O00ooO00oo(ProducerContext producerContext, String producerName) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        return false;
    }

    @Override // p274oOo0OoOo0O.InterfaceC6531oOooooOooo
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void mo7615O0O0oO0O0o(ProducerContext producerContext, Throwable throwable) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
    }

    @Override // com.facebook.imagepipeline.producers.O0Oo0O0Oo0
    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void mo7616O0OOoO0OOo(ProducerContext producerContext, String producerName, Map extraMap) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
    }

    @Override // com.facebook.imagepipeline.producers.O0Oo0O0Oo0
    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void mo7617O0Oo0O0Oo0(ProducerContext producerContext, String producerName, Throwable t, Map extraMap) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
    }

    @Override // com.facebook.imagepipeline.producers.O0Oo0O0Oo0
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void mo7618oOOoooOOoo(ProducerContext producerContext, String producerName, Map extraMap) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
    }

    @Override // p274oOo0OoOo0O.InterfaceC6531oOooooOooo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void mo7619oOoOoOoO(ProducerContext producerContext) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
    }

    @Override // com.facebook.imagepipeline.producers.O0Oo0O0Oo0
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo7620oOooOoOooO(ProducerContext producerContext, String producerName, boolean successful) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
    }

    @Override // com.facebook.imagepipeline.producers.O0Oo0O0Oo0
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo7621oOooooOooo(ProducerContext producerContext, String producerName) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
    }
}
