package com.facebook.imagepipeline.core;

import kotlin.Lazy;
import kotlin.Metadata;
import p215o0o0Oo0o0O.InterfaceC6390O0o0OO0o0O;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001b\u0010\u0007\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0005\u001a\u0004\b\u0006\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/facebook/imagepipeline/core/DiskCachesStoreFactory;", "Lo0o0Oƾo0o0Oĉƾ/O0o0OŮO0o0OࢎŮ;", "Lcom/facebook/imagepipeline/core/DiskCachesStore;", "oOooOęoOooOၑę", "()Lcom/facebook/imagepipeline/core/DiskCachesStore;", "Lkotlin/Lazy;", "oOoooĚoOoooюĚ", "diskCachesStore", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class DiskCachesStoreFactory implements InterfaceC6390O0o0OO0o0O {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final Lazy diskCachesStore;

    @Override // p215o0o0Oo0o0O.InterfaceC6390O0o0OO0o0O
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public DiskCachesStore get() {
        return m7538oOooooOooo();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final DiskCachesStore m7538oOooooOooo() {
        return (DiskCachesStore) this.diskCachesStore.getValue();
    }
}
