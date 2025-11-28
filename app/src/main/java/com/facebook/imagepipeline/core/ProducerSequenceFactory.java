package com.facebook.imagepipeline.core;

import android.content.ContentResolver;
import android.net.Uri;
import com.airbnb.lottie.O0ooO0oo;
import com.facebook.common.media.MediaUtils;
import com.facebook.imagepipeline.producers.Producer;
import com.facebook.imagepipeline.request.oOooOoOooO;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import com.ss.ttvideoengine.model.VideoThumbInfo;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b(\u0018\u0000 C2\u00020\u0001:\u0001CJ#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0002¢\u0006\u0004\b\f\u0010\u000bJ/\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000bJ!\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\bJ!\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\bR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u001c\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aRL\u0010$\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\r\u0010\u001d\u0012\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!RL\u0010(\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000f\u0010\u001d\u0012\u0004\b'\u0010#\u001a\u0004\b%\u0010\u001f\"\u0004\b&\u0010!R'\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R-\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00050\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b.\u0010*\u0012\u0004\b0\u0010#\u001a\u0004\b/\u0010,R'\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u0010*\u001a\u0004\b.\u0010,R'\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b4\u0010,R'\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u0010*\u001a\u0004\b6\u0010,R'\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u0010*\u001a\u0004\b9\u0010,R'\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b;\u0010*\u001a\u0004\b2\u0010,R'\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010*\u001a\u0004\b;\u0010,R'\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010*\u001a\u0004\b>\u0010,R'\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010*\u001a\u0004\b8\u0010,R'\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b)\u0010,R'\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b>\u0010*\u001a\u0004\b\u0017\u0010,¨\u0006D"}, d2 = {"Lcom/facebook/imagepipeline/core/ProducerSequenceFactory;", "", "Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;", "imageRequest", "Lcom/facebook/imagepipeline/producers/Producer;", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "LoOo00ǦoOo00ႎǦ/oOOooşoOOooವş;", "oOooOęoOooOၑę", "(Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;)Lcom/facebook/imagepipeline/producers/Producer;", "inputProducer", "O0oo0ŴO0oo0ဉŴ", "(Lcom/facebook/imagepipeline/producers/Producer;)Lcom/facebook/imagepipeline/producers/Producer;", "oOoooĚoOoooюĚ", "O000oŠO000o͗Š", "Lcom/facebook/common/memory/PooledByteBuffer;", "O00ooťO00ooӂť", "oOOooşoOOooವş", "Landroid/content/ContentResolver;", "Landroid/content/ContentResolver;", "contentResolver", "", "Z", "useBitmapPrepareToDraw", "oOoOŞoOoO๓Ş", "allowDelay", "", "Ljava/util/Set;", "customProducerSequenceFactories", "", "Ljava/util/Map;", "getPostprocessorSequences", "()Ljava/util/Map;", "setPostprocessorSequences", "(Ljava/util/Map;)V", "getPostprocessorSequences$annotations", "()V", "postprocessorSequences", "getBitmapPrepareSequences", "setBitmapPrepareSequences", "getBitmapPrepareSequences$annotations", "bitmapPrepareSequences", "O0O0oŦO0O0oࢼŦ", "Lkotlin/Lazy;", "O0oOOŲO0oOOࢲŲ", "()Lcom/facebook/imagepipeline/producers/Producer;", "networkFetchEncodedImageProducerSequence", "O0OOoŨO0OOoચŨ", "O0OooūO0Oooېū", "getLocalFileFetchEncodedImageProducerSequence$annotations", "localFileFetchEncodedImageProducerSequence", "O0Oo0ũO0Oo0ಒũ", "localContentUriFetchEncodedImageProducerSequence", "O0oOoųO0oOoৈų", "networkFetchSequence", "O0o00ŬO0o00̹Ŭ", "localImageFileFetchSequence", "O0o0OŮO0o0OࢎŮ", "O0oO0űO0oO0ƙű", "localVideoFileFetchSequence", "O0o0oůO0o0oͻů", "localContentUriFetchSequence", "localThumbnailBitmapSdk29FetchSequence", "O0ooŵO0ooॷŵ", "qualifiedResourceFetchSequence", "localResourceFetchSequence", "localAssetFetchSequence", "dataFetchSequence", "Companion", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProducerSequenceFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProducerSequenceFactory.kt\ncom/facebook/imagepipeline/core/ProducerSequenceFactory\n+ 2 FrescoSystrace.kt\ncom/facebook/imagepipeline/systrace/FrescoSystrace\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,636:1\n40#2,9:637\n40#2,9:646\n40#2,2:655\n44#2,5:658\n40#2,9:663\n40#2,9:672\n40#2,9:681\n40#2,9:690\n40#2,9:699\n40#2,9:708\n40#2,9:717\n40#2,9:726\n40#2,9:735\n40#2,9:744\n40#2,9:753\n40#2,9:762\n40#2,9:771\n1#3:657\n*S KotlinDebug\n*F\n+ 1 ProducerSequenceFactory.kt\ncom/facebook/imagepipeline/core/ProducerSequenceFactory\n*L\n79#1:637,9\n167#1:646,9\n198#1:655,2\n198#1:658,5\n298#1:663,9\n483#1:672,9\n511#1:681,9\n109#1:690,9\n118#1:699,9\n129#1:708,9\n257#1:717,9\n267#1:726,9\n279#1:735,9\n289#1:744,9\n317#1:753,9\n327#1:762,9\n341#1:771,9\n*E\n"})
/* loaded from: classes4.dex */
public final class ProducerSequenceFactory {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: O000oŠO000o͗Š, reason: from kotlin metadata */
    public Map postprocessorSequences;

    /* renamed from: O00ooťO00ooӂť, reason: from kotlin metadata */
    public Map bitmapPrepareSequences;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: from kotlin metadata */
    public final Lazy networkFetchEncodedImageProducerSequence;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: from kotlin metadata */
    public final Lazy localFileFetchEncodedImageProducerSequence;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: from kotlin metadata */
    public final Lazy localContentUriFetchEncodedImageProducerSequence;

    /* renamed from: O0OooūO0Oooېū, reason: from kotlin metadata */
    public final Lazy networkFetchSequence;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: from kotlin metadata */
    public final Lazy localImageFileFetchSequence;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: from kotlin metadata */
    public final Lazy localVideoFileFetchSequence;

    /* renamed from: O0o0oůO0o0oͻů, reason: from kotlin metadata */
    public final Lazy localContentUriFetchSequence;

    /* renamed from: O0oO0űO0oO0ƙű, reason: from kotlin metadata */
    public final Lazy localThumbnailBitmapSdk29FetchSequence;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: from kotlin metadata */
    public final Lazy qualifiedResourceFetchSequence;

    /* renamed from: O0oOoųO0oOoৈų, reason: from kotlin metadata */
    public final Lazy localResourceFetchSequence;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: from kotlin metadata */
    public final Lazy localAssetFetchSequence;

    /* renamed from: O0ooŵO0ooॷŵ, reason: from kotlin metadata */
    public final Lazy dataFetchSequence;

    /* renamed from: oOOooşoOOooವş, reason: from kotlin metadata */
    public final Set customProducerSequenceFactories;

    /* renamed from: oOoOŞoOoO๓Ş, reason: from kotlin metadata */
    public final boolean allowDelay;

    /* renamed from: oOooOęoOooOၑę, reason: from kotlin metadata */
    public final ContentResolver contentResolver;

    /* renamed from: oOoooĚoOoooюĚ, reason: from kotlin metadata */
    public final boolean useBitmapPrepareToDraw;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/facebook/imagepipeline/core/ProducerSequenceFactory$Companion;", "", "<init>", "()V", "Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;", "imageRequest", "", "oOOooşoOOooವş", "(Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;)V", "Landroid/net/Uri;", VideoThumbInfo.KEY_URI, "", "oOoOŞoOoO๓Ş", "(Landroid/net/Uri;)Ljava/lang/String;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: oOOooşoOOooವş */
        public final void m7582oOOoooOOoo(oOooOoOooO imageRequest) {
            AbstractC6389O0OooO0Ooo.m17031oOooOoOooO(Boolean.valueOf(imageRequest.m7825O0OooO0Ooo().m7842oOooooOooo() <= oOooOoOooO.oOoOoOoO.ENCODED_MEMORY_CACHE.m7842oOooooOooo()));
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public final String m7583oOoOoOoO(Uri uri) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (string.length() <= 30) {
                return string;
            }
            String strSubstring = string.substring(0, 30);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring + "...";
        }

        private Companion() {
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public final synchronized Producer m7562O000oO000o(Producer inputProducer) {
        throw null;
    }

    /* renamed from: O00ooťO00ooӂť */
    public final Producer m7563O00ooO00oo(oOooOoOooO imageRequest) {
        Producer producerM7572O0oOOO0oOO;
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        if (!FrescoSystrace.m7845oOOoooOOoo()) {
            Companion companion = INSTANCE;
            companion.m7582oOOoooOOoo(imageRequest);
            Uri uriM7833O0oooO0ooo = imageRequest.m7833O0oooO0ooo();
            Intrinsics.checkNotNullExpressionValue(uriM7833O0oooO0ooo, "getSourceUri(...)");
            int iM7835OOOoOOOo = imageRequest.m7835OOOoOOOo();
            if (iM7835OOOoOOOo == 0) {
                return m7572O0oOOO0oOO();
            }
            if (iM7835OOOoOOOo == 2 || iM7835OOOoOOOo == 3) {
                return m7567O0OooO0Ooo();
            }
            if (iM7835OOOoOOOo == 4) {
                return m7565O0OOoO0OOo();
            }
            Set set = this.customProducerSequenceFactories;
            if (set != null) {
                Iterator it = set.iterator();
                if (it.hasNext()) {
                    O0ooO0oo.m6003oOooOoOooO(it.next());
                    throw null;
                }
            }
            throw new IllegalArgumentException("Unsupported uri scheme for encoded image fetch! Uri is: " + companion.m7583oOoOoOoO(uriM7833O0oooO0ooo));
        }
        FrescoSystrace.m7846oOooOoOooO("ProducerSequenceFactory#getEncodedImageProducerSequence");
        try {
            Companion companion2 = INSTANCE;
            companion2.m7582oOOoooOOoo(imageRequest);
            Uri uriM7833O0oooO0ooo2 = imageRequest.m7833O0oooO0ooo();
            Intrinsics.checkNotNullExpressionValue(uriM7833O0oooO0ooo2, "getSourceUri(...)");
            int iM7835OOOoOOOo2 = imageRequest.m7835OOOoOOOo();
            if (iM7835OOOoOOOo2 == 0) {
                producerM7572O0oOOO0oOO = m7572O0oOOO0oOO();
            } else if (iM7835OOOoOOOo2 == 2 || iM7835OOOoOOOo2 == 3) {
                producerM7572O0oOOO0oOO = m7567O0OooO0Ooo();
            } else {
                if (iM7835OOOoOOOo2 != 4) {
                    Set set2 = this.customProducerSequenceFactories;
                    if (set2 != null) {
                        Iterator it2 = set2.iterator();
                        if (it2.hasNext()) {
                            O0ooO0oo.m6003oOooOoOooO(it2.next());
                            throw null;
                        }
                    }
                    throw new IllegalArgumentException("Unsupported uri scheme for encoded image fetch! Uri is: " + companion2.m7583oOoOoOoO(uriM7833O0oooO0ooo2));
                }
                producerM7572O0oOOO0oOO = m7565O0OOoO0OOo();
            }
            FrescoSystrace.m7847oOooooOooo();
            return producerM7572O0oOOO0oOO;
        } catch (Throwable th) {
            FrescoSystrace.m7847oOooooOooo();
            throw th;
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final Producer m7564O0O0oO0O0o() {
        return (Producer) this.localAssetFetchSequence.getValue();
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final Producer m7565O0OOoO0OOo() {
        return (Producer) this.localContentUriFetchEncodedImageProducerSequence.getValue();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final Producer m7566O0Oo0O0Oo0() {
        return (Producer) this.localContentUriFetchSequence.getValue();
    }

    /* renamed from: O0OooūO0Oooېū */
    public final Producer m7567O0OooO0Ooo() {
        return (Producer) this.localFileFetchEncodedImageProducerSequence.getValue();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final Producer m7568O0o00O0o00() {
        return (Producer) this.localImageFileFetchSequence.getValue();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final Producer m7569O0o0OO0o0O() {
        return (Producer) this.localResourceFetchSequence.getValue();
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public final Producer m7570O0o0oO0o0o() {
        return (Producer) this.localThumbnailBitmapSdk29FetchSequence.getValue();
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public final Producer m7571O0oO0O0oO0() {
        return (Producer) this.localVideoFileFetchSequence.getValue();
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public final Producer m7572O0oOOO0oOO() {
        return (Producer) this.networkFetchEncodedImageProducerSequence.getValue();
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public final Producer m7573O0oOoO0oOo() {
        return (Producer) this.networkFetchSequence.getValue();
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public final synchronized Producer m7574O0oo0O0oo0(Producer inputProducer) {
        Producer producer;
        producer = (Producer) this.postprocessorSequences.get(inputProducer);
        if (producer == null) {
            throw null;
        }
        return producer;
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public final Producer m7575O0ooO0oo() {
        return (Producer) this.qualifiedResourceFetchSequence.getValue();
    }

    /* renamed from: oOOooşoOOooವş */
    public final Producer m7576oOOoooOOoo(oOooOoOooO imageRequest) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        if (!FrescoSystrace.m7845oOOoooOOoo()) {
            Producer producerM7578oOooOoOooO = m7578oOooOoOooO(imageRequest);
            if (imageRequest.m7826O0o00O0o00() != null) {
                producerM7578oOooOoOooO = m7574O0oo0O0oo0(producerM7578oOooOoOooO);
            }
            if (this.useBitmapPrepareToDraw) {
                producerM7578oOooOoOooO = m7579oOooooOooo(producerM7578oOooOoOooO);
            }
            return (!this.allowDelay || imageRequest.m7837oOOoooOOoo() <= 0) ? producerM7578oOooOoOooO : m7562O000oO000o(producerM7578oOooOoOooO);
        }
        FrescoSystrace.m7846oOooOoOooO("ProducerSequenceFactory#getDecodedImageProducerSequence");
        try {
            Producer producerM7578oOooOoOooO2 = m7578oOooOoOooO(imageRequest);
            if (imageRequest.m7826O0o00O0o00() != null) {
                producerM7578oOooOoOooO2 = m7574O0oo0O0oo0(producerM7578oOooOoOooO2);
            }
            if (this.useBitmapPrepareToDraw) {
                producerM7578oOooOoOooO2 = m7579oOooooOooo(producerM7578oOooOoOooO2);
            }
            if (this.allowDelay && imageRequest.m7837oOOoooOOoo() > 0) {
                producerM7578oOooOoOooO2 = m7562O000oO000o(producerM7578oOooOoOooO2);
            }
            FrescoSystrace.m7847oOooooOooo();
            return producerM7578oOooOoOooO2;
        } catch (Throwable th) {
            FrescoSystrace.m7847oOooooOooo();
            throw th;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final Producer m7577oOoOoOoO() {
        return (Producer) this.dataFetchSequence.getValue();
    }

    /* renamed from: oOooOęoOooOၑę */
    public final Producer m7578oOooOoOooO(oOooOoOooO imageRequest) {
        Producer producerM7573O0oOoO0oOo;
        if (!FrescoSystrace.m7845oOOoooOOoo()) {
            Uri uriM7833O0oooO0ooo = imageRequest.m7833O0oooO0ooo();
            Intrinsics.checkNotNullExpressionValue(uriM7833O0oooO0ooo, "getSourceUri(...)");
            if (uriM7833O0oooO0ooo == null) {
                throw new IllegalStateException("Uri is null.");
            }
            int iM7835OOOoOOOo = imageRequest.m7835OOOoOOOo();
            if (iM7835OOOoOOOo == 0) {
                return m7573O0oOoO0oOo();
            }
            switch (iM7835OOOoOOOo) {
                case 2:
                    return imageRequest.m7823O0OOoO0OOo() ? m7570O0o0oO0o0o() : m7571O0oO0O0oO0();
                case 3:
                    return imageRequest.m7823O0OOoO0OOo() ? m7570O0o0oO0o0o() : m7568O0o00O0o00();
                case 4:
                    return imageRequest.m7823O0OOoO0OOo() ? m7570O0o0oO0o0o() : MediaUtils.m7178oOoOoOoO(this.contentResolver.getType(uriM7833O0oooO0ooo)) ? m7571O0oO0O0oO0() : m7566O0Oo0O0Oo0();
                case 5:
                    return m7564O0O0oO0O0o();
                case 6:
                    return m7569O0o0OO0o0O();
                case 7:
                    return m7577oOoOoOoO();
                case 8:
                    return m7575O0ooO0oo();
                default:
                    Set set = this.customProducerSequenceFactories;
                    if (set != null) {
                        Iterator it = set.iterator();
                        if (it.hasNext()) {
                            O0ooO0oo.m6003oOooOoOooO(it.next());
                            throw null;
                        }
                    }
                    throw new IllegalArgumentException("Unsupported uri scheme! Uri is: " + INSTANCE.m7583oOoOoOoO(uriM7833O0oooO0ooo));
            }
        }
        FrescoSystrace.m7846oOooOoOooO("ProducerSequenceFactory#getBasicDecodedImageSequence");
        try {
            Uri uriM7833O0oooO0ooo2 = imageRequest.m7833O0oooO0ooo();
            Intrinsics.checkNotNullExpressionValue(uriM7833O0oooO0ooo2, "getSourceUri(...)");
            if (uriM7833O0oooO0ooo2 == null) {
                throw new IllegalStateException("Uri is null.");
            }
            int iM7835OOOoOOOo2 = imageRequest.m7835OOOoOOOo();
            if (iM7835OOOoOOOo2 != 0) {
                switch (iM7835OOOoOOOo2) {
                    case 2:
                        if (!imageRequest.m7823O0OOoO0OOo()) {
                            producerM7573O0oOoO0oOo = m7571O0oO0O0oO0();
                            break;
                        } else {
                            Producer producerM7570O0o0oO0o0o = m7570O0o0oO0o0o();
                            FrescoSystrace.m7847oOooooOooo();
                            return producerM7570O0o0oO0o0o;
                        }
                    case 3:
                        if (!imageRequest.m7823O0OOoO0OOo()) {
                            producerM7573O0oOoO0oOo = m7568O0o00O0o00();
                            break;
                        } else {
                            Producer producerM7570O0o0oO0o0o2 = m7570O0o0oO0o0o();
                            FrescoSystrace.m7847oOooooOooo();
                            return producerM7570O0o0oO0o0o2;
                        }
                    case 4:
                        if (!imageRequest.m7823O0OOoO0OOo()) {
                            if (!MediaUtils.m7178oOoOoOoO(this.contentResolver.getType(uriM7833O0oooO0ooo2))) {
                                producerM7573O0oOoO0oOo = m7566O0Oo0O0Oo0();
                                break;
                            } else {
                                Producer producerM7571O0oO0O0oO0 = m7571O0oO0O0oO0();
                                FrescoSystrace.m7847oOooooOooo();
                                return producerM7571O0oO0O0oO0;
                            }
                        } else {
                            Producer producerM7570O0o0oO0o0o3 = m7570O0o0oO0o0o();
                            FrescoSystrace.m7847oOooooOooo();
                            return producerM7570O0o0oO0o0o3;
                        }
                    case 5:
                        producerM7573O0oOoO0oOo = m7564O0O0oO0O0o();
                        break;
                    case 6:
                        producerM7573O0oOoO0oOo = m7569O0o0OO0o0O();
                        break;
                    case 7:
                        producerM7573O0oOoO0oOo = m7577oOoOoOoO();
                        break;
                    case 8:
                        producerM7573O0oOoO0oOo = m7575O0ooO0oo();
                        break;
                    default:
                        Set set2 = this.customProducerSequenceFactories;
                        if (set2 != null) {
                            Iterator it2 = set2.iterator();
                            if (it2.hasNext()) {
                                O0ooO0oo.m6003oOooOoOooO(it2.next());
                                throw null;
                            }
                        }
                        throw new IllegalArgumentException("Unsupported uri scheme! Uri is: " + INSTANCE.m7583oOoOoOoO(uriM7833O0oooO0ooo2));
                }
            } else {
                producerM7573O0oOoO0oOo = m7573O0oOoO0oOo();
            }
            FrescoSystrace.m7847oOooooOooo();
            return producerM7573O0oOoO0oOo;
        } catch (Throwable th) {
            FrescoSystrace.m7847oOooooOooo();
            throw th;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final synchronized Producer m7579oOooooOooo(Producer inputProducer) {
        Producer producer;
        producer = (Producer) this.bitmapPrepareSequences.get(inputProducer);
        if (producer == null) {
            throw null;
        }
        return producer;
    }
}
