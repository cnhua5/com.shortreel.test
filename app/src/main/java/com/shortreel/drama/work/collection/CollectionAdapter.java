package com.shortreel.drama.work.collection;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.viewholder.QuickViewHolder;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;
import com.shortreel.drama.R$string;
import com.shortreel.drama.work.dramaU.ReelsModel;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/shortreel/drama/work/collection/CollectionAdapter;", "Lcom/chad/library/adapter4/BaseQuickAdapter;", "Lcom/shortreel/drama/work/dramaU/ReelsModel;", "Lcom/chad/library/adapter4/viewholder/QuickViewHolder;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "viewGroup", "", "i", "OooooƞOooooלƞ", "(Landroid/content/Context;Landroid/view/ViewGroup;I)Lcom/chad/library/adapter4/viewholder/QuickViewHolder;", "quickViewHolder", "reelsModel", "", "OoooƝOoooैƝ", "(Lcom/chad/library/adapter4/viewholder/QuickViewHolder;ILcom/shortreel/drama/work/dramaU/ReelsModel;)V", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CollectionAdapter extends BaseQuickAdapter<ReelsModel, QuickViewHolder> {
    public CollectionAdapter() {
        super(null, null, 3, null);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public QuickViewHolder mo6995OoO0OoO0(Context context, ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return new QuickViewHolder(R$layout.reelact_im_collection, viewGroup);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo6993Oo0o0Oo0o0(QuickViewHolder quickViewHolder, int i, ReelsModel reelsModel) {
        Intrinsics.checkNotNullParameter(quickViewHolder, "quickViewHolder");
        if ((reelsModel != null ? reelsModel.shortPlay : null) == null) {
            return;
        }
        ShortPlay shortPlay = reelsModel.shortPlay;
        ImageView imageView = (ImageView) quickViewHolder.m7124oOooOoOooO(R$id.cover);
        ComponentCallbacks2C2758oOooooOooo.m6898OOo0OOo0(imageView).m6733O0oo0O0oo0(shortPlay.coverImage).m6718o0ooo0oo(imageView);
        quickViewHolder.m7123oOoOoOoO(R$id.tv_title, shortPlay.title);
        int i2 = R$id.tv_desc;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = m7026O0ooO0oo().getString(R$string.reelact_posi_current_all);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(reelsModel.playPosition), Integer.valueOf(shortPlay.total)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        quickViewHolder.m7123oOoOoOoO(i2, str);
        ArrayList<ShortPlay.ShortPlayCategory> arrayList = shortPlay.categories;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        quickViewHolder.m7123oOoOoOoO(R$id.tv_tag, shortPlay.categories.get(0).name);
    }
}
