package com.kwai.network.sdk.annotations;

import androidx.annotation.Keep;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR})
@Keep
@KsAdSdkApi
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes6.dex */
public @interface KsAdSdkImpl {
    Class<?> value();
}
