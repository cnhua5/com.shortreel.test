package com.kwai.network.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class xn extends AppCompatTextView {

    @Nullable
    public Spannable a;

    public xn(@NonNull Context context) {
        super(context);
        getPaint().setAntiAlias(true);
    }

    public static /* synthetic */ ql a(xn xnVar, List list, Context context, String str, Map map, cl clVar, tl tlVar) throws JSONException {
        Context context2;
        cl clVar2;
        tl tlVar2;
        b3 b3Var;
        Bitmap drawingCache;
        xnVar.getClass();
        if (!aa.a((List<?>) list)) {
            return null;
        }
        Iterator it = list.iterator();
        ql qlVar = null;
        while (it.hasNext()) {
            ql qlVar2 = (ql) it.next();
            if (qlVar2 == null || TextUtils.isEmpty(qlVar2.c) || !str.contains(qlVar2.c) || (b3Var = qlVar2.b) == null) {
                context2 = context;
                clVar2 = clVar;
                tlVar2 = tlVar;
            } else {
                context2 = context;
                clVar2 = clVar;
                tlVar2 = tlVar;
                View viewA = new ck().a(context2, new om().a(context2, clVar2, tlVar2, b3Var, new HashMap()));
                if (viewA != null) {
                    viewA.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    viewA.layout(0, 0, viewA.getMeasuredWidth(), viewA.getMeasuredHeight());
                    viewA.buildDrawingCache();
                    drawingCache = viewA.getDrawingCache();
                } else {
                    drawingCache = null;
                }
                map.put(qlVar2, drawingCache);
                if (str.indexOf(qlVar2.c) + qlVar2.c.length() >= str.length()) {
                    qlVar = qlVar2;
                }
            }
            context = context2;
            clVar = clVar2;
            tlVar = tlVar2;
        }
        return qlVar;
    }

    @Nullable
    public Spannable getSpannable() {
        return this.a;
    }
}
