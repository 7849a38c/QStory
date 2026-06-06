package com.typesafe.config.impl;

import com.typesafe.config.ConfigValueType;
import java.io.Serializable;
import p250.InterfaceC8156;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
final class ConfigBoolean extends AbstractC3842 implements Serializable {
    private static final long serialVersionUID = 2;
    private final boolean value;

    public ConfigBoolean(InterfaceC8156 interfaceC8156, boolean z) {
        super(interfaceC8156);
        this.value = z;
    }

    private Object writeReplace() {
        return new SerializedConfigValue(this);
    }

    @Override // com.typesafe.config.impl.AbstractC3842
    public ConfigBoolean newCopy(InterfaceC8156 interfaceC8156) {
        return new ConfigBoolean(interfaceC8156, this.value);
    }

    @Override // com.typesafe.config.impl.AbstractC3842
    public String transformToString() {
        return this.value ? "true" : "false";
    }

    @Override // p250.InterfaceC8162
    public Boolean unwrapped() {
        return Boolean.valueOf(this.value);
    }

    @Override // p250.InterfaceC8162
    public ConfigValueType valueType() {
        return ConfigValueType.BOOLEAN;
    }
}
