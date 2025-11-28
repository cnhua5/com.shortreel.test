package com.chad.library.adapter4;

import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.loadState.LoadState;
import com.chad.library.adapter4.loadState.leading.LeadingLoadStateAdapter;
import com.chad.library.adapter4.loadState.trailing.DefaultTrailingLoadStateAdapter;
import com.chad.library.adapter4.loadState.trailing.TrailingLoadStateAdapter;
import com.thinkup.expressad.foundation.on.on.o.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00013B=\b\u0002\u0012\u000e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\u00002\u000e\u0010\f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR4\u0010 \u001a\"\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00020\u001dj\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002`\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001fR4\u0010!\u001a\"\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00020\u001dj\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002`\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001fR\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0011\u0010\f\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010,R$\u00102\u001a\u00020-2\u0006\u0010.\u001a\u00020-8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b#\u00101¨\u00064"}, d2 = {"Lcom/chad/library/adapter4/QuickAdapterHelper;", "", "Lcom/chad/library/adapter4/BaseQuickAdapter;", "contentAdapter", "Lcom/chad/library/adapter4/loadState/leading/LeadingLoadStateAdapter;", "leadingLoadStateAdapter", "Lcom/chad/library/adapter4/loadState/trailing/TrailingLoadStateAdapter;", "trailingLoadStateAdapter", "Landroidx/recyclerview/widget/ConcatAdapter$Config;", m.nno, "<init>", "(Lcom/chad/library/adapter4/BaseQuickAdapter;Lcom/chad/library/adapter4/loadState/leading/LeadingLoadStateAdapter;Lcom/chad/library/adapter4/loadState/trailing/TrailingLoadStateAdapter;Landroidx/recyclerview/widget/ConcatAdapter$Config;)V", "adapter", "oOoooĚoOoooюĚ", "(Lcom/chad/library/adapter4/BaseQuickAdapter;)Lcom/chad/library/adapter4/QuickAdapterHelper;", "", "index", "oOooOęoOooOၑę", "(ILcom/chad/library/adapter4/BaseQuickAdapter;)Lcom/chad/library/adapter4/QuickAdapterHelper;", "Lcom/chad/library/adapter4/BaseQuickAdapter;", "getContentAdapter", "()Lcom/chad/library/adapter4/BaseQuickAdapter;", "Lcom/chad/library/adapter4/loadState/leading/LeadingLoadStateAdapter;", "oOOooşoOOooವş", "()Lcom/chad/library/adapter4/loadState/leading/LeadingLoadStateAdapter;", "oOoOŞoOoO๓Ş", "Lcom/chad/library/adapter4/loadState/trailing/TrailingLoadStateAdapter;", "O000oŠO000o͗Š", "()Lcom/chad/library/adapter4/loadState/trailing/TrailingLoadStateAdapter;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "mBeforeList", "mAfterList", "Landroidx/recyclerview/widget/ConcatAdapter;", "O00ooťO00ooӂť", "Landroidx/recyclerview/widget/ConcatAdapter;", "mAdapter", "Lcom/chad/library/adapter4/BaseQuickAdapter$OnViewAttachStateChangeListener;", "O0O0oŦO0O0oࢼŦ", "Lcom/chad/library/adapter4/BaseQuickAdapter$OnViewAttachStateChangeListener;", "firstAdapterOnViewAttachChangeListener", "O0OOoŨO0OOoચŨ", "lastAdapterOnViewAttachChangeListener", "()Landroidx/recyclerview/widget/ConcatAdapter;", "Lcom/chad/library/adapter4/loadState/LoadState;", "value", "getTrailingLoadState", "()Lcom/chad/library/adapter4/loadState/LoadState;", "(Lcom/chad/library/adapter4/loadState/LoadState;)V", "trailingLoadState", "Builder", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickAdapterHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickAdapterHelper.kt\ncom/chad/library/adapter4/QuickAdapterHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,446:1\n1#2:447\n1869#3,2:448\n1869#3,2:450\n*S KotlinDebug\n*F\n+ 1 QuickAdapterHelper.kt\ncom/chad/library/adapter4/QuickAdapterHelper\n*L\n196#1:448,2\n264#1:450,2\n*E\n"})
/* loaded from: classes4.dex */
public final class QuickAdapterHelper {

    /* renamed from: O000oŠO000o͗Š, reason: from kotlin metadata */
    public final ArrayList mAfterList;

    /* renamed from: O00ooťO00ooӂť, reason: from kotlin metadata */
    public final ConcatAdapter mAdapter;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: from kotlin metadata */
    public BaseQuickAdapter.OnViewAttachStateChangeListener firstAdapterOnViewAttachChangeListener;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: from kotlin metadata */
    public BaseQuickAdapter.OnViewAttachStateChangeListener lastAdapterOnViewAttachChangeListener;

    /* renamed from: oOOooşoOOooವş, reason: from kotlin metadata */
    public final ArrayList mBeforeList;

    /* renamed from: oOoOŞoOoO๓Ş, reason: from kotlin metadata */
    public final TrailingLoadStateAdapter trailingLoadStateAdapter;

