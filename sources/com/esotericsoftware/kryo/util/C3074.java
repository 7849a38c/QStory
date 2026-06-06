package com.esotericsoftware.kryo.util;

import com.esotericsoftware.kryo.util.Pool;
import java.lang.ref.SoftReference;
import java.util.function.Predicate;

/* JADX INFO: renamed from: com.esotericsoftware.kryo.util.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3074 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return Pool.SoftReferenceQueue.lambda$clean$0((SoftReference) obj);
    }
}
