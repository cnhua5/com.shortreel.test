package com.thinkup.network.facebook;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.biddingkit.auction.Auction;
import com.facebook.biddingkit.auction.AuctionListener;
import com.facebook.biddingkit.gen.Bid;
import com.facebook.biddingkit.waterfall.Waterfall;
import com.facebook.biddingkit.waterfall.WaterfallEntry;
import com.thinkup.core.api.MediationBidManager;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0om;
import com.thinkup.core.common.oom.mo;
import com.thinkup.core.m.om;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class FacebookBidkitAuction {
    int m;
    Auction.Builder m0;
    String mm;
    MediationBidManager.BidListener mn;
    Map<String, o0mm> mo;
    List<o0mm> n;
    Handler n0;
    private final String nm = getClass().getSimpleName();
    Runnable no = new Runnable() { // from class: com.thinkup.network.facebook.FacebookBidkitAuction.1
        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.network.facebook.FacebookBidkitAuction.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    FacebookBidkitAuction.o(FacebookBidkitAuction.this);
                }
            });
        }
    };
    Context o;
    List<o0mm> o0;
    Auction om;
    o0om on;
    ConcurrentHashMap<String, WaterfallEntry> oo;

    public class m implements Waterfall {
        SortedSet<WaterfallEntry> o = new TreeSet();

        public m() {
        }

        public final Waterfall createWaterfallCopy() {
            m mVar = FacebookBidkitAuction.this.new m();
            Iterator<WaterfallEntry> it = this.o.iterator();
            while (it.hasNext()) {
                mVar.insert(it.next());
            }
            return mVar;
        }

        public final Iterable<WaterfallEntry> entries() {
            return this.o;
        }

        public final WaterfallEntry getFirst() {
            return this.o.first();
        }

        public final void insert(WaterfallEntry waterfallEntry) {
            this.o.add(waterfallEntry);
        }

        public final int size() {
            return this.o.size();
        }

        public final void insert(Bid bid) {
            this.o.add(FacebookBidkitAuction.this.new o(bid, bid.getPrice(), bid.getBidderName()));
        }
    }

    public class o implements WaterfallEntry, Comparable<o> {
        private Bid m;
        private double n;
        private String o0;

        public o(Bid bid, double d, String str) {
            this.m = bid;
            this.n = d;
            this.o0 = str;
        }

        public Bid getBid() {
            return this.m;
        }

        public double getCPMCents() {
            return this.n;
        }

        public String getEntryName() {
            return this.o0;
        }

        @Override // java.lang.Comparable
        public int compareTo(o oVar) {
            return oVar.getCPMCents() > getCPMCents() ? 1 : -1;
        }
    }

    public FacebookBidkitAuction(o0om o0omVar) {
        this.o = o0omVar.m;
        this.m = o0omVar.om;
        this.n = o0omVar.mm;
        mo moVar = o0omVar.omo;
        List<o0mm> listO = moVar != null ? moVar.o() : null;
        this.o0 = listO;
        if (listO == null) {
            this.o0 = new ArrayList();
        }
        this.on = o0omVar;
        this.m0 = new Auction.Builder();
        this.mo = new HashMap();
        this.n0 = new Handler(Looper.getMainLooper());
    }

    public void startBidding(final String str, final MediationBidManager.BidListener bidListener) {
        this.mm = str;
        this.mn = bidListener;
        final ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(8);
        for (o0mm o0mmVar : this.n) {
            concurrentHashMap.put(o0mmVar.onn(), o0mmVar);
            new om(this.on).o(o0mmVar, new om.o() { // from class: com.thinkup.network.facebook.FacebookBidkitAuction.2
                private void o(o0mm o0mmVar2, Map<String, o0mm> map) {
                    FacebookBidkitAuction facebookBidkitAuction;
                    Handler handler;
                    map.remove(o0mmVar2.onn());
                    if (map.size() != 0 || (handler = (facebookBidkitAuction = FacebookBidkitAuction.this).n0) == null) {
                        return;
                    }
                    handler.removeCallbacks(facebookBidkitAuction.no);
                }

                @Override // com.thinkup.core.m.om.o
                public final void onBidTokenObtainFail(String str2, o0mm o0mmVar2) {
                    o(o0mmVar2, concurrentHashMap);
                    o0mmVar2.m0(str2);
                    if (concurrentHashMap.size() == 0) {
                        FacebookBidkitAuction.this.o(str, bidListener);
                    }
                }

                @Override // com.thinkup.core.m.om.o
                public final void onBidTokenObtainStart(o0mm o0mmVar2, TUBaseAdAdapter tUBaseAdAdapter) {
                    MediationBidManager.BidListener bidListener2 = bidListener;
                    if (bidListener2 != null) {
                        bidListener2.onBidStart(o0mmVar2, tUBaseAdAdapter);
                    }
                }

                @Override // com.thinkup.core.m.om.o
                public final void onBidTokenObtainSuccess(o0mm o0mmVar2, JSONObject jSONObject) {
                    o(o0mmVar2, concurrentHashMap);
                    FacebookBidkitAuction.o(FacebookBidkitAuction.this, o0mmVar2, jSONObject);
                    if (concurrentHashMap.size() == 0) {
                        FacebookBidkitAuction.this.o(str, bidListener);
                    }
                }
            });
        }
        long jNm = this.on.nm.nm();
        Handler handler = this.n0;
        if (handler != null) {
            Runnable runnable = this.no;
            if (jNm <= 0) {
                jNm = 500;
            }
            handler.postDelayed(runnable, jNm);
        }
    }

    private void o() {
        o(this.mm, this.mn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(String str, final MediationBidManager.BidListener bidListener) {
        if (this.mo.size() == 0) {
            if (bidListener != null) {
                bidListener.onBidSuccess(new ArrayList(1));
                return;
            }
            return;
        }
        m mVar = new m();
        for (o0mm o0mmVar : this.o0) {
            mVar.insert(new o(null, 100.0d * o0mmVar.o0no(), o0mmVar.onn()));
        }
        Auction auctionBuild = this.m0.build();
        this.om = auctionBuild;
        auctionBuild.startRemoteAuction(str, mVar, new AuctionListener() { // from class: com.thinkup.network.facebook.FacebookBidkitAuction.3
            public final void onAuctionCompleted(Waterfall waterfall) {
                FacebookBidkitAuction facebookBidkitAuction = FacebookBidkitAuction.this;
                facebookBidkitAuction.o(facebookBidkitAuction.mo, waterfall, bidListener);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(com.thinkup.core.common.on.o0mm r12, org.json.JSONObject r13) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.facebook.FacebookBidkitAuction.o(com.thinkup.core.common.on.o0mm, org.json.JSONObject):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o(Map<String, o0mm> map, Waterfall waterfall, MediationBidManager.BidListener bidListener) {
        try {
            ArrayList arrayList = new ArrayList();
            if (this.oo == null) {
                this.oo = new ConcurrentHashMap<>();
            }
            for (WaterfallEntry waterfallEntry : waterfall.entries()) {
                String entryName = waterfallEntry.getEntryName();
                Bid bid = waterfallEntry.getBid();
                if (bid != null) {
                    if ("FACEBOOK_BIDDER".equals(entryName)) {
                        o0mm o0mmVar = map.get(bid.getPlacementId());
                        o0mmVar.on(bid.getPayload());
                        o0mmVar.m(bid.getPrice() / 100.0d);
                        o0mmVar.oo(bid.getPrice() / 100.0d);
                        arrayList.add(o0mmVar);
                        this.oo.put(o0mmVar.onn(), waterfallEntry);
                    }
                    if ("IRONSOURCE_BIDDER".equals(entryName)) {
                        o0mm o0mmVar2 = map.get(bid.getPlacementId());
                        o0mmVar2.on(bid.getPayload());
                        o0mmVar2.m(bid.getPrice() / 100.0d);
                        o0mmVar2.oo(bid.getPrice() / 100.0d);
                        arrayList.add(o0mmVar2);
                        this.oo.put(o0mmVar2.onn(), waterfallEntry);
                    }
                } else {
                    this.oo.put(waterfallEntry.getEntryName(), waterfallEntry);
                }
            }
            if (bidListener != null) {
                bidListener.onBidSuccess(arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void o(o0mm o0mmVar) {
        WaterfallEntry waterfallEntry;
        try {
            ConcurrentHashMap<String, WaterfallEntry> concurrentHashMap = this.oo;
            if (concurrentHashMap != null && (waterfallEntry = concurrentHashMap.get(o0mmVar.onn())) != null && this.om != null) {
                if (TUSDK.isNetworkLogDebug()) {
                    Log.i(this.nm, "notifyWinnerDisplay:" + waterfallEntry.getEntryName());
                }
                this.om.notifyDisplayWinner(waterfallEntry);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ void o(FacebookBidkitAuction facebookBidkitAuction) {
        facebookBidkitAuction.o(facebookBidkitAuction.mm, facebookBidkitAuction.mn);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void o(com.thinkup.network.facebook.FacebookBidkitAuction r11, com.thinkup.core.common.on.o0mm r12, org.json.JSONObject r13) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.facebook.FacebookBidkitAuction.o(com.thinkup.network.facebook.FacebookBidkitAuction, com.thinkup.core.common.on.o0mm, org.json.JSONObject):void");
    }
}
