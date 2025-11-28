package com.bytedance.adsdk.ugeno.jq.fxn;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.fxn;
import com.bytedance.adsdk.ugeno.jq.bh.kg;
import com.bytedance.adsdk.ugeno.kg.gff;
import com.bytedance.adsdk.ugeno.rb;
import com.bytedance.adsdk.ugeno.sg.fxn;
import com.bytedance.adsdk.ugeno.sg.hm;
import com.bytedance.adsdk.ugeno.sg.tw;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class fxn extends kg {
    private String cj;
    private boolean jch;
    private String jt;
    private boolean lu;
    private String oox;
    private int op;
    private int qx;
    private String vkm;
    private fxn.C0141fxn zc;

    public fxn(Context context) {
        super(context);
        this.oox = "row";
    }

    private void hm() {
        if (TextUtils.isEmpty(this.vkm)) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.jq.bh.fxn) this.rb).setCompoundDrawables(null, null, null, null);
        if (!this.vkm.startsWith("local://")) {
            rb.fxn().kg().fxn(this.jq, this.vkm, new fxn.InterfaceC0134fxn() { // from class: com.bytedance.adsdk.ugeno.jq.fxn.fxn.1
                @Override // com.bytedance.adsdk.ugeno.fxn.InterfaceC0134fxn
                public void fxn(final Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    tw.fxn(new Runnable() { // from class: com.bytedance.adsdk.ugeno.jq.fxn.fxn.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            fxn.this.kg(new BitmapDrawable(((gff) fxn.this).kg.getResources(), bitmap));
                        }
                    });
                }
            });
            return;
        }
        try {
            String strReplace = this.vkm.replace("local://", "");
            Context context = this.kg;
            kg(tw.fxn(context, hm.kg(context, strReplace)));
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public void ei() {
        super.ei();
        if (this.jch) {
            ((com.bytedance.adsdk.ugeno.jq.bh.fxn) this.rb).setTextColor(this.qx);
        }
        if (this.lu) {
            if (this.qu) {
                fxn(this.zc);
            } else {
                hm(this.op);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kg.gff
    public void kee() {
        super.kee();
        if (this.jch) {
            ((com.bytedance.adsdk.ugeno.jq.bh.fxn) this.rb).setTextColor(((kg) this).bmc);
        }
        if (this.lu) {
            if (this.qu) {
                fxn(this.fqm);
            } else {
                hm(this.swx);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.jq.bh.kg, com.bytedance.adsdk.ugeno.kg.gff
    public void kg() throws JSONException {
        super.kg();
        hm();
        ((com.bytedance.adsdk.ugeno.jq.bh.fxn) this.rb).setGravity(17);
    }

    @Override // com.bytedance.adsdk.ugeno.jq.bh.kg, com.bytedance.adsdk.ugeno.kg.gff
    public void fxn(String str, String str2) {
        super.fxn(str, str2);
        str.getClass();
        switch (str) {
            case "direction":
                this.oox = str2;
                break;
            case "highlightTextColor":
            case "highlightedTextColor":
                this.qx = com.bytedance.adsdk.ugeno.sg.fxn.fxn(str2);
                this.jch = true;
                break;
            case "image":
                this.vkm = str2;
                break;
            case "highlightImage":
                this.jt = str2;
                break;
            case "highlightBackgroundColor":
                if (com.bytedance.adsdk.ugeno.sg.fxn.gff(str2)) {
                    this.qu = true;
                    this.zc = com.bytedance.adsdk.ugeno.sg.fxn.kg(str2);
                } else {
                    this.op = com.bytedance.adsdk.ugeno.sg.fxn.fxn(str2);
                    this.qu = false;
                }
                this.lu = true;
                break;
            case "highlightBackgroundImage":
                this.cj = str2;
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public void kg(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        String str = this.oox;
        switch (str.hashCode()) {
            case -1781065991:
                if (str.equals("column_reverse")) {
                    ((com.bytedance.adsdk.ugeno.jq.bh.fxn) this.rb).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
                    return;
                }
                break;
            case -1354837162:
                if (str.equals("column")) {
                    ((com.bytedance.adsdk.ugeno.jq.bh.fxn) this.rb).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
                    return;
                }
                break;
            case -207799939:
                if (str.equals("row_reverse")) {
                    ((com.bytedance.adsdk.ugeno.jq.bh.fxn) this.rb).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
                    return;
                }
                break;
            case 113114:
                str.equals("row");
                break;
        }
        ((com.bytedance.adsdk.ugeno.jq.bh.fxn) this.rb).setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }
}
