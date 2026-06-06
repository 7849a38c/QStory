package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.protobuf.飘花落叶言苏子兰世楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-447c03deab370cabd87f71de7ff996ccc1a6dc9764ce389c731d875d052048e4 */
/* JADX INFO: loaded from: classes.dex */
public final class C3705 extends AbstractC3528 {
    @Override // com.google.protobuf.InterfaceC3375
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo7345(AbstractC3474 abstractC3474, C3697 c3697) throws InvalidProtocolBufferException {
        C3712 c3712NewBuilder = C3704.newBuilder();
        try {
            c3712NewBuilder.m7965(abstractC3474);
            return c3712NewBuilder.build();
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(c3712NewBuilder.build());
        } catch (IOException e2) {
            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(c3712NewBuilder.build());
        }
    }
}
