package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.media3.exoplayer.drm.OOOoOOOo;
import com.google.android.exoplayer2.O0o00O0o00;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.O0O0oO0O0o;
import com.google.android.exoplayer2.drm.O0OOoO0OOo;
import com.google.common.base.O000oO000o;
import com.thinkup.core.common.n.mo;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import p027O0o0O0o0.C0933o0oO0o0oO0;
import p041O0oooO0ooo.AbstractC1006oOooOoOooO;
import p041O0oooO0ooo.O0ooO0oo;
import p092OOooOOoo.AbstractC1128O0o0OO0o0O;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: com.google.android.exoplayer2.drm.O0OOoŨO0OOoચŨ */
/* loaded from: classes4.dex */
public final class O0OOoO0OOo implements O0O0oO0O0o {

    /* renamed from: oOOooşoOOooವş */
    public static final O0O0oO0O0o.oOoOoOoO f10428oOOoooOOoo = new O0O0oO0O0o.oOoOoOoO() { // from class: O0oooȭO0oooжȭ.O0oooŷO0oooـŷ
        @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o.oOoOoOoO
        public final O0O0oO0O0o acquireExoMediaDrm(UUID uuid) {
            return O0OOoO0OOo.m8677oOoOoOoO(uuid);
        }
    };

    /* renamed from: oOoOŞoOoO๓Ş */
    public int f10429oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final UUID f10430oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final MediaDrm f10431oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.drm.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę */
    public static class oOooOoOooO {
        @DoNotInline
        /* renamed from: oOooOęoOooOၑę */
        public static boolean m8680oOooOoOooO(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }

