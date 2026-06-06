package androidx.window.layout;

import android.content.Context;
import com.alibaba.fastjson2.AbstractC2904;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.AbstractC5394;
import kotlinx.coroutines.C5452;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C5303;
import kotlinx.coroutines.flow.InterfaceC5318;
import kotlinx.coroutines.flow.internal.InterfaceC5229;
import kotlinx.coroutines.internal.AbstractC5364;
import lin.xposed.hook.javaplugin.C5553;
import p075.C6954;
import p093.C7197;
import p095.C7203;
import p135.InterfaceC7511;

/* JADX INFO: renamed from: androidx.window.layout.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2600 implements InterfaceC2596 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC7511 f7784;

    public C2600(C2593 c2593, InterfaceC7511 interfaceC7511, C6954 c6954) {
        this.f7784 = interfaceC7511;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC5318 m5069(Context context) {
        context.getClass();
        WindowInfoTrackerImpl$windowLayoutInfo$1 windowInfoTrackerImpl$windowLayoutInfo$1 = new WindowInfoTrackerImpl$windowLayoutInfo$1(this, context, null);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        C5303 c5303 = new C5303(windowInfoTrackerImpl$windowLayoutInfo$1, emptyCoroutineContext, -2, BufferOverflow.SUSPEND);
        C7203 c7203 = AbstractC5394.f15030;
        C7197 c7197 = AbstractC5364.f14960;
        c7197.getClass();
        if (AbstractC2904.m6257(c7197, C5452.f15105) == null) {
            return c7197.equals(emptyCoroutineContext) ? c5303 : InterfaceC5229.m10303(c5303, c7197, 0, null, 6);
        }
        C5553.m10814(c7197, "Flow context cannot contain job in it. Had ");
        return null;
    }
}
