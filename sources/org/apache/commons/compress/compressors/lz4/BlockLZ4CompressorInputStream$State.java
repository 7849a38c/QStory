package org.apache.commons.compress.compressors.lz4;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
enum BlockLZ4CompressorInputStream$State {
    NO_BLOCK,
    IN_LITERAL,
    LOOKING_FOR_BACK_REFERENCE,
    IN_BACK_REFERENCE,
    EOF
}
