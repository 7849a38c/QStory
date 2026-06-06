package p172;

import androidx.activity.ComponentActivity;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7727 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public volatile ComponentActivity f20993;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final CopyOnWriteArraySet f20994 = new CopyOnWriteArraySet();

    public final void addOnContextAvailableListener(InterfaceC7726 interfaceC7726) {
        interfaceC7726.getClass();
        ComponentActivity componentActivity = this.f20993;
        if (componentActivity != null) {
            interfaceC7726.mo165(componentActivity);
        }
        this.f20994.add(interfaceC7726);
    }

    public final void removeOnContextAvailableListener(InterfaceC7726 interfaceC7726) {
        interfaceC7726.getClass();
        this.f20994.remove(interfaceC7726);
    }
}
