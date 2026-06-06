package bsh;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
class BSHWhenEntry extends SimpleNode {
    boolean isElse;
    int numConditions;

    public BSHWhenEntry(int i) {
        super(i);
    }

    @Override // bsh.SimpleNode, bsh.InterfaceC2618
    public Object eval(CallStack callStack, Interpreter interpreter) {
        return evalResult(callStack, interpreter);
    }

    public Object evalResult(CallStack callStack, Interpreter interpreter) {
        return jjtGetChild(this.numConditions).eval(callStack, interpreter);
    }

    @Override // bsh.SimpleNode
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(": ");
        sb.append(this.isElse ? "else" : "case");
        return sb.toString();
    }
}
