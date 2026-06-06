package p213;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.compose.ui.platform.actionmodecallback.MenuItemOption;
import com.bumptech.glide.load.engine.C3004;
import p052.InterfaceC6539;
import p112.C7324;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子苏楪哲世兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7948 extends ActionMode.Callback2 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C3004 f22020;

    public C7948(C3004 c3004) {
        this.f22020 = c3004;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        C3004 c3004 = this.f22020;
        c3004.getClass();
        menuItem.getClass();
        int itemId = menuItem.getItemId();
        if (itemId == MenuItemOption.Copy.getId()) {
            InterfaceC6539 interfaceC6539 = (InterfaceC6539) c3004.f9536;
            if (interfaceC6539 != null) {
                interfaceC6539.invoke();
            }
        } else if (itemId == MenuItemOption.Paste.getId()) {
            InterfaceC6539 interfaceC65392 = (InterfaceC6539) c3004.f9532;
            if (interfaceC65392 != null) {
                interfaceC65392.invoke();
            }
        } else if (itemId == MenuItemOption.Cut.getId()) {
            InterfaceC6539 interfaceC65393 = (InterfaceC6539) c3004.f9531;
            if (interfaceC65393 != null) {
                interfaceC65393.invoke();
            }
        } else if (itemId == MenuItemOption.SelectAll.getId()) {
            InterfaceC6539 interfaceC65394 = (InterfaceC6539) c3004.f9533;
            if (interfaceC65394 != null) {
                interfaceC65394.invoke();
            }
        } else {
            if (itemId != MenuItemOption.Autofill.getId()) {
                return false;
            }
            InterfaceC6539 interfaceC65395 = (InterfaceC6539) c3004.f9534;
            if (interfaceC65395 != null) {
                interfaceC65395.invoke();
            }
        }
        if (actionMode == null) {
            return true;
        }
        actionMode.finish();
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        C3004 c3004 = this.f22020;
        c3004.getClass();
        if (menu == null) {
            C5880.m11230("onCreateActionMode requires a non-null menu");
            return false;
        }
        if (actionMode == null) {
            C5880.m11230("onCreateActionMode requires a non-null mode");
            return false;
        }
        if (((InterfaceC6539) c3004.f9536) != null) {
            C3004.m6430(menu, MenuItemOption.Copy);
        }
        if (((InterfaceC6539) c3004.f9532) != null) {
            C3004.m6430(menu, MenuItemOption.Paste);
        }
        if (((InterfaceC6539) c3004.f9531) != null) {
            C3004.m6430(menu, MenuItemOption.Cut);
        }
        if (((InterfaceC6539) c3004.f9533) != null) {
            C3004.m6430(menu, MenuItemOption.SelectAll);
        }
        if (((InterfaceC6539) c3004.f9534) == null) {
            return true;
        }
        C3004.m6430(menu, MenuItemOption.Autofill);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        ((InterfaceC6539) this.f22020.f9537).invoke();
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        C7324 c7324 = (C7324) this.f22020.f9535;
        if (rect != null) {
            rect.set((int) c7324.f19544, (int) c7324.f19543, (int) c7324.f19542, (int) c7324.f19541);
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        C3004 c3004 = this.f22020;
        c3004.getClass();
        if (actionMode == null || menu == null) {
            return false;
        }
        C3004.m6429(menu, MenuItemOption.Copy, (InterfaceC6539) c3004.f9536);
        C3004.m6429(menu, MenuItemOption.Paste, (InterfaceC6539) c3004.f9532);
        C3004.m6429(menu, MenuItemOption.Cut, (InterfaceC6539) c3004.f9531);
        C3004.m6429(menu, MenuItemOption.SelectAll, (InterfaceC6539) c3004.f9533);
        C3004.m6429(menu, MenuItemOption.Autofill, (InterfaceC6539) c3004.f9534);
        return true;
    }
}
