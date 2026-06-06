package p136;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.RunnableC0099;
import androidx.compose.ui.platform.ViewOnAttachStateChangeListenerC1841;
import androidx.core.util.InterfaceC2188;
import androidx.window.layout.C2597;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.EmptyList;
import p135.InterfaceC7511;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: 飘花落叶言子兰哲楪苏世.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7521 implements InterfaceC7511 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final ReentrantLock f20400 = new ReentrantLock();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static volatile C7521 f20401;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final CopyOnWriteArrayList f20402 = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC7517 f20403;

    public C7521(C7523 c7523) {
        this.f20403 = c7523;
        if (c7523 != null) {
            c7523.m12721(new C5851(this, 12));
        }
    }

    @Override // p135.InterfaceC7511
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo5061(Context context, Executor executor, InterfaceC2188 interfaceC2188) {
        Object next;
        WindowManager.LayoutParams attributes;
        context.getClass();
        iBinder = null;
        IBinder iBinder = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            interfaceC2188.accept(new C2597(EmptyList.INSTANCE));
            return;
        }
        ReentrantLock reentrantLock = f20400;
        reentrantLock.lock();
        try {
            InterfaceC7517 interfaceC7517 = this.f20403;
            if (interfaceC7517 == null) {
                interfaceC2188.accept(new C2597(EmptyList.INSTANCE));
                return;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = this.f20402;
            boolean z = false;
            if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((C7520) it.next()).f20399.equals(activity)) {
                        z = true;
                        break;
                    }
                }
            }
            C7520 c7520 = new C7520(activity, executor, interfaceC2188);
            copyOnWriteArrayList.add(c7520);
            if (z) {
                Iterator it2 = copyOnWriteArrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it2.next();
                        if (activity.equals(((C7520) next).f20399)) {
                            break;
                        }
                    }
                }
                C7520 c75202 = (C7520) next;
                C2597 c2597 = c75202 != null ? c75202.f20396 : null;
                if (c2597 != null) {
                    c7520.f20396 = c2597;
                    c7520.f20398.execute(new RunnableC0099(c7520, 19, c2597));
                }
            } else {
                C7523 c7523 = (C7523) interfaceC7517;
                Window window = activity.getWindow();
                if (window != null && (attributes = window.getAttributes()) != null) {
                    iBinder = attributes.token;
                }
                if (iBinder != null) {
                    c7523.m12722(iBinder, activity);
                } else {
                    activity.getWindow().getDecorView().addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1841(c7523, activity));
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p135.InterfaceC7511
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo5062(InterfaceC2188 interfaceC2188) {
        interfaceC2188.getClass();
        synchronized (f20400) {
            try {
                if (this.f20403 == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = this.f20402.iterator();
                it.getClass();
                while (it.hasNext()) {
                    C7520 c7520 = (C7520) it.next();
                    if (c7520.f20397 == interfaceC2188) {
                        arrayList.add(c7520);
                    }
                }
                this.f20402.removeAll(arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Activity activity = ((C7520) it2.next()).f20399;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.f20402;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it3 = copyOnWriteArrayList.iterator();
                        while (it3.hasNext()) {
                            if (((C7520) it3.next()).f20399.equals(activity)) {
                                break;
                            }
                        }
                    }
                    InterfaceC7517 interfaceC7517 = this.f20403;
                    if (interfaceC7517 != null) {
                        ((C7523) interfaceC7517).m12723(activity);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
