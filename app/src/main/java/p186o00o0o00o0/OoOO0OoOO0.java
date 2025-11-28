package p186o00o0o00o0;

import android.text.TextUtils;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.event.AutoTrackEventType;
import com.bytedance.applog.exception.AppCrashType;
import com.bytedance.applog.log.EventBus;
import com.thinkup.expressad.videocommon.oo.m;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONObject;
import p194o0O0oo0O0o.oOooOoOooO;

/* renamed from: o00o0Ʃo00o0శƩ.OoOO0ƏOoOO0ҞƏ, reason: invalid class name */
/* loaded from: classes3.dex */
public class OoOO0OoOO0 implements EventBus.DataFetcher {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final /* synthetic */ InitConfig f16625oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final /* synthetic */ C6210OOo0OOo0 f16626oOooooOooo;

    public OoOO0OoOO0(C6210OOo0OOo0 c6210OOo0OOo0, InitConfig initConfig) {
        this.f16626oOooooOooo = c6210OOo0OOo0;
        this.f16625oOooOoOooO = initConfig;
    }

    @Override // com.bytedance.applog.log.EventBus.DataFetcher
    public Object fetch() {
        String strJoin;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m.ooo, this.f16626oOooooOooo.f16547O0o0oO0o0o);
            jSONObject.put("channel", this.f16625oOooOoOooO.getChannel());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("AppLog 版本号", "6.17.4");
            jSONObject2.put("AppLog 版本地区", "海外");
            jSONObject2.put("AppLog版本序号", 6170490);
            jSONObject2.put("请求加密开关", this.f16626oOooooOooo.f16565OoOO0OoOO0);
            jSONObject2.put("响应加密开关", this.f16625oOooOoOooO.isResponseEncryptEnabled());
            if (this.f16626oOooooOooo.f16565OoOO0OoOO0) {
                oOooOoOooO encryptor = this.f16625oOooOoOooO.getEncryptor();
                jSONObject2.put("是否配置了自定义加密", encryptor == null ? "未配置" : "客户端已配置");
                String strEncryptorType = "默认加密类型";
                if ((encryptor instanceof C6220OOooOOoo) && !"a".equals(((C6220OOooOOoo) encryptor).encryptorType())) {
                    strEncryptorType = ((C6220OOooOOoo) encryptor).encryptorType();
                }
                jSONObject2.put("自定义加密类型", strEncryptorType);
            }
            jSONObject2.put("日志开关", this.f16625oOooOoOooO.isLogEnable());
            jSONObject2.put("自定义日志打印", this.f16625oOooOoOooO.getLogger() != null);
            jSONObject2.put("AB实验开关", this.f16625oOooOoOooO.isAbEnable());
            jSONObject2.put("自动启动图开关", this.f16625oOooOoOooO.autoStart());
            jSONObject2.put("自动激活开关", this.f16625oOooOoOooO.isAutoActive());
            jSONObject2.put("H5 打通开关", this.f16625oOooOoOooO.isH5BridgeEnable());
            jSONObject2.put("H5 全埋点注入", this.f16625oOooOoOooO.isH5CollectEnable());
            jSONObject2.put("H5 打通是否允许更新用户信息开关", this.f16625oOooOoOooO.isUseBridgeUpdateUUIDEnabled());
            if (this.f16625oOooOoOooO.getH5BridgeAllowlist() != null && !this.f16625oOooOoOooO.getH5BridgeAllowlist().isEmpty()) {
                jSONObject2.put("H5 域名白名单", TextUtils.join("、", this.f16625oOooOoOooO.getH5BridgeAllowlist()));
            }
            jSONObject2.put("不过滤 H5 域名开关", this.f16625oOooOoOooO.isH5BridgeAllowAll());
            jSONObject2.put("全埋点开关", this.f16625oOooOoOooO.isAutoTrackEnabled());
            ArrayList arrayList = new ArrayList();
            if (AutoTrackEventType.a(this.f16625oOooOoOooO.getAutoTrackEventType(), 4)) {
                arrayList.add("点击事件");
            }
            if (AutoTrackEventType.a(this.f16625oOooOoOooO.getAutoTrackEventType(), 2)) {
                arrayList.add("页面事件");
            }
            if (AutoTrackEventType.a(this.f16625oOooOoOooO.getAutoTrackEventType(), 8)) {
                arrayList.add("页面离开事件");
            }
            if (!arrayList.isEmpty()) {
                jSONObject.put("全埋点类型", TextUtils.join("、", arrayList));
            }
            jSONObject2.put("视图曝光开关", this.f16625oOooOoOooO.isExposureEnabled());
            jSONObject2.put("内部监控开关", this.f16625oOooOoOooO.isMonitorEnabled());
            jSONObject2.put("采集屏幕方向开关", this.f16625oOooOoOooO.isScreenOrientationEnabled());
            jSONObject2.put("初始化 UUID", this.f16625oOooOoOooO.getUserUniqueId());
            jSONObject2.put("初始化 UUID 类型", this.f16625oOooOoOooO.getUserUniqueIdType());
            jSONObject2.put("采集 OAID 开关", this.f16625oOooOoOooO.isOaidEnabled());
            jSONObject2.put("补偿 OAID 开关", this.f16625oOooOoOooO.isReportOaidEnable());
            jSONObject2.put("采集 MAC 开关", this.f16625oOooOoOooO.isMacEnable());
            jSONObject2.put("采集 ANDROID ID 开关", this.f16625oOooOoOooO.isAndroidIdEnabled());
            jSONObject2.put("采集运营商信息开关", this.f16625oOooOoOooO.isOperatorInfoEnabled());
            jSONObject2.put("采集 ICCID 开关", this.f16625oOooOoOooO.isIccIdEnabled());
            jSONObject2.put("采集 SerialNumber 开关", this.f16625oOooOoOooO.isSerialNumberEnable());
            jSONObject2.put("自动采集 FRAGMENT 开关", this.f16625oOooOoOooO.isAutoTrackFragmentEnabled());
            jSONObject2.put("后台静默开关", this.f16625oOooOoOooO.isSilenceInBackground());
            jSONObject2.put("鸿蒙设备采集开关", this.f16625oOooOoOooO.isHarmonyEnabled());
            jSONObject2.put("隐私模式开关", this.f16626oOooooOooo.f16558Oo0OOOo0OO);
            jSONObject2.put("禁止采集详细信息开关", !this.f16626oOooooOooo.reportPhoneDetailInfo());
            jSONObject2.put("采集 Crash", AppCrashType.hasCrashType(this.f16625oOooOoOooO.getTrackCrashType(), 1) ? "JAVA" : "不采集");
            jSONObject2.put("ALINK 监听", this.f16626oOooooOooo.f16560Oo0o0Oo0o0 != null);
            jSONObject2.put("自定义激活参数", this.f16626oOooooOooo.f16561Oo0oOOo0oO != null);
            jSONObject2.put("延迟深度链接开关", this.f16625oOooOoOooO.isDeferredALinkEnabled());
            jSONObject2.put("缓存文件名称", this.f16625oOooOoOooO.getSpName());
            jSONObject2.put("数据库文件名称", this.f16625oOooOoOooO.getDbName());
            jSONObject2.put("监听生命周期", this.f16625oOooOoOooO.isHandleLifeCycle());
            jSONObject2.put("小版本号", this.f16625oOooOoOooO.getVersionMinor());
            jSONObject2.put("版本号编码", String.valueOf(this.f16625oOooOoOooO.getVersionCode()));
            jSONObject2.put("版本号", this.f16625oOooOoOooO.getVersion());
            jSONObject2.put("应用名称", this.f16625oOooOoOooO.getAppName());
            jSONObject2.put("圈选配置", this.f16625oOooOoOooO.getPicker() != null);
            jSONObject2.put("当前进程", this.f16626oOooooOooo.f16549O0oOOO0oOO.m16700O0oO0O0oO0() ? "主进程" : "子进程");
            jSONObject2.put("地区", this.f16625oOooOoOooO.getRegion());
            jSONObject2.put("语言", this.f16625oOooOoOooO.getLanguage());
            jSONObject2.put("PLAY 开关", this.f16625oOooOoOooO.isPlayEnable());
            jSONObject2.put("Gaid 开关", this.f16625oOooOoOooO.isGaidEnabled());
            jSONObject2.put("屏幕信息开关", this.f16625oOooOoOooO.isDisplayDensityAndDpiEnabled());
            jSONObject2.put("CPU Abi 开关", this.f16625oOooOoOooO.isCPUAbiEnabled());
            jSONObject2.put("曝光事件是否重复产生开关", this.f16625oOooOoOooO.isAbTestExposureEventRepeatEnabled());
            jSONObject2.put("LaunchTerminate 开关", this.f16625oOooOoOooO.isLaunchTerminateEnabled());
            if (this.f16625oOooOoOooO.isGaidEnabled()) {
                jSONObject2.put("GAID 获取超时时间", this.f16625oOooOoOooO.getGaidTimeOutMilliSeconds());
            }
            jSONObject2.put("PageMeta 接口注解开关", this.f16625oOooOoOooO.isPageMetaAnnotationEnable());
            if (this.f16625oOooOoOooO.getUriConfig() != null) {
                ArrayList arrayList2 = new ArrayList();
                if (this.f16625oOooOoOooO.getUriConfig().getSendUris() != null) {
                    arrayList2.addAll(Arrays.asList(this.f16625oOooOoOooO.getUriConfig().getSendUris()));
                }
                if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(this.f16625oOooOoOooO.getUriConfig().getRegisterUri())) {
                    arrayList2.add(this.f16625oOooOoOooO.getUriConfig().getRegisterUri());
                }
                if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(this.f16625oOooOoOooO.getUriConfig().getSettingUri())) {
                    arrayList2.add(this.f16625oOooOoOooO.getUriConfig().getSettingUri());
                }
                if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(this.f16625oOooOoOooO.getUriConfig().getAbUri())) {
                    arrayList2.add(this.f16625oOooOoOooO.getUriConfig().getAbUri());
                }
                if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(this.f16625oOooOoOooO.getUriConfig().getActiveUri())) {
                    arrayList2.add(this.f16625oOooOoOooO.getUriConfig().getActiveUri());
                }
                if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(this.f16625oOooOoOooO.getUriConfig().getSettingUri())) {
                    arrayList2.add(this.f16625oOooOoOooO.getUriConfig().getSettingUri());
                }
                if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(this.f16625oOooOoOooO.getUriConfig().getBusinessUri())) {
                    arrayList2.add(this.f16625oOooOoOooO.getUriConfig().getBusinessUri());
                }
                if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(this.f16625oOooOoOooO.getUriConfig().getProfileUri())) {
                    arrayList2.add(this.f16625oOooOoOooO.getUriConfig().getProfileUri());
                }
                if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(this.f16625oOooOoOooO.getUriConfig().getReportOaidUri())) {
                    arrayList2.add(this.f16625oOooOoOooO.getUriConfig().getReportOaidUri());
                }
                if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(this.f16625oOooOoOooO.getUriConfig().getAlinkAttributionUri())) {
                    arrayList2.add(this.f16625oOooOoOooO.getUriConfig().getAlinkAttributionUri());
                }
                if (AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(this.f16625oOooOoOooO.getUriConfig().getAlinkQueryUri())) {
                    arrayList2.add(this.f16625oOooOoOooO.getUriConfig().getAlinkQueryUri());
                }
                strJoin = TextUtils.join("、", arrayList2);
            } else {
                strJoin = "SaaS 默认";
            }
            jSONObject2.put("服务域名配置", strJoin);
            jSONObject.put(com.thinkup.expressad.foundation.on.on.o.m.nno, jSONObject2);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
