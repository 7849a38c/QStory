package bsh;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
class BSHAssignment extends SimpleNode implements InterfaceC2614 {
    private static final long serialVersionUID = 1;
    public Integer operator;

    public BSHAssignment(int i) {
        super(i);
    }

    private Object operation(Object obj, Object obj2, int i) throws UtilEvalError {
        if ((obj instanceof String) || obj.getClass().isArray()) {
            return AbstractC2617.m5246(obj, i, obj2);
        }
        if (obj2 == Primitive.NULL) {
            throw new UtilEvalError("Illegal use of null object or 'null' literal");
        }
        if (((obj instanceof Boolean) || (obj instanceof Character) || (obj instanceof Number) || (obj instanceof Primitive)) && ((obj2 instanceof Boolean) || (obj2 instanceof Character) || (obj2 instanceof Number) || (obj2 instanceof Primitive))) {
            return AbstractC2617.m5243(obj, i, obj2);
        }
        StringBuilder sb = new StringBuilder("Non primitive value in operator: ");
        sb.append(obj.getClass());
        String str = InterfaceC2614.f7846[i];
        Class<?> cls = obj2.getClass();
        sb.append(" ");
        sb.append(str);
        sb.append(" ");
        sb.append(cls);
        throw new UtilEvalError(sb.toString());
    }

    @Override // bsh.SimpleNode, bsh.InterfaceC2618
    public Object eval(CallStack callStack, Interpreter interpreter) throws EvalError {
        Object value;
        if (this.operator == null) {
            try {
                return jjtGetChild(0).eval(callStack, interpreter);
            } catch (SafeNavigate unused) {
                return Primitive.NULL;
            }
        }
        BSHPrimaryExpression bSHPrimaryExpression = (BSHPrimaryExpression) jjtGetChild(0);
        boolean strictJava = interpreter.getStrictJava();
        LHS lhs = bSHPrimaryExpression.toLHS(callStack, interpreter);
        if (this.operator.intValue() != 85) {
            try {
                value = lhs.getValue();
            } catch (UtilEvalError e) {
                throw e.toEvalError(this, callStack);
            }
        } else {
            value = null;
        }
        if (this.operator.intValue() == 146 && Primitive.NULL != value) {
            return value;
        }
        Object objEval = jjtGetChild(1).eval(callStack, interpreter);
        if (objEval == Primitive.VOID) {
            throw new EvalException("illegal void assignment", this, callStack);
        }
        try {
            int iIntValue = this.operator.intValue();
            if (iIntValue == 85) {
                if (!lhs.isFinal()) {
                    return lhs.assign(objEval, strictJava);
                }
                lhs.getVariable().setValue(objEval, 1);
                return objEval;
            }
            if (iIntValue == 146) {
                return lhs.assign(objEval, strictJava);
            }
            switch (iIntValue) {
                case 124:
                    if (Primitive.NULL == value && lhs.getType() == String.class) {
                        value = "null";
                    }
                    return lhs.assign(operation(value, objEval, 104), strictJava);
                case 125:
                    return lhs.assign(operation(value, objEval, 105), strictJava);
                case 126:
                    return lhs.assign(operation(value, objEval, 106), strictJava);
                case 127:
                    return lhs.assign(operation(value, objEval, 107), strictJava);
                case 128:
                case 129:
                    return lhs.assign(operation(value, objEval, 108), strictJava);
                case 130:
                case 131:
                    return lhs.assign(operation(value, objEval, 110), strictJava);
                case 132:
                case 133:
                    return lhs.assign(operation(value, objEval, 112), strictJava);
                case 134:
                case 135:
                    return lhs.assign(operation(value, objEval, 114), strictJava);
                case 136:
                case 137:
                    return lhs.assign(operation(value, objEval, 116), strictJava);
                case 138:
                case 139:
                    return lhs.assign(operation(value, objEval, 118), strictJava);
                case 140:
                case 141:
                    return lhs.assign(operation(value, objEval, 120), strictJava);
                case 142:
                case 143:
                    return lhs.assign(operation(value, objEval, 122), strictJava);
                default:
                    throw new InterpreterError("unimplemented operator in assignment BSH");
            }
        } catch (UtilEvalError e2) {
            throw e2.toEvalError(this, callStack);
        }
    }

    @Override // bsh.SimpleNode
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        if (this.operator == null) {
            str = "";
        } else {
            str = ": " + InterfaceC2614.f7846[this.operator.intValue()];
        }
        sb.append(str);
        return sb.toString();
    }
}
