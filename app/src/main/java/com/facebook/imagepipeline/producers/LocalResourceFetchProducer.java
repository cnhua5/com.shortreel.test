package com.facebook.imagepipeline.producers;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import com.facebook.imagepipeline.request.oOooOoOooO;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p273oOo00oOo00.O0OOoO0OOo;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/facebook/imagepipeline/producers/LocalResourceFetchProducer;", "Lcom/facebook/imagepipeline/producers/O0OOoŨO0OOoચŨ;", "Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;", "imageRequest", "", "O00ooťO00ooӂť", "(Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;)I", "LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;", "oOoOŞoOoO๓Ş", "(Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;)LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;", "", "O000oŠO000o͗Š", "()Ljava/lang/String;", "Landroid/content/res/Resources;", "Landroid/content/res/Resources;", "resources", "Companion", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LocalResourceFetchProducer extends O0OOoO0OOo {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public final Resources resources;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/facebook/imagepipeline/producers/LocalResourceFetchProducer$Companion;", "", "<init>", "()V", "Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;", "imageRequest", "", "oOoooĚoOoooюĚ", "(Lcom/facebook/imagepipeline/request/oOooOęoOooOၑę;)I", "", "PRODUCER_NAME", "Ljava/lang/String;", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int m7725oOooooOooo(oOooOoOooO imageRequest) {
            String path = imageRequest.m7833O0oooO0ooo().getPath();
            if (path == null) {
                throw new IllegalStateException("Required value was null.");
            }
            String strSubstring = path.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return Integer.parseInt(strSubstring);
        }

        private Companion() {
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    private final int m7723O00ooO00oo(oOooOoOooO imageRequest) throws IOException {
        AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = null;
        try {
            assetFileDescriptorOpenRawResourceFd = this.resources.openRawResourceFd(INSTANCE.m7725oOooooOooo(imageRequest));
            int length = (int) assetFileDescriptorOpenRawResourceFd.getLength();
            try {
                assetFileDescriptorOpenRawResourceFd.close();
                return length;
            } catch (IOException unused) {
                return length;
            }
        } catch (Resources.NotFoundException unused2) {
            if (assetFileDescriptorOpenRawResourceFd != null) {
                try {
                    assetFileDescriptorOpenRawResourceFd.close();
                } catch (IOException unused3) {
                }
            }
            return -1;
        } catch (Throwable th) {
            if (assetFileDescriptorOpenRawResourceFd != null) {
                try {
                    assetFileDescriptorOpenRawResourceFd.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
    }

    @Override // com.facebook.imagepipeline.producers.O0OOoO0OOo
    /* renamed from: O000oŠO000o͗Š */
    public String mo7717O000oO000o() {
        return "LocalResourceFetchProducer";
    }

    @Override // com.facebook.imagepipeline.producers.O0OOoO0OOo
    /* renamed from: oOoOŞoOoO๓Ş */
    public O0OOoO0OOo mo7719oOoOoOoO(oOooOoOooO imageRequest) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        return m7739oOOoooOOoo(this.resources.openRawResource(INSTANCE.m7725oOooooOooo(imageRequest)), m7723O00ooO00oo(imageRequest));
    }
}
