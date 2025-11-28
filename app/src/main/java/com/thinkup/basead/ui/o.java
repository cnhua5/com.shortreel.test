package com.thinkup.basead.ui;

import android.view.View;
import com.thinkup.basead.mm.oo;
import com.thinkup.basead.ui.component.o;
import com.thinkup.basead.ui.improveclick.mn;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;

/* loaded from: classes7.dex */
public interface o {

    /* renamed from: com.thinkup.basead.ui.o$o */
    public interface InterfaceC0518o {
        void onProgressUpdate(long j, long j2);

        void onVideoAdComplete();

        void onVideoAdStartPlay(long j);

        void onVideoError(String str, String str2);
    }

    void destroyPlayerView(int i);

    long getVideoCurrentPosition();

    void initPlayerView(ooo oooVar, oom oomVar, o.InterfaceC0509o interfaceC0509o, oo ooVar);

    void pauseVideo();

    void resumeVideo();

    void setAutoPlay(String str);

    void setIsMuted(boolean z);

    void setPlayerOnClickListener(View.OnClickListener onClickListener);

    void setTUImproveClickViewController(mn mnVar);

    void setVideoListener(InterfaceC0518o interfaceC0518o);
}