    /* renamed from: oOooOęoOooOၑę, reason: from kotlin metadata */
    public final BaseQuickAdapter contentAdapter;

    /* renamed from: oOoooĚoOoooюĚ, reason: from kotlin metadata */
    public final LeadingLoadStateAdapter leadingLoadStateAdapter;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R\u001c\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u001c\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/chad/library/adapter4/QuickAdapterHelper$Builder;", "", "Lcom/chad/library/adapter4/BaseQuickAdapter;", "contentAdapter", "<init>", "(Lcom/chad/library/adapter4/BaseQuickAdapter;)V", "Lcom/chad/library/adapter4/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "loadMoreListener", "oOoOŞoOoO๓Ş", "(Lcom/chad/library/adapter4/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;)Lcom/chad/library/adapter4/QuickAdapterHelper$Builder;", "Lcom/chad/library/adapter4/QuickAdapterHelper;", "oOooOęoOooOၑę", "()Lcom/chad/library/adapter4/QuickAdapterHelper;", "Lcom/chad/library/adapter4/loadState/trailing/TrailingLoadStateAdapter;", "oOoooĚoOoooюĚ", "()Lcom/chad/library/adapter4/loadState/trailing/TrailingLoadStateAdapter;", "Lcom/chad/library/adapter4/BaseQuickAdapter;", "Lcom/chad/library/adapter4/loadState/leading/LeadingLoadStateAdapter;", "Lcom/chad/library/adapter4/loadState/leading/LeadingLoadStateAdapter;", "leadingLoadStateAdapter", "Lcom/chad/library/adapter4/loadState/trailing/TrailingLoadStateAdapter;", "trailingLoadStateAdapter", "Landroidx/recyclerview/widget/ConcatAdapter$Config;", "oOOooşoOOooವş", "Landroidx/recyclerview/widget/ConcatAdapter$Config;", m.nno, "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        /* renamed from: oOOooşoOOooವş, reason: from kotlin metadata */
        public ConcatAdapter.Config com.thinkup.expressad.foundation.on.on.o.m.nno java.lang.String;

        /* renamed from: oOoOŞoOoO๓Ş, reason: from kotlin metadata */
        public TrailingLoadStateAdapter trailingLoadStateAdapter;

        /* renamed from: oOooOęoOooOၑę, reason: from kotlin metadata */
        public final BaseQuickAdapter contentAdapter;

        /* renamed from: oOoooĚoOoooюĚ, reason: from kotlin metadata */
        public LeadingLoadStateAdapter leadingLoadStateAdapter;

