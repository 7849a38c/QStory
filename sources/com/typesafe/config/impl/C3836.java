package com.typesafe.config.impl;

import p250.InterfaceC8156;

/* JADX INFO: renamed from: com.typesafe.config.impl.飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C3836 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC8156 f12046;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f12047;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final TokenType f12048;

    public C3836(TokenType tokenType, InterfaceC8156 interfaceC8156, String str, String str2) {
        this.f12048 = tokenType;
        this.f12046 = interfaceC8156;
        this.f12047 = str2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static C3836 m8217(TokenType tokenType, String str, String str2) {
        return new C3836(tokenType, null, str2, str);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3836)) {
            return false;
        }
        C3836 c3836 = (C3836) obj;
        return mo8210(c3836) && this.f12048 == c3836.f12048;
    }

    public int hashCode() {
        return this.f12048.hashCode();
    }

    public String toString() {
        String str = this.f12047;
        return str != null ? str : this.f12048.name();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public boolean mo8210(C3836 c3836) {
        return true;
    }
}
