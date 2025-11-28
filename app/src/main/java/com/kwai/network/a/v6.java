package com.kwai.network.a;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.utils.Error;

/* loaded from: classes6.dex */
public class v6 {
    public static v6 c = new v6(-1, "请求超时事件");
    public static v6 d = new v6(-2, "请求异常");
    public int a;
    public String b;

    static {
        new v6(-1000, "该业务组件未加载");
        new v6(40001, "网络错误");
        new v6(40002, "数据解析错误");
        new v6(TTVideoEngineInterface.GLOBAL_PLAYER_OPTION_AUDIOTRACK_POOL_MAX_USED_COUNT, "数据为空");
        new v6(TTVideoEngineInterface.GLOBAL_PLAYER_OPTION_AUDIOTRACK_POOL_SAMPLES_CHECK, "视频资源缓存失败");
        new v6(TTVideoEngineInterface.GLOBAL_PLAYER_OPTION_AUDIO_ADAPTER_MAX_QUEUE_SIZE, "网络超时");
        new v6(40007, "图片下载失败");
        new v6(40008, "广告场景不匹配");
        new v6(40009, "广告加载异常");
        new v6(40010, "activity场景不匹配");
        new v6(40011, "sdk初始化失败");
        new v6(40012, "权限未开启");
        new v6(Error.TOPAUTHInvalidTimestamp, "更多视频请前往快手App查看");
        new v6(100007, "复制链接失败，请稍后重试");
        new v6(100008, "内容有点敏感，不可以发送哦");
        new v6(130001, "数据不存在");
        new v6(0, "网络超时");
    }

    public v6(int i, String str) {
        this.a = i;
        this.b = str;
    }
}
