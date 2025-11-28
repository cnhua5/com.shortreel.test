package com.kwai.network.library.log.obiwan.obiwan.upload.retrieve.azeroth;

import androidx.annotation.Keep;
import com.kwai.network.a.z8;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public class ObiwanConfig extends z8 implements Serializable {
    public LogConfig a;
    public List<Task> b = Collections.EMPTY_LIST;

    public static class LogConfig extends z8 implements Serializable {
        public int a = 3;
        public int b = 10;
        public int c = 500;
        public int d = 30;
        public int e = 50;

        @Keep
        public LogConfig() {
        }
    }

    public static class Task extends z8 implements Serializable {
        public String a;
        public String b;

        @Keep
        public Task() {
        }
    }

    @Keep
    public ObiwanConfig() {
    }
}
