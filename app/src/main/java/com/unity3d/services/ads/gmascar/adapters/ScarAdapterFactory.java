package com.unity3d.services.ads.gmascar.adapters;

import com.unity3d.scar.adapter.common.C5813oOooooOooo;
import com.unity3d.scar.adapter.common.O00ooO00oo;
import com.unity3d.scar.adapter.common.oOOoooOOoo;
import com.unity3d.services.ads.gmascar.finder.ScarAdapterVersion;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.properties.SdkProperties;
import java.lang.reflect.InvocationTargetException;
import p007O00oOO00oO.oOooOoOooO;

/* loaded from: classes7.dex */
public class ScarAdapterFactory {

    /* renamed from: com.unity3d.services.ads.gmascar.adapters.ScarAdapterFactory$1 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$unity3d$services$ads$gmascar$finder$ScarAdapterVersion;

        static {
            int[] iArr = new int[ScarAdapterVersion.values().length];
            $SwitchMap$com$unity3d$services$ads$gmascar$finder$ScarAdapterVersion = iArr;
            try {
                iArr[ScarAdapterVersion.V21.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$unity3d$services$ads$gmascar$finder$ScarAdapterVersion[ScarAdapterVersion.V23.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$unity3d$services$ads$gmascar$finder$ScarAdapterVersion[ScarAdapterVersion.NA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void reportAdapterFailure(ScarAdapterVersion scarAdapterVersion, oOOoooOOoo oooooooooo) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String str = String.format("SCAR version %s is not supported.", scarAdapterVersion.name());
        oooooooooo.handleError(C5813oOooooOooo.m13379oOooooOooo(str));
        DeviceLog.debug(str);
    }

    public O00ooO00oo createScarAdapter(ScarAdapterVersion scarAdapterVersion, oOOoooOOoo oooooooooo) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i = AnonymousClass1.$SwitchMap$com$unity3d$services$ads$gmascar$finder$ScarAdapterVersion[scarAdapterVersion.ordinal()];
        if (i == 1) {
            return new oOooOoOooO(oooooooooo, SdkProperties.getVersionName());
        }
        if (i == 2) {
            return new p069OOOOOOOOOO.oOooOoOooO(oooooooooo, SdkProperties.getVersionName());
        }
        reportAdapterFailure(scarAdapterVersion, oooooooooo);
        return null;
    }
}
