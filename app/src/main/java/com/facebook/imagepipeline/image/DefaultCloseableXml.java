package com.facebook.imagepipeline.image;

import android.graphics.drawable.Drawable;
import com.thinkup.expressad.foundation.m0.mn;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p273oOo00oOo00.O00ooO00oo;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/facebook/imagepipeline/image/DefaultCloseableXml;", "LoOo00ǦoOo00ႎǦ/O00ooťO00ooӂť;", "Lcom/facebook/imagepipeline/image/CloseableXml;", "Landroid/graphics/drawable/Drawable;", mn.n, "<init>", "(Landroid/graphics/drawable/Drawable;)V", "", "close", "()V", "", "isClosed", "()Z", "O00ooťO00ooӂť", "Landroid/graphics/drawable/Drawable;", "O0O0oŦO0O0oࢼŦ", "Z", "closed", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultCloseableXml.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultCloseableXml.kt\ncom/facebook/imagepipeline/image/DefaultCloseableXml\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
/* loaded from: classes4.dex */
public final class DefaultCloseableXml extends O00ooO00oo implements CloseableXml {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public Drawable drawable;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public boolean closed;

    public DefaultCloseableXml(Drawable drawable) {
        this.drawable = drawable;
    }

    @Override // p273oOo00oOo00.oOOoooOOoo, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.drawable = null;
        this.closed = true;
    }

    @Override // p273oOo00oOo00.oOOoooOOoo
    /* renamed from: isClosed, reason: from getter */
    public boolean getClosed() {
        return this.closed;
    }
}
