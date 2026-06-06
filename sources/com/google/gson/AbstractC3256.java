package com.google.gson;

import java.io.IOException;
import java.io.StringWriter;
import p259.C8240;
import p271.AbstractC8323;
import p271.C8311;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: com.google.gson.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3256 {
    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            C8240 c8240 = new C8240(stringWriter);
            c8240.m13759(Strictness.LENIENT);
            AbstractC8323.f22964.getClass();
            C8311.m13829(c8240, this);
            return stringWriter.toString();
        } catch (IOException e) {
            C5880.m11224(e);
            return null;
        }
    }
}
