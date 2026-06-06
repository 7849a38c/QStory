package p343;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import p217.AbstractC7964;
import p385.C9089;
import top.suzhelan.sticker.sdk.widget.CustomRecycleView;

/* JADX INFO: renamed from: 飘花落叶言苏哲世楪子兰.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8822 implements TextWatcher {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* synthetic */ RecyclerView f24817;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ AbstractC7964 f24818;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ String f24819;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ ProgressBar f24820;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f24821;

    public /* synthetic */ C8822(AbstractC7964 abstractC7964, String str, RecyclerView recyclerView, ProgressBar progressBar, int i) {
        this.f24821 = i;
        this.f24818 = abstractC7964;
        this.f24819 = str;
        this.f24817 = recyclerView;
        this.f24820 = progressBar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i = this.f24821;
        editable.getClass();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = this.f24821;
        charSequence.getClass();
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = this.f24821;
        ProgressBar progressBar = this.f24820;
        RecyclerView recyclerView = this.f24817;
        String str = this.f24819;
        AbstractC7964 abstractC7964 = this.f24818;
        charSequence.getClass();
        switch (i4) {
            case 0:
                C8821 c8821 = (C8821) abstractC7964;
                c8821.f24814 = charSequence.toString();
                c8821.m14469(str, (CustomRecycleView) recyclerView, progressBar);
                break;
            default:
                C9089 c9089 = (C9089) abstractC7964;
                c9089.f25396 = charSequence.toString();
                c9089.m14597(str, (top.suzhelan.plugin.sdk.online.widget.CustomRecycleView) recyclerView, progressBar);
                break;
        }
    }
}
