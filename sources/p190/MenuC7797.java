package p190;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.AbstractC2262;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class MenuC7797 implements Menu {

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
    public static final int[] f21246 = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
    public C7795 f21248;

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
    public boolean f21249;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public View f21250;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public Drawable f21251;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public CharSequence f21252;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public boolean f21254;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final ArrayList f21255;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public InterfaceC7792 f21262;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final boolean f21263;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public boolean f21264;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final ArrayList f21265;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final ArrayList f21266;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final ArrayList f21267;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Resources f21268;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public boolean f21269;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Context f21270;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public int f21253 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public boolean f21261 = false;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public boolean f21260 = false;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public boolean f21259 = false;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public boolean f21258 = false;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public final ArrayList f21257 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public final CopyOnWriteArrayList f21256 = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
    public boolean f21247 = false;

    public MenuC7797(Context context) {
        boolean zM4205;
        boolean z = false;
        this.f21270 = context;
        Resources resources = context.getResources();
        this.f21268 = resources;
        this.f21266 = new ArrayList();
        this.f21267 = new ArrayList();
        this.f21264 = true;
        this.f21265 = new ArrayList();
        this.f21255 = new ArrayList();
        this.f21254 = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            if (Build.VERSION.SDK_INT >= 28) {
                zM4205 = AbstractC2262.m4205(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zM4205 = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zM4205) {
                z = true;
            }
        }
        this.f21263 = z;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return m13115(0, 0, 0, this.f21268.getString(i));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.f21270.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            C7795 c7795M13115 = m13115(i, i2, i3, resolveInfo.loadLabel(packageManager));
            c7795M13115.setIcon(resolveInfo.loadIcon(packageManager));
            c7795M13115.f21242 = intent2;
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = c7795M13115;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        C7795 c7795M13115 = m13115(i, i2, i3, charSequence);
        SubMenuC7770 subMenuC7770 = new SubMenuC7770(this.f21270, this, c7795M13115);
        c7795M13115.f21225 = subMenuC7770;
        subMenuC7770.setHeaderTitle(c7795M13115.f21237);
        return subMenuC7770;
    }

    @Override // android.view.Menu
    public final void clear() {
        C7795 c7795 = this.f21248;
        if (c7795 != null) {
            mo13086(c7795);
        }
        this.f21266.clear();
        m13123(true);
    }

    public final void clearHeader() {
        this.f21251 = null;
        this.f21252 = null;
        this.f21250 = null;
        m13123(false);
    }

    @Override // android.view.Menu
    public final void close() {
        m13113(true);
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f21266;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C7795 c7795 = (C7795) arrayList.get(i2);
            if (c7795.f21245 == i) {
                return c7795;
            }
            if (c7795.hasSubMenu() && (menuItemFindItem = c7795.f21225.findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return (MenuItem) this.f21266.get(i);
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f21249) {
            return true;
        }
        ArrayList arrayList = this.f21266;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((C7795) arrayList.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return m13125(i, keyEvent) != null;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return m13121(findItem(i), null, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        C7795 c7795M13125 = m13125(i, keyEvent);
        boolean zM13121 = c7795M13125 != null ? m13121(c7795M13125, null, i2) : false;
        if ((i2 & 2) != 0) {
            m13113(true);
        }
        return zM13121;
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        ArrayList arrayList = this.f21266;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((C7795) arrayList.get(i3)).f21243 == i) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int size2 = arrayList.size() - i3;
            while (true) {
                int i4 = i2 + 1;
                if (i2 >= size2 || ((C7795) arrayList.get(i3)).f21243 != i) {
                    break;
                }
                if (i3 >= 0 && i3 < arrayList.size()) {
                    arrayList.remove(i3);
                }
                i2 = i4;
            }
            m13123(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        ArrayList arrayList = this.f21266;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((C7795) arrayList.get(i2)).f21245 == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i2);
        m13123(true);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        ArrayList arrayList = this.f21266;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C7795 c7795 = (C7795) arrayList.get(i2);
            if (c7795.f21243 == i) {
                c7795.f21224 = (c7795.f21224 & (-5)) | (z2 ? 4 : 0);
                c7795.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f21247 = z;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        ArrayList arrayList = this.f21266;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C7795 c7795 = (C7795) arrayList.get(i2);
            if (c7795.f21243 == i) {
                c7795.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        ArrayList arrayList = this.f21266;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            C7795 c7795 = (C7795) arrayList.get(i2);
            if (c7795.f21243 == i) {
                int i3 = c7795.f21224;
                int i4 = (i3 & (-9)) | (z ? 0 : 8);
                c7795.f21224 = i4;
                if (i3 != i4) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            m13123(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f21269 = z;
        m13123(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f21266.size();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public boolean mo13084(C7795 c7795) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f21256;
        boolean zMo614 = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        m13118();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC7785 interfaceC7785 = (InterfaceC7785) weakReference.get();
            if (interfaceC7785 != null) {
                zMo614 = interfaceC7785.mo614(c7795);
                if (zMo614) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        m13120();
        if (zMo614) {
            this.f21248 = c7795;
        }
        return zMo614;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public boolean mo13085(MenuC7797 menuC7797, MenuItem menuItem) {
        InterfaceC7792 interfaceC7792 = this.f21262;
        return interfaceC7792 != null && interfaceC7792.mo204(menuC7797, menuItem);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public boolean mo13086(C7795 c7795) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f21256;
        boolean zMo609 = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f21248 == c7795) {
            m13118();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                InterfaceC7785 interfaceC7785 = (InterfaceC7785) weakReference.get();
                if (interfaceC7785 != null) {
                    zMo609 = interfaceC7785.mo609(c7795);
                    if (zMo609) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            m13120();
            if (zMo609) {
                this.f21248 = null;
            }
        }
        return zMo609;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m13113(boolean z) {
        if (this.f21258) {
            return;
        }
        this.f21258 = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f21256;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC7785 interfaceC7785 = (InterfaceC7785) weakReference.get();
            if (interfaceC7785 == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC7785.mo612(this, z);
            }
        }
        this.f21258 = false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m13114(InterfaceC7785 interfaceC7785, Context context) {
        this.f21256.add(new WeakReference(interfaceC7785));
        interfaceC7785.mo610(context, this);
        this.f21254 = true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7795 m13115(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 < 0 || i5 >= 6) {
            C5880.m11230("order does not contain a valid category.");
            return null;
        }
        int i6 = (f21246[i5] << 16) | (65535 & i3);
        C7795 c7795 = new C7795(this, i, i2, i3, i6, charSequence, this.f21253);
        ArrayList arrayList = this.f21266;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i4 = 0;
                break;
            }
            if (((C7795) arrayList.get(size)).f21238 <= i6) {
                i4 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i4, c7795);
        m13123(true);
        return c7795;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final void m13116(Bundle bundle) {
        int size = this.f21266.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuC7770) item.getSubMenu()).m13116(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo13091(), sparseArray);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final void m13117(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo13091());
        int size = this.f21266.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuC7770) item.getSubMenu()).m13117(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final void m13118() {
        if (this.f21261) {
            return;
        }
        this.f21261 = true;
        this.f21260 = false;
        this.f21259 = false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final void m13119(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        if (view != null) {
            this.f21250 = view;
            this.f21252 = null;
            this.f21251 = null;
        } else {
            if (i > 0) {
                this.f21252 = this.f21268.getText(i);
            } else if (charSequence != null) {
                this.f21252 = charSequence;
            }
            if (i2 > 0) {
                this.f21251 = this.f21270.getDrawable(i2);
            } else if (drawable != null) {
                this.f21251 = drawable;
            }
            this.f21250 = null;
        }
        m13123(false);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final void m13120() {
        this.f21261 = false;
        if (this.f21260) {
            this.f21260 = false;
            m13123(this.f21259);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏 */
    public boolean mo13087() {
        return this.f21269;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰 */
    public boolean mo13088() {
        return this.f21247;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m13121(android.view.MenuItem r7, p190.InterfaceC7785 r8, int r9) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p190.MenuC7797.m13121(android.view.MenuItem, 飘花落叶言子楪苏兰世哲.飘花落叶言子楪兰苏哲世, int):boolean");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final void m13122(InterfaceC7785 interfaceC7785) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f21256;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC7785 interfaceC77852 = (InterfaceC7785) weakReference.get();
            if (interfaceC77852 == null || interfaceC77852 == interfaceC7785) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰 */
    public boolean mo13089() {
        return this.f21263;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final void m13123(boolean z) {
        if (this.f21261) {
            this.f21260 = true;
            if (z) {
                this.f21259 = true;
                return;
            }
            return;
        }
        if (z) {
            this.f21264 = true;
            this.f21254 = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f21256;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        m13118();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC7785 interfaceC7785 = (InterfaceC7785) weakReference.get();
            if (interfaceC7785 == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC7785.mo613();
            }
        }
        m13120();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m13124(List list, int i, KeyEvent keyEvent) {
        boolean zMo13087 = mo13087();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            ArrayList arrayList = this.f21266;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                C7795 c7795 = (C7795) arrayList.get(i2);
                if (c7795.hasSubMenu()) {
                    c7795.f21225.m13124(list, i, keyEvent);
                }
                char c = zMo13087 ? c7795.f21230 : c7795.f21239;
                if ((modifiers & 69647) == ((zMo13087 ? c7795.f21229 : c7795.f21240) & 69647) && c != 0) {
                    char[] cArr = keyData.meta;
                    if ((c == cArr[0] || c == cArr[2] || (zMo13087 && c == '\b' && i == 67)) && c7795.isEnabled()) {
                        list.add(c7795);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final C7795 m13125(int i, KeyEvent keyEvent) {
        ArrayList arrayList = this.f21257;
        arrayList.clear();
        m13124(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (C7795) arrayList.get(0);
        }
        boolean zMo13087 = mo13087();
        for (int i2 = 0; i2 < size; i2++) {
            C7795 c7795 = (C7795) arrayList.get(i2);
            char c = zMo13087 ? c7795.f21230 : c7795.f21239;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (zMo13087 && c == '\b' && i == 67))) {
                return c7795;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final ArrayList m13126() {
        boolean z = this.f21264;
        ArrayList arrayList = this.f21267;
        if (!z) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f21266;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            C7795 c7795 = (C7795) arrayList2.get(i);
            if (c7795.isVisible()) {
                arrayList.add(c7795);
            }
        }
        this.f21264 = false;
        this.f21254 = true;
        return arrayList;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final void m13127() {
        ArrayList arrayListM13126 = m13126();
        if (this.f21254) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f21256;
            boolean zMo608 = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                InterfaceC7785 interfaceC7785 = (InterfaceC7785) weakReference.get();
                if (interfaceC7785 == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zMo608 |= interfaceC7785.mo608();
                }
            }
            ArrayList arrayList = this.f21265;
            ArrayList arrayList2 = this.f21255;
            if (zMo608) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListM13126.size();
                for (int i = 0; i < size; i++) {
                    C7795 c7795 = (C7795) arrayListM13126.get(i);
                    if ((c7795.f21224 & 32) == 32) {
                        arrayList.add(c7795);
                    } else {
                        arrayList2.add(c7795);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(m13126());
            }
            this.f21254 = false;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public String mo13091() {
        return "android:menu:actionviewstates";
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m13115(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return m13115(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return m13115(i, i2, i3, this.f21268.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.f21268.getString(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public MenuC7797 mo13090() {
        return this;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.f21268.getString(i4));
    }
}
