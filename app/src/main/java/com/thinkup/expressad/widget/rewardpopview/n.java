package com.thinkup.expressad.widget.rewardpopview;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.mn;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes7.dex */
public class n {
    private static final String mnn = "AcquireRewardPopViewParameters";
    public String m;
    public String m0;
    public String mm;
    public String mn;
    public com.thinkup.expressad.widget.rewardpopview.o mnm;
    public String mo;
    public int n;
    public String n0;
    public String nm;
    public String nn;
    public String no;
    public String o;
    public String o00;
    public List<String> o0m;
    public List<String> o0o;
    public String on;
    public int o0 = 5;
    public int oo = 0;
    public boolean om = true;
    public int o0n = -15750;
    public int oo0 = -27861;
    public int ooo = -1054;
    public int oom = -8011;
    public int oon = -29952;
    public int om0 = 871331329;
    public int omo = -1741031;
    public int omm = -7772596;
    public int omn = -1;
    public int on0 = -2988288;
    public int ono = -1;
    public int onm = -1;
    public int onn = -939524096;
    public int m00 = -1043;
    public int m0o = -17041;
    public int m0m = -1280767;
    public int m0n = 40;
    public float mo0 = 3.0f;
    public float moo = 1.5f;
    public float mom = 1.8f;
    public int mon = -1;
    public int mm0 = -7640251;
    public int mmo = -12898009;
    public int mmm = 40;
    public float mmn = 3.0f;
    public float mn0 = 1.5f;
    public float mno = 1.8f;

    public static class o {
        private n o;

        public o(String str, String str2, int i, String str3) throws Resources.NotFoundException {
            n nVar = new n();
            this.o = nVar;
            nVar.o = str;
            nVar.m = str2;
            nVar.n = i;
            nVar.on = str3;
            Context contextOn = o0n.m().on();
            this.o.m0 = contextOn.getString(mn.o(contextOn, "thinkup_default_question_title_text", "string"));
            this.o.mo = contextOn.getString(mn.o(contextOn, "thinkup_question_tip_text", "string"));
            this.o.mm = contextOn.getString(mn.o(contextOn, "thinkup_success_title_text", "string"));
            this.o.mn = contextOn.getString(mn.o(contextOn, "thinkup_success_tip_text", "string"));
            this.o.n0 = contextOn.getString(mn.o(contextOn, "thinkup_fail_title_text", "string"));
            this.o.no = contextOn.getString(mn.o(contextOn, "thinkup_fail_tip_text", "string"));
            this.o.nm = contextOn.getString(mn.o(contextOn, "thinkup_slide_title_text", "string"));
            this.o.nn = contextOn.getString(mn.o(contextOn, "thinkup_slide_tip_text", "string"));
            this.o.o00 = contextOn.getString(mn.o(contextOn, "thinkup_slide_success_text", "string"));
            String[] stringArray = contextOn.getResources().getStringArray(mn.o(contextOn, "thinkup_random_answers", "array"));
            this.o.o0m = Arrays.asList(stringArray);
        }

        private void m() throws Resources.NotFoundException {
            Context contextOn = o0n.m().on();
            this.o.m0 = contextOn.getString(mn.o(contextOn, "thinkup_default_question_title_text", "string"));
            this.o.mo = contextOn.getString(mn.o(contextOn, "thinkup_question_tip_text", "string"));
            this.o.mm = contextOn.getString(mn.o(contextOn, "thinkup_success_title_text", "string"));
            this.o.mn = contextOn.getString(mn.o(contextOn, "thinkup_success_tip_text", "string"));
            this.o.n0 = contextOn.getString(mn.o(contextOn, "thinkup_fail_title_text", "string"));
            this.o.no = contextOn.getString(mn.o(contextOn, "thinkup_fail_tip_text", "string"));
            this.o.nm = contextOn.getString(mn.o(contextOn, "thinkup_slide_title_text", "string"));
            this.o.nn = contextOn.getString(mn.o(contextOn, "thinkup_slide_tip_text", "string"));
            this.o.o00 = contextOn.getString(mn.o(contextOn, "thinkup_slide_success_text", "string"));
            String[] stringArray = contextOn.getResources().getStringArray(mn.o(contextOn, "thinkup_random_answers", "array"));
            this.o.o0m = Arrays.asList(stringArray);
        }

