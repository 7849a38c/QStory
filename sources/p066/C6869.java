package p066;

import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4480;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498;
import p052.InterfaceC6550;

/* JADX INFO: renamed from: 飘花落叶言世楪兰子哲苏.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C6869 implements InterfaceC6550 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final InterfaceC4480 f18318;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC4480 f18319;

    public C6869(InterfaceC4480 interfaceC4480, InterfaceC4480 interfaceC44802) {
        this.f18319 = interfaceC4480;
        this.f18318 = interfaceC44802;
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(AbstractC4394.m8917((InterfaceC4498) obj, this.f18319) && AbstractC4394.m8917((InterfaceC4498) obj2, this.f18318));
    }
}
