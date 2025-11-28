package com.kwai.network.sdk.core.funnel.collector.model;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.kwai.network.a.uj;

@Keep
/* loaded from: classes6.dex */
public class Date implements uj {
    public int day;
    public int month;
    public int weekday;
    public int year;

    @Override // com.kwai.network.a.uj
    public boolean canSetPath() {
        return true;
    }

    @Override // com.kwai.network.a.uj
    public Object getPath(String str) {
        int i;
        str.getClass();
        switch (str) {
            case "day":
                i = this.day;
                break;
            case "year":
                i = this.year;
                break;
            case "month":
                i = this.month;
                break;
            case "weekday":
                i = this.weekday;
                break;
            default:
                return null;
        }
        return Integer.valueOf(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    @Override // com.kwai.network.a.uj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setPath(java.lang.String r5, java.lang.Object r6) {
        /*
            r4 = this;
            int r0 = r5.hashCode()
            r1 = 99228(0x1839c, float:1.39048E-40)
            r2 = 2
            r3 = 1
            if (r0 == r1) goto L2a
            r1 = 3704893(0x38883d, float:5.191661E-39)
            if (r0 == r1) goto L20
            r1 = 104080000(0x6342280, float:3.3879584E-35)
            if (r0 == r1) goto L16
            goto L34
        L16:
            java.lang.String r0 = "month"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L34
            r0 = r3
            goto L35
        L20:
            java.lang.String r0 = "year"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L34
            r0 = 0
            goto L35
        L2a:
            java.lang.String r0 = "day"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L34
            r0 = r2
            goto L35
        L34:
            r0 = -1
        L35:
            if (r0 == 0) goto L69
            if (r0 == r3) goto L60
            if (r0 != r2) goto L44
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.day = r5
            return
        L44:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "set date."
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = " is not supported"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r6.<init>(r5)
            throw r6
        L60:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.month = r5
            return
        L69:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.year = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.sdk.core.funnel.collector.model.Date.setPath(java.lang.String, java.lang.Object):void");
    }

    @NonNull
    public String toString() {
        return this.year + "/" + this.month + "/" + this.day;
    }
}