        private o m0(String str) {
            this.o.nn = str;
            return this;
        }

        private o mm(int i) {
            this.o.omm = i;
            return this;
        }

        private o mn(int i) {
            this.o.omn = i;
            return this;
        }

        private o mo(String str) {
            this.o.o00 = str;
            return this;
        }

        private o n(String str) {
            this.o.mm = str;
            return this;
        }

        private o n0(int i) {
            this.o.on0 = i;
            return this;
        }

        private o nm(int i) {
            this.o.onm = i;
            return this;
        }

        private o nn(int i) {
            this.o.onn = i;
            return this;
        }

        private o no(int i) {
            this.o.ono = i;
            return this;
        }

        private o o0(String str) {
            this.o.mn = str;
            return this;
        }

        private o o00(int i) {
            this.o.m00 = i;
            return this;
        }

        private o o0m(int i) {
            this.o.m0m = i;
            return this;
        }

        private o o0n(int i) {
            this.o.m0n = i;
            return this;
        }

        private o o0o(int i) {
            this.o.m0o = i;
            return this;
        }

        private o om(String str) {
            this.o.no = str;
            return this;
        }

        private o on(String str) {
            this.o.nm = str;
            return this;
        }

        private o oo(String str) {
            this.o.n0 = str;
            return this;
        }

        private o oo0(int i) {
            this.o.mon = i;
            return this;
        }

        private o oom(int i) {
            this.o.mmo = i;
            return this;
        }

        private o oon(int i) {
            this.o.mmm = i;
            return this;
        }

        private o ooo(int i) {
            this.o.mm0 = i;
            return this;
        }

        public final o o(int i) {
            this.o.o0 = i;
            return this;
        }

        private o m0(int i) {
            this.o.om0 = i;
            return this;
        }

        private o mo(int i) {
            this.o.omo = i;
            return this;
        }

        private o n(int i) {
            this.o.o0n = i;
            return this;
        }

        private o o(boolean z) {
            this.o.om = z;
            return this;
        }

        private o o0(int i) {
            this.o.oo0 = i;
            return this;
        }

        private o om(int i) {
            this.o.oom = i;
            return this;
        }

        private o on(int i) {
            this.o.oon = i;
            return this;
        }

        private o oo(int i) {
            this.o.ooo = i;
            return this;
        }

        private o n(float f) {
            this.o.mom = f;
            return this;
        }

        private o o(String str) {
            this.o.m0 = str;
            return this;
        }

        private o o0(float f) {
            this.o.mmn = f;
            return this;
        }

        private o om(float f) {
            this.o.mno = f;
            return this;
        }

        private o oo(float f) {
            this.o.mn0 = f;
            return this;
        }

        public final o o(ArrayList<String> arrayList) {
            this.o.o0o = arrayList;
            return this;
        }

        private o o(float f) {
            this.o.mo0 = f;
            return this;
        }

        public final o o(com.thinkup.expressad.widget.rewardpopview.o oVar) {
            this.o.mnm = oVar;
            return this;
        }

        public final n o() {
            return this.o;
        }

        public final o m(int i) {
            this.o.oo = i;
            return this;
        }

        private o m(String str) {
            this.o.mo = str;
            return this;
        }

        private o m(ArrayList<String> arrayList) {
            this.o.o0m = arrayList;
            return this;
        }

        private o m(float f) {
            this.o.moo = f;
            return this;
        }
    }

    private static o o(String str, String str2, int i, String str3) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (i == 0) {
            i = 1;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "EN";
        }
        return new o(str, str2, i, str3);
    }
}
