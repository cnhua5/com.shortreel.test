package com.shortreel.drama.work.collection;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.QuickAdapterHelper;
import com.chad.library.adapter4.layoutmanager.QuickGridLayoutManager;
import com.chad.library.adapter4.loadState.LoadState;
import com.chad.library.adapter4.loadState.trailing.TrailingLoadStateAdapter;
import com.shortreel.base.util.basic.MCommonActivity;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.ItemDecoration.GridItemDecoration;
import com.shortreel.base.util.utils.UiUtils;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.drama.databinding.ReelactActivityCollectionBrowserBinding;
import com.shortreel.drama.work.collection.CollectionBrowserActivity;
import com.shortreel.drama.work.dramaU.ReelsModel;
import com.shortreel.drama.work.dramaU.oOOoooOOoo;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo;
import p246oO0OoO0O.AbstractC6497oOooooOooo;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0004R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/shortreel/drama/work/collection/CollectionBrowserActivity;", "Lcom/shortreel/base/util/basic/MCommonActivity;", "LOo00̥Oo00ழ̥/O0OooūO0Oooېū;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onDestroy", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "O0o0OŮO0o0OࢎŮ", "Lcom/shortreel/drama/databinding/ReelactActivityCollectionBrowserBinding;", "O0O0oŦO0O0oࢼŦ", "Lcom/shortreel/drama/databinding/ReelactActivityCollectionBrowserBinding;", "viewBinding", "Lcom/shortreel/drama/work/collection/CollectionAdapter;", "O0OOoŨO0OOoચŨ", "Lcom/shortreel/drama/work/collection/CollectionAdapter;", "CollectionAdapter", "Lcom/chad/library/adapter4/QuickAdapterHelper;", "O0Oo0ũO0Oo0ಒũ", "Lcom/chad/library/adapter4/QuickAdapterHelper;", "quickAdapterHelper", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CollectionBrowserActivity extends MCommonActivity implements InterfaceViewOnClickListenerC1153O0OooO0Ooo {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public ReelactActivityCollectionBrowserBinding viewBinding;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public CollectionAdapter CollectionAdapter;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and from kotlin metadata */
    public QuickAdapterHelper quickAdapterHelper;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final void m12719O0o0oO0o0o(CollectionBrowserActivity collectionBrowserActivity, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ReelsModel reelsModel = (ReelsModel) it.next();
            if (reelsModel.shortPlay != null) {
                arrayList.add(reelsModel);
            }
        }
        CollectionAdapter collectionAdapter = collectionBrowserActivity.CollectionAdapter;
        Intrinsics.checkNotNull(collectionAdapter);
        BaseQuickAdapter.m7014Oooo0Oooo0(collectionAdapter, arrayList, null, 2, null);
        QuickAdapterHelper quickAdapterHelper = collectionBrowserActivity.quickAdapterHelper;
        Intrinsics.checkNotNull(quickAdapterHelper);
        quickAdapterHelper.m7051O00ooO00oo(new LoadState.NotLoading(true));
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static final void m12720O0oO0O0oO0(final CollectionBrowserActivity collectionBrowserActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "baseQuickAdapter");
        ReelsModel reelsModel = (ReelsModel) baseQuickAdapter.getItem(i);
        if (reelsModel != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(reelsModel.id));
            oOOoooOOoo.m12749OoOO0OoOO0(arrayList, new PSSDK.FeedListResultListener() { // from class: com.shortreel.drama.work.collection.CollectionBrowserActivity$onCreate$2$1
                @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
                public void onFail(PSSDK.ErrorInfo errorInfo) {
                    Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                }

                @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
                public void onSuccess(PSSDK.FeedListLoadResult<ShortPlay> feedListLoadResult) {
                    Intrinsics.checkNotNullParameter(feedListLoadResult, "feedListLoadResult");
                    List<ShortPlay> list = feedListLoadResult.dataList;
                    if (list == null || list.isEmpty()) {
                        return;
                    }
                    AbstractC6497oOooooOooo.m17938oOoOoOoO(this.f14544oOooOoOooO, "startPlayDrama", feedListLoadResult.dataList.get(0));
                }
            });
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m12721O0o0OO0o0O() {
        oOOoooOOoo.m12728O0OooO0Ooo(new CommonCallBack() { // from class: O0o̿O0oխ̿.oOoooĚoOoooюĚ
            @Override // com.shortreel.base.util.utils.CommonCallBack
            public final void onResult(Object obj) {
                CollectionBrowserActivity.m12719O0o0oO0o0o(this.f1313oOooOoOooO, (List) obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ReelactActivityCollectionBrowserBinding reelactActivityCollectionBrowserBinding = this.viewBinding;
        if (reelactActivityCollectionBrowserBinding == null) {
            return;
        }
        Intrinsics.checkNotNull(reelactActivityCollectionBrowserBinding);
        if (v == reelactActivityCollectionBrowserBinding.f14168oOooooOooo) {
            finish();
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(savedInstanceState);
        ReelactActivityCollectionBrowserBinding reelactActivityCollectionBrowserBindingM12454oOoOoOoO = ReelactActivityCollectionBrowserBinding.m12454oOoOoOoO(getLayoutInflater());
        this.viewBinding = reelactActivityCollectionBrowserBindingM12454oOoOoOoO;
        Intrinsics.checkNotNull(reelactActivityCollectionBrowserBindingM12454oOoOoOoO);
        setContentView(reelactActivityCollectionBrowserBindingM12454oOoOoOoO.getRoot());
        ReelactActivityCollectionBrowserBinding reelactActivityCollectionBrowserBinding = this.viewBinding;
        Intrinsics.checkNotNull(reelactActivityCollectionBrowserBinding);
        View viewStatusBar = reelactActivityCollectionBrowserBinding.f14164O000oO000o;
        Intrinsics.checkNotNullExpressionValue(viewStatusBar, "viewStatusBar");
        UiUtils.m12254oOooooOooo(viewStatusBar);
        ReelactActivityCollectionBrowserBinding reelactActivityCollectionBrowserBinding2 = this.viewBinding;
        Intrinsics.checkNotNull(reelactActivityCollectionBrowserBinding2);
        reelactActivityCollectionBrowserBinding2.f14166oOoOoOoO.setLayoutManager(new QuickGridLayoutManager(this, 3));
        GridItemDecoration gridItemDecoration = new GridItemDecoration(PhoneUtils.m12277oOooOoOooO(5.0f), false);
        gridItemDecoration.m12237oOooOoOooO(0, 0);
        ReelactActivityCollectionBrowserBinding reelactActivityCollectionBrowserBinding3 = this.viewBinding;
        Intrinsics.checkNotNull(reelactActivityCollectionBrowserBinding3);
        reelactActivityCollectionBrowserBinding3.f14166oOoOoOoO.addItemDecoration(gridItemDecoration);
        CollectionAdapter collectionAdapter = new CollectionAdapter();
        this.CollectionAdapter = collectionAdapter;
        Intrinsics.checkNotNull(collectionAdapter);
        this.quickAdapterHelper = new QuickAdapterHelper.Builder(collectionAdapter).m7056oOoOoOoO(new TrailingLoadStateAdapter.OnTrailingListener() { // from class: com.shortreel.drama.work.collection.CollectionBrowserActivity.onCreate.1
            @Override // com.chad.library.adapter4.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
            /* renamed from: oOoOŞoOoO๓Ş */
            public void mo7118oOoOoOoO() {
            }

            @Override // com.chad.library.adapter4.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
            /* renamed from: oOooOęoOooOၑę */
            public void mo7119oOooOoOooO() {
            }

            @Override // com.chad.library.adapter4.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
            /* renamed from: oOoooĚoOoooюĚ */
            public /* bridge */ boolean mo7120oOooooOooo() {
                return super.mo7120oOooooOooo();
            }
        }).m7057oOooOoOooO();
        ReelactActivityCollectionBrowserBinding reelactActivityCollectionBrowserBinding4 = this.viewBinding;
        Intrinsics.checkNotNull(reelactActivityCollectionBrowserBinding4);
        RecyclerView recyclerView = reelactActivityCollectionBrowserBinding4.f14166oOoOoOoO;
        QuickAdapterHelper quickAdapterHelper = this.quickAdapterHelper;
        Intrinsics.checkNotNull(quickAdapterHelper);
        recyclerView.setAdapter(quickAdapterHelper.getMAdapter());
        CollectionAdapter collectionAdapter2 = this.CollectionAdapter;
        Intrinsics.checkNotNull(collectionAdapter2);
        collectionAdapter2.m7038Ooo0OOoo0O(new BaseQuickAdapter.OnItemClickListener() { // from class: O0o̿O0oխ̿.oOooOęoOooOၑę
            @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemClickListener
            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
            public final void mo1093oOooooOooo(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                CollectionBrowserActivity.m12720O0oO0O0oO0(this.f1312oOooOoOooO, baseQuickAdapter, view, i);
            }
        });
        ReelactActivityCollectionBrowserBinding reelactActivityCollectionBrowserBinding5 = this.viewBinding;
        Intrinsics.checkNotNull(reelactActivityCollectionBrowserBinding5);
        viewClick(reelactActivityCollectionBrowserBinding5.f14168oOooooOooo);
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.viewBinding = null;
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m12721O0o0OO0o0O();
    }

    @Override // p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo
    public /* bridge */ /* synthetic */ void viewClick(View... viewArr) {
        super.viewClick(viewArr);
    }
}
