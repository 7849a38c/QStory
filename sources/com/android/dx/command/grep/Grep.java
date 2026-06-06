package com.android.dx.command.grep;

import com.android.dx.io.CodeReader;
import com.android.dx.io.instructions.DecodedInstruction;
import com.bumptech.glide.AbstractC3065;
import com.google.protobuf.C3348;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Pattern;
import p007.AbstractC6133;
import p292.C8545;
import p292.C8546;
import p292.C8547;
import p292.C8554;
import p292.C8556;
import p292.C8563;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class Grep {
    private final CodeReader codeReader;
    private int count;
    private C8545 currentClass;
    private C8547 currentMethod;
    private final C8563 dex;
    private final PrintWriter out;
    private final Set<Integer> stringIds;

    public Grep(C8563 c8563, Pattern pattern, PrintWriter printWriter) {
        CodeReader codeReader = new CodeReader();
        this.codeReader = codeReader;
        this.count = 0;
        this.dex = c8563;
        this.out = printWriter;
        this.stringIds = getStringIds(c8563, pattern);
        codeReader.setStringVisitor(new CodeReader.Visitor() { // from class: com.android.dx.command.grep.Grep.1
            @Override // com.android.dx.io.CodeReader.Visitor
            public void visit(DecodedInstruction[] decodedInstructionArr, DecodedInstruction decodedInstruction) {
                Grep.this.encounterString(decodedInstruction.getIndex());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void encounterString(int i) {
        if (this.stringIds.contains(Integer.valueOf(i))) {
            this.out.println(location() + " " + ((String) this.dex.f23894.get(i)));
            this.count = this.count + 1;
        }
    }

    private Set<Integer> getStringIds(C8563 c8563, Pattern pattern) {
        HashSet hashSet = new HashSet();
        Iterator it = c8563.f23894.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (pattern.matcher((String) it.next()).find()) {
                hashSet.add(Integer.valueOf(i));
            }
            i++;
        }
        return hashSet;
    }

    private String location() {
        String str = (String) this.dex.f23892.get(this.currentClass.f23801);
        C8547 c8547 = this.currentMethod;
        if (c8547 == null) {
            return str;
        }
        C8556 c8556 = (C8556) this.dex.f23900.get(c8547.f23814);
        StringBuilder sbM11553 = AbstractC6133.m11553(str, ".");
        sbM11553.append((String) this.dex.f23894.get(c8556.f23863));
        return sbM11553.toString();
    }

    private void readArray(C8554 c8554) {
        c8554.m14096(28);
        c8554.f23860 = -1;
        int iM6852 = AbstractC3065.m6852(c8554.f23861);
        for (int i = 0; i < iM6852; i++) {
            int iM14095 = c8554.m14095();
            if (iM14095 == 23) {
                encounterString(c8554.m14091());
            } else if (iM14095 == 28) {
                readArray(c8554);
            }
        }
    }

    public int grep() {
        C8563 c8563 = this.dex;
        c8563.getClass();
        Iterator it = !c8563.f23896.f23846.m14090() ? Collections.EMPTY_SET.iterator() : new C3348(c8563);
        while (it.hasNext()) {
            C8545 c8545 = (C8545) it.next();
            this.currentClass = c8545;
            this.currentMethod = null;
            if (c8545.f23806 != 0) {
                C8546 c8546M14111 = this.dex.m14111(c8545);
                int i = c8545.f23807;
                if (i != 0) {
                    readArray(new C8554(this.dex.m14112(i)));
                }
                C8547[] c8547Arr = c8546M14111.f23809;
                int length = c8547Arr.length;
                C8547[] c8547Arr2 = c8546M14111.f23808;
                int length2 = length + c8547Arr2.length;
                C8547[] c8547Arr3 = new C8547[length2];
                System.arraycopy(c8547Arr, 0, c8547Arr3, 0, c8547Arr.length);
                System.arraycopy(c8547Arr2, 0, c8547Arr3, c8547Arr.length, c8547Arr2.length);
                for (int i2 = 0; i2 < length2; i2++) {
                    C8547 c8547 = c8547Arr3[i2];
                    this.currentMethod = c8547;
                    if (c8547.f23812 != 0) {
                        this.codeReader.visitAll(this.dex.m14110(c8547).f23902);
                    }
                }
            }
        }
        this.currentClass = null;
        this.currentMethod = null;
        return this.count;
    }
}
