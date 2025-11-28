package com.google.protobuf;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.google.protobuf.o000ơo000ࠦơ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class o000o000 {

    /* renamed from: com.google.protobuf.o000ơo000ࠦơ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public interface oOoOoOoO {
        byte byteAt(int i);

        int size();
    }

    /* renamed from: com.google.protobuf.o000ơo000ࠦơ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements oOoOoOoO {
        final /* synthetic */ ByteString val$input;

        public oOooOoOooO(ByteString byteString) {
            this.val$input = byteString;
        }

        @Override // com.google.protobuf.o000o000.oOoOoOoO
        public byte byteAt(int i) {
            return this.val$input.byteAt(i);
        }

        @Override // com.google.protobuf.o000o000.oOoOoOoO
        public int size() {
            return this.val$input.size();
        }
    }

    /* renamed from: com.google.protobuf.o000ơo000ࠦơ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5405oOooooOooo implements oOoOoOoO {
        final /* synthetic */ byte[] val$input;

        public C5405oOooooOooo(byte[] bArr) {
            this.val$input = bArr;
        }

        @Override // com.google.protobuf.o000o000.oOoOoOoO
        public byte byteAt(int i) {
            return this.val$input[i];
        }

        @Override // com.google.protobuf.o000o000.oOoOoOoO
        public int size() {
            return this.val$input.length;
        }
    }

    private o000o000() {
    }

    public static String escapeBytes(oOoOoOoO oooooooo) {
        StringBuilder sb = new StringBuilder(oooooooo.size());
        for (int i = 0; i < oooooooo.size(); i++) {
            byte bByteAt = oooooooo.byteAt(i);
            if (bByteAt == 34) {
                sb.append("\\\"");
            } else if (bByteAt == 39) {
                sb.append("\\'");
            } else if (bByteAt != 92) {
                switch (bByteAt) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bByteAt < 32 || bByteAt > 126) {
                            sb.append(AbstractJsonLexerKt.STRING_ESC);
                            sb.append((char) (((bByteAt >>> 6) & 3) + 48));
                            sb.append((char) (((bByteAt >>> 3) & 7) + 48));
                            sb.append((char) ((bByteAt & 7) + 48));
                            break;
                        } else {
                            sb.append((char) bByteAt);
                            break;
                        }
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static String escapeDoubleQuotesAndBackslashes(String str) {
        return str.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    public static String escapeText(String str) {
        return escapeBytes(ByteString.copyFromUtf8(str));
    }

    public static String escapeBytes(ByteString byteString) {
        return escapeBytes(new oOooOoOooO(byteString));
    }

    public static String escapeBytes(byte[] bArr) {
        return escapeBytes(new C5405oOooooOooo(bArr));
    }
}
