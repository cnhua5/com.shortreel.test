package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import kotlin.io.encoding.Base64;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* renamed from: com.facebook.ads.redexgen.X.35 */
/* loaded from: assets/audience_network.dex */
public class AnonymousClass35 {
    public static byte[] A0R;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public HashMap<C4560oH, C4555oC> A0G;
    public HashSet<Integer> A0H;
    public List<String> A0I;
    public List<String> A0J;
    public List<String> A0K;

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "D56211926, support language flag in video track")
    public List<String> A0L;
    public List<String> A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;

    static {
        A0P();
    }

    public static String A0H(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0R, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 34);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0P() {
        A0R = new byte[]{63, Base64.padSymbol, 44, 40, 53, 51, 50, 53, 50, 59};
    }

    @Deprecated
    public AnonymousClass35() {
        this.A06 = Integer.MAX_VALUE;
        this.A05 = Integer.MAX_VALUE;
        this.A04 = Integer.MAX_VALUE;
        this.A03 = Integer.MAX_VALUE;
        this.A0F = Integer.MAX_VALUE;
        this.A0E = Integer.MAX_VALUE;
        this.A0Q = true;
        this.A0M = MetaExoPlayerCustomizedCollections.A01();
        this.A0D = 0;
        this.A0L = MetaExoPlayerCustomizedCollections.A01();
        this.A0I = MetaExoPlayerCustomizedCollections.A01();
        this.A0B = 0;
        this.A02 = Integer.MAX_VALUE;
        this.A01 = Integer.MAX_VALUE;
        this.A0J = MetaExoPlayerCustomizedCollections.A01();
        this.A0K = MetaExoPlayerCustomizedCollections.A01();
        this.A0C = 0;
        this.A00 = 0;
        this.A0P = false;
        this.A0O = false;
        this.A0N = false;
        this.A0G = new HashMap<>();
        this.A0H = new HashSet<>();
    }

    public AnonymousClass35(Context context) {
        this();
        A0n(context);
        A0o(context, true);
    }

    public AnonymousClass35(Bundle bundle) {
        List listA01;
        this.A06 = bundle.getInt(C4553oA.A0e, C4553oA.A0U.A06);
        this.A05 = bundle.getInt(C4553oA.A0d, C4553oA.A0U.A05);
        this.A04 = bundle.getInt(C4553oA.A0c, C4553oA.A0U.A04);
        this.A03 = bundle.getInt(C4553oA.A0b, C4553oA.A0U.A03);
        this.A0A = bundle.getInt(C4553oA.A0i, C4553oA.A0U.A0A);
        this.A09 = bundle.getInt(C4553oA.A0h, C4553oA.A0U.A09);
        this.A08 = bundle.getInt(C4553oA.A0n(), C4553oA.A0U.A08);
        this.A07 = bundle.getInt(C4553oA.A0f, C4553oA.A0U.A07);
        this.A0F = bundle.getInt(C4553oA.A0v, C4553oA.A0U.A0F);
        this.A0E = bundle.getInt(C4553oA.A0t, C4553oA.A0U.A0E);
        this.A0Q = bundle.getBoolean(C4553oA.A0u, C4553oA.A0U.A0Q);
        this.A0M = AbstractC3061Am.A07((String[]) AbstractC4251j1.A00(bundle.getStringArray(C4553oA.A0p), new String[0]));
        this.A0D = bundle.getInt(C4553oA.A0q, C4553oA.A0U.A0D);
        String[] preferredVideoLanguages1 = (String[]) AbstractC4251j1.A00(bundle.getStringArray(C4553oA.A0o), new String[0]);
        this.A0L = A0G(preferredVideoLanguages1);
        String[] preferredVideoLanguages12 = new String[0];
        this.A0I = A0G((String[]) AbstractC4251j1.A00(bundle.getStringArray(C4553oA.A0j), preferredVideoLanguages12));
        this.A0B = bundle.getInt(C4553oA.A0l, C4553oA.A0U.A0B);
        this.A02 = bundle.getInt(C4553oA.A0a, C4553oA.A0U.A02);
        this.A01 = bundle.getInt(C4553oA.A0Z, C4553oA.A0U.A01);
        String[] preferredVideoLanguages13 = new String[0];
        this.A0J = AbstractC3061Am.A07((String[]) AbstractC4251j1.A00(bundle.getStringArray(C4553oA.A0k), preferredVideoLanguages13));
        String[] preferredVideoLanguages14 = new String[0];
        this.A0K = A0G((String[]) AbstractC4251j1.A00(bundle.getStringArray(C4553oA.A0m), preferredVideoLanguages14));
        this.A0C = bundle.getInt(C4553oA.A0n, C4553oA.A0U.A0C);
        this.A00 = bundle.getInt(C4553oA.A0e(), C4553oA.A0U.A00);
        this.A0P = bundle.getBoolean(C4553oA.A0s, C4553oA.A0U.A0P);
        this.A0O = bundle.getBoolean(C4553oA.A0X, C4553oA.A0U.A0O);
        this.A0N = bundle.getBoolean(C4553oA.A0W, C4553oA.A0U.A0N);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(C4553oA.A0r);
        if (parcelableArrayList == null) {
            listA01 = MetaExoPlayerCustomizedCollections.A01();
        } else {
            listA01 = C3S.A01(C4555oC.A02, parcelableArrayList);
        }
        this.A0G = new HashMap<>();
        for (int i = 0; i < listA01.size(); i++) {
            C4555oC c4555oC = (C4555oC) listA01.get(i);
            this.A0G.put(c4555oC.A00, c4555oC);
        }
        int[] iArr = (int[]) AbstractC4251j1.A00(bundle.getIntArray(C4553oA.A0V), new int[0]);
        this.A0H = new HashSet<>();
        for (int i2 : iArr) {
            this.A0H.add(Integer.valueOf(i2));
        }
    }

    public AnonymousClass35(C4553oA c4553oA) {
        A0R(c4553oA);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.1h != com.google.common.collect.ImmutableList$Builder<java.lang.String> */
    public static AbstractC3061Am<String> A0G(String[] strArr) {
        C28371h c28371hA01 = AbstractC3061Am.A01();
        for (String str : (String[]) C3M.A01(strArr)) {
            c28371hA01.A04(AbstractC29064a.A0k((String) C3M.A01(str)));
        }
        return c28371hA01.A05();
    }

    private void A0Q(Context context) {
        CaptioningManager captioningManager;
        if ((AbstractC29064a.A02 < 23 && Looper.myLooper() == null) || (captioningManager = (CaptioningManager) context.getSystemService(A0H(0, 10, 126))) == null || !captioningManager.isEnabled()) {
            return;
        }
        this.A0C = 1088;
        Locale locale = captioningManager.getLocale();
        if (locale != null) {
            this.A0K = AbstractC3061Am.A04(AbstractC29064a.A0o(locale));
        }
    }

    @EnsuresNonNull({"preferredVideoMimeTypes", "preferredAudioLanguages", "preferredAudioMimeTypes", "preferredTextLanguages", "overrides", "disabledTrackTypes"})
    private void A0R(C4553oA c4553oA) {
        this.A06 = c4553oA.A06;
        this.A05 = c4553oA.A05;
        this.A04 = c4553oA.A04;
        this.A03 = c4553oA.A03;
        this.A0A = c4553oA.A0A;
        this.A09 = c4553oA.A09;
        this.A08 = c4553oA.A08;
        this.A07 = c4553oA.A07;
        this.A0F = c4553oA.A0F;
        this.A0E = c4553oA.A0E;
        this.A0Q = c4553oA.A0Q;
        this.A0M = c4553oA.A0M;
        this.A0D = c4553oA.A0D;
        this.A0L = c4553oA.A0L;
        this.A0I = c4553oA.A0I;
        this.A0B = c4553oA.A0B;
        this.A02 = c4553oA.A02;
        this.A01 = c4553oA.A01;
        this.A0J = c4553oA.A0J;
        this.A0K = c4553oA.A0K;
        this.A0C = c4553oA.A0C;
        this.A00 = c4553oA.A00;
        this.A0P = c4553oA.A0P;
        this.A0O = c4553oA.A0O;
        this.A0N = c4553oA.A0N;
        this.A0H = new HashSet<>(c4553oA.A0H);
        this.A0G = new HashMap<>(c4553oA.A0G);
    }

    public AnonymousClass35 A0W(C4553oA c4553oA) {
        A0R(c4553oA);
        return this;
    }

    public AnonymousClass35 A0m(int i, int i2, boolean z) {
        this.A0F = i;
        this.A0E = i2;
        this.A0Q = z;
        return this;
    }

    public AnonymousClass35 A0n(Context context) {
        if (AbstractC29064a.A02 >= 19) {
            A0Q(context);
        }
        return this;
    }

    public AnonymousClass35 A0o(Context context, boolean z) {
        Point viewportSize = AbstractC29064a.A0W(context);
        return A0m(viewportSize.x, viewportSize.y, z);
    }

    public C4553oA A0p() {
        return new C4553oA(this);
    }
}
