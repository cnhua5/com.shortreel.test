package com.bytedance.sdk.shortplay.a.a;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.sdk.shortplay.a.i;
import com.bytedance.sdk.shortplay.api.EpisodeData;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.pssdk.publish_module.R$layout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class f extends RecyclerView.Adapter<e> {
    public final PSSDK.DetailPageConfig c;
    public e d;
    private final h g;
    public final List<c> a = new ArrayList();
    public final List<e> b = new ArrayList();
    public int e = -1;
    boolean f = true;

    public f(ShortPlay shortPlay, PSSDK.DetailPageConfig detailPageConfig, h hVar) {
        this.c = detailPageConfig;
        this.g = hVar;
        a(shortPlay);
    }

    public final int a(int i) {
        if (i <= 0) {
            return -1;
        }
        for (int i2 = i - 1; i2 < this.a.size(); i2++) {
            c cVar = this.a.get(i2);
            if ((cVar instanceof d) && ((d) cVar).a.b.index == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.a.get(i).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        e gVar;
        if (i == 2) {
            FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            frameLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            gVar = new a(frameLayout);
        } else {
            gVar = new g(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.pssdk_play_detail_item, viewGroup, false), this, this.c, this.g);
        }
        this.b.add(gVar);
        return gVar;
    }

    @Nullable
    public final i a() {
        e eVar = this.d;
        if (eVar != null) {
            return eVar.h();
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i, @NonNull List list) {
        e eVar = (e) viewHolder;
        if (list == null || list.isEmpty()) {
            onBindViewHolder(eVar, i);
        } else {
            eVar.a(this.a.get(i), list.get(0));
        }
    }

    public final void a(float f) {
        e eVar = this.d;
        if (eVar != null) {
            eVar.a(f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: a */
    public void onBindViewHolder(@NonNull e eVar, int i) {
        eVar.a(this.a.get(i), null);
        if (i == this.e) {
            eVar.a();
            this.d = eVar;
        }
    }

    public final void a(ShortPlay shortPlay) {
        this.a.clear();
        if (this.c.playSingleItem) {
            ArrayList<EpisodeData> arrayList = shortPlay.episodes;
            if (arrayList != null) {
                Iterator<EpisodeData> it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    EpisodeData next = it.next();
                    if (next.index == this.c.startPlayIndex) {
                        this.a.add(new d(shortPlay, next));
                        break;
                    }
                }
            }
            if (this.a.isEmpty()) {
                this.a.add(new d(shortPlay, new EpisodeData(this.c.startPlayIndex)));
                return;
            }
            return;
        }
        for (int i = 1; i <= shortPlay.total; i++) {
            this.a.add(new d(shortPlay, new EpisodeData(i)));
        }
        ArrayList<EpisodeData> arrayList2 = shortPlay.episodes;
        if (arrayList2 != null) {
            Iterator<EpisodeData> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                EpisodeData next2 = it2.next();
                int i2 = next2.index;
                if (i2 > 0 && i2 <= this.a.size()) {
                    ((d) this.a.get(i2 - 1)).a.b = next2;
                }
            }
        }
    }

    public final void a(boolean z) {
        if (z == this.f) {
            return;
        }
        this.f = z;
        e eVar = this.d;
        if (eVar instanceof g) {
            ((g) eVar).b(z);
        }
    }
}
