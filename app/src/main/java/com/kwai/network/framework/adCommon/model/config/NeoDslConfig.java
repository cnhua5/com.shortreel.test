package com.kwai.network.framework.adCommon.model.config;

import androidx.annotation.Keep;
import com.kwai.network.a.z8;
import java.io.Serializable;

@Keep
/* loaded from: classes6.dex */
public class NeoDslConfig extends z8 implements Serializable {
    public static final long serialVersionUID = -1505311950966650679L;
    public String key;
    public String min_sdk_version;
    public double sampling_rate;
    public String value;

    @Keep
    public NeoDslConfig() {
    }
}
