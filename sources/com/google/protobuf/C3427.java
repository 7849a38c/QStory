package com.google.protobuf;

import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: com.google.protobuf.飘花落叶言世楪苏哲兰子, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3427 implements InterfaceC3450 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public InterfaceC3450[] f11085;

    @Override // com.google.protobuf.InterfaceC3450
    public final boolean isSupported(Class cls) {
        for (InterfaceC3450 interfaceC3450 : this.f11085) {
            if (interfaceC3450.isSupported(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.protobuf.InterfaceC3450
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC3451 mo7577(Class cls) {
        for (InterfaceC3450 interfaceC3450 : this.f11085) {
            if (interfaceC3450.isSupported(cls)) {
                return interfaceC3450.mo7577(cls);
            }
        }
        C5880.m11227("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }
}
