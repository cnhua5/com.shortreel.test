package p213o0Oo0O;

import java.util.HashMap;

/* renamed from: o0Oʉo0Oবʉ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes5.dex */
public class oOoOoOoO implements oOOoooOOoo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f17334oOooOoOooO;

    public oOoOoOoO(int i) {
        this.f17334oOooOoOooO = i;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static StackTraceElement[] m17013oOoOoOoO(StackTraceElement[] stackTraceElementArr, int i) {
        int i2;
        HashMap map = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i3 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i3];
            Integer num = (Integer) map.get(stackTraceElement);
            if (num == null || !m17014oOooooOooo(stackTraceElementArr, num.intValue(), i3)) {
                stackTraceElementArr2[i4] = stackTraceElementArr[i3];
                i4++;
                i5 = 1;
                i2 = i3;
            } else {
                int iIntValue = i3 - num.intValue();
                if (i5 < i) {
                    System.arraycopy(stackTraceElementArr, i3, stackTraceElementArr2, i4, iIntValue);
                    i4 += iIntValue;
                    i5++;
                }
                i2 = (iIntValue - 1) + i3;
            }
            map.put(stackTraceElement, Integer.valueOf(i3));
            i3 = i2 + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i4];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i4);
        return stackTraceElementArr3;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m17014oOooooOooo(StackTraceElement[] stackTraceElementArr, int i, int i2) {
        int i3 = i2 - i;
        if (i2 + i3 > stackTraceElementArr.length) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!stackTraceElementArr[i + i4].equals(stackTraceElementArr[i2 + i4])) {
                return false;
            }
        }
        return true;
    }

    @Override // p213o0Oo0O.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public StackTraceElement[] mo17012oOooOoOooO(StackTraceElement[] stackTraceElementArr) {
        StackTraceElement[] stackTraceElementArrM17013oOoOoOoO = m17013oOoOoOoO(stackTraceElementArr, this.f17334oOooOoOooO);
        return stackTraceElementArrM17013oOoOoOoO.length < stackTraceElementArr.length ? stackTraceElementArrM17013oOoOoOoO : stackTraceElementArr;
    }
}
