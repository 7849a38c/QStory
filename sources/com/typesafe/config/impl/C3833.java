package com.typesafe.config.impl;

import com.typesafe.config.impl.SerializedConfigValue;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;

/* JADX INFO: renamed from: com.typesafe.config.impl.飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3833 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final DataOutputStream f12034;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ByteArrayOutputStream f12035;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final SerializedConfigValue.SerializedField f12036;

    public C3833(SerializedConfigValue.SerializedField serializedField) {
        this.f12036 = serializedField;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f12035 = byteArrayOutputStream;
        this.f12034 = new DataOutputStream(byteArrayOutputStream);
    }
}
