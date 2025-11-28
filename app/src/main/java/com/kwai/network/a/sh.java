package com.kwai.network.a;

import android.graphics.Color;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class sh implements ai<ng> {
    public int a;

    public sh(int i) {
        this.a = i;
    }

    @Override // com.kwai.network.a.ai
    public ng a(JsonReader jsonReader, float f) throws IOException {
        int i;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        boolean z = jsonReader.peek() == JsonToken.BEGIN_ARRAY;
        if (z) {
            jsonReader.beginArray();
        }
        while (jsonReader.hasNext()) {
            arrayList.add(Float.valueOf((float) jsonReader.nextDouble()));
        }
        if (z) {
            jsonReader.endArray();
        }
        if (this.a == -1) {
            this.a = arrayList.size() / 4;
        }
        int i3 = this.a;
        float[] fArr = new float[i3];
        int[] iArr = new int[i3];
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < this.a * 4; i6++) {
            int i7 = i6 / 4;
            double dFloatValue = ((Float) arrayList.get(i6)).floatValue();
            int i8 = i6 % 4;
            if (i8 == 0) {
                fArr[i7] = (float) dFloatValue;
            } else if (i8 == 1) {
                i4 = (int) (dFloatValue * 255.0d);
            } else if (i8 == 2) {
                i5 = (int) (dFloatValue * 255.0d);
            } else if (i8 == 3) {
                iArr[i7] = Color.argb(255, i4, i5, (int) (dFloatValue * 255.0d));
            }
        }
        ng ngVar = new ng(fArr, iArr);
        int i9 = this.a * 4;
        if (arrayList.size() > i9) {
            int size = (arrayList.size() - i9) / 2;
            double[] dArr = new double[size];
            double[] dArr2 = new double[size];
            int i10 = 0;
            while (i9 < arrayList.size()) {
                if (i9 % 2 == 0) {
                    dArr[i10] = ((Float) arrayList.get(i9)).floatValue();
                } else {
                    dArr2[i10] = ((Float) arrayList.get(i9)).floatValue();
                    i10++;
                }
                i9++;
            }
            while (true) {
                int[] iArr2 = ngVar.b;
                if (i2 >= iArr2.length) {
                    break;
                }
                int i11 = iArr2[i2];
                double d = ngVar.a[i2];
                int i12 = 1;
                while (true) {
                    if (i12 >= size) {
                        i = (int) (dArr2[size - 1] * 255.0d);
                        break;
                    }
                    int i13 = i12 - 1;
                    double d2 = dArr[i13];
                    double d3 = dArr[i12];
                    if (d3 >= d) {
                        double d4 = dArr2[i13];
                        i = (int) ((d4 + (((d - d2) / (d3 - d2)) * (dArr2[i12] - d4))) * 255.0d);
                        break;
                    }
                    i12++;
                }
                ngVar.b[i2] = Color.argb(i, Color.red(i11), Color.green(i11), Color.blue(i11));
                i2++;
            }
        }
        return ngVar;
    }
}
