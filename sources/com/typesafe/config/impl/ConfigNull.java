package com.typesafe.config.impl;

import com.typesafe.config.ConfigValueType;
import java.io.Serializable;
import p250.C8163;
import p250.InterfaceC8156;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
final class ConfigNull extends AbstractC3842 implements Serializable {
    private static final long serialVersionUID = 2;

    public ConfigNull(InterfaceC8156 interfaceC8156) {
        super(interfaceC8156);
    }

    private Object writeReplace() {
        return new SerializedConfigValue(this);
    }

    @Override // com.typesafe.config.impl.AbstractC3842
    public ConfigNull newCopy(InterfaceC8156 interfaceC8156) {
        return new ConfigNull(interfaceC8156);
    }

    @Override // com.typesafe.config.impl.AbstractC3842
    public void render(StringBuilder sb, int i, boolean z, C8163 c8163) {
        sb.append("null");
    }

    @Override // com.typesafe.config.impl.AbstractC3842
    public String transformToString() {
        return "null";
    }

    @Override // p250.InterfaceC8162
    public Object unwrapped() {
        return null;
    }

    @Override // p250.InterfaceC8162
    public ConfigValueType valueType() {
        return ConfigValueType.NULL;
    }
}
