package com.ss.ttvideoengine;

import java.util.List;

/* loaded from: classes7.dex */
public interface SubDesInfoModelProvider {
    void addSubModel(SubModelProvider subModelProvider);

    SubModelProvider findSubModel(int i);

    List<SubModelProvider> getSubModelList();

    int subtitleCount();

    String toString();
}
