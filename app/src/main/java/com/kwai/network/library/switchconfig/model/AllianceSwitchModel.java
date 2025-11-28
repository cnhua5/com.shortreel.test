package com.kwai.network.library.switchconfig.model;

import androidx.annotation.Keep;
import com.kwai.network.a.z8;
import com.kwai.network.framework.adCommon.model.config.AllianceColdConfig;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes6.dex */
public class AllianceSwitchModel extends z8 implements Serializable {
    public AllianceColdConfig a;
    public List<SwitchItemWrap> b;

    public static class SwitchItemModel extends z8 implements Serializable {
        public String a;
        public int b;
        public String c;
        public Object d;
        public Object e;

        @Keep
        public SwitchItemModel() {
        }
    }

    public static class SwitchItemWrap extends z8 implements Serializable {
        public String a;
        public List<SwitchItemModel> b;

        @Keep
        public SwitchItemWrap() {
        }
    }

    @Keep
    public AllianceSwitchModel() {
    }
}