        @DoNotInline
        /* renamed from: oOoooĚoOoooюĚ */
        public static void m8681oOooooOooo(MediaDrm mediaDrm, byte[] bArr, C0933o0oO0o0oO0 c0933o0oO0o0oO0) {
            LogSessionId logSessionIdM453oOooOoOooO = c0933o0oO0o0oO0.m453oOooOoOooO();
            if (logSessionIdM453oOooOoOooO.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            OOOoOOOo.m5341oOooOoOooO(AbstractC6466oOooOoOooO.m17693O000oO000o(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdM453oOooOoOooO);
        }
    }

    public O0OOoO0OOo(UUID uuid) {
        AbstractC6466oOooOoOooO.m17693O000oO000o(uuid);
        AbstractC6466oOooOoOooO.m17702oOooooOooo(!O0o00O0o00.f9957oOooooOooo.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f10430oOooOoOooO = uuid;
        MediaDrm mediaDrm = new MediaDrm(m8671O0OooO0Ooo(uuid));
        this.f10431oOooooOooo = mediaDrm;
        this.f10429oOoOoOoO = 1;
        if (O0o00O0o00.f9954oOOoooOOoo.equals(uuid) && m8674O0oOOO0oOO()) {
            m8672O0o0OO0o0O(mediaDrm);
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public static byte[] m8666O000oO000o(byte[] bArr) {
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(bArr);
        int iM17502OOo0OOo0 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
        short sM17504Oo00oOo00o = c6454Oo0oOOo0oO.m17504Oo00oOo00o();
        short sM17504Oo00oOo00o2 = c6454Oo0oOOo0oO.m17504Oo00oOo00o();
        if (sM17504Oo00oOo00o != 1 || sM17504Oo00oOo00o2 != 1) {
            AbstractC6447O0oo0O0oo0.m17407O00ooO00oo("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sM17504Oo00oOo00o3 = c6454Oo0oOOo0oO.m17504Oo00oOo00o();
        Charset charset = O000oO000o.f12348O000oO000o;
        String strM17515OoOoOoOo = c6454Oo0oOOo0oO.m17515OoOoOoOo(sM17504Oo00oOo00o3, charset);
        if (strM17515OoOoOoOo.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strM17515OoOoOoOo.indexOf("</DATA>");
        if (iIndexOf == -1) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = strM17515OoOoOoOo.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strM17515OoOoOoOo.substring(iIndexOf);
        int i = iM17502OOo0OOo0 + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i);
        byteBufferAllocate.putShort(sM17504Oo00oOo00o);
        byteBufferAllocate.putShort(sM17504Oo00oOo00o2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    /* renamed from: O00ooťO00ooӂť */
    public static String m8667O00ooO00oo(String str) {
        return "<LA_URL>https://x</LA_URL>".equals(str) ? "" : (AbstractC6462OooOoOooOo.f17702oOooOoOooO == 33 && "https://default.url".equals(str)) ? "" : str;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static byte[] m8668O0O0oO0O0o(UUID uuid, byte[] bArr) {
        return O0o00O0o00.f9955oOoOoOoO.equals(uuid) ? AbstractC1006oOooOoOooO.m916oOooOoOooO(bArr) : bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0058  */
    /* renamed from: O0OOoŨO0OOoચŨ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m8669O0OOoO0OOo(java.util.UUID r3, byte[] r4) {
        /*
            java.util.UUID r0 = com.google.android.exoplayer2.O0o00O0o00.f9953O000oO000o
            boolean r1 = r0.equals(r3)
            if (r1 == 0) goto L18
            byte[] r1 = p092OOooOOoo.AbstractC1128O0o0OO0o0O.m1985O000oO000o(r4, r3)
            if (r1 != 0) goto Lf
            goto L10
        Lf:
            r4 = r1
        L10:
            byte[] r4 = m8666O000oO000o(r4)
            byte[] r4 = p092OOooOOoo.AbstractC1128O0o0OO0o0O.m1990oOooOoOooO(r0, r4)
        L18:
            int r1 = p232o0ooo0oo.AbstractC6462OooOoOooOo.f17702oOooOoOooO
            r2 = 23
            if (r1 >= r2) goto L26
            java.util.UUID r1 = com.google.android.exoplayer2.O0o00O0o00.f9954oOOoooOOoo
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L58
        L26:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L5f
            java.lang.String r0 = "Amazon"
            java.lang.String r1 = p232o0ooo0oo.AbstractC6462OooOoOooOo.f17701oOoOoOoO
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L5f
            java.lang.String r0 = p232o0ooo0oo.AbstractC6462OooOoOooOo.f17700oOOoooOOoo
            java.lang.String r1 = "AFTB"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTS"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTM"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTT"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L5f
        L58:
            byte[] r3 = p092OOooOOoo.AbstractC1128O0o0OO0o0O.m1985O000oO000o(r4, r3)
            if (r3 == 0) goto L5f
            return r3
        L5f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.drm.O0OOoO0OOo.m8669O0OOoO0OOo(java.util.UUID, byte[]):byte[]");
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static String m8670O0Oo0O0Oo0(UUID uuid, String str) {
        return (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 26 && O0o00O0o00.f9955oOoOoOoO.equals(uuid) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) ? "cenc" : str;
    }

    /* renamed from: O0OooūO0Oooېū */
    public static UUID m8671O0OooO0Ooo(UUID uuid) {
        return (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 27 || !O0o00O0o00.f9955oOoOoOoO.equals(uuid)) ? uuid : O0o00O0o00.f9957oOooooOooo;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static void m8672O0o0OO0o0O(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static DrmInitData.SchemeData m8673O0oO0O0oO0(UUID uuid, List list) {
        if (!O0o00O0o00.f9954oOOoooOOoo.equals(uuid)) {
            return (DrmInitData.SchemeData) list.get(0);
        }
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 28 && list.size() > 1) {
            DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) list.get(0);
            int length = 0;
            for (int i = 0; i < list.size(); i++) {
                DrmInitData.SchemeData schemeData2 = (DrmInitData.SchemeData) list.get(i);
                byte[] bArr = (byte[]) AbstractC6466oOooOoOooO.m17693O000oO000o(schemeData2.f10420O0OOoO0OOo);
                if (AbstractC6462OooOoOooOo.m17674oOoOoOoO(schemeData2.f10419O0O0oO0O0o, schemeData.f10419O0O0oO0O0o) && AbstractC6462OooOoOooOo.m17674oOoOoOoO(schemeData2.f10418O00ooO00oo, schemeData.f10418O00ooO00oo) && AbstractC1128O0o0OO0o0O.m1989oOoOoOoO(bArr)) {
                    length += bArr.length;
                }
            }
            byte[] bArr2 = new byte[length];
            int i2 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                byte[] bArr3 = (byte[]) AbstractC6466oOooOoOooO.m17693O000oO000o(((DrmInitData.SchemeData) list.get(i3)).f10420O0OOoO0OOo);
                int length2 = bArr3.length;
                System.arraycopy(bArr3, 0, bArr2, i2, length2);
                i2 += length2;
            }
            return schemeData.m8654oOooOoOooO(bArr2);
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            DrmInitData.SchemeData schemeData3 = (DrmInitData.SchemeData) list.get(i4);
            int iM1987O0O0oO0O0o = AbstractC1128O0o0OO0o0O.m1987O0O0oO0O0o((byte[]) AbstractC6466oOooOoOooO.m17693O000oO000o(schemeData3.f10420O0OOoO0OOo));
            int i5 = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
            if ((i5 < 23 && iM1987O0O0oO0O0o == 0) || (i5 >= 23 && iM1987O0O0oO0O0o == 1)) {
                return schemeData3;
            }
        }
        return (DrmInitData.SchemeData) list.get(0);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static boolean m8674O0oOOO0oOO() {
        return "ASUS_Z00AD".equals(AbstractC6462OooOoOooOo.f17700oOOoooOOoo);
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static O0OOoO0OOo m8675O0oOoO0oOo(UUID uuid) throws UnsupportedDrmException {
        try {
            return new O0OOoO0OOo(uuid);
        } catch (UnsupportedSchemeException e) {
            throw new UnsupportedDrmException(1, e);
        } catch (Exception e2) {
            throw new UnsupportedDrmException(2, e2);
        }
    }

    /* renamed from: oOOooşoOOooವş */
    public static /* synthetic */ void m8676oOOoooOOoo(O0OOoO0OOo o0OOoO0OOo, O0O0oO0O0o.InterfaceC4818oOooooOooo interfaceC4818oOooooOooo, MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
        o0OOoO0OOo.getClass();
        interfaceC4818oOooooOooo.mo8644oOooOoOooO(o0OOoO0OOo, bArr, i, i2, bArr2);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static /* synthetic */ O0O0oO0O0o m8677oOoOoOoO(UUID uuid) {
        try {
            return m8675O0oOoO0oOo(uuid);
        } catch (UnsupportedDrmException unused) {
            AbstractC6447O0oo0O0oo0.m17413oOoOoOoO("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + mo.on0);
            return new O000oO000o();
        }
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public O0ooO0oo createCryptoConfig(byte[] bArr) {
        return new O0ooO0oo(m8671O0OooO0Ooo(this.f10430oOooOoOooO), bArr, AbstractC6462OooOoOooOo.f17702oOooOoOooO < 21 && O0o00O0o00.f9954oOOoooOOoo.equals(this.f10430oOooOoOooO) && "L3".equals(m8679O0o0oO0o0o("securityLevel")));
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public String m8679O0o0oO0o0o(String str) {
        return this.f10431oOooooOooo.getPropertyString(str);
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public void closeSession(byte[] bArr) {
        this.f10431oOooooOooo.closeSession(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public int getCryptoType() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public O0O0oO0O0o.C4817oOooOoOooO getKeyRequest(byte[] bArr, List list, int i, HashMap map) throws NotProvisionedException {
        DrmInitData.SchemeData schemeDataM8673O0oO0O0oO0;
        byte[] bArrM8669O0OOoO0OOo;
        String strM8670O0Oo0O0Oo0;
        if (list != null) {
            schemeDataM8673O0oO0O0oO0 = m8673O0oO0O0oO0(this.f10430oOooOoOooO, list);
            bArrM8669O0OOoO0OOo = m8669O0OOoO0OOo(this.f10430oOooOoOooO, (byte[]) AbstractC6466oOooOoOooO.m17693O000oO000o(schemeDataM8673O0oO0O0oO0.f10420O0OOoO0OOo));
            strM8670O0Oo0O0Oo0 = m8670O0Oo0O0Oo0(this.f10430oOooOoOooO, schemeDataM8673O0oO0O0oO0.f10419O0O0oO0O0o);
        } else {
            schemeDataM8673O0oO0O0oO0 = null;
            bArrM8669O0OOoO0OOo = null;
            strM8670O0Oo0O0Oo0 = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f10431oOooooOooo.getKeyRequest(bArr, bArrM8669O0OOoO0OOo, strM8670O0Oo0O0Oo0, i, map);
        byte[] bArrM8668O0O0oO0O0o = m8668O0O0oO0O0o(this.f10430oOooOoOooO, keyRequest.getData());
        String strM8667O00ooO00oo = m8667O00ooO00oo(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strM8667O00ooO00oo) && schemeDataM8673O0oO0O0oO0 != null && !TextUtils.isEmpty(schemeDataM8673O0oO0O0oO0.f10418O00ooO00oo)) {
            strM8667O00ooO00oo = schemeDataM8673O0oO0O0oO0.f10418O00ooO00oo;
        }
        return new O0O0oO0O0o.C4817oOooOoOooO(bArrM8668O0O0oO0O0o, strM8667O00ooO00oo, AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public O0O0oO0O0o.oOOoooOOoo getProvisionRequest() {
        MediaDrm.ProvisionRequest provisionRequest = this.f10431oOooooOooo.getProvisionRequest();
        return new O0O0oO0O0o.oOOoooOOoo(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    /* renamed from: oOooOęoOooOၑę */
    public void mo8661oOooOoOooO(byte[] bArr, C0933o0oO0o0oO0 c0933o0oO0o0oO0) {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 31) {
            try {
                oOooOoOooO.m8681oOooooOooo(this.f10431oOooooOooo, bArr, c0933o0oO0o0oO0);
            } catch (UnsupportedOperationException unused) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo8660oOooooOooo(final O0O0oO0O0o.InterfaceC4818oOooooOooo interfaceC4818oOooooOooo) {
        this.f10431oOooooOooo.setOnEventListener(interfaceC4818oOooooOooo == null ? null : new MediaDrm.OnEventListener() { // from class: O0oooȭO0oooжȭ.OOOoźOOOoօź
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                O0OOoO0OOo.m8676oOOoooOOoo(this.f1115oOooOoOooO, interfaceC4818oOooooOooo, mediaDrm, bArr, i, i2, bArr2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public byte[] openSession() {
        return this.f10431oOooooOooo.openSession();
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) throws JSONException {
        if (O0o00O0o00.f9955oOoOoOoO.equals(this.f10430oOooOoOooO)) {
            bArr2 = AbstractC1006oOooOoOooO.m917oOooooOooo(bArr2);
        }
        return this.f10431oOooooOooo.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public void provideProvisionResponse(byte[] bArr) throws DeniedByServerException {
        this.f10431oOooooOooo.provideProvisionResponse(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public Map queryKeyStatus(byte[] bArr) {
        return this.f10431oOooooOooo.queryKeyStatus(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public synchronized void release() {
        int i = this.f10429oOoOoOoO - 1;
        this.f10429oOoOoOoO = i;
        if (i == 0) {
            this.f10431oOooooOooo.release();
        }
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public boolean requiresSecureDecoder(byte[] bArr, String str) {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 31) {
            return oOooOoOooO.m8680oOooOoOooO(this.f10431oOooooOooo, str);
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(this.f10430oOooOoOooO, bArr);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(str);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o
    public void restoreKeys(byte[] bArr, byte[] bArr2) {
        this.f10431oOooooOooo.restoreKeys(bArr, bArr2);
    }
}
