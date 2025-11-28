package com.bytedance.sdk.shortplay.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class EpisodeData implements Parcelable {
    public static final Parcelable.Creator<EpisodeData> CREATOR = new Parcelable.Creator<EpisodeData>() { // from class: com.bytedance.sdk.shortplay.api.EpisodeData.1
        @Override // android.os.Parcelable.Creator
        public final EpisodeData createFromParcel(Parcel parcel) {
            return new EpisodeData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final EpisodeData[] newArray(int i) {
            return new EpisodeData[i];
        }
    };

    @Nullable
    public String country;
    public long expireTime;
    public int id;
    public final int index;
    public boolean isLiked;
    public String playInfoListData;
    public int totalLikeCount;

    @Nullable
    public String vid;

    /* renamed from: com.bytedance.sdk.shortplay.api.EpisodeData$1 */
    public static class AnonymousClass1 implements Parcelable.Creator<EpisodeData> {
        @Override // android.os.Parcelable.Creator
        public final EpisodeData createFromParcel(Parcel parcel) {
            return new EpisodeData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final EpisodeData[] newArray(int i) {
            return new EpisodeData[i];
        }
    }

    public EpisodeData(int i) {
        this.index = i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.index);
        parcel.writeString(this.vid);
        parcel.writeString(this.country);
        parcel.writeLong(this.expireTime);
        parcel.writeInt(this.id);
        parcel.writeInt(this.totalLikeCount);
        parcel.writeByte(this.isLiked ? (byte) 1 : (byte) 0);
        parcel.writeString(this.playInfoListData);
    }

    public EpisodeData(Parcel parcel) {
        this.index = parcel.readInt();
        this.vid = parcel.readString();
        this.country = parcel.readString();
        this.expireTime = parcel.readLong();
        this.id = parcel.readInt();
        this.totalLikeCount = parcel.readInt();
        this.isLiked = parcel.readByte() != 0;
        this.playInfoListData = parcel.readString();
    }

    public EpisodeData(JSONObject jSONObject, String str) {
        this.index = jSONObject.getInt("episode_index");
        this.vid = jSONObject.getString("vid");
        this.id = jSONObject.getInt("episode_id");
        this.playInfoListData = jSONObject.optString("play_info_list");
        this.country = str;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("total_like_info");
        if (jSONObjectOptJSONObject != null) {
            this.totalLikeCount = jSONObjectOptJSONObject.optInt(MetricsSQLiteCacheKt.METRICS_COUNT);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("user_like_info");
        if (jSONObjectOptJSONObject2 != null) {
            this.isLiked = jSONObjectOptJSONObject2.optInt(MetricsSQLiteCacheKt.METRICS_COUNT) == 1;
        }
        this.expireTime = jSONObject.optLong("play_url_expire_absolute_time");
    }
}
