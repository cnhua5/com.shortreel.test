package com.kuaishou.security.kste.logic.model;

import com.kuaishou.security.kste.logic.model.BCInvokeTask;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class AutoValue_BCInvokeTask extends BCInvokeTask {
    public final String appkey;
    public final byte[] input;
    public final String kpn;
    public final int maxOutLen;
    public final String vmBizId;

    public final class Builder extends BCInvokeTask.Builder {
        public String appkey;
        public byte[] input;
        public String kpn;
        public Integer maxOutLen;
        public String taskTag;
        public Long timeout;
        public String vmBizId;

        public Builder() {
        }

        @Override // com.kuaishou.security.kste.logic.model.BCInvokeTask.Builder
        public BCInvokeTask.Builder appkey(String str) {
            if (str == null) {
                throw new NullPointerException("Null appkey");
            }
            this.appkey = str;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.model.BCInvokeTask.Builder
        public BCInvokeTask build() {
            String str = "";
            if (this.appkey == null) {
                str = " appkey";
            }
            if (this.kpn == null) {
                str = str + " kpn";
            }
            if (this.vmBizId == null) {
                str = str + " vmBizId";
            }
            if (this.input == null) {
                str = str + " input";
            }
            if (this.maxOutLen == null) {
                str = str + " maxOutLen";
            }
            if (this.timeout == null) {
                str = str + " timeout";
            }
            if (this.taskTag == null) {
                str = str + " taskTag";
            }
            if (str.isEmpty()) {
                return new AutoValue_BCInvokeTask(this.appkey, this.kpn, this.vmBizId, this.input, this.maxOutLen.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.kuaishou.security.kste.logic.model.BCInvokeTask.Builder
        public BCInvokeTask.Builder input(byte[] bArr) {
            if (bArr == null) {
                throw new NullPointerException("Null input");
            }
            this.input = bArr;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.model.BCInvokeTask.Builder
        public BCInvokeTask.Builder kpn(String str) {
            if (str == null) {
                throw new NullPointerException("Null kpn");
            }
            this.kpn = str;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.model.BCInvokeTask.Builder
        public BCInvokeTask.Builder maxOutLen(int i) {
            this.maxOutLen = Integer.valueOf(i);
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.model.BCInvokeTask.Builder
        public BCInvokeTask.Builder taskTag(String str) {
            if (str == null) {
                throw new NullPointerException("Null taskTag");
            }
            this.taskTag = str;
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.model.BCInvokeTask.Builder
        public BCInvokeTask.Builder timeout(long j) {
            this.timeout = Long.valueOf(j);
            return this;
        }

        @Override // com.kuaishou.security.kste.logic.model.BCInvokeTask.Builder
        public BCInvokeTask.Builder vmBizId(String str) {
            if (str == null) {
                throw new NullPointerException("Null vmBizId");
            }
            this.vmBizId = str;
            return this;
        }

        public Builder(BCInvokeTask bCInvokeTask) {
            this.appkey = bCInvokeTask.appkey();
            this.kpn = bCInvokeTask.kpn();
            this.vmBizId = bCInvokeTask.vmBizId();
            this.input = bCInvokeTask.input();
            this.maxOutLen = Integer.valueOf(bCInvokeTask.maxOutLen());
        }

        public /* synthetic */ Builder(BCInvokeTask bCInvokeTask, AnonymousClass1 anonymousClass1) {
            this(bCInvokeTask);
        }
    }

    public AutoValue_BCInvokeTask(String str, String str2, String str3, byte[] bArr, int i) {
        this.appkey = str;
        this.kpn = str2;
        this.vmBizId = str3;
        this.input = bArr;
        this.maxOutLen = i;
    }

    @Override // com.kuaishou.security.kste.logic.model.BCInvokeTask
    public String appkey() {
        return this.appkey;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCInvokeTask) {
            BCInvokeTask bCInvokeTask = (BCInvokeTask) obj;
            if (this.appkey.equals(bCInvokeTask.appkey()) && this.kpn.equals(bCInvokeTask.kpn()) && this.vmBizId.equals(bCInvokeTask.vmBizId())) {
                if (Arrays.equals(this.input, bCInvokeTask instanceof AutoValue_BCInvokeTask ? ((AutoValue_BCInvokeTask) bCInvokeTask).input : bCInvokeTask.input()) && this.maxOutLen == bCInvokeTask.maxOutLen()) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return (((((((((this.appkey.hashCode() ^ 1000003) * 1000003) ^ this.kpn.hashCode()) * 1000003) ^ this.vmBizId.hashCode()) * 1000003) ^ Arrays.hashCode(this.input)) * 1000003) ^ this.maxOutLen) * 1000003;
    }

    @Override // com.kuaishou.security.kste.logic.model.BCInvokeTask
    public byte[] input() {
        return this.input;
    }

    @Override // com.kuaishou.security.kste.logic.model.BCInvokeTask
    public String kpn() {
        return this.kpn;
    }

    @Override // com.kuaishou.security.kste.logic.model.BCInvokeTask
    public int maxOutLen() {
        return this.maxOutLen;
    }

    @Override // com.kuaishou.security.kste.logic.model.BCInvokeTask
    public BCInvokeTask.Builder toBuilder() {
        return new Builder(this);
    }

    public String toString() {
        return "BCInvokeTask{appkey=" + this.appkey + ", kpn=" + this.kpn + ", vmBizId=" + this.vmBizId + ", input=" + Arrays.toString(this.input) + ", maxOutLen=" + this.maxOutLen + ", }";
    }

    @Override // com.kuaishou.security.kste.logic.model.BCInvokeTask
    public String vmBizId() {
        return this.vmBizId;
    }

    public /* synthetic */ AutoValue_BCInvokeTask(String str, String str2, String str3, byte[] bArr, int i, AnonymousClass1 anonymousClass1) {
        this(str, str2, str3, bArr, i);
    }
}
