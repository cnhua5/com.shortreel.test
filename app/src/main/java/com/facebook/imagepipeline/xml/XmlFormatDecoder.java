package com.facebook.imagepipeline.xml;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.core.content.res.ResourcesCompat;
import com.facebook.imagepipeline.decoder.ImageDecoder;
import com.facebook.imagepipeline.image.DefaultCloseableXml;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import p222o0oO0o0oO0.oOooOoOooO;
import p230o0ooOo0ooO.oOoOoOoO;
import p259oOOOOoOOOO.C6521oOooooOooo;
import p273oOo00oOo00.O0OOoO0OOo;
import p273oOo00oOo00.O0o00O0o00;
import p273oOo00oOo00.oOOoooOOoo;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bJ1\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/facebook/imagepipeline/xml/XmlFormatDecoder;", "Lcom/facebook/imagepipeline/decoder/ImageDecoder;", "LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;", "encodedImage", "", "length", "LoOo00ǦoOo00ႎǦ/O0o00ŬO0o00̹Ŭ;", "qualityInfo", "LoOOOOǡoOOOOՔǡ/oOoooĚoOoooюĚ;", "options", "LoOo00ǦoOo00ႎǦ/oOOooşoOOooವş;", "oOooOęoOooOၑę", "(LoOo00ǦoOo00ႎǦ/O0OOoŨO0OOoચŨ;ILoOo00ǦoOo00ႎǦ/O0o00ŬO0o00̹Ŭ;LoOOOOǡoOOOOՔǡ/oOoooĚoOoooюĚ;)LoOo00ǦoOo00ႎǦ/oOOooşoOOooವş;", "", "xmlResourceName", "oOoooĚoOoooюĚ", "(Ljava/lang/String;)I", "Landroid/net/Uri;", "xmlResource", "oOoOŞoOoO๓Ş", "(Landroid/net/Uri;)I", "Landroid/content/res/Resources;", "Landroid/content/res/Resources;", "resources", "", "Ljava/util/Map;", "resourceIdCache", "Companion", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nXmlFormatDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XmlFormatDecoder.kt\ncom/facebook/imagepipeline/xml/XmlFormatDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,72:1\n1#2:73\n381#3,7:74\n*S KotlinDebug\n*F\n+ 1 XmlFormatDecoder.kt\ncom/facebook/imagepipeline/xml/XmlFormatDecoder\n*L\n45#1:74,7\n*E\n"})
/* loaded from: classes4.dex */
public final class XmlFormatDecoder implements ImageDecoder {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final Resources resources;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final Map resourceIdCache;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int m7855oOoOoOoO(Uri xmlResource) {
        Integer intOrNull;
        if (!oOoOoOoO.m17352O0Oo0O0Oo0(xmlResource) && !oOoOoOoO.m17354O0o00O0o00(xmlResource)) {
            throw new IllegalStateException(("Unsupported uri " + xmlResource).toString());
        }
        List<String> pathSegments = xmlResource.getPathSegments();
        Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
        String str = (String) CollectionsKt.lastOrNull((List) pathSegments);
        if (str != null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        throw new IllegalStateException(("Unable to read resource ID from " + xmlResource.getPath()).toString());
    }

    @Override // com.facebook.imagepipeline.decoder.ImageDecoder
    /* renamed from: oOooOęoOooOၑę */
    public oOOoooOOoo mo7599oOooOoOooO(O0OOoO0OOo encodedImage, int length, O0o00O0o00 qualityInfo, C6521oOooooOooo options) {
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        Intrinsics.checkNotNullParameter(qualityInfo, "qualityInfo");
        Intrinsics.checkNotNullParameter(options, "options");
        try {
            String strM18137Ooo00Ooo00 = encodedImage.m18137Ooo00Ooo00();
            if (strM18137Ooo00Ooo00 == null) {
                throw new IllegalStateException("No source in encoded image");
            }
            Drawable drawable = ResourcesCompat.getDrawable(this.resources, m7856oOooooOooo(strM18137Ooo00Ooo00), null);
            if (drawable != null) {
                return new DefaultCloseableXml(drawable);
            }
            return null;
        } catch (Throwable th) {
            oOooOoOooO.m17230O0O0oO0O0o("XmlFormatDecoder", "Cannot decode xml", th);
            return null;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int m7856oOooooOooo(String xmlResourceName) {
        Map map = this.resourceIdCache;
        Object objValueOf = map.get(xmlResourceName);
        if (objValueOf == null) {
            Uri uri = Uri.parse(xmlResourceName);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            objValueOf = Integer.valueOf(m7855oOoOoOoO(uri));
            map.put(xmlResourceName, objValueOf);
        }
        return ((Number) objValueOf).intValue();
    }
}
