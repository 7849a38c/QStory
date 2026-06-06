package p246;

import io.ktor.util.debug.plugins.PluginTraceElement$PluginEvent;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言楪兰哲苏子世.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8150 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final PluginTraceElement$PluginEvent f22486;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f22487;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f22488;

    public C8150(String str, String str2, PluginTraceElement$PluginEvent pluginTraceElement$PluginEvent) {
        str2.getClass();
        pluginTraceElement$PluginEvent.getClass();
        this.f22488 = str;
        this.f22487 = str2;
        this.f22486 = pluginTraceElement$PluginEvent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8150)) {
            return false;
        }
        C8150 c8150 = (C8150) obj;
        return this.f22488.equals(c8150.f22488) && AbstractC4394.m8917(this.f22487, c8150.f22487) && this.f22486 == c8150.f22486;
    }

    public final int hashCode() {
        return this.f22486.hashCode() + AbstractC6133.m11539(this.f22488.hashCode() * 31, 31, this.f22487);
    }

    public final String toString() {
        return "PluginTraceElement(pluginName=" + this.f22488 + ", handler=" + this.f22487 + ", event=" + this.f22486 + ')';
    }
}
