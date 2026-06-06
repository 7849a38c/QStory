package org.apache.commons.lang3;

import java.lang.annotation.Annotation;
import java.util.function.Predicate;

/* JADX INFO: renamed from: org.apache.commons.lang3.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5689 implements Predicate {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f15622;

    public /* synthetic */ C5689(int i) {
        this.f15622 = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f15622) {
            case 0:
                return Annotation.class.isAssignableFrom((Class) obj);
            default:
                return AbstractC5685.m10996(obj, null);
        }
    }
}
