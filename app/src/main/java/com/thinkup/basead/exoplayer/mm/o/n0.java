package com.thinkup.basead.exoplayer.mm.o;

import androidx.annotation.Nullable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class n0 implements mo {
    public static final n0 m = new n0(Collections.EMPTY_MAP);
    private static final int n = 10485760;
    private int o0;
    private final Map<String, byte[]> oo;

    private n0(Map<String, byte[]> map) {
        this.oo = Collections.unmodifiableMap(map);
    }

    public static n0 o(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            String utf = dataInputStream.readUTF();
            int i3 = dataInputStream.readInt();
            if (i3 < 0 || i3 > n) {
                throw new IOException("Invalid value size: ".concat(String.valueOf(i3)));
            }
            byte[] bArr = new byte[i3];
            dataInputStream.readFully(bArr);
            map.put(utf, bArr);
        }
        return new n0(map);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n0.class != obj.getClass()) {
            return false;
        }
        return o(((n0) obj).oo);
    }

    public final int hashCode() {
        if (this.o0 == 0) {
            int iHashCode = 0;
            for (Map.Entry<String, byte[]> entry : this.oo.entrySet()) {
                iHashCode += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.o0 = iHashCode;
        }
        return this.o0;
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.mo
    public final boolean m(String str) {
        return this.oo.containsKey(str);
    }

    public final n0 o(mn mnVar) {
        HashMap map = new HashMap(this.oo);
        o((HashMap<String, byte[]>) map, mnVar.o());
        o((HashMap<String, byte[]>) map, mnVar.m());
        return o((Map<String, byte[]>) map) ? this : new n0(map);
    }

    public final void o(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.oo.size());
        for (Map.Entry<String, byte[]> entry : this.oo.entrySet()) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.mo
    public final byte[] o(String str, byte[] bArr) {
        if (!this.oo.containsKey(str)) {
            return bArr;
        }
        byte[] bArr2 = this.oo.get(str);
        return Arrays.copyOf(bArr2, bArr2.length);
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.mo
    public final String o(String str, String str2) {
        return this.oo.containsKey(str) ? new String(this.oo.get(str), Charset.forName("UTF-8")) : str2;
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.mo
    public final long o(String str) {
        if (this.oo.containsKey(str)) {
            return ByteBuffer.wrap(this.oo.get(str)).getLong();
        }
        return -1L;
    }

    private boolean o(Map<String, byte[]> map) {
        if (this.oo.size() != map.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : this.oo.entrySet()) {
            if (!Arrays.equals(entry.getValue(), map.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    private static Map<String, byte[]> o(Map<String, byte[]> map, mn mnVar) {
        HashMap map2 = new HashMap(map);
        o((HashMap<String, byte[]>) map2, mnVar.o());
        o((HashMap<String, byte[]>) map2, mnVar.m());
        return map2;
    }

    private static void o(HashMap<String, byte[]> map, List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            map.remove(list.get(i));
        }
    }

    private static void o(HashMap<String, byte[]> map, Map<String, Object> map2) {
        byte[] bytes;
        for (String str : map2.keySet()) {
            Object obj = map2.get(str);
            if (obj instanceof Long) {
                bytes = ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
            } else if (obj instanceof String) {
                bytes = ((String) obj).getBytes(Charset.forName("UTF-8"));
            } else if (obj instanceof byte[]) {
                bytes = (byte[]) obj;
            } else {
                throw new IllegalArgumentException();
            }
            if (bytes.length <= n) {
                map.put(str, bytes);
            } else {
                throw new IllegalArgumentException(String.format("The size of %s (%d) is greater than maximum allowed: %d", str, Integer.valueOf(bytes.length), Integer.valueOf(n)));
            }
        }
    }

    private static byte[] o(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(Charset.forName("UTF-8"));
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new IllegalArgumentException();
    }
}
