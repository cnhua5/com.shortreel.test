package com.kwai.network.a;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import p062OO0oOO0o.EnumC1054oOooooOooo;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes6.dex */
public @interface tw {
    EnumC1054oOooooOooo[] value() default {EnumC1054oOooooOooo.NORMAL};
}
