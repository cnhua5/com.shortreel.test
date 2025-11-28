package com.kuaishou.security.kste.logic.model;

import com.kuaishou.security.kste.logic.model.BCUpdateEntry;

/* loaded from: classes3.dex */
public final class AutoValue_BCUpdateEntry extends BCUpdateEntry {
    public final String bcCdn;
    public final String bcMd5;
    public final int bcVer;
    public final String vmBizId;

    public final class Builder extends BCUpdateEntry.Builder {
        public String bcCdn;
        public String bcMd5;
        public Integer bcVer;
        public String vmBizId;

        @Override // com.kuaishou.security.kste.logic.model.BCUpdateEntry.Builder
        public BCUpdateEntry.Builder bcCdn(String str) {
            if (str == null) {
                throw new NullPointerException("Null bcCdn");
            }
            this.bcCdn = str;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.model.BCUpdateEntry.Builder
        public BCUpdateEntry.Builder bcMd5(String str) {
            if (str == null) {
                throw new NullPointerException("Null bcMd5");
            }
            this.bcMd5 = str;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.model.BCUpdateEntry.Builder
        public BCUpdateEntry.Builder bcVer(int i) {
            this.bcVer = Integer.valueOf(i);
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.model.BCUpdateEntry.Builder
        public BCUpdateEntry build() {
            String str = "";
            if (this.bcVer == null) {
                str = " bcVer";
            }
            if (this.bcCdn == null) {
                str = str + " bcCdn";
            }
            if (this.bcMd5 == null) {
                str = str + " bcMd5";
            }
            if (this.vmBizId == null) {
                str = str + " vmBizId";
            }
            if (str.isEmpty()) {
                return new AutoValue_BCUpdateEntry(this.bcVer.intValue(), this.bcCdn, this.bcMd5, this.vmBizId);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.kuaishou.security.kste.logic.model.BCUpdateEntry.Builder
        public BCUpdateEntry.Builder vmBizId(String str) {
            if (str == null) {
                throw new NullPointerException("Null vmBizId");
            }
            this.vmBizId = str;
            return this;
        }
    }

    public AutoValue_BCUpdateEntry(int i, String str, String str2, String str3) {
        this.bcVer = i;
        this.bcCdn = str;
        this.bcMd5 = str2;
        this.vmBizId = str3;
    }

    @Override // com.kuaishou.security.kste.logic.model.BCUpdateEntry
    public String bcCdn() {
        return this.bcCdn;
    }

    @Override // com.kuaishou.security.kste.logic.model.BCUpdateEntry
    public String bcMd5() {
        return this.bcMd5;
    }

    @Override // com.kuaishou.security.kste.logic.model.BCUpdateEntry
    public int bcVer() {
        return this.bcVer;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCUpdateEntry) {
            BCUpdateEntry bCUpdateEntry = (BCUpdateEntry) obj;
            if (this.bcVer == bCUpdateEntry.bcVer() && this.bcCdn.equals(bCUpdateEntry.bcCdn()) && this.bcMd5.equals(bCUpdateEntry.bcMd5()) && this.vmBizId.equals(bCUpdateEntry.vmBizId())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.bcVer ^ 1000003) * 1000003) ^ this.bcCdn.hashCode()) * 1000003) ^ this.bcMd5.hashCode()) * 1000003) ^ this.vmBizId.hashCode();
    }

    public String toString() {
        return "BCUpdateEntry{bcVer=" + this.bcVer + ", bcCdn=" + this.bcCdn + ", bcMd5=" + this.bcMd5 + ", vmBizId=" + this.vmBizId + "}";
    }

    @Override // com.kuaishou.security.kste.logic.model.BCUpdateEntry
    public String vmBizId() {
        return this.vmBizId;
    }

    public /* synthetic */ AutoValue_BCUpdateEntry(int i, String str, String str2, String str3, AnonymousClass1 anonymousClass1) {
        this(i, str, str2, str3);
    }
}
