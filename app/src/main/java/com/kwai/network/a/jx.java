package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.framework.adCommon.model.AdTrackInfo;
import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.framework.adCommon.model.KNData;
import com.kwai.network.framework.adCommon.model.KNPackInfo;
import com.kwai.network.framework.adCommon.model.config.AllianceColdConfig;
import com.kwai.network.framework.adCommon.model.config.NeoDslConfig;
import com.kwai.network.library.crash.CrashUploadRateConfig;
import com.kwai.network.library.crash.config.BlockConfig;
import com.kwai.network.library.crash.config.FeatureConfig;
import com.kwai.network.library.crash.config.MonitorConfig;
import com.kwai.network.library.crash.model.CrashRation;
import com.kwai.network.library.crash.model.ExceptionRemoteConfig;
import com.kwai.network.library.crash.model.message.AnrReason;
import com.kwai.network.library.customLogger.intenal.CustomEventRation;
import com.kwai.network.library.datamonitor.bean.CheckPointRuleMap;
import com.kwai.network.library.datamonitor.bean.DataCheckRuleMap;
import com.kwai.network.library.datamonitor.bean.ReportCheckDataRule;
import com.kwai.network.library.datamonitor.bean.VersionRule;
import com.kwai.network.library.log.obiwan.obiwan.upload.model.LogEndResponse;
import com.kwai.network.library.log.obiwan.obiwan.upload.model.LogPrepareResponse;
import com.kwai.network.library.log.obiwan.obiwan.upload.model.LogStartResponse;
import com.kwai.network.library.log.obiwan.obiwan.upload.model.LogUploadTokenResponse;
import com.kwai.network.library.log.obiwan.obiwan.upload.model.StartExtra;
import com.kwai.network.library.log.obiwan.obiwan.upload.retrieve.azeroth.ObiwanConfig;
import com.kwai.network.library.switchconfig.model.AllianceSwitchModel;
import p062OO0oOO0o.EnumC1054oOooooOooo;

@tw({EnumC1054oOooooOooo.MAX, EnumC1054oOooooOooo.SAFE})
/* loaded from: classes6.dex */
public class jx extends bx {
    @Override // com.kwai.network.a.bx
    public int a() {
        return 1002007;
    }

    @Override // com.kwai.network.a.bx
    public String b() {
        return "JsonInitTask";
    }

    @Override // com.kwai.network.a.bx
    public String a(@Nullable Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append("json初始化失败。t = ");
        sb.append(th != null ? th.toString() : "");
        return sb.toString();
    }

    @Override // com.kwai.network.a.bx
    public void a(@NonNull Context context) {
        y7.a.put(ExceptionRemoteConfig.class, new bu());
        y7.a.put(FeatureConfig.class, new cu());
        y7.a.put(AnrReason.class, new rt());
        y7.a.put(BlockConfig.class, new st());
        y7.a.put(MonitorConfig.class, new lu());
        y7.a.put(CrashRation.class, new xt());
        y7.a.put(CrashUploadRateConfig.class, new yt());
        y7.a.put(LogEndResponse.class, new hu());
        y7.a.put(LogUploadTokenResponse.class, new ku());
        y7.a.put(LogStartResponse.class, new ju());
        y7.a.put(StartExtra.class, new pu());
        y7.a.put(LogPrepareResponse.class, new iu());
        y7.a.put(ObiwanConfig.LogConfig.class, new gu());
        y7.a.put(ObiwanConfig.class, new nu());
        y7.a.put(ObiwanConfig.Task.class, new su());
        y7.a.put(KNPackInfo.class, new fu());
        y7.a.put(AdTrackInfo.AdTrackUrl.class, new ot());
        y7.a.put(KNPackInfo.VideoInfo.class, new uu());
        y7.a.put(AllianceColdConfig.CdnConfigItem.class, new ut());
        y7.a.put(KNData.class, new eu());
        y7.a.put(AdTrackInfo.class, new nt());
        y7.a.put(AllianceColdConfig.class, new pt());
        y7.a.put(NeoDslConfig.class, new mu());
        y7.a.put(AllianceColdConfig.CdnDomainsConfig.class, new vt());
        y7.a.put(KNAdInfo.class, new du());
        y7.a.put(KNPackInfo.VideoInfo.CDN.class, new tt());
        y7.a.put(AllianceSwitchModel.class, new qt());
        y7.a.put(AllianceSwitchModel.SwitchItemWrap.class, new ru());
        y7.a.put(AllianceSwitchModel.SwitchItemModel.class, new qu());
        y7.a.put(VersionRule.class, new tu());
        y7.a.put(CheckPointRuleMap.class, new wt());
        y7.a.put(DataCheckRuleMap.class, new au());
        y7.a.put(ReportCheckDataRule.class, new ou());
        y7.a.put(CustomEventRation.class, new zt());
    }
}
