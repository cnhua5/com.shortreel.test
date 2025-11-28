package com.bytedance.adsdk.fxn.kg.gff.fxn;

import java.util.Deque;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class jq extends bh {
    @Override // com.bytedance.adsdk.fxn.kg.gff.fxn.bh
    public int fxn(String str, int i, Deque<com.bytedance.adsdk.fxn.kg.kg.fxn> deque, com.bytedance.adsdk.fxn.kg.gff.fxn fxnVar) {
        com.bytedance.adsdk.fxn.kg.kg.fxn fxnVarPollFirst;
        if (')' != fxn(i, str)) {
            return fxnVar.fxn(str, i, deque);
        }
        LinkedList<com.bytedance.adsdk.fxn.kg.kg.fxn> linkedList = new LinkedList();
        while (true) {
            fxnVarPollFirst = deque.pollFirst();
            if (fxnVarPollFirst == null || fxnVarPollFirst.fxn() == com.bytedance.adsdk.fxn.kg.hm.kg.METHOD || fxnVarPollFirst.fxn() == com.bytedance.adsdk.fxn.kg.hm.hm.LEFT_PAREN) {
                break;
            }
            linkedList.addFirst(fxnVarPollFirst);
        }
        if (fxnVarPollFirst == null) {
            throw new IllegalArgumentException(str.substring(0, i));
        }
        if (fxnVarPollFirst.fxn() != com.bytedance.adsdk.fxn.kg.hm.kg.METHOD) {
            deque.push(com.bytedance.adsdk.fxn.kg.rb.kg.fxn(linkedList, str, i));
            return i + 1;
        }
        com.bytedance.adsdk.fxn.kg.kg.fxn.hie hieVar = (com.bytedance.adsdk.fxn.kg.kg.fxn.hie) fxnVarPollFirst;
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        for (com.bytedance.adsdk.fxn.kg.kg.fxn fxnVar2 : linkedList) {
            if (fxnVar2.fxn() == com.bytedance.adsdk.fxn.kg.hm.hm.COMMA) {
                linkedList2.add(com.bytedance.adsdk.fxn.kg.rb.kg.fxn(linkedList3, str, i));
                linkedList3.clear();
            } else {
                linkedList3.addLast(fxnVar2);
            }
        }
        if (!linkedList3.isEmpty()) {
            linkedList2.add(com.bytedance.adsdk.fxn.kg.rb.kg.fxn(linkedList3, str, i));
        }
        hieVar.fxn((com.bytedance.adsdk.fxn.kg.kg.fxn[]) linkedList2.toArray(new com.bytedance.adsdk.fxn.kg.kg.fxn[linkedList2.size()]));
        int i2 = i + 1;
        deque.push(hieVar);
        return i2;
    }
}
