package androidx.appcompat.app;

import androidx.activity.ComponentActivity;
import p172.InterfaceC7726;

/* JADX INFO: renamed from: androidx.appcompat.app.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C0097 implements InterfaceC7726 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ AppCompatActivity f278;

    public C0097(AppCompatActivity appCompatActivity) {
        this.f278 = appCompatActivity;
    }

    @Override // p172.InterfaceC7726
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo165(ComponentActivity componentActivity) {
        AppCompatActivity appCompatActivity = this.f278;
        AbstractC0094 delegate = appCompatActivity.getDelegate();
        delegate.mo229();
        appCompatActivity.getSavedStateRegistry().m12735("androidx:appcompat");
        delegate.mo227();
    }
}
