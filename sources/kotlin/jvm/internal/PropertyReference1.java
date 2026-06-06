package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC5093;
import kotlin.reflect.InterfaceC5100;
import kotlin.reflect.InterfaceC5101;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PropertyReference1 extends PropertyReference implements InterfaceC5101 {
    public PropertyReference1() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public InterfaceC5093 computeReflected() {
        return AbstractC4395.f12971.mo8936(this);
    }

    @Override // kotlin.reflect.InterfaceC5101
    public abstract /* synthetic */ Object get(Object obj);

    @Override // kotlin.reflect.InterfaceC5101
    public Object getDelegate(Object obj) {
        return ((InterfaceC5101) getReflected()).getDelegate(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference, kotlin.reflect.InterfaceC5087
    public InterfaceC5100 getGetter() {
        return ((InterfaceC5101) getReflected()).getGetter();
    }

    @Override // p052.InterfaceC6554
    public Object invoke(Object obj) {
        return get(obj);
    }

    public PropertyReference1(Object obj) {
        super(obj);
    }

    public PropertyReference1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
