package com.google.gson;

import com.google.gson.stream.JsonToken;
import java.io.IOException;
import p259.C8240;
import p259.C8241;

/* JADX INFO: renamed from: com.google.gson.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3243 extends AbstractC3250 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f10909;

    public /* synthetic */ C3243(int i) {
        this.f10909 = i;
    }

    public String toString() {
        switch (this.f10909) {
            case 2:
                return "AnonymousOrNonStaticLocalClassAdapter";
            default:
                return super.toString();
        }
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo7335(C8240 c8240, Object obj) throws IOException {
        switch (this.f10909) {
            case 0:
                Number number = (Number) obj;
                if (number != null) {
                    double dDoubleValue = number.doubleValue();
                    C3252.m7349(dDoubleValue);
                    c8240.m13758(dDoubleValue);
                } else {
                    c8240.m13760();
                }
                break;
            case 1:
                Number numberValueOf = (Number) obj;
                if (numberValueOf != null) {
                    float fFloatValue = numberValueOf.floatValue();
                    C3252.m7349(fFloatValue);
                    if (!(numberValueOf instanceof Float)) {
                        numberValueOf = Float.valueOf(fFloatValue);
                    }
                    c8240.m13749(numberValueOf);
                } else {
                    c8240.m13760();
                }
                break;
            default:
                c8240.m13760();
                break;
        }
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo7336(C8241 c8241) throws IOException {
        switch (this.f10909) {
            case 0:
                if (c8241.m13768() != JsonToken.NULL) {
                    return Double.valueOf(c8241.m13779());
                }
                c8241.m13773();
                return null;
            case 1:
                if (c8241.m13768() != JsonToken.NULL) {
                    return Float.valueOf((float) c8241.m13779());
                }
                c8241.m13773();
                return null;
            default:
                c8241.m13791();
                return null;
        }
    }
}
