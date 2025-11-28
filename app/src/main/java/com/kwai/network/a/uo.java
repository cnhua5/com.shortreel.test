package com.kwai.network.a;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class uo extends eo<f2> {

    @NonNull
    public final Map<Integer, sp> c;

    public uo(@NonNull bo boVar, @NonNull Map<Integer, sp> map, @NonNull f2 f2Var) {
        super(boVar, f2Var);
        this.c = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.Cdo
    public boolean a() {
        String str;
        if (!qp.b(((f2) this.b).b)) {
            this.a.e.a((f2) this.b);
            return true;
        }
        Pair<sp, View> pairA = ao.a(this.c, ((f2) this.b).b);
        if (pairA == null || ((sp) pairA.first).j() == null || ((sp) pairA.first).j().b == null) {
            nd.c("ADBrowserLogger", "ADVideoAction 查找view失败，viewKey: " + ((f2) this.b).b);
            return false;
        }
        wl<?> wlVar = ((sp) pairA.first).j().b;
        List<Integer> listSingletonList = Collections.singletonList(Integer.valueOf(((f2) this.b).b));
        switch (((f2) this.b).a) {
            case 1:
                str = "VIDEO_REPLAY";
                break;
            case 2:
                str = "VIDEO_RESET";
                break;
            case 3:
                str = "VIDEO_PAUSE";
                break;
            case 4:
                str = "VIDEO_PLAY";
                break;
            case 5:
                str = "VIDEO_SOUND_TURN_ON";
                break;
            case 6:
                str = "VIDEO_SOUND_TURN_OFF";
                break;
            default:
                nd.f("ADBrowserLogger", "ADVideoAction 不支持的视频控制 type: " + ((f2) this.b).a);
                return false;
        }
        wlVar.a(str, listSingletonList, null);
        return true;
    }
}
