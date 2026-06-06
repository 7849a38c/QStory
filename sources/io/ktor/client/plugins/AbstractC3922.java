package io.ktor.client.plugins;

import androidx.activity.compose.C0011;
import com.materialkolor.dynamiccolor.C3806;
import io.ktor.client.content.InterfaceC3868;
import io.ktor.util.C4208;
import kotlin.jvm.internal.AbstractC4395;
import kotlin.reflect.InterfaceC5086;
import kotlin.reflect.InterfaceC5092;
import kotlin.text.AbstractC5143;
import p059.C6853;
import p392.AbstractC9121;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: io.ktor.client.plugins.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3922 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C4208 f12132;

    static {
        InterfaceC5086 interfaceC5086M8922;
        InterfaceC5092 interfaceC5092Mo8927 = AbstractC4395.f12971.mo8927(InterfaceC3868.class);
        try {
            interfaceC5086M8922 = AbstractC4395.m8922(InterfaceC3868.class);
        } catch (Throwable unused) {
            interfaceC5086M8922 = null;
        }
        f12132 = new C4208("UploadProgressListenerAttributeKey", new C6853(interfaceC5092Mo8927, interfaceC5086M8922));
        AbstractC4395.f12971.mo8927(InterfaceC3868.class);
        try {
            AbstractC4395.m8922(InterfaceC3868.class);
        } catch (Throwable unused2) {
        }
        if (AbstractC5143.m10164("DownloadProgressListenerAttributeKey")) {
            C5880.m11230("Name can't be blank");
        } else {
            AbstractC9121.m14672("BodyProgress", new C0011(0), new C3806(1));
        }
    }
}
