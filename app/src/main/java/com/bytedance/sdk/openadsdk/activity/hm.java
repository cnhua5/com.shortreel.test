package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.activity.kg;
import com.bytedance.sdk.openadsdk.component.reward.fxn.dgx;
import com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2;
import com.bytedance.sdk.openadsdk.core.dx;
import com.bytedance.sdk.openadsdk.core.iwp;
import com.bytedance.sdk.openadsdk.core.model.ggo;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.mve;
import com.bytedance.sdk.openadsdk.core.model.rz;
import com.bytedance.sdk.openadsdk.core.model.uhw;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.ums;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class hm extends com.bytedance.sdk.openadsdk.activity.gff implements Handler.Callback {
    private int ax;
    private final RecyclerView bh;
    private boolean bx;
    private tw ci;
    private final boolean ckl;
    private JSONObject deg;
    private final FrameLayout dgx;
    private final boolean dx;
    private FrameLayout ei;
    private bh fe;
    private Message fqt;
    private boolean fsb;
    private boolean ggo;
    private boolean hb;
    private final Handler hie;
    private com.bytedance.sdk.openadsdk.activity.rb ij;
    private int ils;
    private int iwp;
    private final PAGLogoView je;
    private final TopLayoutDislike2 jq;
    private int jz;
    private boolean ke;
    private boolean kee;
    private boolean kwc;
    private View kwn;
    private boolean ln;
    private int mve;
    private final boolean mvp;
    private long np;
    private long pjf;
    private JSONObject ps;
    private int qhf;
    private final AtomicBoolean rlu;
    private final HashSet<Integer> rmu;
    private kg.rb rz;

    /* renamed from: sg */
    private final fxn f20051sg;
    private uhw.fxn swx;
    private final LinearLayoutManager tw;
    private final ArrayList<Message> ud;
    private int uhw;
    private boolean ums;
    private boolean uws;
    private JSONObject wc;
    private final boolean xdg;
    private boolean xtn;
    private boolean yws;
    private boolean zk;
    private boolean zn;
    private final HashSet<String> zu;
    private long zz;

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$1 */
    public class AnonymousClass1 extends com.bytedance.sdk.openadsdk.core.bh.gff {
        public AnonymousClass1(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            hm.this.ps = null;
            return super.dispatchTouchEvent(motionEvent);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$10 */
    public class AnonymousClass10 extends com.bytedance.sdk.openadsdk.core.bh.gff {
        public AnonymousClass10(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            hm.this.hie.removeMessages(4);
            hm.this.hie.sendEmptyMessage(4);
            return super.dispatchTouchEvent(motionEvent);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$11 */
    public class AnonymousClass11 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ long fxn;

        public AnonymousClass11(long j) {
            j = j;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject kg() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", j);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$12 */
    public class AnonymousClass12 extends RecyclerView.ItemDecoration {
        final /* synthetic */ int fxn;
        final /* synthetic */ int gff;
        final /* synthetic */ int kg;

        public AnonymousClass12(int i, int i2, int i3) {
            i = i;
            i = i2;
            i = i3;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int itemCount = recyclerView.getAdapter().getItemCount();
            if (childAdapterPosition == 0) {
                rect.top = i;
            } else {
                rect.top = i / 2;
            }
            if (childAdapterPosition == itemCount - 1) {
                rect.bottom = i;
            } else {
                rect.bottom = i / 2;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$14 */
    public class AnonymousClass14 extends LinearLayoutManager {
        public AnonymousClass14(Context context, int i, boolean z) {
            super(context, i, z);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void calculateExtraLayoutSpace(@NonNull RecyclerView.State state, @NonNull int[] iArr) {
            super.calculateExtraLayoutSpace(state, iArr);
            int height = hm.this.bh.getHeight();
            iArr[0] = height;
            iArr[1] = height;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$15 */
    public class AnonymousClass15 extends RecyclerView.OnScrollListener {
        private int hm;
        private final Rect kg = new Rect();
        private int gff = -1;

        public AnonymousClass15() {
        }

        /* JADX WARN: Removed duplicated region for block: B:61:0x006d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void fxn() {
            /*
                r8 = this;
                com.bytedance.sdk.openadsdk.activity.hm r0 = com.bytedance.sdk.openadsdk.activity.hm.this
                boolean r0 = com.bytedance.sdk.openadsdk.activity.hm.rb(r0)
                if (r0 != 0) goto La
                goto L8d
            La:
                com.bytedance.sdk.openadsdk.activity.hm r0 = com.bytedance.sdk.openadsdk.activity.hm.this
                com.bytedance.sdk.openadsdk.activity.hm$fxn r0 = com.bytedance.sdk.openadsdk.activity.hm.bh(r0)
                int r0 = r0.hm()
                if (r0 != 0) goto L18
                goto L8d
            L18:
                com.bytedance.sdk.openadsdk.activity.hm r1 = com.bytedance.sdk.openadsdk.activity.hm.this
                androidx.recyclerview.widget.LinearLayoutManager r1 = com.bytedance.sdk.openadsdk.activity.hm.sg(r1)
                int r1 = r1.findFirstVisibleItemPosition()
                com.bytedance.sdk.openadsdk.activity.hm r2 = com.bytedance.sdk.openadsdk.activity.hm.this
                androidx.recyclerview.widget.LinearLayoutManager r2 = com.bytedance.sdk.openadsdk.activity.hm.sg(r2)
                int r2 = r2.findLastVisibleItemPosition()
                int r3 = r2 % r0
                int r4 = r8.gff
                if (r3 <= r4) goto L8d
                r3 = r1
            L33:
                if (r3 > r2) goto L8d
                int r4 = r3 % r0
                int r5 = r8.gff
                if (r4 <= r5) goto L8a
                if (r3 == r1) goto L3f
                if (r3 != r2) goto L6d
            L3f:
                com.bytedance.sdk.openadsdk.activity.hm r5 = com.bytedance.sdk.openadsdk.activity.hm.this
                androidx.recyclerview.widget.LinearLayoutManager r5 = com.bytedance.sdk.openadsdk.activity.hm.sg(r5)
                android.view.View r5 = r5.findViewByPosition(r3)
                if (r5 == 0) goto L6d
                android.graphics.Rect r6 = r8.kg
                r6.setEmpty()
                android.graphics.Rect r6 = r8.kg
                r5.getGlobalVisibleRect(r6)
                int r5 = r5.getHeight()
                if (r5 <= 0) goto L8a
                android.graphics.Rect r6 = r8.kg
                int r6 = r6.height()
                float r6 = (float) r6
                r7 = 1065353216(0x3f800000, float:1.0)
                float r6 = r6 * r7
                float r5 = (float) r5
                float r6 = r6 / r5
                r5 = 1056964608(0x3f000000, float:0.5)
                int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
                if (r5 < 0) goto L8a
            L6d:
                com.bytedance.sdk.openadsdk.activity.hm r5 = com.bytedance.sdk.openadsdk.activity.hm.this
                androidx.recyclerview.widget.RecyclerView r5 = com.bytedance.sdk.openadsdk.activity.hm.hm(r5)
                androidx.recyclerview.widget.RecyclerView$ViewHolder r5 = r5.findViewHolderForAdapterPosition(r3)
                boolean r6 = r5 instanceof com.bytedance.sdk.openadsdk.activity.hm.kg
                if (r6 == 0) goto L84
                com.bytedance.sdk.openadsdk.activity.hm$kg r5 = (com.bytedance.sdk.openadsdk.activity.hm.kg) r5
                com.bytedance.sdk.openadsdk.activity.fxn r5 = com.bytedance.sdk.openadsdk.activity.hm.kg.fxn(r5)
                r5.zn()
            L84:
                int r5 = r8.gff
                if (r4 <= r5) goto L8a
                r8.gff = r4
            L8a:
                int r3 = r3 + 1
                goto L33
            L8d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.hm.AnonymousClass15.fxn():void");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            int iFindFirstCompletelyVisibleItemPosition = hm.this.tw.findFirstCompletelyVisibleItemPosition();
            hm.this.tw.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = hm.this.tw.findLastVisibleItemPosition();
            if (iFindFirstCompletelyVisibleItemPosition < 0) {
                return;
            }
            if (i == 0 && iFindFirstCompletelyVisibleItemPosition != hm.this.ax) {
                boolean z = iFindFirstCompletelyVisibleItemPosition == hm.this.qhf;
                hm hmVar = hm.this;
                hmVar.fxn(iFindFirstCompletelyVisibleItemPosition, hmVar.yws && z);
                if (hm.this.yws && !z && hm.this.zn) {
                    hm.this.yws = false;
                }
                if (hm.this.fe != null) {
                    hm.this.fe.hm();
                    hm.this.fe = null;
                }
            }
            if (i == 0) {
                hm.this.qhf = -1;
            }
            if (!hm.this.zk || hm.this.uhw <= 0 || iFindLastVisibleItemPosition < hm.this.f20051sg.fxn() - hm.this.uhw) {
                return;
            }
            hm.this.jz();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            if (i2 == 0) {
                return;
            }
            fxn();
            int iFindLastVisibleItemPosition = hm.this.tw.findLastVisibleItemPosition();
            if (i2 > 0 && hm.this.zk && hm.this.uhw > 0 && iFindLastVisibleItemPosition >= hm.this.f20051sg.fxn() - hm.this.uhw) {
                hm.this.jz();
            }
            if (this.hm != iFindLastVisibleItemPosition) {
                this.hm = iFindLastVisibleItemPosition;
                if (!hm.this.rmu.isEmpty() && hm.this.rmu.contains(Integer.valueOf(iFindLastVisibleItemPosition))) {
                    hm.this.rmu.remove(Integer.valueOf(iFindLastVisibleItemPosition));
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindLastVisibleItemPosition);
                    if (viewHolderFindViewHolderForAdapterPosition instanceof kg) {
                        kg kgVar = (kg) viewHolderFindViewHolderForAdapterPosition;
                        kgVar.gff.rb(true);
                        kgVar.gff.ax();
                        return;
                    }
                    return;
                }
                if (hm.this.fsb) {
                    hm.this.fsb = false;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = recyclerView.findViewHolderForAdapterPosition(iFindLastVisibleItemPosition);
                    if (viewHolderFindViewHolderForAdapterPosition2 instanceof kg) {
                        kg kgVar2 = (kg) viewHolderFindViewHolderForAdapterPosition2;
                        if (kgVar2.gff != null) {
                            kgVar2.gff.rb(true);
                            kgVar2.gff.ggo();
                        }
                    }
                }
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$16 */
    public class AnonymousClass16 implements Runnable {
        final /* synthetic */ Activity fxn;
        final /* synthetic */ int kg;

        public AnonymousClass16(Activity activity, int i) {
            activity = activity;
            i = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.bytedance.sdk.component.utils.kg.fxn(activity)) {
                return;
            }
            hm.this.fxn(i, true);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$17 */
    public class AnonymousClass17 implements View.OnClickListener {
        final /* synthetic */ jz fxn;

        public AnonymousClass17(jz jzVar) {
            jzVar = jzVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Context context = view.getContext();
            jz jzVar = jzVar;
            TTWebsiteActivity.fxn(context, jzVar, jzVar.rb());
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$18 */
    public class AnonymousClass18 extends ums {
        public AnonymousClass18() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(int i, String str) {
            hm.this.fxn(i, str);
        }

        @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) {
            hm.this.fxn(fxnVar, gffVar);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$19 */
    public class AnonymousClass19 implements iwp.fxn {
        public AnonymousClass19() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(int i, String str) {
            hm.this.fxn(i, str);
        }

        @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
        public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) {
            hm.this.fxn(fxnVar, gffVar);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.bytedance.sdk.component.utils.kg.fxn(hm.this.fxn)) {
                return;
            }
            hm.this.f20051sg.fxn(com.bytedance.sdk.component.utils.jz.fxn(rmu.fxn(), "tt_list_end_tip"));
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$3 */
    public class AnonymousClass3 extends com.bykv.vk.openvk.fxn.fxn.fxn.rb.kg {
        public AnonymousClass3() {
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i) {
        }

        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i, String str) {
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.fxn fxn;

        public AnonymousClass4(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
            fxnVar = fxnVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.bytedance.sdk.component.utils.kg.fxn(hm.this.fxn)) {
                return;
            }
            hm.this.rlu.set(false);
            hm.this.f20051sg.fxn("");
            hm.this.f20051sg.fxn(fxnVar.hm());
            hm.this.bx();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$5 */
    public class AnonymousClass5 implements Runnable {
        public AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.bytedance.sdk.component.utils.kg.fxn(hm.this.fxn)) {
                return;
            }
            hm.this.rlu.set(false);
            if (!hm.this.bx) {
                hm.this.f20051sg.fxn(com.bytedance.sdk.component.utils.jz.fxn(rmu.fxn(), "tt_list_end_tip"));
            } else {
                hm.this.f20051sg.fxn("");
                hm.this.bx();
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$6 */
    public class AnonymousClass6 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
        final /* synthetic */ int fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ long hm;
        final /* synthetic */ int kg;

        public AnonymousClass6(int i, int i2, String str, long j) {
            i = i;
            i = i2;
            str = str;
            j = j;
        }

        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
        public JSONObject fxn() throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("from", i + 1);
                jSONObject.put(TypedValues.TransitionType.S_TO, i + 1);
                jSONObject.put("direction", str);
                jSONObject.put("click_user_remaining", j);
                return jSONObject;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$7 */
    public class AnonymousClass7 extends bh {
        final /* synthetic */ tw fxn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(long j, tw twVar) {
            super(j);
            twVar = twVar;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.hm.bh
        public void fxn() {
            if (com.bytedance.sdk.component.utils.kg.fxn(hm.this.fxn)) {
                return;
            }
            hm.this.gff(twVar);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$8 */
    public class AnonymousClass8 implements Runnable {
        public AnonymousClass8() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.bytedance.sdk.component.utils.kg.fxn(hm.this.fxn)) {
                return;
            }
            hm hmVar = hm.this;
            hmVar.fxn(hmVar.qhf, true);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$9 */
    public class AnonymousClass9 implements com.bytedance.sdk.openadsdk.core.dgx.sg.hm {
        public AnonymousClass9() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.hm
        public void fxn(int i, String str) {
            hm.this.hb = true;
        }

        @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.hm
        public void fxn(com.bytedance.adsdk.ugeno.kg.gff<View> gffVar) {
            View viewDgx = gffVar.dgx();
            ViewGroup viewGroup = (ViewGroup) viewDgx.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(viewDgx);
            }
            hm.this.kwn = viewDgx;
            if (hm.this.ei != null) {
                hm.this.ei.addView(viewDgx, new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }

    public static abstract class bh implements Runnable {
        private final Handler fxn = new Handler(Looper.getMainLooper());
        private long gff;
        private long hm;
        private final long kg;
        private long rb;

        public bh(long j) {
            this.kg = j;
        }

        public long bh() {
            long jElapsedRealtime;
            long j;
            if (this.gff > this.rb) {
                jElapsedRealtime = this.kg - (SystemClock.elapsedRealtime() - this.gff);
                j = this.hm;
            } else {
                jElapsedRealtime = this.kg;
                j = this.hm;
            }
            long j2 = jElapsedRealtime - j;
            if (j2 < 0) {
                return 0L;
            }
            return j2;
        }

        public abstract void fxn();

        public void gff() {
            long j = this.kg - this.hm;
            if (j < 0) {
                return;
            }
            this.fxn.removeCallbacks(this);
            this.fxn.postDelayed(this, j);
            this.gff = SystemClock.elapsedRealtime();
        }

        public void hm() {
            this.fxn.removeCallbacks(this);
        }

        public void kg() {
            this.fxn.removeCallbacks(this);
            if (this.rb > this.gff) {
                return;
            }
            this.hm += SystemClock.elapsedRealtime() - this.gff;
            this.rb = SystemClock.elapsedRealtime();
        }

        public void rb() {
            this.fxn.postDelayed(this, this.kg);
            this.gff = SystemClock.elapsedRealtime();
        }

        @Override // java.lang.Runnable
        public void run() {
            fxn();
        }
    }

    public static class gff extends rb {
        private final TextView fxn;

        public gff(@NonNull View view) {
            super(view);
            com.bytedance.sdk.openadsdk.core.bh.tw twVar = new com.bytedance.sdk.openadsdk.core.bh.tw(view.getContext());
            this.fxn = twVar;
            twVar.setTextColor(Color.parseColor("#99FFFFFF"));
            twVar.setTextSize(14.0f);
            twVar.setGravity(17);
            twVar.setPadding(0, 24, 0, 24);
            ((FrameLayout) view).addView(twVar, new FrameLayout.LayoutParams(-1, -2));
        }

        @Override // com.bytedance.sdk.openadsdk.activity.hm.rb
        public void fxn(hm hmVar, C0171hm c0171hm, int i) {
            this.fxn.setText(c0171hm.gff);
        }
    }

    public static class kg extends rb {
        private final fxn fxn;
        private com.bytedance.sdk.openadsdk.activity.fxn gff;
        private final com.bytedance.sdk.openadsdk.component.reward.view.kg kg;

        public kg(fxn fxnVar, @NonNull View view) {
            super(view);
            this.fxn = fxnVar;
            this.kg = (com.bytedance.sdk.openadsdk.component.reward.view.kg) view;
        }

        public tw fxn() {
            return this.gff;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.hm.rb
        public void fxn(hm hmVar, C0171hm c0171hm, int i) {
            int bindingAdapterPosition = getBindingAdapterPosition();
            Activity activity = hmVar.fxn;
            if (com.bytedance.sdk.component.utils.kg.fxn(activity)) {
                return;
            }
            jz jzVar = c0171hm.kg;
            com.bytedance.sdk.openadsdk.activity.fxn fxnVar = this.gff;
            if (fxnVar != null) {
                if (fxn(fxnVar, jzVar)) {
                    this.gff.fxn(jzVar, bindingAdapterPosition, i);
                } else {
                    this.fxn.fxn(this, false);
                }
            }
            com.bytedance.sdk.openadsdk.activity.kg kgVar = hmVar.hm;
            if (this.gff == null) {
                this.gff = jzVar.xap() ? new sg(kgVar, jzVar, bindingAdapterPosition, i, false) : new com.bytedance.sdk.openadsdk.activity.bh(kgVar, jzVar, bindingAdapterPosition, i, false);
            }
            kg.rb rbVar = new kg.rb(1, null);
            rbVar.hm = hmVar.ggo;
            this.gff.kg(activity, rbVar);
            this.fxn.fxn(this.gff);
            com.bytedance.sdk.openadsdk.component.reward.view.jq jqVarFxn = this.gff.fxn();
            if (jqVarFxn == null) {
                return;
            }
            ViewParent parent = jqVarFxn.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(jqVarFxn);
            }
            if (!hmVar.ckl) {
                float fEsq = jzVar.esq();
                if (fEsq > 0.0f) {
                    this.kg.setWidthAndHeightRatio(fEsq);
                } else {
                    this.kg.setWidthOrHeightInParentRatio(0.8f);
                }
            }
            this.kg.fxn(jqVarFxn, new FrameLayout.LayoutParams(-1, -1));
            this.kg.setScene(this.gff);
        }

        private boolean fxn(tw twVar, jz jzVar) {
            rz rzVarJt;
            if (twVar.ij() && (rzVarJt = twVar.bh.jt()) != null) {
                rz rzVarJt2 = jzVar.jt();
                if (TextUtils.equals(rzVarJt.fxn(), rzVarJt2.fxn()) && TextUtils.equals(rzVarJt.kg(), rzVarJt2.kg()) && twVar.yws()) {
                    return true;
                }
            }
            return false;
        }

        public void fxn(boolean z) {
            com.bytedance.sdk.openadsdk.activity.fxn fxnVar = this.gff;
            if (fxnVar == null) {
                return;
            }
            fxnVar.bh(z);
            this.gff.dx();
            if (!z) {
                this.gff = null;
            }
            this.kg.fxn();
        }
    }

    public static abstract class rb extends RecyclerView.ViewHolder {
        public rb(@NonNull View view) {
            super(view);
        }

        public abstract void fxn(hm hmVar, C0171hm c0171hm, int i);
    }

    public hm(Activity activity, jz jzVar, com.bytedance.sdk.openadsdk.activity.kg kgVar) throws IllegalStateException {
        uhw uhwVarMvp;
        super(activity, jzVar, kgVar);
        this.hie = new Handler(Looper.getMainLooper(), this);
        this.rlu = new AtomicBoolean(false);
        this.zu = new HashSet<>();
        this.rmu = new HashSet<>();
        this.ud = new ArrayList<>();
        this.iwp = 5;
        this.jz = 3;
        this.ax = -1;
        this.rz = new kg.rb(1, null);
        boolean z = jzVar.fe() == 44;
        this.ckl = z;
        boolean zXap = jzVar.xap();
        this.mvp = zXap;
        this.xdg = dgx.fxn(activity, jzVar) == 1;
        AnonymousClass1 anonymousClass1 = new com.bytedance.sdk.openadsdk.core.bh.gff(activity) { // from class: com.bytedance.sdk.openadsdk.activity.hm.1
            public AnonymousClass1(Context activity2) {
                super(activity2);
            }

            @Override // android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                hm.this.ps = null;
                return super.dispatchTouchEvent(motionEvent);
            }
        };
        this.dgx = anonymousClass1;
        if (Build.VERSION.SDK_INT >= 35) {
            anonymousClass1.setFitsSystemWindows(true);
        }
        activity2.setContentView(anonymousClass1);
        this.rb = String.valueOf(activity2.hashCode());
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVarHm = jzVar.hm();
        if (fxnVarHm != null && (uhwVarMvp = fxnVarHm.mvp()) != null) {
            this.yws = uhwVarMvp.ckl();
            this.swx = uhwVarMvp.bh();
            this.ils = Math.max(0, uhwVarMvp.jq());
            this.zn = uhwVarMvp.zu();
            this.ke = uhwVarMvp.dgx();
            this.uhw = uhwVarMvp.tw();
            this.wc = uhwVarMvp.mvp();
            this.bx = uhwVarMvp.hie();
            this.ums = uhwVarMvp.fxn();
            this.zk = this.uhw > 0;
            this.iwp = uhwVarMvp.hm();
            this.jz = uhwVarMvp.rb();
            this.ps = uhwVarMvp.kg();
            this.deg = uhwVarMvp.gff();
            if (!this.ke) {
                this.yws = false;
            }
        }
        if (zXap) {
            this.mve = (int) ((1.0f - (Math.max(0, Math.min(100, jzVar.gaw() < 0 ? rmu.hm().uhw(String.valueOf(jzVar.xs())).bh : r3)) / 100.0f)) * this.ils);
        }
        RecyclerView recyclerView = new RecyclerView(activity2);
        this.bh = recyclerView;
        uhw.fxn fxnVar = this.swx;
        if (fxnVar != null) {
            int iGff = fxnVar.gff();
            int iHm = this.swx.hm();
            if (iGff > 0 || iHm > 0) {
                recyclerView.setPadding(wc.kg(activity2, iGff), 0, wc.kg(activity2, iHm), 0);
            }
            int iKg = this.swx.kg();
            int iFxn = this.swx.fxn();
            int iRb = this.swx.rb();
            if (iKg > 0 || iRb > 0 || iFxn > 0) {
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.bytedance.sdk.openadsdk.activity.hm.12
                    final /* synthetic */ int fxn;
                    final /* synthetic */ int gff;
                    final /* synthetic */ int kg;

                    public AnonymousClass12(int i, int i2, int i3) {
                        i = i;
                        i = i2;
                        i = i3;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView2, @NonNull RecyclerView.State state) {
                        int childAdapterPosition = recyclerView2.getChildAdapterPosition(view);
                        int itemCount = recyclerView2.getAdapter().getItemCount();
                        if (childAdapterPosition == 0) {
                            rect.top = i;
                        } else {
                            rect.top = i / 2;
                        }
                        if (childAdapterPosition == itemCount - 1) {
                            rect.bottom = i;
                        } else {
                            rect.bottom = i / 2;
                        }
                    }
                });
            }
        }
        anonymousClass1.addView(recyclerView, new FrameLayout.LayoutParams(-1, -1));
        TopLayoutDislike2 topLayoutDislike2 = new TopLayoutDislike2(activity2);
        this.jq = topLayoutDislike2;
        anonymousClass1.addView(topLayoutDislike2, new FrameLayout.LayoutParams(-1, -2));
        topLayoutDislike2.load(jzVar);
        topLayoutDislike2.setShowDislike(true);
        topLayoutDislike2.setShowSound(true);
        boolean zXdg = rmu.hm().xdg(String.valueOf(jzVar.xs()));
        this.ggo = zXdg;
        topLayoutDislike2.setSoundMute(zXdg);
        topLayoutDislike2.setListener(new com.bytedance.sdk.openadsdk.component.reward.top.kg() { // from class: com.bytedance.sdk.openadsdk.activity.hm.13
            final /* synthetic */ jz fxn;
            final /* synthetic */ com.bytedance.sdk.openadsdk.activity.kg kg;

            public AnonymousClass13(jz jzVar2, com.bytedance.sdk.openadsdk.activity.kg kgVar2) {
                jzVar = jzVar2;
                kgVar = kgVar2;
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void fxn(View view) {
                com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
                jz jzVar2 = jzVar;
                com.bytedance.sdk.openadsdk.hm.gff.fxn("skip", jzVar2, jzVar2.rb(), (Map<String, Object>) null);
                com.bytedance.sdk.openadsdk.core.model.hm hmVarTz = jzVar.tz();
                if (hmVarTz != null && (hmVarFxn = hmVarTz.fxn()) != null) {
                    hmVarFxn.bh(0L);
                    hmVarFxn.rb(0L);
                }
                hm.this.ke();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void gff(View view) {
                kgVar.hm();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void hm(View view) {
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void kg(View view) {
                if (hm.this.ci != null) {
                    hm.this.ci.c_();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
            public void fxn(View view, String str) {
                if (hm.this.ci != null) {
                    hm.this.ci.fxn(str);
                    hm.this.ggo = !r1.ggo;
                }
            }
        });
        AnonymousClass14 anonymousClass14 = new LinearLayoutManager(activity2, 1, false) { // from class: com.bytedance.sdk.openadsdk.activity.hm.14
            public AnonymousClass14(Context activity2, int i, boolean z2) {
                super(activity2, i, z2);
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager
            public void calculateExtraLayoutSpace(@NonNull RecyclerView.State state, @NonNull int[] iArr) {
                super.calculateExtraLayoutSpace(state, iArr);
                int height = hm.this.bh.getHeight();
                iArr[0] = height;
                iArr[1] = height;
            }
        };
        this.tw = anonymousClass14;
        recyclerView.setLayoutManager(anonymousClass14);
        fxn fxnVar2 = new fxn(this, jzVar2.qm());
        this.f20051sg = fxnVar2;
        recyclerView.setAdapter(fxnVar2);
        if (!this.zk && !this.bx) {
            fxnVar2.fxn(com.bytedance.sdk.component.utils.jz.fxn(activity2, "tt_list_end_tip"));
        }
        if (z) {
            new PagerSnapHelper().attachToRecyclerView(recyclerView);
        } else if (this.ke) {
            new com.bytedance.sdk.openadsdk.component.reward.view.fxn().attachToRecyclerView(recyclerView);
        }
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.sdk.openadsdk.activity.hm.15
            private int hm;
            private final Rect kg = new Rect();
            private int gff = -1;

            public AnonymousClass15() {
            }

            private void fxn() {
                /*
                    this = this;
                    com.bytedance.sdk.openadsdk.activity.hm r0 = com.bytedance.sdk.openadsdk.activity.hm.this
                    boolean r0 = com.bytedance.sdk.openadsdk.activity.hm.rb(r0)
                    if (r0 != 0) goto La
                    goto L8d
                La:
                    com.bytedance.sdk.openadsdk.activity.hm r0 = com.bytedance.sdk.openadsdk.activity.hm.this
                    com.bytedance.sdk.openadsdk.activity.hm$fxn r0 = com.bytedance.sdk.openadsdk.activity.hm.bh(r0)
                    int r0 = r0.hm()
                    if (r0 != 0) goto L18
                    goto L8d
                L18:
                    com.bytedance.sdk.openadsdk.activity.hm r1 = com.bytedance.sdk.openadsdk.activity.hm.this
                    androidx.recyclerview.widget.LinearLayoutManager r1 = com.bytedance.sdk.openadsdk.activity.hm.sg(r1)
                    int r1 = r1.findFirstVisibleItemPosition()
                    com.bytedance.sdk.openadsdk.activity.hm r2 = com.bytedance.sdk.openadsdk.activity.hm.this
                    androidx.recyclerview.widget.LinearLayoutManager r2 = com.bytedance.sdk.openadsdk.activity.hm.sg(r2)
                    int r2 = r2.findLastVisibleItemPosition()
                    int r3 = r2 % r0
                    int r4 = r8.gff
                    if (r3 <= r4) goto L8d
                    r3 = r1
                L33:
                    if (r3 > r2) goto L8d
                    int r4 = r3 % r0
                    int r5 = r8.gff
                    if (r4 <= r5) goto L8a
                    if (r3 == r1) goto L3f
                    if (r3 != r2) goto L6d
                L3f:
                    com.bytedance.sdk.openadsdk.activity.hm r5 = com.bytedance.sdk.openadsdk.activity.hm.this
                    androidx.recyclerview.widget.LinearLayoutManager r5 = com.bytedance.sdk.openadsdk.activity.hm.sg(r5)
                    android.view.View r5 = r5.findViewByPosition(r3)
                    if (r5 == 0) goto L6d
                    android.graphics.Rect r6 = r8.kg
                    r6.setEmpty()
                    android.graphics.Rect r6 = r8.kg
                    r5.getGlobalVisibleRect(r6)
                    int r5 = r5.getHeight()
                    if (r5 <= 0) goto L8a
                    android.graphics.Rect r6 = r8.kg
                    int r6 = r6.height()
                    float r6 = (float) r6
                    r7 = 1065353216(0x3f800000, float:1.0)
                    float r6 = r6 * r7
                    float r5 = (float) r5
                    float r6 = r6 / r5
                    r5 = 1056964608(0x3f000000, float:0.5)
                    int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
                    if (r5 < 0) goto L8a
                L6d:
                    com.bytedance.sdk.openadsdk.activity.hm r5 = com.bytedance.sdk.openadsdk.activity.hm.this
                    androidx.recyclerview.widget.RecyclerView r5 = com.bytedance.sdk.openadsdk.activity.hm.hm(r5)
                    androidx.recyclerview.widget.RecyclerView$ViewHolder r5 = r5.findViewHolderForAdapterPosition(r3)
                    boolean r6 = r5 instanceof com.bytedance.sdk.openadsdk.activity.hm.kg
                    if (r6 == 0) goto L84
                    com.bytedance.sdk.openadsdk.activity.hm$kg r5 = (com.bytedance.sdk.openadsdk.activity.hm.kg) r5
                    com.bytedance.sdk.openadsdk.activity.fxn r5 = com.bytedance.sdk.openadsdk.activity.hm.kg.fxn(r5)
                    r5.zn()
                L84:
                    int r5 = r8.gff
                    if (r4 <= r5) goto L8a
                    r8.gff = r4
                L8a:
                    int r3 = r3 + 1
                    goto L33
                L8d:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.hm.AnonymousClass15.fxn():void");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView2, int i) {
                super.onScrollStateChanged(recyclerView2, i);
                int iFindFirstCompletelyVisibleItemPosition = hm.this.tw.findFirstCompletelyVisibleItemPosition();
                hm.this.tw.findFirstVisibleItemPosition();
                int iFindLastVisibleItemPosition = hm.this.tw.findLastVisibleItemPosition();
                if (iFindFirstCompletelyVisibleItemPosition < 0) {
                    return;
                }
                if (i == 0 && iFindFirstCompletelyVisibleItemPosition != hm.this.ax) {
                    boolean z2 = iFindFirstCompletelyVisibleItemPosition == hm.this.qhf;
                    hm hmVar = hm.this;
                    hmVar.fxn(iFindFirstCompletelyVisibleItemPosition, hmVar.yws && z2);
                    if (hm.this.yws && !z2 && hm.this.zn) {
                        hm.this.yws = false;
                    }
                    if (hm.this.fe != null) {
                        hm.this.fe.hm();
                        hm.this.fe = null;
                    }
                }
                if (i == 0) {
                    hm.this.qhf = -1;
                }
                if (!hm.this.zk || hm.this.uhw <= 0 || iFindLastVisibleItemPosition < hm.this.f20051sg.fxn() - hm.this.uhw) {
                    return;
                }
                hm.this.jz();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NonNull RecyclerView recyclerView2, int i, int i2) {
                super.onScrolled(recyclerView2, i, i2);
                if (i2 == 0) {
                    return;
                }
                fxn();
                int iFindLastVisibleItemPosition = hm.this.tw.findLastVisibleItemPosition();
                if (i2 > 0 && hm.this.zk && hm.this.uhw > 0 && iFindLastVisibleItemPosition >= hm.this.f20051sg.fxn() - hm.this.uhw) {
                    hm.this.jz();
                }
                if (this.hm != iFindLastVisibleItemPosition) {
                    this.hm = iFindLastVisibleItemPosition;
                    if (!hm.this.rmu.isEmpty() && hm.this.rmu.contains(Integer.valueOf(iFindLastVisibleItemPosition))) {
                        hm.this.rmu.remove(Integer.valueOf(iFindLastVisibleItemPosition));
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(iFindLastVisibleItemPosition);
                        if (viewHolderFindViewHolderForAdapterPosition instanceof kg) {
                            kg kgVar2 = (kg) viewHolderFindViewHolderForAdapterPosition;
                            kgVar2.gff.rb(true);
                            kgVar2.gff.ax();
                            return;
                        }
                        return;
                    }
                    if (hm.this.fsb) {
                        hm.this.fsb = false;
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = recyclerView2.findViewHolderForAdapterPosition(iFindLastVisibleItemPosition);
                        if (viewHolderFindViewHolderForAdapterPosition2 instanceof kg) {
                            kg kgVar22 = (kg) viewHolderFindViewHolderForAdapterPosition2;
                            if (kgVar22.gff != null) {
                                kgVar22.gff.rb(true);
                                kgVar22.gff.ggo();
                            }
                        }
                    }
                }
            }
        });
        rz();
        recyclerView.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.hm.16
            final /* synthetic */ Activity fxn;
            final /* synthetic */ int kg;

            public AnonymousClass16(Activity activity2, int i) {
                activity = activity2;
                i = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.component.utils.kg.fxn(activity)) {
                    return;
                }
                hm.this.fxn(i, true);
            }
        });
        PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(activity2, jzVar2);
        this.je = pAGLogoViewCreatePAGLogoViewByMaterial;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 83;
        layoutParams.leftMargin = wc.kg(activity2, 16.0f);
        anonymousClass1.addView(pAGLogoViewCreatePAGLogoViewByMaterial, layoutParams);
        pAGLogoViewCreatePAGLogoViewByMaterial.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.hm.17
            final /* synthetic */ jz fxn;

            public AnonymousClass17(jz jzVar2) {
                jzVar = jzVar2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Context context = view.getContext();
                jz jzVar2 = jzVar;
                TTWebsiteActivity.fxn(context, jzVar2, jzVar2.rb());
            }
        });
        this.dx = com.bytedance.sdk.openadsdk.ums.fxn.fxn("draw_feed_item_reuse", 0) == 1;
    }

    private void ax() {
        if (this.ps == null) {
            return;
        }
        new com.bytedance.sdk.openadsdk.core.dgx.jq.fxn(this.fxn).fxn(this.ps, com.bytedance.sdk.openadsdk.core.jq.fxn.kg.kg(), this.deg, new com.bytedance.sdk.openadsdk.core.dgx.sg.hm() { // from class: com.bytedance.sdk.openadsdk.activity.hm.9
            public AnonymousClass9() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.hm
            public void fxn(int i, String str) {
                hm.this.hb = true;
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgx.sg.hm
            public void fxn(com.bytedance.adsdk.ugeno.kg.gff<View> gffVar) {
                View viewDgx = gffVar.dgx();
                ViewGroup viewGroup = (ViewGroup) viewDgx.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(viewDgx);
                }
                hm.this.kwn = viewDgx;
                if (hm.this.ei != null) {
                    hm.this.ei.addView(viewDgx, new FrameLayout.LayoutParams(-1, -1));
                }
            }
        });
    }

    private void ci() {
        if (this.ei != null || this.ps == null || this.hb) {
            return;
        }
        this.kee = true;
        this.ei = new com.bytedance.sdk.openadsdk.core.bh.gff(this.fxn) { // from class: com.bytedance.sdk.openadsdk.activity.hm.10
            public AnonymousClass10(Context context) {
                super(context);
            }

            @Override // android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                hm.this.hie.removeMessages(4);
                hm.this.hie.sendEmptyMessage(4);
                return super.dispatchTouchEvent(motionEvent);
            }
        };
        View view = this.kwn;
        if (view != null && view.getParent() == null) {
            this.ei.addView(this.kwn, new FrameLayout.LayoutParams(-1, -1));
        }
        this.dgx.addView(this.ei, new FrameLayout.LayoutParams(-1, -1));
        this.hie.sendEmptyMessageDelayed(4, this.jz * 1000);
        tw twVar = this.ci;
        if (twVar instanceof com.bytedance.sdk.openadsdk.activity.fxn) {
            ((com.bytedance.sdk.openadsdk.activity.fxn) twVar).ci();
        }
        yws();
    }

    private void ggo() {
        if (this.kee || this.ps == null) {
            return;
        }
        this.hie.removeMessages(3);
        this.hie.sendEmptyMessageDelayed(3, this.iwp * 1000);
    }

    private void ij() {
        if (this.zz != 0) {
            tw twVar = this.ci;
            if (twVar != null && ggo.kg(twVar.bh)) {
                int iCurrentTimeMillis = this.ils - ((int) ((System.currentTimeMillis() - this.zz) / 1000));
                this.ils = iCurrentTimeMillis;
                if (iCurrentTimeMillis < 0) {
                    this.ils = 0;
                }
            }
            this.zz = 0L;
        }
        if (this.ils >= 0) {
            this.hie.removeMessages(1);
            this.hie.sendEmptyMessage(1);
        }
        bh bhVar = this.fe;
        if (bhVar != null) {
            bhVar.gff();
        }
    }

    private boolean ils() {
        FrameLayout frameLayout = this.ei;
        return (frameLayout == null || frameLayout.getParent() == null) ? false : true;
    }

    public void ke() {
        com.bytedance.sdk.openadsdk.activity.rb rbVar = this.ij;
        if (rbVar == null || !rbVar.ud()) {
            this.hm.hm();
            return;
        }
        kg(this.ij);
        this.dgx.removeView(this.bh);
        this.jq.setVisibility(8);
        this.je.setVisibility(8);
    }

    private void mve() {
        FrameLayout frameLayout = this.ei;
        if (frameLayout == null) {
            return;
        }
        ViewParent parent = frameLayout.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.ei);
        }
        this.ei = null;
        tw twVar = this.ci;
        if (twVar instanceof com.bytedance.sdk.openadsdk.activity.fxn) {
            ((com.bytedance.sdk.openadsdk.activity.fxn) twVar).rz();
        }
        ij();
        Message message = this.fqt;
        if (message != null) {
            handleMessage(message);
            this.fqt = null;
        }
    }

    private void rz() {
        uhw uhwVarMvp;
        com.bytedance.sdk.openadsdk.core.model.fxn fxnVarHm = this.kg.hm();
        if (fxnVarHm == null || (uhwVarMvp = fxnVarHm.mvp()) == null || TextUtils.isEmpty(uhwVarMvp.sg())) {
            return;
        }
        this.ij = new com.bytedance.sdk.openadsdk.activity.rb(this.hm, this.kg, -1, 1, false, false, true);
    }

    private void yws() {
        if (this.uws) {
            this.zz = System.currentTimeMillis();
        }
        this.hie.removeMessages(1);
        bh bhVar = this.fe;
        if (bhVar != null) {
            bhVar.kg();
        }
    }

    private void zn() {
        tw twVar;
        if (!this.mvp || this.hm.rlu() || (twVar = this.ci) == null) {
            return;
        }
        twVar.kwc();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void dx() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(int i) {
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (this.kwc) {
            this.ud.add(this.hie.obtainMessage(message.what, message.arg1, message.arg2, message.obj));
            return false;
        }
        int i = message.what;
        if (i == 1) {
            int i2 = this.ils;
            if (i2 > 0) {
                if (i2 <= this.mve) {
                    zn();
                }
                TopLayoutDislike2 topLayoutDislike2 = this.jq;
                StringBuilder sb = new StringBuilder();
                int i3 = this.ils;
                this.ils = i3 - 1;
                sb.append(i3);
                sb.append("s");
                topLayoutDislike2.setSkipText(sb.toString());
                if (this.ils >= 0) {
                    this.hie.removeMessages(message.what);
                    this.hie.sendEmptyMessageDelayed(message.what, 1000L);
                }
            } else {
                zn();
                if (rb()) {
                    this.jq.showSkipButton();
                } else {
                    this.jq.showCloseButton();
                }
            }
        } else if (i == 3) {
            ci();
        } else if (i == 4) {
            mve();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public com.bytedance.sdk.openadsdk.component.reward.top.gff rlu() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void ud() {
    }

    public void bx() {
        if (this.zk) {
            return;
        }
        if (this.bx) {
            iwp();
        } else {
            yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.hm.2
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (com.bytedance.sdk.component.utils.kg.fxn(hm.this.fxn)) {
                        return;
                    }
                    hm.this.f20051sg.fxn(com.bytedance.sdk.component.utils.jz.fxn(rmu.fxn(), "tt_list_end_tip"));
                }
            });
        }
    }

    private int iwp() {
        if (!this.bx || this.f20051sg.gff() || this.rlu.get() || this.zk) {
            return 0;
        }
        int iFxn = fxn(this.ax, this.f20051sg.hm(), LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
        this.f20051sg.fxn(this.ax, iFxn);
        if (this.ax < 0) {
            this.bh.scrollToPosition(iFxn);
            return iFxn;
        }
        this.ax = iFxn;
        return iFxn;
    }

    public void jz() {
        if (this.rlu.compareAndSet(false, true)) {
            AdSlot adSlotRrd = this.kg.rrd();
            mve mveVar = new mve();
            mveVar.bh = true;
            if (this.kg.hx() != null || this.kg.jt() != null) {
                mveVar.jq = 2;
            }
            mveVar.f20141sg = this.wc;
            this.f20051sg.fxn(com.bytedance.sdk.component.utils.jz.fxn(this.fxn, "tt_loading_more"));
            if (com.bytedance.sdk.openadsdk.utils.kg.fxn()) {
                rmu.gff().fxn(adSlotRrd, mveVar, this.kg.va(), (dx) new ums() { // from class: com.bytedance.sdk.openadsdk.activity.hm.18
                    public AnonymousClass18() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
                    public void fxn(int i, String str) {
                        hm.this.fxn(i, str);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.ums, com.bytedance.sdk.openadsdk.core.iwp.fxn
                    public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) {
                        hm.this.fxn(fxnVar, gffVar);
                    }
                });
            } else {
                rmu.gff().fxn(adSlotRrd, mveVar, this.kg.va(), new iwp.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.hm.19
                    public AnonymousClass19() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
                    public void fxn(int i, String str) {
                        hm.this.fxn(i, str);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.iwp.fxn
                    public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) {
                        hm.this.fxn(fxnVar, gffVar);
                    }
                });
            }
        }
    }

    private void uhw() {
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.hm.5
            public AnonymousClass5() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.component.utils.kg.fxn(hm.this.fxn)) {
                    return;
                }
                hm.this.rlu.set(false);
                if (!hm.this.bx) {
                    hm.this.f20051sg.fxn(com.bytedance.sdk.component.utils.jz.fxn(rmu.fxn(), "tt_list_end_tip"));
                } else {
                    hm.this.f20051sg.fxn("");
                    hm.this.bx();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public boolean bh() {
        return this.ggo;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public int dgx() {
        return this.zu.size();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void je() {
        super.je();
        this.uws = true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public int jq() {
        return this.ils;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public tw mvp() {
        return this.ci;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public boolean rb() {
        return this.ij != null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void rmu() {
        if (this.xtn) {
            return;
        }
        this.xtn = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.pjf;
        long jCurrentTimeMillis = System.currentTimeMillis();
        jz jzVar = this.kg;
        com.bytedance.sdk.openadsdk.hm.gff.fxn(jCurrentTimeMillis, jzVar, jzVar.rb(), "first_ad_loaded", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.hm.11
            final /* synthetic */ long fxn;

            public AnonymousClass11(long jElapsedRealtime2) {
                j = jElapsedRealtime2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    /* renamed from: ums */
    public com.bytedance.sdk.openadsdk.activity.fxn zu() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.bh.findViewHolderForAdapterPosition(this.ax + 1);
        if (!(viewHolderFindViewHolderForAdapterPosition instanceof kg)) {
            return null;
        }
        tw twVarFxn = ((kg) viewHolderFindViewHolderForAdapterPosition).fxn();
        if (twVarFxn instanceof com.bytedance.sdk.openadsdk.activity.fxn) {
            return (com.bytedance.sdk.openadsdk.activity.fxn) twVarFxn;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public List<jz> xdg() {
        return this.f20051sg.rb();
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$hm */
    public static class C0171hm {
        public int fxn = 0;
        public String gff;
        public jz kg;

        public C0171hm(jz jzVar) {
            this.kg = jzVar;
        }

        public C0171hm(String str) {
            this.gff = str;
        }
    }

    public void gff(tw twVar) {
        tw twVar2 = this.ci;
        if (twVar != twVar2) {
            return;
        }
        if (this.yws) {
            if (this.ax < this.f20051sg.fxn() - 1) {
                int i = this.ax + 1;
                this.qhf = i;
                if (this.ckl) {
                    this.bh.smoothScrollToPosition(i);
                } else {
                    kg(i);
                }
            } else {
                this.qhf = 0;
                this.bh.scrollToPosition(0);
                this.bh.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.hm.8
                    public AnonymousClass8() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.bytedance.sdk.component.utils.kg.fxn(hm.this.fxn)) {
                            return;
                        }
                        hm hmVar = hm.this;
                        hmVar.fxn(hmVar.qhf, true);
                    }
                });
            }
        } else if (this.ln) {
            twVar2.gff();
        } else {
            twVar2.wc();
        }
        this.fe = null;
        this.ln = false;
    }

    private void kg(tw twVar) {
        Iterator<tw> it = this.f20051sg.kg().iterator();
        while (it.hasNext()) {
            tw next = it.next();
            if (next != twVar) {
                next.fxn(this.ci, twVar, this.rz);
            }
        }
        com.bytedance.sdk.openadsdk.activity.rb rbVar = this.ij;
        if (rbVar != null && rbVar != twVar) {
            rbVar.fxn(this.ci, twVar, this.rz);
        }
        tw twVar2 = this.ci;
        this.ci = twVar;
        if (twVar2 != null) {
            twVar2.mvp = false;
            twVar2.zu();
            twVar2.hm();
        }
        twVar.mvp = true;
        twVar.kg(this.fxn, new kg.rb(1, null));
        com.bytedance.sdk.openadsdk.component.reward.view.jq jqVarFxn = twVar.fxn();
        if (jqVarFxn.getVisibility() != 0) {
            jqVarFxn.setVisibility(0);
        }
        if (jqVarFxn.getParent() == null) {
            this.dgx.addView(jqVarFxn, new FrameLayout.LayoutParams(-1, -1));
        }
        this.hm.kg(twVar);
        if (twVar.d_() != this.ggo) {
            twVar.fxn("card_sync");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void hm() {
        super.hm();
        tw twVar = this.ci;
        if (twVar != null) {
            twVar.pjf();
        }
        com.bytedance.sdk.openadsdk.activity.rb rbVar = this.ij;
        if (rbVar != null) {
            rbVar.dx();
        }
        Iterator<tw> it = this.f20051sg.kg().iterator();
        while (it.hasNext()) {
            it.next().dx();
        }
        this.hie.removeCallbacksAndMessages(null);
        bh bhVar = this.fe;
        if (bhVar != null) {
            bhVar.hm();
            this.fe = null;
        }
        tw twVar2 = this.ci;
        if (twVar2 == null || twVar2.jz() || this.kg.xir()) {
            return;
        }
        zu.kg().post(new kg.gff(this.kg));
    }

    public static class fxn extends RecyclerView.Adapter<rb> {
        private final hm gff;
        private boolean hm;
        private boolean rb;
        private final ArrayList<C0171hm> fxn = new ArrayList<>();
        private final ArrayList<tw> kg = new ArrayList<>();

        public fxn(hm hmVar, List<jz> list) {
            this.gff = hmVar;
            for (int i = 0; i < list.size(); i++) {
                jz jzVar = list.get(i);
                if (jzVar != null && hmVar != null) {
                    jzVar.yws(hmVar.rb);
                }
                this.fxn.add(new C0171hm(jzVar));
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* renamed from: fxn */
        public rb onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            if (i == -1) {
                com.bytedance.sdk.openadsdk.core.bh.gff gffVar = new com.bytedance.sdk.openadsdk.core.bh.gff(viewGroup.getContext());
                gffVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                return new gff(gffVar);
            }
            com.bytedance.sdk.openadsdk.component.reward.view.kg kgVar = new com.bytedance.sdk.openadsdk.component.reward.view.kg(viewGroup.getContext(), this.gff.xdg, this.gff.ckl, wc.kg(viewGroup.getContext(), 10.0f));
            kgVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return new kg(this, kgVar);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (this.rb) {
                return Integer.MAX_VALUE;
            }
            return this.fxn.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            C0171hm c0171hm = this.fxn.get(i % this.fxn.size());
            if (c0171hm.fxn != 0) {
                return -1;
            }
            rz rzVarJt = c0171hm.kg.jt();
            if (rzVarJt == null) {
                return 1;
            }
            return (rzVarJt.fxn() + rzVarJt.kg()).hashCode();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: gff */
        public void onViewRecycled(@NonNull rb rbVar) {
            super.onViewRecycled(rbVar);
            if (rbVar instanceof kg) {
                kg kgVar = (kg) rbVar;
                com.bytedance.sdk.openadsdk.activity.fxn fxnVar = kgVar.gff;
                if (!this.gff.dx) {
                    fxn(kgVar, false);
                    return;
                }
                boolean zKg = kg(fxnVar);
                if (fxnVar != null) {
                    fxn(kgVar, zKg);
                }
            }
        }

        public int hm() {
            return this.hm ? this.fxn.size() - 1 : this.fxn.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: kg */
        public void onViewDetachedFromWindow(@NonNull rb rbVar) {
            com.bytedance.sdk.openadsdk.activity.fxn fxnVar;
            super.onViewDetachedFromWindow(rbVar);
            if (!(rbVar instanceof kg) || (fxnVar = ((kg) rbVar).gff) == null) {
                return;
            }
            fxnVar.ke().bx.kee();
        }

        public List<jz> rb() {
            ArrayList arrayList = new ArrayList();
            Iterator<C0171hm> it = this.fxn.iterator();
            while (it.hasNext()) {
                C0171hm next = it.next();
                if (next.fxn == 0) {
                    arrayList.add(next.kg);
                }
            }
            return arrayList;
        }

        private boolean kg(tw twVar) {
            return twVar != null && twVar.ij();
        }

        public ArrayList<tw> kg() {
            return this.kg;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: fxn */
        public void onBindViewHolder(@NonNull rb rbVar, int i) {
            if (i >= this.fxn.size()) {
                i %= this.fxn.size();
            }
            rbVar.fxn(this.gff, this.fxn.get(i), i);
        }

        public boolean gff() {
            return this.rb;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: fxn */
        public void onViewAttachedToWindow(@NonNull rb rbVar) {
            super.onViewAttachedToWindow(rbVar);
        }

        public int fxn() {
            int itemCount = getItemCount();
            return this.hm ? itemCount - 1 : itemCount;
        }

        public void fxn(String str) {
            int size = this.fxn.size();
            C0171hm c0171hm = size > 0 ? this.fxn.get(size - 1) : null;
            boolean zIsEmpty = TextUtils.isEmpty(str);
            if (c0171hm == null || c0171hm.fxn != 1) {
                if (zIsEmpty) {
                    return;
                }
                this.fxn.add(new C0171hm(str));
                notifyItemInserted(size);
                this.hm = true;
                return;
            }
            if (!zIsEmpty) {
                c0171hm.gff = str;
                notifyItemChanged(size - 1);
            } else {
                this.fxn.remove(c0171hm);
                notifyItemRemoved(size - 1);
                this.hm = false;
            }
        }

        public void fxn(tw twVar) {
            this.kg.add(twVar);
        }

        public void fxn(List<jz> list) {
            hm hmVar;
            int size = this.fxn.size();
            if (this.hm) {
                size--;
            }
            for (int i = 0; i < list.size(); i++) {
                jz jzVar = list.get(i);
                if (jzVar != null && (hmVar = this.gff) != null) {
                    jzVar.yws(hmVar.rb);
                }
                this.fxn.add(size + i, new C0171hm(jzVar));
                jzVar.sx();
            }
            notifyItemRangeInserted(size, list.size());
        }

        public void fxn(int i, int i2) {
            if (this.rb) {
                return;
            }
            this.rb = true;
            if (i < 0) {
                i = 0;
            }
            int size = this.fxn.size();
            notifyItemRangeInserted(size, (Integer.MAX_VALUE - i2) - (size - i));
            notifyItemRangeInserted(0, i2 - i);
        }

        public void fxn(kg kgVar, boolean z) {
            if (kgVar.gff == null) {
                return;
            }
            this.kg.remove(kgVar.gff);
            kgVar.fxn(z);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.hm$13 */
    public class AnonymousClass13 implements com.bytedance.sdk.openadsdk.component.reward.top.kg {
        final /* synthetic */ jz fxn;
        final /* synthetic */ com.bytedance.sdk.openadsdk.activity.kg kg;

        public AnonymousClass13(jz jzVar2, com.bytedance.sdk.openadsdk.activity.kg kgVar2) {
            jzVar = jzVar2;
            kgVar = kgVar2;
        }

        @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
        public void fxn(View view) {
            com.bytedance.sdk.openadsdk.core.mvp.hm hmVarFxn;
            jz jzVar2 = jzVar;
            com.bytedance.sdk.openadsdk.hm.gff.fxn("skip", jzVar2, jzVar2.rb(), (Map<String, Object>) null);
            com.bytedance.sdk.openadsdk.core.model.hm hmVarTz = jzVar.tz();
            if (hmVarTz != null && (hmVarFxn = hmVarTz.fxn()) != null) {
                hmVarFxn.bh(0L);
                hmVarFxn.rb(0L);
            }
            hm.this.ke();
        }

        @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
        public void gff(View view) {
            kgVar.hm();
        }

        @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
        public void hm(View view) {
        }

        @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
        public void kg(View view) {
            if (hm.this.ci != null) {
                hm.this.ci.c_();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.reward.top.kg
        public void fxn(View view, String str) {
            if (hm.this.ci != null) {
                hm.this.ci.fxn(str);
                hm.this.ggo = !r1.ggo;
            }
        }
    }

    private static int fxn(int i, int i2, int i3) {
        if (i < 0) {
            i = 0;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i3 + i4;
            if (i5 % i2 == i) {
                return i5;
            }
            int i6 = i3 - i4;
            if (i6 % i2 == i) {
                return i6;
            }
        }
        return i3;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(Bundle bundle) {
        super.fxn(bundle);
        ax();
    }

    public void fxn(int i, String str) {
        this.zk = false;
        uhw();
    }

    public void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar, com.bytedance.sdk.openadsdk.core.model.gff gffVar) {
        this.zk = false;
        if (fxnVar.hm() != null && !fxnVar.hm().isEmpty()) {
            fxn(fxnVar);
            return;
        }
        gffVar.fxn(-3);
        gffVar.gff(1);
        com.bytedance.sdk.openadsdk.core.model.gff.fxn(gffVar);
        uhw();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void gff() {
        super.gff();
        this.kwc = true;
        tw twVar = this.ci;
        if (twVar != null) {
            twVar.zu();
        }
        yws();
        this.ln = this.fe != null;
        this.hie.removeMessages(3);
    }

    private void kg(int i) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int iFindFirstVisibleItemPosition = this.tw.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.tw.findLastVisibleItemPosition();
        if (i < iFindFirstVisibleItemPosition) {
            this.bh.smoothScrollToPosition(i);
            return;
        }
        if (i <= iFindLastVisibleItemPosition) {
            int i2 = i - iFindFirstVisibleItemPosition;
            int childCount = this.bh.getChildCount();
            if (i2 <= 0 || i2 >= childCount || (viewHolderFindViewHolderForAdapterPosition = this.bh.findViewHolderForAdapterPosition(i - 1)) == null) {
                return;
            }
            this.bh.smoothScrollBy(0, viewHolderFindViewHolderForAdapterPosition.itemView.getBottom());
            return;
        }
        this.bh.smoothScrollToPosition(this.qhf);
    }

    private void fxn(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar) {
        uhw uhwVarMvp = fxnVar.mvp();
        if (uhwVarMvp != null) {
            this.wc = uhwVarMvp.mvp();
            this.zk = uhwVarMvp.rlu();
        }
        if (!this.ckl) {
            for (jz jzVar : fxnVar.hm()) {
                if (jzVar.zc() != null && jz.rb(jzVar)) {
                    com.bytedance.sdk.openadsdk.core.rlu.fxn.kg kgVarFxn = jz.fxn(CacheDirFactory.getICacheDir(jzVar.yhx()).fxn(), jzVar);
                    kgVarFxn.fxn("material_meta", jzVar);
                    kgVarFxn.fxn("ad_slot", jzVar.rrd());
                    com.bytedance.sdk.openadsdk.core.rlu.rb.fxn.fxn(kgVarFxn, new com.bykv.vk.openvk.fxn.fxn.fxn.rb.kg() { // from class: com.bytedance.sdk.openadsdk.activity.hm.3
                        public AnonymousClass3() {
                        }

                        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
                        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i) {
                        }

                        @Override // com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn.InterfaceC0125fxn
                        public void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, int i, String str) {
                        }
                    });
                }
            }
        }
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.hm.4
            final /* synthetic */ com.bytedance.sdk.openadsdk.core.model.fxn fxn;

            public AnonymousClass4(com.bytedance.sdk.openadsdk.core.model.fxn fxnVar2) {
                fxnVar = fxnVar2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.component.utils.kg.fxn(hm.this.fxn)) {
                    return;
                }
                hm.this.rlu.set(false);
                hm.this.f20051sg.fxn("");
                hm.this.f20051sg.fxn(fxnVar.hm());
                hm.this.bx();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void kg() {
        super.kg();
        this.kwc = false;
        this.uws = false;
        tw twVar = this.ci;
        if (twVar != null && !this.ln) {
            twVar.gff();
        }
        if (this.pjf == 0) {
            this.pjf = SystemClock.elapsedRealtime();
        }
        ij();
        ggo();
        Iterator<Message> it = this.ud.iterator();
        while (it.hasNext()) {
            handleMessage(it.next());
        }
        this.ud.clear();
    }

    public void fxn(int i, boolean z) {
        int i2;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.bh.findViewHolderForAdapterPosition(i);
        if (viewHolderFindViewHolderForAdapterPosition == null || !(viewHolderFindViewHolderForAdapterPosition instanceof kg) || (i2 = this.ax) == i) {
            return;
        }
        fxn(i2, i, z);
        this.ax = i;
        this.np = SystemClock.elapsedRealtime();
        tw twVarFxn = ((kg) viewHolderFindViewHolderForAdapterPosition).fxn();
        kg(twVarFxn);
        this.zu.add(twVarFxn.bh.ei());
        if (this.zk && this.uhw > 0 && this.ax >= this.f20051sg.fxn() - this.uhw) {
            jz();
        }
        com.bytedance.sdk.openadsdk.activity.fxn fxnVarZu = zu();
        if (fxnVarZu != null) {
            if (!this.ckl && this.tw.findLastVisibleItemPosition() >= this.ax + 1) {
                fxnVarZu.rb(true);
            }
            this.rmu.add(Integer.valueOf(this.ax + 1));
            fxnVarZu.ggo();
            this.fsb = false;
            return;
        }
        this.fsb = true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void kg(tw twVar, int i) {
        tw twVar2 = this.ci;
        if (twVar != twVar2) {
            return;
        }
        if (i == 2) {
            yws();
            return;
        }
        if (i == 1) {
            if (ils()) {
                tw twVar3 = this.ci;
                if (twVar3 instanceof com.bytedance.sdk.openadsdk.activity.fxn) {
                    ((com.bytedance.sdk.openadsdk.activity.fxn) twVar3).ci();
                    return;
                }
                return;
            }
            ij();
            return;
        }
        if (i == 3 || i == 4) {
            try {
                twVar2.ke().bx.ax();
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.dx.gff("CardsLayoutManager", th);
            }
        }
    }

    private void fxn(int i, int i2, boolean z) {
        String str;
        if (i < 0 || i2 < 0 || i == i2) {
            return;
        }
        if (z) {
            str = "auto_down";
        } else {
            str = i2 > i ? "down" : "up";
        }
        String str2 = str;
        long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.np) / 1000;
        List<jz> listRb = this.f20051sg.rb();
        int size = i % listRb.size();
        int size2 = i2 % listRb.size();
        jz jzVar = listRb.get(size);
        com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), jzVar, jzVar.rb(), "slide", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.activity.hm.6
            final /* synthetic */ int fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ long hm;
            final /* synthetic */ int kg;

            public AnonymousClass6(int size3, int size22, String str22, long jElapsedRealtime2) {
                i = size3;
                i = size22;
                str = str22;
                j = jElapsedRealtime2;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("from", i + 1);
                    jSONObject.put(TypedValues.TransitionType.S_TO, i + 1);
                    jSONObject.put("direction", str);
                    jSONObject.put("click_user_remaining", j);
                    return jSONObject;
                } catch (Exception unused) {
                    return null;
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(Activity activity) {
        super.fxn(activity);
        wc.fxn(activity);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(tw twVar, tw twVar2, kg.rb rbVar) {
        long jHm;
        if (twVar != this.ci) {
            return;
        }
        if (twVar.mve() || ggo.kg(twVar.bh)) {
            jHm = 500;
        } else {
            jHm = twVar.bh.us() != null ? r6.hm() * 1000 : 0L;
        }
        bh bhVar = this.fe;
        if (bhVar != null) {
            bhVar.hm();
        }
        AnonymousClass7 anonymousClass7 = new bh(Math.max(500L, jHm)) { // from class: com.bytedance.sdk.openadsdk.activity.hm.7
            final /* synthetic */ tw fxn;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(long j, tw twVar3) {
                super(j);
                twVar = twVar3;
            }

            @Override // com.bytedance.sdk.openadsdk.activity.hm.bh
            public void fxn() {
                if (com.bytedance.sdk.component.utils.kg.fxn(hm.this.fxn)) {
                    return;
                }
                hm.this.gff(twVar);
            }
        };
        this.fe = anonymousClass7;
        anonymousClass7.rb();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(boolean z) {
        super.fxn(z);
        tw twVar = this.ci;
        if (twVar != null) {
            twVar.gff(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public boolean fxn(tw twVar, int i) {
        com.bytedance.sdk.openadsdk.activity.rb rbVar = this.ij;
        return rbVar != null && rbVar == twVar;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(View view) {
        super.fxn(view);
        if (view.getParent() != null) {
            return;
        }
        view.setVisibility(4);
        this.dgx.addView(view, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gff
    public void fxn(Map<String, Object> map, tw twVar, float f, float f2) throws JSONException {
        Object jSONObject = map.get("pag_json_data");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (jSONObject instanceof JSONObject) {
            try {
                com.bytedance.sdk.openadsdk.component.reward.view.jq jqVarFxn = twVar.fxn();
                ((JSONObject) jSONObject).put("width", jqVarFxn.getWidth());
                ((JSONObject) jSONObject).put("height", jqVarFxn.getHeight());
                int i = twVar.hie;
                ((JSONObject) jSONObject).put("click_feed_top", i == this.tw.findFirstVisibleItemPosition() ? 1 : 0);
                ((JSONObject) jSONObject).put("click_on_final", i == this.f20051sg.hm() ? 1 : 0);
                ((JSONObject) jSONObject).put("click_countdown_remaining", this.ils);
                ((JSONObject) jSONObject).put("click_user_remaining", i == this.ax ? (SystemClock.elapsedRealtime() - this.np) / 1000 : 0L);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Exception unused) {
            }
        }
    }
}
