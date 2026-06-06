package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.km.Modality;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.飘花落叶言子哲苏世楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5006 extends AbstractC5062 {
    @Override // kotlin.reflect.InterfaceC5093
    public final boolean isAbstract() {
        return mo9972() == Modality.ABSTRACT;
    }

    @Override // kotlin.reflect.InterfaceC5093
    public final boolean isFinal() {
        return mo9972() == Modality.FINAL;
    }

    @Override // kotlin.reflect.InterfaceC5093
    public final boolean isOpen() {
        return mo9972() == Modality.OPEN;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰 */
    public abstract Modality mo9972();
}
