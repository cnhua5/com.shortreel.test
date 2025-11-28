package com.chartboost.sdk.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/chartboost/sdk/impl/x3;", "", "Lcom/chartboost/sdk/impl/w3;", "a", "()Lcom/chartboost/sdk/impl/w3;", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Lcom/chartboost/sdk/impl/b4;", "b", "Lcom/chartboost/sdk/impl/b4;", "displayMeasurement", "Lcom/chartboost/sdk/impl/z3;", "c", "Lcom/chartboost/sdk/impl/z3;", "deviceFieldsWrapper", "<init>", "(Landroid/content/Context;Lcom/chartboost/sdk/impl/b4;Lcom/chartboost/sdk/impl/z3;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class x3 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final b4 displayMeasurement;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final z3 deviceFieldsWrapper;

    public x3(@NotNull Context context, @NotNull b4 displayMeasurement, @NotNull z3 deviceFieldsWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(displayMeasurement, "displayMeasurement");
        Intrinsics.checkNotNullParameter(deviceFieldsWrapper, "deviceFieldsWrapper");
        this.context = context;
        this.displayMeasurement = displayMeasurement;
        this.deviceFieldsWrapper = deviceFieldsWrapper;
    }

    @NotNull
    public final DeviceBodyFields a() {
        try {
            DisplaySize displaySizeA = this.displayMeasurement.a();
            DisplaySize displaySizeD = this.displayMeasurement.d();
            String packageName = this.context.getPackageName();
            int width = displaySizeA.getWidth();
            int height = displaySizeA.getHeight();
            int width2 = displaySizeD.getWidth();
            int height2 = displaySizeD.getHeight();
            float displayMetricsDensity = this.displayMeasurement.getDisplayMetricsDensity();
            String strValueOf = String.valueOf(this.displayMeasurement.getDisplayMetricsDensityDpi());
            int iA = this.deviceFieldsWrapper.a();
            String strB = this.deviceFieldsWrapper.b();
            PackageManager packageManager = this.context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "context.packageManager");
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            return new DeviceBodyFields(width, height, width2, height2, displayMetricsDensity, strValueOf, iA, strB, packageName, b5.getPackageVersionName(packageManager, packageName), this.deviceFieldsWrapper.c());
        } catch (Exception e) {
            b7.b("Cannot create device body", e);
            return new DeviceBodyFields(0, 0, 0, 0, 0.0f, null, 0, null, null, null, false, 2047, null);
        }
    }
}
