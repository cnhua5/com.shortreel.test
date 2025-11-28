package j$.time;

import com.thinkup.core.common.o0.o;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class r implements Externalizable {
    private static final long serialVersionUID = -7683839454370182990L;
    public byte a;
    public Object b;

    public r() {
    }

    public r(byte b, Object obj) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b = this.a;
        Object obj = this.b;
        objectOutput.writeByte(b);
        switch (b) {
            case 1:
                Duration duration = (Duration) obj;
                objectOutput.writeLong(duration.a);
                objectOutput.writeInt(duration.b);
                return;
            case 2:
                Instant instant = (Instant) obj;
                objectOutput.writeLong(instant.a);
                objectOutput.writeInt(instant.b);
                return;
            case 3:
                h hVar = (h) obj;
                objectOutput.writeInt(hVar.a);
                objectOutput.writeByte(hVar.b);
                objectOutput.writeByte(hVar.c);
                return;
            case 4:
                ((k) obj).P(objectOutput);
                return;
            case 5:
                LocalDateTime localDateTime = (LocalDateTime) obj;
                h hVar2 = localDateTime.a;
                objectOutput.writeInt(hVar2.a);
                objectOutput.writeByte(hVar2.b);
                objectOutput.writeByte(hVar2.c);
                localDateTime.b.P(objectOutput);
                return;
            case 6:
                y yVar = (y) obj;
                LocalDateTime localDateTime2 = yVar.a;
                h hVar3 = localDateTime2.a;
                objectOutput.writeInt(hVar3.a);
                objectOutput.writeByte(hVar3.b);
                objectOutput.writeByte(hVar3.c);
                localDateTime2.b.P(objectOutput);
                yVar.b.K(objectOutput);
                yVar.c.E(objectOutput);
                return;
            case 7:
                objectOutput.writeUTF(((w) obj).b);
                return;
            case 8:
                ((ZoneOffset) obj).K(objectOutput);
                return;
            case 9:
                OffsetTime offsetTime = (OffsetTime) obj;
                offsetTime.a.P(objectOutput);
                offsetTime.b.K(objectOutput);
                return;
            case 10:
                OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
                LocalDateTime localDateTime3 = offsetDateTime.a;
                h hVar4 = localDateTime3.a;
                objectOutput.writeInt(hVar4.a);
                objectOutput.writeByte(hVar4.b);
                objectOutput.writeByte(hVar4.c);
                localDateTime3.b.P(objectOutput);
                offsetDateTime.b.K(objectOutput);
                return;
            case 11:
                objectOutput.writeInt(((t) obj).a);
                return;
            case 12:
                v vVar = (v) obj;
                objectOutput.writeInt(vVar.a);
                objectOutput.writeByte(vVar.b);
                return;
            case 13:
                o oVar = (o) obj;
                objectOutput.writeByte(oVar.a);
                objectOutput.writeByte(oVar.b);
                return;
            case 14:
                q qVar = (q) obj;
                objectOutput.writeInt(qVar.a);
                objectOutput.writeInt(qVar.b);
                objectOutput.writeInt(qVar.c);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        byte b = objectInput.readByte();
        this.a = b;
        this.b = a(b, objectInput);
    }

    public static Object a(byte b, ObjectInput objectInput) throws IOException {
        switch (b) {
            case 1:
                Duration duration = Duration.ZERO;
                return Duration.ofSeconds(objectInput.readLong(), objectInput.readInt());
            case 2:
                Instant instant = Instant.c;
                return Instant.ofEpochSecond(objectInput.readLong(), objectInput.readInt());
            case 3:
                h hVar = h.d;
                return h.I(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
            case 4:
                return k.K(objectInput);
            case 5:
                LocalDateTime localDateTime = LocalDateTime.c;
                h hVar2 = h.d;
                return LocalDateTime.D(h.I(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), k.K(objectInput));
            case 6:
                LocalDateTime localDateTime2 = LocalDateTime.c;
                h hVar3 = h.d;
                LocalDateTime localDateTimeD = LocalDateTime.D(h.I(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), k.K(objectInput));
                ZoneOffset zoneOffsetJ = ZoneOffset.J(objectInput);
                ZoneId zoneId = (ZoneId) a(objectInput.readByte(), objectInput);
                Objects.requireNonNull(zoneId, "zone");
                if (!(zoneId instanceof ZoneOffset) || zoneOffsetJ.equals(zoneId)) {
                    return new y(localDateTimeD, zoneId, zoneOffsetJ);
                }
                throw new IllegalArgumentException("ZoneId must match ZoneOffset");
            case 7:
                int i = w.d;
                return ZoneId.r(objectInput.readUTF(), false);
            case 8:
                return ZoneOffset.J(objectInput);
            case 9:
                int i2 = OffsetTime.c;
                return new OffsetTime(k.K(objectInput), ZoneOffset.J(objectInput));
            case 10:
                int i3 = OffsetDateTime.c;
                h hVar4 = h.d;
                return new OffsetDateTime(LocalDateTime.D(h.I(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), k.K(objectInput)), ZoneOffset.J(objectInput));
            case 11:
                int i4 = t.b;
                return t.q(objectInput.readInt());
            case 12:
                int i5 = v.c;
                int i6 = objectInput.readInt();
                byte b2 = objectInput.readByte();
                j$.time.temporal.a.YEAR.E(i6);
                j$.time.temporal.a.MONTH_OF_YEAR.E(b2);
                return new v(i6, b2);
            case 13:
                int i7 = o.c;
                byte b3 = objectInput.readByte();
                byte b4 = objectInput.readByte();
                m mVarD = m.D(b3);
                Objects.requireNonNull(mVarD, o.C0542o.mm);
                j$.time.temporal.a.DAY_OF_MONTH.E(b4);
                if (b4 <= mVarD.B()) {
                    return new o(mVarD.getValue(), b4);
                }
                throw new c("Illegal value for DayOfMonth field, value " + ((int) b4) + " is not valid for month " + mVarD.name());
            case 14:
                q qVar = q.d;
                int i8 = objectInput.readInt();
                int i9 = objectInput.readInt();
                int i10 = objectInput.readInt();
                return ((i8 | i9) | i10) == 0 ? q.d : new q(i8, i9, i10);
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
    }

    private Object readResolve() {
        return this.b;
    }
}
