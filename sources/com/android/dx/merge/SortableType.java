package com.android.dx.merge;

import androidx.activity.AbstractC0053;
import com.android.dex.DexException;
import java.util.Comparator;
import p292.C8545;
import p292.C8553;
import p292.C8563;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
final class SortableType {
    public static final Comparator<SortableType> NULLS_LAST_ORDER = new Comparator<SortableType>() { // from class: com.android.dx.merge.SortableType.1
        @Override // java.util.Comparator
        public int compare(SortableType sortableType, SortableType sortableType2) {
            int typeIndex;
            int typeIndex2;
            if (sortableType == sortableType2) {
                return 0;
            }
            if (sortableType2 == null) {
                return -1;
            }
            if (sortableType == null) {
                return 1;
            }
            if (sortableType.depth != sortableType2.depth) {
                typeIndex = sortableType.depth;
                typeIndex2 = sortableType2.depth;
            } else {
                typeIndex = sortableType.getTypeIndex();
                typeIndex2 = sortableType2.getTypeIndex();
            }
            return typeIndex - typeIndex2;
        }
    };
    private final C8545 classDef;
    private int depth = -1;
    private final C8563 dex;
    private final IndexMap indexMap;

    public SortableType(C8563 c8563, IndexMap indexMap, C8545 c8545) {
        this.dex = c8563;
        this.indexMap = indexMap;
        this.classDef = c8545;
    }

    public C8545 getClassDef() {
        return this.classDef;
    }

    public C8563 getDex() {
        return this.dex;
    }

    public IndexMap getIndexMap() {
        return this.indexMap;
    }

    public int getTypeIndex() {
        return this.classDef.f23801;
    }

    public boolean isDepthAssigned() {
        return this.depth != -1;
    }

    public boolean tryAssignDepth(SortableType[] sortableTypeArr) {
        int iMax;
        C8553 c8553M14101;
        C8545 c8545 = this.classDef;
        int i = c8545.f23799;
        if (i == -1) {
            iMax = 0;
        } else {
            if (i == c8545.f23801) {
                throw new DexException(AbstractC0053.m147(new StringBuilder("Class with type index "), " extends itself", this.classDef.f23801));
            }
            SortableType sortableType = sortableTypeArr[i];
            if (sortableType != null) {
                iMax = sortableType.depth;
                if (iMax != -1) {
                }
                return false;
            }
            iMax = 1;
        }
        C8563 c8563 = c8545.f23803;
        int i2 = c8545.f23798;
        if (i2 == 0) {
            c8563.getClass();
            c8553M14101 = C8553.f23855;
        } else {
            c8553M14101 = c8563.m14112(i2).m14101();
        }
        for (short s : c8553M14101.f23856) {
            SortableType sortableType2 = sortableTypeArr[s];
            if (sortableType2 == null) {
                iMax = Math.max(iMax, 1);
            } else {
                int i3 = sortableType2.depth;
                if (i3 == -1) {
                    return false;
                }
                iMax = Math.max(iMax, i3);
            }
        }
        this.depth = iMax + 1;
        return true;
    }
}
