package p186o00o0o00o0;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.applog.InitConfig;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.lang.reflect.Method;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.OOOoɁOOOoćɁ */
/* loaded from: classes3.dex */
public class C6208OOOoOOOo extends AbstractC6282oOOOooOOOo {

    /* renamed from: O000oŠO000o͗Š */
    public final Context f16533O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final C6210OOo0OOo0 f16534O00ooO00oo;

    public C6208OOOoOOOo(C6210OOo0OOo0 c6210OOo0OOo0, Context context) {
        super(true, false);
        this.f16534O00ooO00oo = c6210OOo0OOo0;
        this.f16533O000oO000o = context;
    }

    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOooOęoOooOၑę */
    public String mo16365oOooOoOooO() {
        return "Display";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Class, java.lang.Class<android.view.Display>] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    @Override // p186o00o0o00o0.AbstractC6282oOOOooOOOo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo16366oOooooOooo(JSONObject jSONObject) throws JSONException {
        int iIntValue;
        String str;
        int iIntValue2 = Display.class;
        InitConfig initConfig = this.f16534O00ooO00oo.getInitConfig();
        if (initConfig != null ? initConfig.isDisplayDensityAndDpiEnabled() : true) {
            int i = this.f16533O000oO000o.getResources().getDisplayMetrics().densityDpi;
            switch (i) {
                case 120:
                    str = "ldpi";
                    break;
                case 240:
                    str = "hdpi";
                    break;
                case 260:
                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN /* 280 */:
                case 300:
                case 320:
                    str = "xhdpi";
                    break;
                case 340:
                case 360:
                case 400:
                case 420:
                case TTVideoEngineInterface.PLAYER_OPTION_AUDIO_PROCESSOR_ADDR /* 440 */:
                case 480:
                    str = "xxhdpi";
                    break;
                case 560:
                case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK /* 640 */:
                    str = "xxxhdpi";
                    break;
                default:
                    str = "mdpi";
                    break;
            }
            jSONObject.put("density_dpi", i);
            jSONObject.put("display_density", str);
        }
        WindowManager windowManager = (WindowManager) this.f16533O000oO000o.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = windowManager.getDefaultDisplay();
        try {
            try {
            } catch (Throwable th) {
                th = th;
                this.f16534O00ooO00oo.f16562OoO0OOoO0O.error("Get screen pixels failed", th, new Object[0]);
                iIntValue = 0;
                int[] iArr = {iIntValue2, iIntValue};
                jSONObject.put(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, iArr[1] + TextureRenderKeys.KEY_IS_X + iArr[0]);
                return true;
            }
        } catch (Throwable th2) {
            th = th2;
            iIntValue2 = 0;
            this.f16534O00ooO00oo.f16562OoO0OOoO0O.error("Get screen pixels failed", th, new Object[0]);
            iIntValue = 0;
            int[] iArr2 = {iIntValue2, iIntValue};
            jSONObject.put(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, iArr2[1] + TextureRenderKeys.KEY_IS_X + iArr2[0]);
            return true;
        }
        if (defaultDisplay == null) {
            Method method = iIntValue2.getMethod("getRawHeight", null);
            Method method2 = iIntValue2.getMethod("getRawWidth", null);
            iIntValue2 = method2 != null ? ((Integer) method2.invoke(defaultDisplay, null)).intValue() : 0;
            if (method != null) {
                iIntValue = ((Integer) method.invoke(defaultDisplay, null)).intValue();
                iIntValue2 = iIntValue2;
            }
            iIntValue = 0;
            int[] iArr22 = {iIntValue2, iIntValue};
            jSONObject.put(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, iArr22[1] + TextureRenderKeys.KEY_IS_X + iArr22[0]);
            return true;
        }
        defaultDisplay.getRealMetrics(displayMetrics);
        int i2 = displayMetrics.widthPixels;
        iIntValue = displayMetrics.heightPixels;
        iIntValue2 = i2;
        int[] iArr222 = {iIntValue2, iIntValue};
        jSONObject.put(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, iArr222[1] + TextureRenderKeys.KEY_IS_X + iArr222[0]);
        return true;
    }
}
