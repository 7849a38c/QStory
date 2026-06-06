package kotlin.reflect.jvm.internal.impl.km.jvm;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.km.C4548;
import kotlin.reflect.jvm.internal.impl.km.internal.AbstractC4507;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import p067.C6881;
import p067.C6889;
import p175.AbstractC7734;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.km.jvm.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4514 extends AbstractC7734 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C4548 f13155;

    public C4514(Metadata metadata) {
        Pair pairM12139 = C6889.m12139(AbstractC7734.m13012(metadata), metadata.d2());
        C4548 c4548M9114 = AbstractC4507.m9114((ProtoBuf$Class) pairM12139.component2(), (C6881) pairM12139.component1(), new C4516(metadata.mv()).compareTo(new C4516(1, 4, 0)) < 0, 4);
        new C4516(metadata.mv());
        metadata.xi();
        this.f13155 = c4548M9114;
    }
}
