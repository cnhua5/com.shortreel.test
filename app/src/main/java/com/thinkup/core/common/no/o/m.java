package com.thinkup.core.common.no.o;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.IDN;

/* loaded from: classes7.dex */
final class m extends o {
    private final String mm;
    private final int mo;

    public m(short s, int i, String str) {
        this(s, i, str, (byte) 0);
    }

    private String n() {
        return this.mm;
    }

    public final byte[] m() throws IOException {
        String str = this.mm;
        if (str == null || str.length() == 0) {
            throw new IOException("host can not empty");
        }
        int i = this.om;
        if (i != 0 && i != 1 && i != 2 && i != 5) {
            throw new IOException("opCode is not valid");
        }
        int i2 = this.on;
        if (i2 != 0 && i2 != 1) {
            throw new IOException("rd is not valid");
        }
        int i3 = this.mo;
        if (i3 != 1 && i3 != 28 && i3 != 5 && i3 != 16) {
            throw new IOException("recordType is not valid");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeShort(this.oo);
        dataOutputStream.writeByte((this.om << 3) + this.on);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(1);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(0);
        for (String str2 : this.mm.split("[.。．｡]")) {
            if (str2.length() > 63) {
                throw new IOException("host part is too long");
            }
            byte[] bytes = IDN.toASCII(str2).getBytes();
            dataOutputStream.write(bytes.length);
            dataOutputStream.write(bytes, 0, bytes.length);
        }
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(this.mo);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(1);
        return byteArrayOutputStream.toByteArray();
    }

    public final int o() {
        return this.mo;
    }

    private m(short s, int i, String str, byte b) {
        this.oo = s;
        this.om = 0;
        this.on = 1;
        this.mo = i;
        this.mm = str;
    }
}
