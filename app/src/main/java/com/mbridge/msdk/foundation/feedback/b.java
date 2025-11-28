package com.mbridge.msdk.foundation.feedback;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.feedback.bean.a;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.dialog.MBFeedBackDialog;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* loaded from: classes6.dex */
public class b {
    public static int d = -2;
    public static int e = -2;
    public static volatile boolean f = false;
    private final RelativeLayout.LayoutParams a;
    private final ConcurrentHashMap<String, com.mbridge.msdk.foundation.feedback.bean.a> b;
    private g c;

    /* renamed from: com.mbridge.msdk.foundation.feedback.b$b, reason: collision with other inner class name */
    public static class C0359b {
        private static final b a = new b();
    }

    public static b b() {
        return C0359b.a;
    }

    private com.mbridge.msdk.foundation.feedback.bean.a c(String str) {
        if (TextUtils.isEmpty(str)) {
            str = c.m().b();
        }
        if (this.b.containsKey(str)) {
            return this.b.get(str);
        }
        return null;
    }

    public void a(String str, Context context, ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, com.mbridge.msdk.foundation.feedback.a aVar) {
        if (a()) {
            com.mbridge.msdk.foundation.feedback.bean.a aVarB = b(str);
            if (aVar != null) {
                aVarB.a(new a.g(str, aVar));
            }
            FeedBackButton feedBackButtonI = aVarB.i();
            if (feedBackButtonI != null) {
                if (layoutParams == null) {
                    int iA = u0.a(c.m().d(), 10.0f);
                    this.a.setMargins(iA, iA, iA, iA);
                    layoutParams = this.a;
                }
                ViewGroup viewGroup2 = (ViewGroup) feedBackButtonI.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(feedBackButtonI);
                }
                Activity activityA = a(context);
                if (activityA != null && viewGroup == null) {
                    viewGroup = (ViewGroup) activityA.findViewById(R.id.content);
                }
                if (viewGroup != null) {
                    viewGroup.removeView(feedBackButtonI);
                    viewGroup.addView(feedBackButtonI, layoutParams);
                }
            }
        }
    }

    public void d(String str) {
        try {
            com.mbridge.msdk.foundation.feedback.bean.a aVarC = c(str);
            if (aVarC != null) {
                aVarC.f();
            }
            this.b.remove(str);
            f = false;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private b() {
        this.a = new RelativeLayout.LayoutParams(e, d);
        this.b = new ConcurrentHashMap<>();
    }

    public com.mbridge.msdk.foundation.feedback.bean.a b(String str) {
        com.mbridge.msdk.foundation.feedback.bean.a aVar;
        if (TextUtils.isEmpty(str)) {
            str = c.m().b();
        }
        if (this.b.containsKey(str)) {
            aVar = this.b.get(str);
        } else {
            aVar = new com.mbridge.msdk.foundation.feedback.bean.a(str);
            this.b.put(str, aVar);
        }
        if (aVar != null) {
            return aVar;
        }
        com.mbridge.msdk.foundation.feedback.bean.a aVar2 = new com.mbridge.msdk.foundation.feedback.bean.a(str);
        this.b.put(str, aVar2);
        return aVar2;
    }

    public void b(String str, int i) {
        b(str).c(i);
    }

    public boolean a() {
        g gVarD = h.b().d(c.m().b());
        this.c = gVarD;
        if (gVarD != null) {
            return false;
        }
        this.c = h.b().a();
        return false;
    }

    public Activity a(Context context) {
        Activity activity;
        Context contextF = c.m().f();
        Activity activity2 = null;
        try {
            Activity activity3 = contextF instanceof Activity ? (Activity) contextF : null;
            try {
                if ((context instanceof Activity) && !((Activity) context).isDestroyed()) {
                    activity3 = (Activity) context;
                }
                WeakReference<Activity> weakReferenceA = c.m().a();
                if (weakReferenceA != null && (activity = weakReferenceA.get()) != null && !activity.isFinishing() && !activity.isDestroyed()) {
                    activity3 = activity;
                }
                if (activity3 != null && !activity3.isFinishing()) {
                    if (!activity3.isDestroyed()) {
                        return activity3;
                    }
                }
                return null;
            } catch (Exception e2) {
                e = e2;
                activity2 = activity3;
                e.printStackTrace();
                return activity2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public void a(String str, int i, ViewGroup viewGroup) {
        com.mbridge.msdk.foundation.feedback.bean.a aVarB = b(str);
        if (aVarB.i() != null) {
            aVarB.d(i);
            if (i == 0) {
                a(str, c.m().d(), viewGroup, (ViewGroup.LayoutParams) null, (com.mbridge.msdk.foundation.feedback.a) null);
            }
        }
    }

    public void a(String str, int i, int i2, int i3, float f2, float f3, float f4, String str2, String str3, float f5, JSONArray jSONArray) {
        com.mbridge.msdk.foundation.feedback.bean.a aVarB = b(str);
        Context contextD = c.m().d();
        aVarB.a(u0.a(contextD, f2), u0.a(contextD, f3), u0.a(contextD, i), u0.a(contextD, i2), u0.a(contextD, i3), f4, str2, str3, f5, jSONArray);
    }

    public void a(String str, int i, com.mbridge.msdk.foundation.feedback.a aVar) {
        com.mbridge.msdk.foundation.feedback.bean.a aVarB = b(str);
        aVarB.a(new a.g(str, aVar));
        if (i == 1) {
            aVarB.g();
        } else {
            aVarB.p();
        }
    }

    public FeedBackButton a(String str) {
        return b(str).i();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006c A[PHI: r0
  0x006c: PHI (r0v8 com.mbridge.msdk.foundation.feedback.bean.a) = 
  (r0v7 com.mbridge.msdk.foundation.feedback.bean.a)
  (r0v11 com.mbridge.msdk.foundation.feedback.bean.a)
  (r0v14 com.mbridge.msdk.foundation.feedback.bean.a)
 binds: [B:5:0x0033, B:7:0x004c, B:9:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r13, int r14, int r15, java.lang.String r16, java.lang.String r17) {
        /*
            r12 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r13)
            java.lang.String r1 = "_"
            r0.append(r1)
            r2 = 1
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.mbridge.msdk.foundation.feedback.bean.a r0 = r12.c(r0)
            r2 = 0
            if (r0 != 0) goto L6f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r13)
            r0.append(r1)
            r3 = 2
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.mbridge.msdk.foundation.feedback.bean.a r0 = r12.c(r0)
            if (r0 != 0) goto L6c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r13)
            r0.append(r1)
            r3 = 3
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.mbridge.msdk.foundation.feedback.bean.a r0 = r12.c(r0)
            if (r0 != 0) goto L6c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r13)
            r0.append(r1)
            r1 = 4
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.mbridge.msdk.foundation.feedback.bean.a r0 = r12.c(r0)
            if (r0 != 0) goto L6c
            com.mbridge.msdk.foundation.feedback.bean.a r0 = r12.b(r13)
            goto L6f
        L6c:
            r0.c(r2)
        L6f:
            if (r0 == 0) goto La0
            com.mbridge.msdk.foundation.entity.CampaignEx r3 = r0.h()
            java.lang.String r13 = ""
            if (r3 == 0) goto L7f
            java.lang.String r1 = r3.getCampaignUnitId()
            r4 = r1
            goto L80
        L7f:
            r4 = r13
        L80:
            int r5 = r0.k()
            int r6 = r0.j()
            boolean r0 = android.text.TextUtils.isEmpty(r16)
            if (r0 != 0) goto L91
            r7 = r16
            goto L92
        L91:
            r7 = r13
        L92:
            if (r3 == 0) goto L98
            int r2 = r3.getAdType()
        L98:
            r8 = r14
            r10 = r15
            r11 = r17
            r9 = r2
            com.mbridge.msdk.foundation.same.report.j.a(r3, r4, r5, r6, r7, r8, r9, r10, r11)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.feedback.b.a(java.lang.String, int, int, java.lang.String, java.lang.String):void");
    }

    public void a(String str, CampaignEx campaignEx) {
        b(str).a(campaignEx);
    }

    public void a(String str, String str2) {
        b(str).b(str2);
    }

    public void a(String str, FeedBackButton feedBackButton) {
        b(str).a(feedBackButton);
    }

    public void a(String str, com.mbridge.msdk.foundation.feedback.a aVar) {
        com.mbridge.msdk.foundation.feedback.bean.a aVarB = b(str);
        if (aVar != null) {
            aVarB.a(new a.g(str, aVar));
        }
    }

    public void a(String str, int i) {
        b(str).b(i);
    }

    public boolean a(String str, Context context, MBFeedBackDialog mBFeedBackDialog) {
        if (mBFeedBackDialog == null) {
            p0.c("", "mbAlertDialog  is null");
            return false;
        }
        return a(context, mBFeedBackDialog);
    }

    private boolean a(Context context, MBFeedBackDialog mBFeedBackDialog) {
        Activity activityA = a(context);
        if (activityA == null || mBFeedBackDialog == null || activityA.isDestroyed()) {
            return false;
        }
        try {
            if (!mBFeedBackDialog.isShowing() && !activityA.isFinishing()) {
                mBFeedBackDialog.show();
                return true;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }
}
