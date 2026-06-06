package bsh.classpath;

import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import lin.xposed.hook.loader.config.AbstractC5554;
import p026.AbstractC6289;
import p026.AbstractC6292;

/* JADX INFO: renamed from: bsh.classpath.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2604 implements Consumer {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f7795;

    public /* synthetic */ C2604(int i) {
        this.f7795 = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f7795) {
            case 0:
                ((C2609) obj).m5108(false);
                break;
            case 1:
                AbstractC6292 abstractC6292 = (AbstractC6292) obj;
                if (AbstractC6289.class.isAssignableFrom(abstractC6292.getClass())) {
                    AbstractC6289 abstractC6289 = (AbstractC6289) abstractC6292;
                    if (abstractC6289.isLoadedByDefault() && !AbstractC5554.m10834(abstractC6289.getItemPath()).getBypassDefaultLoad().booleanValue()) {
                        abstractC6289.f17374 = Boolean.TRUE;
                        break;
                    } else {
                        String itemPath = abstractC6289.getItemPath();
                        if (AbstractC5554.f15321.containsKey(itemPath)) {
                            Boolean boolIsEnabled = AbstractC5554.m10834(itemPath).isEnabled();
                            boolIsEnabled.getClass();
                            abstractC6289.f17374 = boolIsEnabled;
                            break;
                        }
                    }
                }
                break;
            default:
                ((ConcurrentMap) obj).clear();
                break;
        }
    }
}
