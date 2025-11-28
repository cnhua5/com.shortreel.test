package com.facebook.imagepipeline.listener;

import com.facebook.imagepipeline.producers.ProducerContext;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p222o0oO0o0oO0.oOooOoOooO;
import p274oOo0OoOo0O.InterfaceC6531oOooooOooo;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0004\u0018\u0000 !2\u00020\u0001:\u0001!J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ9\u0010\r\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJC\u0010\u0011\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J9\u0010\u0013\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u000eJ'\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0006J\u001f\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001f¨\u0006\""}, d2 = {"Lcom/facebook/imagepipeline/listener/ForwardingRequestListener2;", "LoOo0OǨoOo0OకǨ/oOoooĚoOoooюĚ;", "Lcom/facebook/imagepipeline/producers/ProducerContext;", "producerContext", "", "oOoOŞoOoO๓Ş", "(Lcom/facebook/imagepipeline/producers/ProducerContext;)V", "", "producerName", "oOoooĚoOoooюĚ", "(Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/String;)V", "", "extraMap", "O0OOoŨO0OOoચŨ", "(Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/String;Ljava/util/Map;)V", "", IVideoEventLogger.LOG_CALLBACK_TIME, "O0Oo0ũO0Oo0ಒũ", "(Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V", "oOOooşoOOooವş", "", "successful", "oOooOęoOooOၑę", "(Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/String;Z)V", "O000oŠO000o͗Š", "throwable", "O0O0oŦO0O0oࢼŦ", "(Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/Throwable;)V", "O00ooťO00ooӂť", "(Lcom/facebook/imagepipeline/producers/ProducerContext;Ljava/lang/String;)Z", "", "Ljava/util/List;", "requestListeners", "Companion", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nForwardingRequestListener2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ForwardingRequestListener2.kt\ncom/facebook/imagepipeline/listener/ForwardingRequestListener2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n37#1:128\n38#1,7:130\n45#1:138\n37#1:139\n38#1,7:141\n45#1:149\n37#1:150\n38#1,7:152\n45#1:160\n37#1:161\n38#1,7:163\n45#1:171\n37#1:172\n38#1,7:174\n45#1:182\n37#1:183\n38#1,7:185\n45#1:193\n37#1:194\n38#1,7:196\n45#1:204\n37#1:205\n38#1,7:207\n45#1:215\n37#1:216\n38#1,7:218\n45#1:226\n37#1:227\n38#1,7:229\n45#1:237\n1863#2,2:126\n1863#2:129\n1864#2:137\n1863#2:140\n1864#2:148\n1863#2:151\n1864#2:159\n1863#2:162\n1864#2:170\n1863#2:173\n1864#2:181\n1863#2:184\n1864#2:192\n1863#2:195\n1864#2:203\n1863#2:206\n1864#2:214\n1863#2:217\n1864#2:225\n1863#2:228\n1864#2:236\n1755#2,3:238\n*S KotlinDebug\n*F\n+ 1 ForwardingRequestListener2.kt\ncom/facebook/imagepipeline/listener/ForwardingRequestListener2\n*L\n48#1:128\n48#1:130,7\n48#1:138\n52#1:139\n52#1:141,7\n52#1:149\n60#1:150\n60#1:152,7\n60#1:160\n71#1:161\n71#1:163,7\n71#1:171\n81#1:172\n81#1:174,7\n81#1:182\n91#1:183\n91#1:185,7\n91#1:193\n101#1:194\n101#1:196,7\n101#1:204\n107#1:205\n107#1:207,7\n107#1:215\n111#1:216\n111#1:218,7\n111#1:226\n115#1:227\n115#1:229,7\n115#1:237\n37#1:126,2\n48#1:129\n48#1:137\n52#1:140\n52#1:148\n60#1:151\n60#1:159\n71#1:162\n71#1:170\n81#1:173\n81#1:181\n91#1:184\n91#1:192\n101#1:195\n101#1:203\n107#1:206\n107#1:214\n111#1:217\n111#1:225\n115#1:228\n115#1:236\n119#1:238,3\n*E\n"})
/* loaded from: classes4.dex */
public final class ForwardingRequestListener2 implements InterfaceC6531oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final List requestListeners;

    @Override // p274oOo0OoOo0O.InterfaceC6531oOooooOooo
    /* renamed from: O000oŠO000o͗Š */
    public void mo7613O000oO000o(ProducerContext producerContext) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Iterator it = this.requestListeners.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC6531oOooooOooo) it.next()).mo7613O000oO000o(producerContext);
            } catch (Exception e) {
                oOooOoOooO.m17230O0O0oO0O0o("ForwardingRequestListener2", "InternalListener exception in onRequestSuccess", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.O0Oo0O0Oo0
    /* renamed from: O00ooťO00ooӂť */
    public boolean mo7614O00ooO00oo(ProducerContext producerContext, String producerName) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        List list = this.requestListeners;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((InterfaceC6531oOooooOooo) it.next()).mo7614O00ooO00oo(producerContext, producerName)) {
                return true;
            }
        }
        return false;
    }

    @Override // p274oOo0OoOo0O.InterfaceC6531oOooooOooo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo7615O0O0oO0O0o(ProducerContext producerContext, Throwable throwable) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Iterator it = this.requestListeners.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC6531oOooooOooo) it.next()).mo7615O0O0oO0O0o(producerContext, throwable);
            } catch (Exception e) {
                oOooOoOooO.m17230O0O0oO0O0o("ForwardingRequestListener2", "InternalListener exception in onRequestFailure", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.O0Oo0O0Oo0
    /* renamed from: O0OOoŨO0OOoચŨ */
    public void mo7616O0OOoO0OOo(ProducerContext producerContext, String producerName, Map extraMap) {
        Iterator it = this.requestListeners.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC6531oOooooOooo) it.next()).mo7616O0OOoO0OOo(producerContext, producerName, extraMap);
            } catch (Exception e) {
                oOooOoOooO.m17230O0O0oO0O0o("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.O0Oo0O0Oo0
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo7617O0Oo0O0Oo0(ProducerContext producerContext, String producerName, Throwable t, Map extraMap) {
        Iterator it = this.requestListeners.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC6531oOooooOooo) it.next()).mo7617O0Oo0O0Oo0(producerContext, producerName, t, extraMap);
            } catch (Exception e) {
                oOooOoOooO.m17230O0O0oO0O0o("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithFailure", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.O0Oo0O0Oo0
    /* renamed from: oOOooşoOOooವş */
    public void mo7618oOOoooOOoo(ProducerContext producerContext, String producerName, Map extraMap) {
        Iterator it = this.requestListeners.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC6531oOooooOooo) it.next()).mo7618oOOoooOOoo(producerContext, producerName, extraMap);
            } catch (Exception e) {
                oOooOoOooO.m17230O0O0oO0O0o("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithCancellation", e);
            }
        }
    }

    @Override // p274oOo0OoOo0O.InterfaceC6531oOooooOooo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo7619oOoOoOoO(ProducerContext producerContext) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Iterator it = this.requestListeners.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC6531oOooooOooo) it.next()).mo7619oOoOoOoO(producerContext);
            } catch (Exception e) {
                oOooOoOooO.m17230O0O0oO0O0o("ForwardingRequestListener2", "InternalListener exception in onRequestStart", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.O0Oo0O0Oo0
    /* renamed from: oOooOęoOooOၑę */
    public void mo7620oOooOoOooO(ProducerContext producerContext, String producerName, boolean successful) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        Iterator it = this.requestListeners.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC6531oOooooOooo) it.next()).mo7620oOooOoOooO(producerContext, producerName, successful);
            } catch (Exception e) {
                oOooOoOooO.m17230O0O0oO0O0o("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // com.facebook.imagepipeline.producers.O0Oo0O0Oo0
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo7621oOooooOooo(ProducerContext producerContext, String producerName) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        Iterator it = this.requestListeners.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC6531oOooooOooo) it.next()).mo7621oOooooOooo(producerContext, producerName);
            } catch (Exception e) {
                oOooOoOooO.m17230O0O0oO0O0o("ForwardingRequestListener2", "InternalListener exception in onProducerStart", e);
            }
        }
    }
}
