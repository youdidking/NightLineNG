package H2;

/* JADX INFO: loaded from: classes.dex */
public enum b {
    DOUBLE_QUOTED('\"'),
    SINGLE_QUOTED('\''),
    LITERAL('|'),
    FOLDED('>'),
    PLAIN(null);


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Character f۳۳۲۴h;

    b(Character ch) {
        this.f۳۳۲۴h = ch;
    }

    public static b a(Character ch) {
        char cCharValue = ch.charValue();
        if (cCharValue == '\"') {
            return DOUBLE_QUOTED;
        }
        if (cCharValue == '\'') {
            return SINGLE_QUOTED;
        }
        if (cCharValue == '>') {
            return FOLDED;
        }
        if (cCharValue == '|') {
            return LITERAL;
        }
        throw new L2.b("Unknown scalar style character: " + ch);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "Scalar style: '" + this.f۳۳۲۴h + "'";
    }
}
