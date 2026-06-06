package com.typesafe.config.impl;

import com.typesafe.config.ConfigValueType;
import java.io.Serializable;
import p250.C8163;
import p250.InterfaceC8156;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
abstract class ConfigString extends AbstractC3842 implements Serializable {
    private static final long serialVersionUID = 2;
    protected final String value;

    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public static final class Quoted extends ConfigString {
        public Quoted(InterfaceC8156 interfaceC8156, String str) {
            super(interfaceC8156, str);
        }

        private Object writeReplace() {
            return new SerializedConfigValue(this);
        }

        @Override // com.typesafe.config.impl.AbstractC3842
        public Quoted newCopy(InterfaceC8156 interfaceC8156) {
            return new Quoted(interfaceC8156, this.value);
        }

        @Override // com.typesafe.config.impl.ConfigString, p250.InterfaceC8162
        public /* bridge */ /* synthetic */ Object unwrapped() {
            return super.unwrapped();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public static final class Unquoted extends ConfigString {
        public Unquoted(InterfaceC8156 interfaceC8156, String str) {
            super(interfaceC8156, str);
        }

        private Object writeReplace() {
            return new SerializedConfigValue(this);
        }

        @Override // com.typesafe.config.impl.AbstractC3842
        public Unquoted newCopy(InterfaceC8156 interfaceC8156) {
            return new Unquoted(interfaceC8156, this.value);
        }

        @Override // com.typesafe.config.impl.ConfigString, p250.InterfaceC8162
        public /* bridge */ /* synthetic */ Object unwrapped() {
            return super.unwrapped();
        }
    }

    public ConfigString(InterfaceC8156 interfaceC8156, String str) {
        super(interfaceC8156);
        this.value = str;
    }

    @Override // com.typesafe.config.impl.AbstractC3842
    public void render(StringBuilder sb, int i, boolean z, C8163 c8163) {
        if (hideEnvVariableValue(c8163)) {
            appendHiddenEnvVariableValue(sb);
        } else {
            c8163.getClass();
            sb.append(AbstractC3863.m8259(this.value));
        }
    }

    @Override // com.typesafe.config.impl.AbstractC3842
    public String transformToString() {
        return this.value;
    }

    @Override // p250.InterfaceC8162
    public ConfigValueType valueType() {
        return ConfigValueType.STRING;
    }

    public boolean wasQuoted() {
        return this instanceof Quoted;
    }

    @Override // p250.InterfaceC8162
    public String unwrapped() {
        return this.value;
    }
}
