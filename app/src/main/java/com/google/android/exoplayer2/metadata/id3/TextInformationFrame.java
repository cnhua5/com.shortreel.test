package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C4870oO00ooO00o;
import com.google.common.collect.Oo00oOo00o;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.List;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š */
    public final String f10638O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final String f10639O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final Oo00oOo00o f10640O0O0oO0O0o;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.TextInformationFrame$oOooOęoOooOၑę */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę */
        public TextInformationFrame createFromParcel(Parcel parcel) {
            return new TextInformationFrame(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ */
        public TextInformationFrame[] newArray(int i) {
            return new TextInformationFrame[i];
        }
    }

    public /* synthetic */ TextInformationFrame(Parcel parcel, oOooOoOooO oooooooooo) {
        this(parcel);
    }

    /* renamed from: oOooOęoOooOၑę */
    public static List m8914oOooOoOooO(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo8879O0Oo0O0Oo0(C4870oO00ooO00o.C4871oOooooOooo c4871oOooooOooo) throws NumberFormatException {
        String str = this.f10627oOOoooOOoo;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    c = 0;
                    break;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    c = 1;
                    break;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c = 2;
                    break;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c = 3;
                    break;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c = 4;
                    break;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c = 5;
                    break;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c = 6;
                    break;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c = 7;
                    break;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c = '\b';
                    break;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c = '\t';
                    break;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c = '\n';
                    break;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c = 11;
                    break;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c = '\f';
                    break;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c = '\r';
                    break;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c = 14;
                    break;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c = 15;
                    break;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c = 16;
                    break;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c = 17;
                    break;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c = 18;
                    break;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c = 19;
                    break;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c = 20;
                    break;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c = 21;
                    break;
                }
                break;
        }
        try {
            switch (c) {
                case 0:
                case '\n':
                    c4871oOooooOooo.m9388OoooOooo((CharSequence) this.f10640O0O0oO0O0o.get(0));
                    break;
                case 1:
                case 11:
                    c4871oOooooOooo.m9390o000Oo000O((CharSequence) this.f10640O0O0oO0O0o.get(0));
                    break;
                case 2:
                case '\f':
                    String str2 = (String) this.f10640O0O0oO0O0o.get(0);
                    c4871oOooooOooo.m9402o0OOOo0OOO(Integer.valueOf(Integer.parseInt(str2.substring(2, 4)))).m9404o0OOo0OO(Integer.valueOf(Integer.parseInt(str2.substring(0, 2))));
                    break;
                case 3:
                case 17:
                    c4871oOooooOooo.m9387OooooOoooo((CharSequence) this.f10640O0O0oO0O0o.get(0));
                    break;
                case 4:
                case 18:
                    c4871oOooooOooo.m9385Oooo0Oooo0((CharSequence) this.f10640O0O0oO0O0o.get(0));
                    break;
                case 5:
                case 19:
                    c4871oOooooOooo.m9391o000oo000o((CharSequence) this.f10640O0O0oO0O0o.get(0));
                    break;
                case 6:
                case 20:
                    String[] strArrM17661oOO00oOO00 = AbstractC6462OooOoOooOo.m17661oOO00oOO00((String) this.f10640O0O0oO0O0o.get(0), "/");
                    c4871oOooooOooo.m9414o0oOo0oO(Integer.valueOf(Integer.parseInt(strArrM17661oOO00oOO00[0]))).m9412o0oO0o0oO0(strArrM17661oOO00oOO00.length > 1 ? Integer.valueOf(Integer.parseInt(strArrM17661oOO00oOO00[1])) : null);
                    break;
                case 7:
                case 16:
                    c4871oOooooOooo.m9411o0o0o0o0((CharSequence) this.f10640O0O0oO0O0o.get(0));
                    break;
                case '\b':
                case 15:
                    c4871oOooooOooo.m9415o0oo0o0oo0((CharSequence) this.f10640O0O0oO0O0o.get(0));
                    break;
                case '\t':
                case 21:
                    c4871oOooooOooo.m9403o0OOoo0OOo(Integer.valueOf(Integer.parseInt((String) this.f10640O0O0oO0O0o.get(0))));
                    break;
                case '\r':
                    List listM8914oOooOoOooO = m8914oOooOoOooO((String) this.f10640O0O0oO0O0o.get(0));
                    int size = listM8914oOooOoOooO.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                c4871oOooooOooo.m9404o0OOo0OO((Integer) listM8914oOooOoOooO.get(2));
                            }
                        }
                        c4871oOooooOooo.m9402o0OOOo0OOO((Integer) listM8914oOooOoOooO.get(1));
                    }
                    c4871oOooooOooo.m9403o0OOoo0OOo((Integer) listM8914oOooOoOooO.get(0));
                    break;
                case 14:
                    List listM8914oOooOoOooO2 = m8914oOooOoOooO((String) this.f10640O0O0oO0O0o.get(0));
                    int size2 = listM8914oOooOoOooO2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                c4871oOooooOooo.m9405o0Oo0o0Oo0((Integer) listM8914oOooOoOooO2.get(2));
                            }
                        }
                        c4871oOooooOooo.m9408o0Ooo0Oo((Integer) listM8914oOooOoOooO2.get(1));
                    }
                    c4871oOooooOooo.m9406o0OoOo0OoO((Integer) listM8914oOooOoOooO2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && TextInformationFrame.class == obj.getClass()) {
            TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
            if (AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10627oOOoooOOoo, textInformationFrame.f10627oOOoooOOoo) && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10638O000oO000o, textInformationFrame.f10638O000oO000o) && this.f10640O0O0oO0O0o.equals(textInformationFrame.f10640O0O0oO0O0o)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f10627oOOoooOOoo.hashCode()) * 31;
        String str = this.f10638O000oO000o;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f10640O0O0oO0O0o.hashCode();
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f10627oOOoooOOoo + ": description=" + this.f10638O000oO000o + ": values=" + this.f10640O0O0oO0O0o;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10627oOOoooOOoo);
        parcel.writeString(this.f10638O000oO000o);
        parcel.writeStringArray((String[]) this.f10640O0O0oO0O0o.toArray(new String[0]));
    }

    public TextInformationFrame(String str, String str2, List list) {
        super(str);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(!list.isEmpty());
        this.f10638O000oO000o = str2;
        Oo00oOo00o oo00oOo00oM10879O0oO0O0oO0 = Oo00oOo00o.m10879O0oO0O0oO0(list);
        this.f10640O0O0oO0O0o = oo00oOo00oM10879O0oO0O0oO0;
        this.f10639O00ooO00oo = (String) oo00oOo00oM10879O0oO0O0oO0.get(0);
    }

    public TextInformationFrame(Parcel parcel) {
        this((String) AbstractC6466oOooOoOooO.m17693O000oO000o(parcel.readString()), parcel.readString(), Oo00oOo00o.m10881O0oOoO0oOo((String[]) AbstractC6466oOooOoOooO.m17693O000oO000o(parcel.createStringArray())));
    }
}
