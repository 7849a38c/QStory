package org.apache.commons.lang3;

import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: org.apache.commons.lang3.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5688 implements Function {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f15621;

    public /* synthetic */ C5688(int i) {
        this.f15621 = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f15621) {
            case 0:
                return AnnotationUtils$1.lambda$getShortClassName$0((Class) obj);
            case 1:
                return (String) ((Map.Entry) obj).getValue();
            default:
                return (String) ((Map.Entry) obj).getKey();
        }
    }
}
