package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.飘花落叶言世苏哲子楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3440 extends InterfaceC3439 {
    InterfaceC3374 getParserForType();

    int getSerializedSize();

    InterfaceC3449 newBuilderForType();

    InterfaceC3449 toBuilder();

    byte[] toByteArray();

    ByteString toByteString();

    void writeTo(AbstractC3461 abstractC3461);
}
