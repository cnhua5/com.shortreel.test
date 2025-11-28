package com.facebook.common.callercontext;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: classes4.dex */
public class ContextChain implements Parcelable {
    public static final Parcelable.Creator<ContextChain> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f8514O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final ContextChain f8515O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public String f8516O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public String f8517O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String f8518oOOoooOOoo;

    /* renamed from: com.facebook.common.callercontext.ContextChain$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ContextChain createFromParcel(Parcel parcel) {
            return new ContextChain(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ContextChain[] newArray(int i) {
            return new ContextChain[i];
        }
    }

    public ContextChain(Parcel parcel) {
        this.f8518oOOoooOOoo = parcel.readString();
        this.f8514O000oO000o = parcel.readString();
        this.f8517O0OOoO0OOo = parcel.readString();
        this.f8515O00ooO00oo = (ContextChain) parcel.readParcelable(ContextChain.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ContextChain contextChain = (ContextChain) obj;
            if (Objects.equals(m7174oOooOoOooO(), contextChain.m7174oOooOoOooO()) && Objects.equals(this.f8515O00ooO00oo, contextChain.f8515O00ooO00oo)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f8515O00ooO00oo, m7174oOooOoOooO());
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public String m7174oOooOoOooO() {
        return this.f8517O0OOoO0OOo;
    }

    public String toString() {
        if (this.f8516O0O0oO0O0o == null) {
            this.f8516O0O0oO0O0o = m7174oOooOoOooO();
            if (this.f8515O00ooO00oo != null) {
                this.f8516O0O0oO0O0o = this.f8515O00ooO00oo.toString() + '/' + this.f8516O0O0oO0O0o;
            }
        }
        return this.f8516O0O0oO0O0o;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f8518oOOoooOOoo);
        parcel.writeString(this.f8514O000oO000o);
        parcel.writeString(m7174oOooOoOooO());
        parcel.writeParcelable(this.f8515O00ooO00oo, i);
    }
}
