package com.thinkup.expressad.video.signal.factory;

import com.thinkup.expressad.video.signal.mm;
import com.thinkup.expressad.video.signal.mo;
import com.thinkup.expressad.video.signal.n;
import com.thinkup.expressad.video.signal.o.o0;
import com.thinkup.expressad.video.signal.o.om;
import com.thinkup.expressad.video.signal.on;
import com.thinkup.expressad.video.signal.oo;

/* loaded from: classes7.dex */
public class o implements IJSFactory {
    protected n m;
    protected mm n;
    protected com.thinkup.expressad.video.signal.o o;
    protected on o0;
    protected mo om;
    protected com.thinkup.expressad.video.signal.m on;
    protected oo oo;

    @Override // com.thinkup.expressad.video.signal.factory.IJSFactory
    public com.thinkup.expressad.video.signal.o getActivityProxy() {
        if (this.o == null) {
            this.o = new com.thinkup.expressad.video.signal.o.o();
        }
        return this.o;
    }

    @Override // com.thinkup.expressad.video.signal.factory.IJSFactory
    public mo getIJSRewardVideoV1() {
        if (this.om == null) {
            this.om = new om();
        }
        return this.om;
    }

    @Override // com.thinkup.expressad.video.signal.factory.IJSFactory
    public com.thinkup.expressad.video.signal.m getJSBTModule() {
        if (this.on == null) {
            this.on = new com.thinkup.expressad.video.signal.o.m();
        }
        return this.on;
    }

    @Override // com.thinkup.expressad.video.signal.factory.IJSFactory
    public n getJSCommon() {
        if (this.m == null) {
            this.m = new com.thinkup.expressad.video.signal.o.n();
        }
        return this.m;
    }

    @Override // com.thinkup.expressad.video.signal.factory.IJSFactory
    public oo getJSContainerModule() {
        if (this.oo == null) {
            this.oo = new o0();
        }
        return this.oo;
    }

    @Override // com.thinkup.expressad.video.signal.factory.IJSFactory
    public on getJSNotifyProxy() {
        if (this.o0 == null) {
            this.o0 = new com.thinkup.expressad.video.signal.o.oo();
        }
        return this.o0;
    }

    @Override // com.thinkup.expressad.video.signal.factory.IJSFactory
    public mm getJSVideoModule() {
        if (this.n == null) {
            this.n = new com.thinkup.expressad.video.signal.o.on();
        }
        return this.n;
    }
}
