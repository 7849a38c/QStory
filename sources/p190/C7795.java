package p190;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bumptech.glide.AbstractC3054;
import java.util.ArrayList;
import p163.InterfaceMenuItemC7656;
import top.suzhelan.qstory.hook.item.C5880;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7795 implements InterfaceMenuItemC7656 {

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public MenuItem.OnActionExpandListener f21218;

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
    public View f21219;

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public ActionProviderVisibilityListenerC7787 f21220;

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
    public int f21223;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public SubMenuC7770 f21225;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public final MenuC7797 f21226;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public Drawable f21228;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public char f21230;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public CharSequence f21234;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public CharSequence f21235;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public MenuItem.OnMenuItemClickListener f21236;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public CharSequence f21237;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final int f21238;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public char f21239;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public CharSequence f21241;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public Intent f21242;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final int f21243;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final int f21244;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final int f21245;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public int f21240 = 4096;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public int f21229 = 4096;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public int f21227 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public ColorStateList f21233 = null;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public PorterDuff.Mode f21232 = null;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public boolean f21231 = false;

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
    public boolean f21222 = false;

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
    public boolean f21221 = false;

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
    public int f21224 = 16;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public boolean f21217 = false;

    public C7795(MenuC7797 menuC7797, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.f21226 = menuC7797;
        this.f21245 = i2;
        this.f21243 = i;
        this.f21244 = i3;
        this.f21238 = i4;
        this.f21237 = charSequence;
        this.f21223 = i5;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static void m13109(int i, int i2, String str, StringBuilder sb) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f21223 & 8) == 0) {
            return false;
        }
        if (this.f21219 == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f21218;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f21226.mo13086(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!m13111()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f21218;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f21226.mo13084(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f21219;
        if (view != null) {
            return view;
        }
        ActionProviderVisibilityListenerC7787 actionProviderVisibilityListenerC7787 = this.f21220;
        if (actionProviderVisibilityListenerC7787 == null) {
            return null;
        }
        View viewOnCreateActionView = actionProviderVisibilityListenerC7787.f21199.onCreateActionView(this);
        this.f21219 = viewOnCreateActionView;
        return viewOnCreateActionView;
    }

    @Override // p163.InterfaceMenuItemC7656, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f21229;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f21230;
    }

    @Override // p163.InterfaceMenuItemC7656, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f21235;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f21243;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f21228;
        if (drawable != null) {
            return m13112(drawable);
        }
        int i = this.f21227;
        if (i == 0) {
            return null;
        }
        Drawable drawableM6607 = AbstractC3054.m6607(this.f21226.f21270, i);
        this.f21227 = 0;
        this.f21228 = drawableM6607;
        return m13112(drawableM6607);
    }

    @Override // p163.InterfaceMenuItemC7656, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f21233;
    }

    @Override // p163.InterfaceMenuItemC7656, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f21232;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f21242;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f21245;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p163.InterfaceMenuItemC7656, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f21240;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f21239;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f21244;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f21225;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f21237;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f21241;
        return charSequence != null ? charSequence : this.f21237;
    }

    @Override // p163.InterfaceMenuItemC7656, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f21234;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f21225 != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f21217;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f21224 & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f21224 & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f21224 & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        ActionProviderVisibilityListenerC7787 actionProviderVisibilityListenerC7787 = this.f21220;
        return (actionProviderVisibilityListenerC7787 == null || !actionProviderVisibilityListenerC7787.f21199.overridesItemVisibility()) ? (this.f21224 & 8) == 0 : (this.f21224 & 8) == 0 && this.f21220.f21199.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i) {
        int i2;
        MenuC7797 menuC7797 = this.f21226;
        Context context = menuC7797.f21270;
        View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) new LinearLayout(context), false);
        this.f21219 = viewInflate;
        this.f21220 = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i2 = this.f21245) > 0) {
            viewInflate.setId(i2);
        }
        menuC7797.f21254 = true;
        menuC7797.m13123(true);
        return this;
    }

    @Override // p163.InterfaceMenuItemC7656, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.f21230 == c && this.f21229 == i) {
            return this;
        }
        this.f21230 = Character.toLowerCase(c);
        this.f21229 = KeyEvent.normalizeMetaState(i);
        this.f21226.m13123(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        int i = this.f21224;
        int i2 = (z ? 1 : 0) | (i & (-2));
        this.f21224 = i2;
        if (i != i2) {
            this.f21226.m13123(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        int i = this.f21224;
        int i2 = i & 4;
        MenuC7797 menuC7797 = this.f21226;
        if (i2 == 0) {
            int i3 = (i & (-3)) | (z ? 2 : 0);
            this.f21224 = i3;
            if (i != i3) {
                menuC7797.m13123(false);
            }
            return this;
        }
        ArrayList arrayList = menuC7797.f21266;
        int size = arrayList.size();
        menuC7797.m13118();
        for (int i4 = 0; i4 < size; i4++) {
            C7795 c7795 = (C7795) arrayList.get(i4);
            if (c7795.f21243 == this.f21243 && (c7795.f21224 & 4) != 0 && c7795.isCheckable()) {
                boolean z2 = c7795 == this;
                int i5 = c7795.f21224;
                int i6 = (z2 ? 2 : 0) | (i5 & (-3));
                c7795.f21224 = i6;
                if (i5 != i6) {
                    c7795.f21226.m13123(false);
                }
            }
        }
        menuC7797.m13120();
        return this;
    }

    @Override // p163.InterfaceMenuItemC7656, android.view.MenuItem
    public final InterfaceMenuItemC7656 setContentDescription(CharSequence charSequence) {
        this.f21235 = charSequence;
        this.f21226.m13123(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        int i = this.f21224;
        if (z) {
            this.f21224 = i | 16;
        } else {
            this.f21224 = i & (-17);
        }
        this.f21226.m13123(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.f21228 = null;
        this.f21227 = i;
        this.f21221 = true;
        this.f21226.m13123(false);
        return this;
    }

    @Override // p163.InterfaceMenuItemC7656, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f21233 = colorStateList;
        this.f21231 = true;
        this.f21221 = true;
        this.f21226.m13123(false);
        return this;
    }

    @Override // p163.InterfaceMenuItemC7656, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f21232 = mode;
        this.f21222 = true;
        this.f21221 = true;
        this.f21226.m13123(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f21242 = intent;
        return this;
    }

    @Override // p163.InterfaceMenuItemC7656, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i) {
        if (this.f21239 == c && this.f21240 == i) {
            return this;
        }
        this.f21239 = c;
        this.f21240 = KeyEvent.normalizeMetaState(i);
        this.f21226.m13123(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f21218 = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f21236 = onMenuItemClickListener;
        return this;
    }

    @Override // p163.InterfaceMenuItemC7656, android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f21239 = c;
        this.f21240 = KeyEvent.normalizeMetaState(i);
        this.f21230 = Character.toLowerCase(c2);
        this.f21229 = KeyEvent.normalizeMetaState(i2);
        this.f21226.m13123(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            C5880.m11230("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
            return;
        }
        this.f21223 = i;
        MenuC7797 menuC7797 = this.f21226;
        menuC7797.f21254 = true;
        menuC7797.m13123(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f21237 = charSequence;
        this.f21226.m13123(false);
        SubMenuC7770 subMenuC7770 = this.f21225;
        if (subMenuC7770 != null) {
            subMenuC7770.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f21241 = charSequence;
        this.f21226.m13123(false);
        return this;
    }

    @Override // p163.InterfaceMenuItemC7656, android.view.MenuItem
    public final InterfaceMenuItemC7656 setTooltipText(CharSequence charSequence) {
        this.f21234 = charSequence;
        this.f21226.m13123(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        int i = this.f21224;
        int i2 = (z ? 0 : 8) | (i & (-9));
        this.f21224 = i2;
        if (i != i2) {
            MenuC7797 menuC7797 = this.f21226;
            menuC7797.f21264 = true;
            menuC7797.m13123(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f21237;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m13110(boolean z) {
        int i = this.f21224;
        if (z) {
            this.f21224 = i | 32;
        } else {
            this.f21224 = i & (-33);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final boolean m13111() {
        ActionProviderVisibilityListenerC7787 actionProviderVisibilityListenerC7787;
        if ((this.f21223 & 8) != 0) {
            if (this.f21219 == null && (actionProviderVisibilityListenerC7787 = this.f21220) != null) {
                this.f21219 = actionProviderVisibilityListenerC7787.f21199.onCreateActionView(this);
            }
            if (this.f21219 != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Drawable m13112(Drawable drawable) {
        if (drawable != null && this.f21221 && (this.f21231 || this.f21222)) {
            drawable = drawable.mutate();
            if (this.f21231) {
                drawable.setTintList(this.f21233);
            }
            if (this.f21222) {
                drawable.setTintMode(this.f21232);
            }
            this.f21221 = false;
        }
        return drawable;
    }

    @Override // p163.InterfaceMenuItemC7656
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final ActionProviderVisibilityListenerC7787 mo12881() {
        return this.f21220;
    }

    @Override // p163.InterfaceMenuItemC7656
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final InterfaceMenuItemC7656 mo12882(ActionProviderVisibilityListenerC7787 actionProviderVisibilityListenerC7787) {
        this.f21219 = null;
        this.f21220 = actionProviderVisibilityListenerC7787;
        this.f21226.m13123(true);
        ActionProviderVisibilityListenerC7787 actionProviderVisibilityListenerC77872 = this.f21220;
        if (actionProviderVisibilityListenerC77872 != null) {
            actionProviderVisibilityListenerC77872.f21200 = new C5851(this, 22);
            actionProviderVisibilityListenerC77872.f21199.setVisibilityListener(actionProviderVisibilityListenerC77872);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f21227 = 0;
        this.f21228 = drawable;
        this.f21221 = true;
        this.f21226.m13123(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        setTitle(this.f21226.f21270.getString(i));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        if (this.f21239 == c) {
            return this;
        }
        this.f21239 = c;
        this.f21226.m13123(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2) {
        this.f21239 = c;
        this.f21230 = Character.toLowerCase(c2);
        this.f21226.m13123(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        if (this.f21230 == c) {
            return this;
        }
        this.f21230 = Character.toLowerCase(c);
        this.f21226.m13123(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i;
        this.f21219 = view;
        this.f21220 = null;
        if (view != null && view.getId() == -1 && (i = this.f21245) > 0) {
            view.setId(i);
        }
        MenuC7797 menuC7797 = this.f21226;
        menuC7797.f21254 = true;
        menuC7797.m13123(true);
        return this;
    }
}
