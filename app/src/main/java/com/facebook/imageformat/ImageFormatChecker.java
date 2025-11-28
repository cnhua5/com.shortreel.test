package com.facebook.imageformat;

import com.facebook.imageformat.ImageFormat;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p215o0o0Oo0o0O.AbstractC6391O0o0oO0o0o;
import p215o0o0Oo0o0O.AbstractC6392oOooOoOooO;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0003R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/facebook/imageformat/ImageFormatChecker;", "", "<init>", "()V", "Ljava/io/InputStream;", "is", "Lcom/facebook/imageformat/ImageFormat;", "oOoOŞoOoO๓Ş", "(Ljava/io/InputStream;)Lcom/facebook/imageformat/ImageFormat;", "", "O00ooťO00ooӂť", "", "oOooOęoOooOၑę", "I", "maxHeaderLength", "", "Lcom/facebook/imageformat/ImageFormat$FormatChecker;", "oOoooĚoOoooюĚ", "Ljava/util/List;", "customImageFormatCheckers", "Lcom/facebook/imageformat/DefaultImageFormatChecker;", "Lcom/facebook/imageformat/DefaultImageFormatChecker;", "defaultFormatChecker", "", "oOOooşoOOooವş", "Z", "binaryXmlEnabled", "Companion", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageFormatChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageFormatChecker.kt\ncom/facebook/imageformat/ImageFormatChecker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,169:1\n1863#2,2:170\n*S KotlinDebug\n*F\n+ 1 ImageFormatChecker.kt\ncom/facebook/imageformat/ImageFormatChecker\n*L\n59#1:170,2\n*E\n"})
/* loaded from: classes4.dex */
public final class ImageFormatChecker {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: O000oŠO000o͗Š */
    public static final Lazy f8970O000oO000o = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0() { // from class: com.facebook.imageformat.oOooOęoOooOၑę
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ImageFormatChecker.m7511O000oO000o();
        }
    });

    /* renamed from: oOOooşoOOooವş, reason: from kotlin metadata */
    public boolean binaryXmlEnabled;

    /* renamed from: oOoOŞoOoO๓Ş, reason: from kotlin metadata */
    public final DefaultImageFormatChecker defaultFormatChecker = new DefaultImageFormatChecker();

    /* renamed from: oOooOęoOooOၑę, reason: from kotlin metadata */
    public int maxHeaderLength;

    /* renamed from: oOoooĚoOoooюĚ, reason: from kotlin metadata */
    public List customImageFormatCheckers;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ'\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/facebook/imageformat/ImageFormatChecker$Companion;", "", "<init>", "()V", "Ljava/io/InputStream;", "is", "Lcom/facebook/imageformat/ImageFormat;", "oOoooĚoOoooюĚ", "(Ljava/io/InputStream;)Lcom/facebook/imageformat/ImageFormat;", "oOoOŞoOoO๓Ş", "", "maxHeaderLength", "", "imageHeaderBytes", "O000oŠO000o͗Š", "(ILjava/io/InputStream;[B)I", "Lcom/facebook/imageformat/ImageFormatChecker;", "instance$delegate", "Lkotlin/Lazy;", "oOOooşoOOooವş", "()Lcom/facebook/imageformat/ImageFormatChecker;", "instance", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: O000oŠO000o͗Š */
        public final int m7518O000oO000o(int maxHeaderLength, InputStream is, byte[] imageHeaderBytes) throws IOException {
            if (imageHeaderBytes.length < maxHeaderLength) {
                throw new IllegalStateException("Check failed.");
            }
            if (!is.markSupported()) {
                return AbstractC6392oOooOoOooO.m17038oOooOoOooO(is, imageHeaderBytes, 0, maxHeaderLength);
            }
            try {
                is.mark(maxHeaderLength);
                return AbstractC6392oOooOoOooO.m17038oOooOoOooO(is, imageHeaderBytes, 0, maxHeaderLength);
            } finally {
                is.reset();
            }
        }

        /* renamed from: oOOooşoOOooವş */
        public final ImageFormatChecker m7519oOOoooOOoo() {
            return (ImageFormatChecker) ImageFormatChecker.f8970O000oO000o.getValue();
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public final ImageFormat m7520oOoOoOoO(InputStream is) {
            Intrinsics.checkNotNullParameter(is, "is");
            try {
                return m7521oOooooOooo(is);
            } catch (IOException e) {
                throw AbstractC6391O0o0oO0o0o.m17036oOooOoOooO(e);
            }
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public final ImageFormat m7521oOooooOooo(InputStream is) {
            Intrinsics.checkNotNullParameter(is, "is");
            return m7519oOOoooOOoo().m7516oOoOoOoO(is);
        }

        private Companion() {
        }
    }

    private ImageFormatChecker() {
        m7515O00ooO00oo();
    }

    /* renamed from: O000oŠO000o͗Š */
    public static final ImageFormatChecker m7511O000oO000o() {
        return new ImageFormatChecker();
    }

    /* renamed from: oOOooşoOOooವş */
    public static final ImageFormat m7512oOOoooOOoo(InputStream inputStream) {
        return INSTANCE.m7520oOoOoOoO(inputStream);
    }

    /* renamed from: O00ooťO00ooӂť */
    public final void m7515O00ooO00oo() {
        this.maxHeaderLength = this.defaultFormatChecker.getHeaderSize();
        List list = this.customImageFormatCheckers;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.maxHeaderLength = Math.max(this.maxHeaderLength, ((ImageFormat.FormatChecker) it.next()).getHeaderSize());
            }
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final ImageFormat m7516oOoOoOoO(InputStream is) throws IOException {
        Intrinsics.checkNotNullParameter(is, "is");
        int i = this.maxHeaderLength;
        byte[] bArr = new byte[i];
        int iM7518O000oO000o = INSTANCE.m7518O000oO000o(i, is, bArr);
        ImageFormat imageFormatMo7485oOooOoOooO = this.defaultFormatChecker.mo7485oOooOoOooO(bArr, iM7518O000oO000o);
        if (Intrinsics.areEqual(imageFormatMo7485oOooOoOooO, DefaultImageFormats.BINARY_XML) && !this.binaryXmlEnabled) {
            imageFormatMo7485oOooOoOooO = ImageFormat.f8967oOoOoOoO;
        }
        if (imageFormatMo7485oOooOoOooO != ImageFormat.f8967oOoOoOoO) {
            return imageFormatMo7485oOooOoOooO;
        }
        List list = this.customImageFormatCheckers;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ImageFormat imageFormatMo7485oOooOoOooO2 = ((ImageFormat.FormatChecker) it.next()).mo7485oOooOoOooO(bArr, iM7518O000oO000o);
                if (imageFormatMo7485oOooOoOooO2 != ImageFormat.f8967oOoOoOoO) {
                    return imageFormatMo7485oOooOoOooO2;
                }
            }
        }
        return ImageFormat.f8967oOoOoOoO;
    }
}
