package com.shortreel.drama.work.circleview;

import androidx.annotation.Keep;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

@Keep
/* loaded from: classes6.dex */
public interface TimerApi {
    @POST("/overseas/red-packet/open")
    Call<GetRedpacketModel> getAdReward(@Query("id") String str, @Query("adCompleted") String str2, @Query("openType") int i);

    @GET("/overseas/red-packet/public")
    Call<GetRedpacketModel> getRedpacket(@Query("id") String str, @Query("withDetail") boolean z, @Query("ad") String str2, @Query("vad") String str3, @Query("bxm") String str4);

    @POST("/overseas/timer/read-v2/public")
    Call<ReadTimerState> readTimer(@Body TimerRequestBody timerRequestBody);

    @POST("/overseas/timer/report-v2")
    Call<ReadTimerState> report(@Body TimerRequestBody timerRequestBody);

    @POST("/overseas/timer/complete-reward-ad-v2")
    Call<ReadTimerState> reportRewardAdComplete(@Body TimerRequestBody timerRequestBody);
}