        public Builder(BaseQuickAdapter contentAdapter) {
            Intrinsics.checkNotNullParameter(contentAdapter, "contentAdapter");
            this.contentAdapter = contentAdapter;
            ConcatAdapter.Config DEFAULT = ConcatAdapter.Config.DEFAULT;
            Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            this.com.thinkup.expressad.foundation.on.on.o.m.nno java.lang.String = DEFAULT;
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public final Builder m7056oOoOoOoO(TrailingLoadStateAdapter.OnTrailingListener loadMoreListener) {
            m7058oOooooOooo().m7117O0oO0O0oO0(loadMoreListener);
            return this;
        }

        /* renamed from: oOooOęoOooOၑę */
        public final QuickAdapterHelper m7057oOooOoOooO() {
            return new QuickAdapterHelper(this.contentAdapter, this.leadingLoadStateAdapter, this.trailingLoadStateAdapter, this.com.thinkup.expressad.foundation.on.on.o.m.nno java.lang.String, null);
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public final TrailingLoadStateAdapter m7058oOooooOooo() {
            TrailingLoadStateAdapter trailingLoadStateAdapter = this.trailingLoadStateAdapter;
            if (trailingLoadStateAdapter != null) {
                return trailingLoadStateAdapter;
            }
            DefaultTrailingLoadStateAdapter defaultTrailingLoadStateAdapter = new DefaultTrailingLoadStateAdapter(false, 1, null);
            this.trailingLoadStateAdapter = defaultTrailingLoadStateAdapter;
            return defaultTrailingLoadStateAdapter;
        }
    }

    public /* synthetic */ QuickAdapterHelper(BaseQuickAdapter baseQuickAdapter, LeadingLoadStateAdapter leadingLoadStateAdapter, TrailingLoadStateAdapter trailingLoadStateAdapter, ConcatAdapter.Config config, DefaultConstructorMarker defaultConstructorMarker) {
        this(baseQuickAdapter, leadingLoadStateAdapter, trailingLoadStateAdapter, config);
    }

    /* renamed from: O000oŠO000o͗Š, reason: from getter */
    public final TrailingLoadStateAdapter getTrailingLoadStateAdapter() {
        return this.trailingLoadStateAdapter;
    }

    /* renamed from: O00ooťO00ooӂť */
    public final void m7051O00ooO00oo(LoadState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        TrailingLoadStateAdapter trailingLoadStateAdapter = this.trailingLoadStateAdapter;
        if (trailingLoadStateAdapter != null) {
            trailingLoadStateAdapter.m7085O0O0oO0O0o(value);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: from getter */
    public final LeadingLoadStateAdapter getLeadingLoadStateAdapter() {
        return this.leadingLoadStateAdapter;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: from getter */
    public final ConcatAdapter getMAdapter() {
        return this.mAdapter;
    }

    /* renamed from: oOooOęoOooOၑę */
    public final QuickAdapterHelper m7054oOooOoOooO(int index, BaseQuickAdapter adapter) {
        BaseQuickAdapter.OnViewAttachStateChangeListener onViewAttachStateChangeListener;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (index < 0 || index > this.mBeforeList.size()) {
            throw new IndexOutOfBoundsException("Index must be between 0 and " + this.mBeforeList.size() + ". Given:" + index);
        }
        if (index == 0 && (onViewAttachStateChangeListener = this.firstAdapterOnViewAttachChangeListener) != null) {
            if (this.mBeforeList.isEmpty()) {
                this.contentAdapter.m7034OoOoOOoOoO(onViewAttachStateChangeListener);
            } else {
                ((BaseQuickAdapter) CollectionsKt.first((List) this.mBeforeList)).m7034OoOoOOoOoO(onViewAttachStateChangeListener);
            }
            adapter.m7022O0OooO0Ooo(onViewAttachStateChangeListener);
        }
        if (this.leadingLoadStateAdapter != null) {
            index++;
        }
        if (this.mAdapter.addAdapter(index, adapter)) {
            this.mBeforeList.add(adapter);
        }
        return this;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final QuickAdapterHelper m7055oOooooOooo(BaseQuickAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        m7054oOooOoOooO(this.mBeforeList.size(), adapter);
        return this;
    }

    public QuickAdapterHelper(BaseQuickAdapter baseQuickAdapter, LeadingLoadStateAdapter leadingLoadStateAdapter, TrailingLoadStateAdapter trailingLoadStateAdapter, ConcatAdapter.Config config) {
        this.contentAdapter = baseQuickAdapter;
        this.leadingLoadStateAdapter = leadingLoadStateAdapter;
        this.trailingLoadStateAdapter = trailingLoadStateAdapter;
        this.mBeforeList = new ArrayList(0);
        this.mAfterList = new ArrayList(0);
        ConcatAdapter concatAdapter = new ConcatAdapter(config, (RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) new RecyclerView.Adapter[0]);
        this.mAdapter = concatAdapter;
        if (leadingLoadStateAdapter != null) {
            concatAdapter.addAdapter(leadingLoadStateAdapter);
            BaseQuickAdapter.OnViewAttachStateChangeListener onViewAttachStateChangeListener = new BaseQuickAdapter.OnViewAttachStateChangeListener() { // from class: com.chad.library.adapter4.QuickAdapterHelper$1$1
                @Override // com.chad.library.adapter4.BaseQuickAdapter.OnViewAttachStateChangeListener
                /* renamed from: oOooOęoOooOၑę */
                public void mo7045oOooOoOooO(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                }

                @Override // com.chad.library.adapter4.BaseQuickAdapter.OnViewAttachStateChangeListener
                /* renamed from: oOoooĚoOoooюĚ */
                public void mo7046oOooooOooo(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    this.f8391oOooOoOooO.getLeadingLoadStateAdapter().m7096O0Oo0O0Oo0(holder.getBindingAdapterPosition());
                }
            };
            baseQuickAdapter.m7022O0OooO0Ooo(onViewAttachStateChangeListener);
            this.firstAdapterOnViewAttachChangeListener = onViewAttachStateChangeListener;
        }
        concatAdapter.addAdapter(baseQuickAdapter);
        if (trailingLoadStateAdapter != null) {
            concatAdapter.addAdapter(trailingLoadStateAdapter);
            BaseQuickAdapter.OnViewAttachStateChangeListener onViewAttachStateChangeListener2 = new BaseQuickAdapter.OnViewAttachStateChangeListener() { // from class: com.chad.library.adapter4.QuickAdapterHelper$2$1
                @Override // com.chad.library.adapter4.BaseQuickAdapter.OnViewAttachStateChangeListener
                /* renamed from: oOooOęoOooOၑę */
                public void mo7045oOooOoOooO(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                }

                @Override // com.chad.library.adapter4.BaseQuickAdapter.OnViewAttachStateChangeListener
                /* renamed from: oOoooĚoOoooюĚ */
                public void mo7046oOooooOooo(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    TrailingLoadStateAdapter trailingLoadStateAdapter2 = this.f8392oOooOoOooO.getTrailingLoadStateAdapter();
                    RecyclerView.Adapter<? extends RecyclerView.ViewHolder> bindingAdapter = holder.getBindingAdapter();
                    trailingLoadStateAdapter2.m7114O0Oo0O0Oo0(bindingAdapter != null ? bindingAdapter.getItemCount() : 0, holder.getBindingAdapterPosition());
                }
            };
            baseQuickAdapter.m7022O0OooO0Ooo(onViewAttachStateChangeListener2);
            this.lastAdapterOnViewAttachChangeListener = onViewAttachStateChangeListener2;
        }
    }
}
