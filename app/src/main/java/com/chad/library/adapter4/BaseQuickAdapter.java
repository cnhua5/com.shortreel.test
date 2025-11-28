package com.chad.library.adapter4;

import android.animation.Animator;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.animation.AlphaInAnimation;
import com.chad.library.adapter4.animation.ItemAnimator;
import com.chad.library.adapter4.util.AdapterUtilsKt;
import com.chad.library.adapter4.viewholder.StateLayoutVH;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.on.on.o.m;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010!\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u001c\b&\u0018\u0000 \u00ad\u0001*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\b\u0012\u0004\u0012\u00020\u00030\u0005:\u000e®\u0001¯\u0001°\u0001±\u0001²\u0001³\u0001\u00ad\u0001B)\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H$¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001a\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\u0018\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00018\u0000H$¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010\u001d\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u00012\u0006\u0010\u0018\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00018\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\u00142\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014¢\u0006\u0004\b \u0010!J%\u0010#\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0014¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b)\u0010*J\u001d\u0010+\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b+\u0010,J+\u0010+\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010-¢\u0006\u0004\b+\u0010.J\u0017\u00100\u001a\u00020/2\u0006\u0010\u0018\u001a\u00020\u0014H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0017¢\u0006\u0004\b2\u0010\u000fJ\u0017\u00103\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0017¢\u0006\u0004\b3\u0010\u000fJ\u0017\u00106\u001a\u00020\r2\u0006\u00105\u001a\u000204H\u0017¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\r2\u0006\u00105\u001a\u000204H\u0017¢\u0006\u0004\b8\u00107J\u001f\u0010:\u001a\u00020\r2\u0006\u00109\u001a\u00028\u00012\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b:\u0010,J\u001f\u0010=\u001a\u00020\r2\u0006\u0010<\u001a\u00020;2\u0006\u0010\u0018\u001a\u00020\u0014H\u0014¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020?2\u0006\u0010<\u001a\u00020;2\u0006\u0010\u0018\u001a\u00020\u0014H\u0014¢\u0006\u0004\b@\u0010AJ\u001f\u0010B\u001a\u00020\r2\u0006\u0010<\u001a\u00020;2\u0006\u0010\u0018\u001a\u00020\u0014H\u0014¢\u0006\u0004\bB\u0010>J\u001f\u0010C\u001a\u00020?2\u0006\u0010<\u001a\u00020;2\u0006\u0010\u0018\u001a\u00020\u0014H\u0014¢\u0006\u0004\bC\u0010AJ\u0017\u0010E\u001a\u00020?2\u0006\u0010D\u001a\u00020\u0014H\u0016¢\u0006\u0004\bE\u0010FJ\u0019\u0010G\u001a\u00028\u00002\b\b\u0001\u0010\u0018\u001a\u00020\u0014H\u0016¢\u0006\u0004\bG\u0010HJ\u001b\u0010I\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010\u0018\u001a\u00020\u0014H\u0016¢\u0006\u0004\bI\u0010HJ\u001d\u0010J\u001a\u00020?2\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\bJ\u0010KJ\u001f\u0010N\u001a\u00020\r2\u0006\u0010M\u001a\u00020L2\u0006\u0010\f\u001a\u00020\u0003H\u0014¢\u0006\u0004\bN\u0010OJ+\u0010R\u001a\u00020\r2\f\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\bR\u0010SJ+\u0010V\u001a\u00020\r2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00062\n\b\u0002\u0010U\u001a\u0004\u0018\u00010TH\u0017¢\u0006\u0004\bV\u0010WJ)\u0010Z\u001a\u00020\r2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000X2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010TH\u0017¢\u0006\u0004\bZ\u0010[J)\u0010^\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0010]\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\\¢\u0006\u0004\b^\u0010_J1\u0010b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0001\u0010`\u001a\u00020\u00142\f\u0010]\u001a\b\u0012\u0004\u0012\u00028\u00000a¢\u0006\u0004\bb\u0010cJ!\u0010e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010]\u001a\u00020d¢\u0006\u0004\be\u0010fJ\u0015\u0010g\u001a\u00020\r2\u0006\u0010]\u001a\u00020d¢\u0006\u0004\bg\u0010hR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010m\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u001e\u0010p\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u001e\u0010s\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010rR$\u0010w\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000a\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR$\u0010y\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000x\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010vR\u001e\u0010z\u001a\n\u0012\u0004\u0012\u00020d\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010jR\u001c\u0010}\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010|R\u0019\u0010\u0080\u0001\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR2\u0010\u0084\u0001\u001a\u00020?2\u0007\u0010\u0081\u0001\u001a\u00020?8\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R6\u0010\u008e\u0001\u001a\u0004\u0018\u00010;2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010;8\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R)\u0010\u0090\u0001\u001a\u00020?8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0083\u0001\u001a\u0006\b\u0090\u0001\u0010\u0085\u0001\"\u0006\b\u0091\u0001\u0010\u0087\u0001R(\u0010\u0094\u0001\u001a\u00020?8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bJ\u0010\u0083\u0001\u001a\u0006\b\u0092\u0001\u0010\u0085\u0001\"\u0006\b\u0093\u0001\u0010\u0087\u0001R)\u0010\u0096\u0001\u001a\u00020?8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0083\u0001\u001a\u0006\b\u0096\u0001\u0010\u0085\u0001\"\u0006\b\u0097\u0001\u0010\u0087\u0001R8\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u0098\u00012\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001d\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000-8BX\u0082\u0004¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001R5\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b£\u0001\u0010¡\u0001\"\u0006\b¤\u0001\u0010¥\u0001R\u0013\u00105\u001a\u0002048F¢\u0006\b\u001a\u0006\b¦\u0001\u0010§\u0001R\u0013\u0010\u0011\u001a\u00020\u00108F¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010¨\u0001R2\u0010©\u0001\u001a\u00020?2\u0007\u0010\u0081\u0001\u001a\u00020?8F@FX\u0087\u000e¢\u0006\u0018\u0012\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b©\u0001\u0010\u0085\u0001\"\u0006\bª\u0001\u0010\u0087\u0001¨\u0006´\u0001"}, d2 = {"Lcom/chad/library/adapter4/BaseQuickAdapter;", "", "T", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "", "_items", "Landroidx/recyclerview/widget/AsyncDifferConfig;", m.nno, "<init>", "(Ljava/util/List;Landroidx/recyclerview/widget/AsyncDifferConfig;)V", "holder", "", "OoOooƔOoOooғƔ", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "parent", "", "viewType", "OoO0ƊOoO0јƊ", "(Landroid/content/Context;Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", m.nom, "item", "Oo0o0ƄOo0o0కƄ", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/lang/Object;)V", "payloads", "Oo0oOƆOo0oOࡂƆ", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/lang/Object;Ljava/util/List;)V", "items", "O0oooŷO0oooـŷ", "(Ljava/util/List;)I", "list", "OOo0ŻOOo0૭Ż", "(ILjava/util/List;)I", "getItemCount", "()I", "getItemViewType", "(I)I", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "", "getItemId", "(I)J", "onViewAttachedToWindow", "onViewDetachedFromWindow", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "viewHolder", "O0o00ŬO0o00̹Ŭ", "Landroid/view/View;", "v", "OoOO0ƏOoOO0ҞƏ", "(Landroid/view/View;I)V", "", "OoOoƒOoOoतƒ", "(Landroid/view/View;I)Z", "OoO0oƋOoO0oǯƋ", "OoO0OƌOoO0Oҏƌ", "itemType", "Oo0OoƃOo0Oo෦ƃ", "(I)Z", "getItem", "(I)Ljava/lang/Object;", "OOOoźOOOoօź", "O0oOoųO0oOoৈų", "(Ljava/util/List;)Z", "Landroid/animation/Animator;", mn.om, "OooOoƛOooOo߰ƛ", "(Landroid/animation/Animator;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "previousList", "currentList", "onCurrentListChanged", "(Ljava/util/List;Ljava/util/List;)V", "Ljava/lang/Runnable;", "commitCallback", "submitList", "(Ljava/util/List;Ljava/lang/Runnable;)V", "", "collection", "O0O0oŦO0O0oࢼŦ", "(Ljava/util/Collection;Ljava/lang/Runnable;)V", "Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Ooo0OƗOoo0OઘƗ", "(Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemClickListener;)Lcom/chad/library/adapter4/BaseQuickAdapter;", "id", "Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemChildClickListener;", "O0Oo0ũO0Oo0ಒũ", "(ILcom/chad/library/adapter4/BaseQuickAdapter$OnItemChildClickListener;)Lcom/chad/library/adapter4/BaseQuickAdapter;", "Lcom/chad/library/adapter4/BaseQuickAdapter$OnViewAttachStateChangeListener;", "O0OooūO0Oooېū", "(Lcom/chad/library/adapter4/BaseQuickAdapter$OnViewAttachStateChangeListener;)Lcom/chad/library/adapter4/BaseQuickAdapter;", "OoOoOƓOoOoOಢƓ", "(Lcom/chad/library/adapter4/BaseQuickAdapter$OnViewAttachStateChangeListener;)V", "oOOooşoOOooವş", "Ljava/util/List;", "O000oŠO000o͗Š", "I", "mLastPosition", "O00ooťO00ooӂť", "Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemClickListener;", "mOnItemClickListener", "Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemLongClickListener;", "Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemLongClickListener;", "mOnItemLongClickListener", "Landroid/util/SparseArray;", "O0OOoŨO0OOoચŨ", "Landroid/util/SparseArray;", "mOnItemChildClickArray", "Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemChildLongClickListener;", "mOnItemChildLongClickArray", "mOnViewAttachStateChangeListeners", "Landroidx/recyclerview/widget/AsyncListDiffer;", "Landroidx/recyclerview/widget/AsyncListDiffer;", "mDiffer", "O0o0OŮO0o0OࢎŮ", "Landroidx/recyclerview/widget/RecyclerView;", "_recyclerView", "value", "O0o0oůO0o0oͻů", "Z", "isStateViewEnable", "()Z", "Ooo0oƘOoo0oฑƘ", "(Z)V", "O0oO0űO0oO0ƙű", "Landroid/view/View;", "getStateView", "()Landroid/view/View;", "setStateView", "(Landroid/view/View;)V", "stateView", "O0oOOŲO0oOOࢲŲ", "isUseStateViewSize", "setUseStateViewSize", "getAnimationEnable", "setAnimationEnable", "animationEnable", "O0oo0ŴO0oo0ဉŴ", "isAnimationFirstOnly", "setAnimationFirstOnly", "Lcom/chad/library/adapter4/animation/ItemAnimator;", "O0ooŵO0ooॷŵ", "Lcom/chad/library/adapter4/animation/ItemAnimator;", "getItemAnimation", "()Lcom/chad/library/adapter4/animation/ItemAnimator;", "setItemAnimation", "(Lcom/chad/library/adapter4/animation/ItemAnimator;)V", "itemAnimation", "Oo00oƀOo00oરƀ", "()Ljava/util/List;", "mutableItems", "OOoOŽOOoOࣗŽ", "setItems", "(Ljava/util/List;)V", "Oo0OOƂOo0OOஐƂ", "()Landroidx/recyclerview/widget/RecyclerView;", "()Landroid/content/Context;", "isEmptyViewEnable", "Ooo00ƕOoo00ชƕ", "isEmptyViewEnable$annotations", "()V", "Companion", "AnimationType", "OnViewAttachStateChangeListener", "OnItemClickListener", "OnItemLongClickListener", "OnItemChildClickListener", "OnItemChildLongClickListener", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseQuickAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseQuickAdapter.kt\ncom/chad/library/adapter4/BaseQuickAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1070:1\n1869#2,2:1071\n1869#2,2:1073\n360#2,7:1075\n1#3:1082\n*S KotlinDebug\n*F\n+ 1 BaseQuickAdapter.kt\ncom/chad/library/adapter4/BaseQuickAdapter\n*L\n360#1:1071,2\n367#1:1073,2\n515#1:1075,7\n*E\n"})
/* loaded from: classes4.dex */
public abstract class BaseQuickAdapter<T, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static final int f8359O0oooO0ooo = R$id.BaseQuickAdapter_empty_view;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public int mLastPosition;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public OnItemClickListener mOnItemClickListener;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public OnItemLongClickListener mOnItemLongClickListener;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public SparseArray mOnItemChildClickArray;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and from kotlin metadata */
    public SparseArray mOnItemChildLongClickArray;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and from kotlin metadata */
    public List mOnViewAttachStateChangeListeners;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters and from kotlin metadata */
    public final AsyncListDiffer mDiffer;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and from kotlin metadata */
    public RecyclerView _recyclerView;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters and from kotlin metadata */
    public boolean isStateViewEnable;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters and from kotlin metadata */
    public View stateView;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters and from kotlin metadata */
    public boolean isUseStateViewSize;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters and from kotlin metadata */
    public boolean animationEnable;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters and from kotlin metadata */
    public boolean isAnimationFirstOnly;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters and from kotlin metadata */
    public ItemAnimator itemAnimation;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public List _items;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/chad/library/adapter4/BaseQuickAdapter$AnimationType;", "", "<init>", "(Ljava/lang/String;I)V", "oOOooşoOOooವş", "O000oŠO000o͗Š", "O00ooťO00ooӂť", "O0O0oŦO0O0oࢼŦ", "O0OOoŨO0OOoચŨ", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnimationType {

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public static final /* synthetic */ AnimationType[] f8379O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public static final /* synthetic */ EnumEntries f8380O0OooO0Ooo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static final AnimationType f8381oOOoooOOoo = new AnimationType("AlphaIn", 0);

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final AnimationType f8375O000oO000o = new AnimationType("ScaleIn", 1);

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public static final AnimationType f8376O00ooO00oo = new AnimationType("SlideInBottom", 2);

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public static final AnimationType f8377O0O0oO0O0o = new AnimationType("SlideInLeft", 3);

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public static final AnimationType f8378O0OOoO0OOo = new AnimationType("SlideInRight", 4);

        static {
            AnimationType[] animationTypeArrM7041oOooOoOooO = m7041oOooOoOooO();
            f8379O0Oo0O0Oo0 = animationTypeArrM7041oOooOoOooO;
            f8380O0OooO0Ooo = EnumEntriesKt.enumEntries(animationTypeArrM7041oOooOoOooO);
        }

        public AnimationType(String str, int i) {
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ AnimationType[] m7041oOooOoOooO() {
            return new AnimationType[]{f8381oOOoooOOoo, f8375O000oO000o, f8376O00ooO00oo, f8377O0O0oO0O0o, f8378O0OOoO0OOo};
        }

        public static AnimationType valueOf(String str) {
            return (AnimationType) Enum.valueOf(AnimationType.class, str);
        }

        public static AnimationType[] values() {
            return (AnimationType[]) f8379O0Oo0O0Oo0.clone();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001J1\u0010\n\u001a\u00020\t2\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00028\u0002\u0012\u0002\b\u00030\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemChildClickListener;", "", "T", "Lcom/chad/library/adapter4/BaseQuickAdapter;", "adapter", "Landroid/view/View;", "view", "", m.nom, "", "oOooOęoOooOၑę", "(Lcom/chad/library/adapter4/BaseQuickAdapter;Landroid/view/View;I)V", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnItemChildClickListener<T> {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void mo7042oOooOoOooO(BaseQuickAdapter adapter, View view, int position);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001J1\u0010\n\u001a\u00020\t2\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00028\u0002\u0012\u0002\b\u00030\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemChildLongClickListener;", "", "T", "Lcom/chad/library/adapter4/BaseQuickAdapter;", "adapter", "Landroid/view/View;", "view", "", m.nom, "", "oOooOęoOooOၑę", "(Lcom/chad/library/adapter4/BaseQuickAdapter;Landroid/view/View;I)Z", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnItemChildLongClickListener<T> {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        boolean m7043oOooOoOooO(BaseQuickAdapter adapter, View view, int position);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001J1\u0010\n\u001a\u00020\t2\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00028\u0002\u0012\u0002\b\u00030\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemClickListener;", "", "T", "Lcom/chad/library/adapter4/BaseQuickAdapter;", "adapter", "Landroid/view/View;", "view", "", m.nom, "", "oOoooĚoOoooюĚ", "(Lcom/chad/library/adapter4/BaseQuickAdapter;Landroid/view/View;I)V", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnItemClickListener<T> {
        /* renamed from: oOoooĚoOoooюĚ */
        void mo1093oOooooOooo(BaseQuickAdapter adapter, View view, int position);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001J1\u0010\n\u001a\u00020\t2\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00028\u0002\u0012\u0002\b\u00030\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/chad/library/adapter4/BaseQuickAdapter$OnItemLongClickListener;", "", "T", "Lcom/chad/library/adapter4/BaseQuickAdapter;", "adapter", "Landroid/view/View;", "view", "", m.nom, "", "oOooOęoOooOၑę", "(Lcom/chad/library/adapter4/BaseQuickAdapter;Landroid/view/View;I)Z", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnItemLongClickListener<T> {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        boolean m7044oOooOoOooO(BaseQuickAdapter adapter, View view, int position);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/chad/library/adapter4/BaseQuickAdapter$OnViewAttachStateChangeListener;", "", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "", "oOoooĚoOoooюĚ", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "oOooOęoOooOၑę", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnViewAttachStateChangeListener {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void mo7045oOooOoOooO(RecyclerView.ViewHolder holder);

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        void mo7046oOooooOooo(RecyclerView.ViewHolder holder);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnimationType.values().length];
            try {
                iArr[AnimationType.f8381oOOoooOOoo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimationType.f8375O000oO000o.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnimationType.f8376O00ooO00oo.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AnimationType.f8377O0O0oO0O0o.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AnimationType.f8378O0OOoO0OOo.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public BaseQuickAdapter() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static /* synthetic */ void m7008O0OOoO0OOo(BaseQuickAdapter baseQuickAdapter, Collection collection, Runnable runnable, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addAll");
        }
        if ((i & 2) != 0) {
            runnable = null;
        }
        baseQuickAdapter.mo7020O0O0oO0O0o(collection, runnable);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final void m7009O0o0OO0o0O(RecyclerView.ViewHolder viewHolder, BaseQuickAdapter baseQuickAdapter, View view) {
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return;
        }
        Intrinsics.checkNotNull(view);
        baseQuickAdapter.m7032OoO0oOoO0o(view, bindingAdapterPosition);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final boolean m7010O0o0oO0o0o(RecyclerView.ViewHolder viewHolder, BaseQuickAdapter baseQuickAdapter, View view) {
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return false;
        }
        Intrinsics.checkNotNull(view);
        return baseQuickAdapter.m7031OoO0OOoO0O(view, bindingAdapterPosition);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static final void m7011O0oO0O0oO0(RecyclerView.ViewHolder viewHolder, BaseQuickAdapter baseQuickAdapter, View view) {
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return;
        }
        Intrinsics.checkNotNull(view);
        baseQuickAdapter.m7033OoOO0OoOO0(view, bindingAdapterPosition);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static final boolean m7012O0oOOO0oOO(RecyclerView.ViewHolder viewHolder, BaseQuickAdapter baseQuickAdapter, View view) {
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == -1) {
            return false;
        }
        Intrinsics.checkNotNull(view);
        return baseQuickAdapter.m7036OoOoOoOo(view, bindingAdapterPosition);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static /* synthetic */ boolean m7013O0oo0O0oo0(BaseQuickAdapter baseQuickAdapter, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: displayEmptyView");
        }
        if ((i & 1) != 0) {
            list = baseQuickAdapter.m7028OOoOOOoO();
        }
        return baseQuickAdapter.m7024O0oOoO0oOo(list);
    }

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public static /* synthetic */ void m7014Oooo0Oooo0(BaseQuickAdapter baseQuickAdapter, List list, Runnable runnable, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: submitList");
        }
        if ((i & 2) != 0) {
            runnable = null;
        }
        baseQuickAdapter.submitList(list, runnable);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m7018oOooooOooo(BaseQuickAdapter baseQuickAdapter, List previousList, List currentList) {
        Intrinsics.checkNotNullParameter(previousList, "previousList");
        Intrinsics.checkNotNullParameter(currentList, "currentList");
        boolean zM7024O0oOoO0oOo = baseQuickAdapter.m7024O0oOoO0oOo(previousList);
        boolean zM7024O0oOoO0oOo2 = baseQuickAdapter.m7024O0oOoO0oOo(currentList);
        if (zM7024O0oOoO0oOo && !zM7024O0oOoO0oOo2) {
            baseQuickAdapter.notifyItemRemoved(0);
            baseQuickAdapter.m7030Oo0OOOo0OO().scrollToPosition(0);
        } else if (zM7024O0oOoO0oOo2 && !zM7024O0oOoO0oOo) {
            baseQuickAdapter.notifyItemInserted(0);
        } else if (zM7024O0oOoO0oOo && zM7024O0oOoO0oOo2) {
            baseQuickAdapter.notifyItemChanged(0, 0);
        }
        baseQuickAdapter.onCurrentListChanged(previousList, currentList);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m7019O00ooO00oo(Collection collection) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        m7008O0OOoO0OOo(this, collection, null, 2, null);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void mo7020O0O0oO0O0o(Collection collection, Runnable commitCallback) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        if (collection.isEmpty()) {
            if (commitCallback != null) {
                commitCallback.run();
                return;
            }
            return;
        }
        AsyncListDiffer asyncListDiffer = this.mDiffer;
        if (asyncListDiffer != null) {
            List<T> currentList = asyncListDiffer.getCurrentList();
            Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
            List<T> mutableList = CollectionsKt.toMutableList((Collection) currentList);
            mutableList.addAll(collection);
            this.mDiffer.submitList(mutableList, commitCallback);
            return;
        }
        if (m7013O0oo0O0oo0(this, null, 1, null)) {
            notifyItemRemoved(0);
        }
        int size = this._items.size();
        if (m7029Oo00oOo00o().addAll(collection)) {
            notifyItemRangeInserted(size, collection.size());
        }
        if (commitCallback != null) {
            commitCallback.run();
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final BaseQuickAdapter m7021O0Oo0O0Oo0(int id, OnItemChildClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SparseArray sparseArray = this.mOnItemChildClickArray;
        if (sparseArray == null) {
            sparseArray = new SparseArray(2);
        }
        sparseArray.put(id, listener);
        this.mOnItemChildClickArray = sparseArray;
        return this;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final BaseQuickAdapter m7022O0OooO0Ooo(OnViewAttachStateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        List arrayList = this.mOnViewAttachStateChangeListeners;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (!arrayList.contains(listener)) {
            arrayList.add(listener);
        }
        this.mOnViewAttachStateChangeListeners = arrayList;
        return this;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m7023O0o00O0o00(final RecyclerView.ViewHolder viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (this.mOnItemClickListener != null) {
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: o0OOƵo0OOཱྀƵ.oOoooĚoOoooюĚ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseQuickAdapter.m7011O0oO0O0oO0(viewHolder, this, view);
                }
            });
        }
        if (this.mOnItemLongClickListener != null) {
            viewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: o0OOƵo0OOཱྀƵ.oOoOŞoOoO๓Ş
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return BaseQuickAdapter.m7012O0oOOO0oOO(viewHolder, this, view);
                }
            });
        }
        SparseArray sparseArray = this.mOnItemChildClickArray;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                View viewFindViewById = viewHolder.itemView.findViewById(sparseArray.keyAt(i));
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: o0OOƵo0OOཱྀƵ.oOOooşoOOooವş
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            BaseQuickAdapter.m7009O0o0OO0o0O(viewHolder, this, view);
                        }
                    });
                }
            }
        }
        SparseArray sparseArray2 = this.mOnItemChildLongClickArray;
        if (sparseArray2 != null) {
            int size2 = sparseArray2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                View viewFindViewById2 = viewHolder.itemView.findViewById(sparseArray2.keyAt(i2));
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setOnLongClickListener(new View.OnLongClickListener() { // from class: o0OOƵo0OOཱྀƵ.O000oŠO000o͗Š
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            return BaseQuickAdapter.m7010O0o0oO0o0o(viewHolder, this, view);
                        }
                    });
                }
            }
        }
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final boolean m7024O0oOoO0oOo(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.stateView == null || !this.isStateViewEnable) {
            return false;
        }
        return list.isEmpty();
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public int mo7025O0oooO0ooo(List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return items.size();
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final Context m7026O0ooO0oo() {
        Context context = m7030Oo0OOOo0OO().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public Object m7027OOOoOOOo(int position) {
        return CollectionsKt.getOrNull(m7028OOoOOOoO(), position);
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public int mo6991OOo0OOo0(int position, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return 0;
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final List m7028OOoOOOoO() {
        List<T> currentList;
        AsyncListDiffer asyncListDiffer = this.mDiffer;
        return (asyncListDiffer == null || (currentList = asyncListDiffer.getCurrentList()) == null) ? this._items : currentList;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final List m7029Oo00oOo00o() {
        List list = this._items;
        if (list instanceof AbstractList) {
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.AbstractList<T of com.chad.library.adapter4.BaseQuickAdapter>");
            return (AbstractList) list;
        }
        if (TypeIntrinsics.isMutableList(list)) {
            List list2 = this._items;
            Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type kotlin.collections.MutableList<T of com.chad.library.adapter4.BaseQuickAdapter>");
            return TypeIntrinsics.asMutableList(list2);
        }
        List mutableList = CollectionsKt.toMutableList((Collection) this._items);
        this._items = mutableList;
        return mutableList;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final RecyclerView m7030Oo0OOOo0OO() {
        RecyclerView recyclerView = this._recyclerView;
        if (recyclerView == null) {
            throw new IllegalStateException("Please get it after onAttachedToRecyclerView()");
        }
        Intrinsics.checkNotNull(recyclerView);
        return recyclerView;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public boolean mo6992Oo0OoOo0Oo(int itemType) {
        return itemType == f8359O0oooO0ooo;
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public abstract void mo6993Oo0o0Oo0o0(RecyclerView.ViewHolder holder, int position, Object item);

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public void mo6994Oo0oOOo0oO(RecyclerView.ViewHolder holder, int position, Object item, List payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        mo6993Oo0o0Oo0o0(holder, position, item);
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public boolean m7031OoO0OOoO0O(View v, int position) {
        OnItemChildLongClickListener onItemChildLongClickListener;
        Intrinsics.checkNotNullParameter(v, "v");
        SparseArray sparseArray = this.mOnItemChildLongClickArray;
        if (sparseArray == null || (onItemChildLongClickListener = (OnItemChildLongClickListener) sparseArray.get(v.getId())) == null) {
            return false;
        }
        return onItemChildLongClickListener.m7043oOooOoOooO(this, v, position);
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public void m7032OoO0oOoO0o(View v, int position) {
        OnItemChildClickListener onItemChildClickListener;
        Intrinsics.checkNotNullParameter(v, "v");
        SparseArray sparseArray = this.mOnItemChildClickArray;
        if (sparseArray == null || (onItemChildClickListener = (OnItemChildClickListener) sparseArray.get(v.getId())) == null) {
            return;
        }
        onItemChildClickListener.mo7042oOooOoOooO(this, v, position);
    }

    /* renamed from: OoO0ƊOoO0јƊ */
    public abstract RecyclerView.ViewHolder mo6995OoO0OoO0(Context context, ViewGroup parent, int viewType);

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public void m7033OoOO0OoOO0(View v, int position) {
        Intrinsics.checkNotNullParameter(v, "v");
        OnItemClickListener onItemClickListener = this.mOnItemClickListener;
        if (onItemClickListener != null) {
            onItemClickListener.mo1093oOooooOooo(this, v, position);
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public final void m7034OoOoOOoOoO(OnViewAttachStateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        List list = this.mOnViewAttachStateChangeListeners;
        if (list != null) {
            list.remove(listener);
        }
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public final void m7035OoOooOoOoo(RecyclerView.ViewHolder holder) {
        if (this.animationEnable) {
            if (!this.isAnimationFirstOnly || holder.getLayoutPosition() > this.mLastPosition) {
                ItemAnimator alphaInAnimation = this.itemAnimation;
                if (alphaInAnimation == null) {
                    alphaInAnimation = new AlphaInAnimation(0L, 0.0f, 3, null);
                }
                View itemView = holder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                m7040OooOoOooOo(alphaInAnimation.mo7059oOooOoOooO(itemView), holder);
                this.mLastPosition = holder.getLayoutPosition();
            }
        }
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public boolean m7036OoOoOoOo(View v, int position) {
        Intrinsics.checkNotNullParameter(v, "v");
        OnItemLongClickListener onItemLongClickListener = this.mOnItemLongClickListener;
        if (onItemLongClickListener != null) {
            return onItemLongClickListener.m7044oOooOoOooO(this, v, position);
        }
        return false;
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public final void m7037Ooo00Ooo00(boolean z) {
        m7039Ooo0oOoo0o(z);
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public final BaseQuickAdapter m7038Ooo0OOoo0O(OnItemClickListener listener) {
        this.mOnItemClickListener = listener;
        return this;
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public final void m7039Ooo0oOoo0o(boolean z) {
        boolean zM7013O0oo0O0oo0 = m7013O0oo0O0oo0(this, null, 1, null);
        this.isStateViewEnable = z;
        boolean zM7013O0oo0O0oo02 = m7013O0oo0O0oo0(this, null, 1, null);
        if (zM7013O0oo0O0oo0 && !zM7013O0oo0O0oo02) {
            notifyItemRemoved(0);
            return;
        }
        if (zM7013O0oo0O0oo02 && !zM7013O0oo0O0oo0) {
            notifyItemInserted(0);
        } else if (zM7013O0oo0O0oo0 && zM7013O0oo0O0oo02) {
            notifyItemChanged(0, 0);
        }
    }

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public void m7040OooOoOooOo(Animator anim, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Intrinsics.checkNotNullParameter(holder, "holder");
        anim.start();
    }

    public Object getItem(int position) {
        return m7028OOoOOOoO().get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (m7013O0oo0O0oo0(this, null, 1, null)) {
            return 1;
        }
        return mo7025O0oooO0ooo(m7028OOoOOOoO());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int position) {
        return m7013O0oo0O0oo0(this, null, 1, null) ? f8359O0oooO0ooo : mo6991OOo0OOo0(position, m7028OOoOOOoO());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this._recyclerView = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof StateLayoutVH) {
            ((StateLayoutVH) holder).m7126oOooOoOooO(this.stateView, this.isUseStateViewSize);
        } else {
            mo6993Oo0o0Oo0o0(holder, position, m7027OOOoOOOo(position));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == f8359O0oooO0ooo) {
            return new StateLayoutVH(parent, this.stateView, this.isUseStateViewSize, null, 8, null);
        }
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RecyclerView.ViewHolder viewHolderMo6995OoO0OoO0 = mo6995OoO0OoO0(context, parent, viewType);
        m7023O0o00O0o00(viewHolderMo6995OoO0OoO0, viewType);
        return viewHolderMo6995OoO0OoO0;
    }

    public void onCurrentListChanged(List previousList, List currentList) {
        Intrinsics.checkNotNullParameter(previousList, "previousList");
        Intrinsics.checkNotNullParameter(currentList, "currentList");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this._recyclerView = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof StateLayoutVH) || mo6992Oo0OoOo0Oo(getItemViewType(holder.getBindingAdapterPosition()))) {
            AdapterUtilsKt.asStaggeredGridFullSpan(holder);
        } else {
            m7035OoOooOoOoo(holder);
        }
        List list = this.mOnViewAttachStateChangeListeners;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((OnViewAttachStateChangeListener) it.next()).mo7046oOooooOooo(holder);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List list = this.mOnViewAttachStateChangeListeners;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((OnViewAttachStateChangeListener) it.next()).mo7045oOooOoOooO(holder);
            }
        }
    }

    public final void submitList(List list) {
        m7014Oooo0Oooo0(this, list, null, 2, null);
    }

    public /* synthetic */ BaseQuickAdapter(List list, AsyncDifferConfig asyncDifferConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : asyncDifferConfig);
    }

    public void submitList(List list, Runnable commitCallback) {
        AsyncListDiffer asyncListDiffer = this.mDiffer;
        if (asyncListDiffer != null) {
            asyncListDiffer.submitList(list, commitCallback);
            return;
        }
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        this.mLastPosition = -1;
        boolean zM7013O0oo0O0oo0 = m7013O0oo0O0oo0(this, null, 1, null);
        boolean zM7024O0oOoO0oOo = m7024O0oOoO0oOo(list);
        List list2 = this._items;
        if (zM7013O0oo0O0oo0 && !zM7024O0oOoO0oOo) {
            this._items = list;
            notifyItemRemoved(0);
            notifyItemRangeInserted(0, list.size());
        } else if (zM7024O0oOoO0oOo && !zM7013O0oo0O0oo0) {
            notifyItemRangeRemoved(0, list2.size());
            this._items = list;
            notifyItemInserted(0);
        } else if (zM7013O0oo0O0oo0 && zM7024O0oOoO0oOo) {
            this._items = list;
            notifyItemChanged(0, 0);
        } else {
            this._items = list;
            notifyDataSetChanged();
        }
        onCurrentListChanged(list2, this._items);
        if (commitCallback != null) {
            commitCallback.run();
        }
    }

    public BaseQuickAdapter(List _items, AsyncDifferConfig asyncDifferConfig) {
        Intrinsics.checkNotNullParameter(_items, "_items");
        this._items = _items;
        this.mLastPosition = -1;
        AsyncListDiffer asyncListDiffer = asyncDifferConfig == null ? null : new AsyncListDiffer(new AdapterListUpdateCallback(this), asyncDifferConfig);
        this.mDiffer = asyncListDiffer;
        this.isAnimationFirstOnly = true;
        if (asyncListDiffer != null) {
            asyncListDiffer.addListListener(new AsyncListDiffer.ListListener() { // from class: o0OOƵo0OOཱྀƵ.oOooOęoOooOၑę
                @Override // androidx.recyclerview.widget.AsyncListDiffer.ListListener
                public final void onCurrentListChanged(List list, List list2) {
                    BaseQuickAdapter.m7018oOooooOooo(this.f17092oOooOoOooO, list, list2);
                }
            });
            asyncListDiffer.submitList(this._items);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int position, List payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, position);
        } else if (holder instanceof StateLayoutVH) {
            ((StateLayoutVH) holder).m7126oOooOoOooO(this.stateView, this.isUseStateViewSize);
        } else {
            mo6994Oo0oOOo0oO(holder, position, m7027OOOoOOOo(position), payloads);
        }
    }
}
