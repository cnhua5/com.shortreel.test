package p167OoooOooo;

import com.shortreel.drama.work.Info.HomeInfoModel;
import com.shortreel.drama.work.cg.ConfigsAppModel;
import com.shortreel.drama.work.play.TryUnlockDramaModel;
import com.shortreel.drama.work.play.UnlockDramaModel;
import com.shortreel.drama.work.play.UnlockDramaRequestBody;
import com.shortreel.drama.work.renwu.TaskModel;
import com.shortreel.drama.work.tixian.GetMoneyInfoRes;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Map;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

/* renamed from: Oooo̲Oooo߇̲.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public interface InterfaceC1450oOooOoOooO {
    @GET("/overseas/users/money/info-v3")
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    Call<GetMoneyInfoRes> m4194O000oO000o(@Query("scene") String str);

    @GET("/overseas/timer/info/public")
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    Call<HomeInfoModel> m4195O00ooO00oo(@QueryMap Map<String, String> map);

    @GET("/overseas/configs/public")
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    Call<ConfigsAppModel> m4196O0O0oO0O0o(@QueryMap Map<String, String> map);

    @GET("/overseas/timer/try-unlock-drama/public")
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    Call<TryUnlockDramaModel> m4197oOOoooOOoo(@Query("dramaSrc") String str, @Query("dramaId") String str2, @Query("dramaPos") String str3, @Query("scene") String str4, @Query(TTEDPEventConstants.EDP_EVENT_PROPERTY_REFER) String str5);

    @GET("/overseas/tasks/public")
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    Call<TaskModel> m4198oOoOoOoO(@Query("start") int i, @Query("limit") int i2);

    @POST("/overseas/timer/unlock-drama")
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    Call<UnlockDramaModel> m4199oOooOoOooO(@Body UnlockDramaRequestBody unlockDramaRequestBody);

    @GET("/overseas/timer/drama-video-completed/public")
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    Call<Void> m4200oOooooOooo(@Query("dramaSrc") String str, @Query("dramaId") String str2, @Query("dramaPos") int i, @Query("total") int i2, @Query("name") String str3, @Query("type") String str4, @Query("scene") String str5, @Query(TTEDPEventConstants.EDP_EVENT_PROPERTY_REFER) String str6);
}
