package p192;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import p190.MenuC7773;

/* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7801 extends ActionMode {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final AbstractC7805 f21277;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Context f21278;

    public C7801(Context context, AbstractC7805 abstractC7805) {
        this.f21278 = context;
        this.f21277 = abstractC7805;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f21277.mo410();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f21277.mo409();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new MenuC7773(this.f21278, this.f21277.mo408());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f21277.mo407();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f21277.mo406();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f21277.f21292;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f21277.mo405();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f21277.f21291;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f21277.mo415();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f21277.mo414();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f21277.mo418(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f21277.mo417(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f21277.f21292 = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f21277.mo412(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z) {
        this.f21277.mo413(z);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i) {
        this.f21277.mo416(i);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i) {
        this.f21277.mo411(i);
    }
}
