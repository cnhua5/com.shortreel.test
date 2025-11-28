package com.shortreel.drama.work.homePage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.shortreel.drama.work.dramaU.ReelsType;
import java.util.List;

/* loaded from: classes6.dex */
public class HomeFragmentStateAdapter extends FragmentStateAdapter {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public List f14596oOOoooOOoo;

    public HomeFragmentStateAdapter(Fragment fragment, List list) {
        super(fragment);
        this.f14596oOOoooOOoo = list;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        ReelsType reelsType = (ReelsType) this.f14596oOOoooOOoo.get(i);
        HomeTypeFFragmentM homeTypeFFragmentM = new HomeTypeFFragmentM();
        Bundle bundle = new Bundle();
        bundle.putLong("type", reelsType.typeId);
        homeTypeFFragmentM.setArguments(bundle);
        return homeTypeFFragmentM;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f14596oOOoooOOoo.size();
    }
}
