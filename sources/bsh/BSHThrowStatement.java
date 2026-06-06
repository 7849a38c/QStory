package bsh;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
class BSHThrowStatement extends SimpleNode {
    public BSHThrowStatement(int i) {
        super(i);
    }

    @Override // bsh.SimpleNode, bsh.InterfaceC2618
    public Object eval(CallStack callStack, Interpreter interpreter) throws TargetError, EvalException {
        Object objEval = jjtGetChild(0).eval(callStack, interpreter);
        if (objEval instanceof Throwable) {
            throw new TargetError((Throwable) objEval, this, callStack);
        }
        throw new EvalException("Expression in 'throw' must be Throwable type", this, callStack);
    }
}
