package com.bytedance.sdk.openadsdk.gff;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.sdk.component.utils.jz;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.utils.wc;
import java.util.List;

/* loaded from: classes4.dex */
public class hm extends TTDislikeDialogAbstract {
    private fxn hm;
    private String rb;

    public interface fxn {
        void fxn();

        void fxn(int i, FilterWord filterWord);

        void kg();
    }

    public hm(Context context, String str, List<FilterWord> list) {
        super(context, jz.bh(context, "tt_dislikeDialog"));
        this.fxn = str;
        this.kg = list;
    }

    private void kg() {
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.bytedance.sdk.openadsdk.gff.hm.1
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                if (hm.this.hm != null) {
                    fxn unused = hm.this.hm;
                }
            }
        });
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.sdk.openadsdk.gff.hm.2
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (hm.this.hm != null) {
                    hm.this.hm.kg();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public ViewGroup.LayoutParams getLayoutParams() {
        return new ViewGroup.LayoutParams(wc.gff(getContext()) - 120, -2);
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public View getLayoutView() {
        return new jq(getContext(), this.gff, this.kg);
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract, android.app.Dialog
    public void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            setCanceledOnTouchOutside(true);
            setCancelable(true);
            fxn();
            kg();
            setMaterialMeta(this.fxn, this.kg);
        } catch (Throwable unused) {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
        } catch (WindowManager.BadTokenException unused) {
        }
    }

    public void fxn(fxn fxnVar) {
        this.hm = fxnVar;
    }

    public void fxn(String str) {
        this.rb = str;
    }

    @Override // com.bytedance.sdk.openadsdk.gff.hie.kg
    public void fxn(int i) {
        FilterWord filterWordKg;
        if (hie.gff == i) {
            dismiss();
            return;
        }
        if (hie.rb == i) {
            fxn fxnVar = this.hm;
            if (fxnVar != null) {
                fxnVar.fxn();
                return;
            }
            return;
        }
        if (hie.kg != i || (filterWordKg = this.gff.kg()) == null || hie.fxn.equals(filterWordKg)) {
            return;
        }
        fxn fxnVar2 = this.hm;
        if (fxnVar2 != null) {
            try {
                fxnVar2.fxn(0, filterWordKg);
            } catch (Throwable unused) {
            }
        }
        dismiss();
    }

    private void fxn() {
        Window window = getWindow();
        if (window == null || window.getAttributes() == null) {
            return;
        }
        window.getAttributes().windowAnimations = 0;
    }
}
