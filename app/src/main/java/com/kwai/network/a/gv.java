package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public class gv extends ev {
    public static int b = 1;

    public gv(@Nullable Context context, int i) {
        super(context, "kwaiadrep.db", i, "CREATE TABLE IF NOT EXISTS kwai_custom_actions (actionId varchar(60) primary key, aLog TEXT)");
    }
}
