package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;
import p211o0Ooo0Oo.O000oO000o;
import p211o0Ooo0Oo.O0o00O0o00;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public final class UdpDataSource extends O000oO000o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f11893O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final byte[] f11894O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final DatagramPacket f11895O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public Uri f11896O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public DatagramSocket f11897O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public MulticastSocket f11898O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public InetAddress f11899O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public boolean f11900O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int f11901O0o0oO0o0o;

    public static final class UdpDataSourceException extends DataSourceException {
        public UdpDataSourceException(Throwable th, int i) {
            super(th, i);
        }
    }

    public UdpDataSource() {
        this(2000);
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public void close() throws IOException {
        this.f11896O0OOoO0OOo = null;
        MulticastSocket multicastSocket = this.f11898O0OooO0Ooo;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11899O0o00O0o00));
            } catch (IOException unused) {
            }
            this.f11898O0OooO0Ooo = null;
        }
        DatagramSocket datagramSocket = this.f11897O0Oo0O0Oo0;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f11897O0Oo0O0Oo0 = null;
        }
        this.f11899O0o00O0o00 = null;
        this.f11901O0o0oO0o0o = 0;
        if (this.f11900O0o0OO0o0O) {
            this.f11900O0o0OO0o0O = false;
            m16898oOOoooOOoo();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Uri getUri() {
        return this.f11896O0OOoO0OOo;
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public long mo9786oOooOoOooO(O0o00O0o00 o0o00O0o00) throws IOException {
        Uri uri = o0o00O0o00.f17165oOooOoOooO;
        this.f11896O0OOoO0OOo = uri;
        String str = (String) AbstractC6466oOooOoOooO.m17693O000oO000o(uri.getHost());
        int port = this.f11896O0OOoO0OOo.getPort();
        m16896O000oO000o(o0o00O0o00);
        try {
            this.f11899O0o00O0o00 = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f11899O0o00O0o00, port);
            if (this.f11899O0o00O0o00.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f11898O0OooO0Ooo = multicastSocket;
                multicastSocket.joinGroup(this.f11899O0o00O0o00);
                this.f11897O0Oo0O0Oo0 = this.f11898O0OooO0Ooo;
            } else {
                this.f11897O0Oo0O0Oo0 = new DatagramSocket(inetSocketAddress);
            }
            this.f11897O0Oo0O0Oo0.setSoTimeout(this.f11893O000oO000o);
            this.f11900O0o0OO0o0O = true;
            m16897O00ooO00oo(o0o00O0o00);
            return -1L;
        } catch (IOException e) {
            throw new UdpDataSourceException(e, 2001);
        } catch (SecurityException e2) {
            throw new UdpDataSourceException(e2, 2006);
        }
    }

    @Override // p211o0Ooo0Oo.O00ooO00oo
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.f11901O0o0oO0o0o == 0) {
            try {
                ((DatagramSocket) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11897O0Oo0O0Oo0)).receive(this.f11895O0O0oO0O0o);
                int length = this.f11895O0O0oO0O0o.getLength();
                this.f11901O0o0oO0o0o = length;
                m16899oOoOoOoO(length);
            } catch (SocketTimeoutException e) {
                throw new UdpDataSourceException(e, 2002);
            } catch (IOException e2) {
                throw new UdpDataSourceException(e2, 2001);
            }
        }
        int length2 = this.f11895O0O0oO0O0o.getLength();
        int i3 = this.f11901O0o0oO0o0o;
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.f11894O00ooO00oo, length2 - i3, bArr, i, iMin);
        this.f11901O0o0oO0o0o -= iMin;
        return iMin;
    }

    public UdpDataSource(int i) {
        this(i, 8000);
    }

    public UdpDataSource(int i, int i2) {
        super(true);
        this.f11893O000oO000o = i2;
        byte[] bArr = new byte[i];
        this.f11894O00ooO00oo = bArr;
        this.f11895O0O0oO0O0o = new DatagramPacket(bArr, 0, i);
    }
}
