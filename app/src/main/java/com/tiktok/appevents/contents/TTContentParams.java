package com.tiktok.appevents.contents;

import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class TTContentParams {
    private String brand;
    private String contentCategory;
    private String contentId;
    private String contentName;
    private float price;
    private int quantity;
    private boolean priceAvailable = false;
    private boolean quantityAvailable = false;

    public static class Builder {
        private String brand;
        private String contentCategory;
        private String contentId;
        private String contentName;
        private float price = Float.NaN;
        private int quantity = -1;
        private boolean priceAvailable = false;
        private boolean quantityAvailable = false;

        public TTContentParams build() {
            TTContentParams tTContentParams = new TTContentParams();
            tTContentParams.price = this.price;
            tTContentParams.priceAvailable = this.priceAvailable;
            tTContentParams.quantity = this.quantity;
            tTContentParams.quantityAvailable = this.quantityAvailable;
            tTContentParams.contentId = this.contentId;
            tTContentParams.contentCategory = this.contentCategory;
            tTContentParams.contentName = this.contentName;
            tTContentParams.brand = this.brand;
            return tTContentParams;
        }

        public Builder setBrand(String str) {
            this.brand = str;
            return this;
        }

        public Builder setContentCategory(String str) {
            this.contentCategory = str;
            return this;
        }

        public Builder setContentId(String str) {
            this.contentId = str;
            return this;
        }

        public Builder setContentName(String str) {
            this.contentName = str;
            return this;
        }

        public Builder setPrice(float f) {
            this.price = f;
            this.priceAvailable = true;
            return this;
        }

        public Builder setQuantity(int i) {
            this.quantity = i;
            this.quantityAvailable = true;
            return this;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public JSONObject toJSONObject() {
        JSONObject jSONObject;
        Throwable th;
        try {
            jSONObject = new JSONObject();
        } catch (Throwable th2) {
            jSONObject = null;
            th = th2;
        }
        try {
            if (this.quantityAvailable) {
                jSONObject.put("quantity", this.quantity);
            }
            if (!TextUtils.isEmpty(this.contentId)) {
                jSONObject.put("content_id", this.contentId);
            }
            if (!TextUtils.isEmpty(this.contentCategory)) {
                jSONObject.put("content_category", this.contentCategory);
            }
            if (!TextUtils.isEmpty(this.contentName)) {
                jSONObject.put("content_name", this.contentName);
            }
            if (!TextUtils.isEmpty(this.brand)) {
                jSONObject.put("brand", this.brand);
            }
            if (this.priceAvailable) {
                float f = this.price;
                if (f != Float.NaN) {
                    jSONObject.put("price", String.valueOf(f));
                }
            }
            return jSONObject;
        } catch (Throwable th3) {
            th = th3;
            th.printStackTrace();
            return jSONObject;
        }
    }
}
