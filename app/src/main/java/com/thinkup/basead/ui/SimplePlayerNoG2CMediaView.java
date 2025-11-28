package com.thinkup.basead.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class SimplePlayerNoG2CMediaView extends SimplePlayerMediaView {
    public SimplePlayerNoG2CMediaView(@NonNull Context context) {
        super(context);
    }

    @Override // com.thinkup.basead.ui.SimplePlayerMediaView
    public final void o() {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_simple_player_no_g2c_media_ad_view", "layout"), this);
    }

    public SimplePlayerNoG2CMediaView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SimplePlayerNoG2CMediaView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
