package p۰۵۶q0;

import N0.k;
import Y0.d;
import Z1.n;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۶۲s0.E;

/* JADX INFO: renamed from: q0.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۳۹y implements Z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k f۱۰۱۱۴h = k.f۴۶۰۸i;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f۱۰۱۱۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f۱۰۱۱۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ D f۱۰۱۱۷k;

    public C۰۷۳۹y(D d3) {
        this.f۱۰۱۱۷k = d3;
    }

    @Override // p۰۵۶q0.InterfaceC۰۷۳۰o
    public final boolean H() {
        int i3 = this.f۱۰۱۱۷k.f۱۰۰۱۸h.f۱۰۴۷۰D.f۱۰۵۶۸c;
        return i3 == 4 || i3 == 2;
    }

    @Override // N0.b
    public final float b() {
        return this.f۱۰۱۱۵i;
    }

    @Override // p۰۵۶q0.InterfaceC۰۷۳۰o
    public final k getLayoutDirection() {
        return this.f۱۰۱۱۴h;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p۰۵۶q0.Z
    public final List j0(Object obj, e eVar) {
        E e3;
        D d3 = this.f۱۰۱۱۷k;
        d3.e();
        E e4 = d3.f۱۰۰۱۸h;
        int i3 = e4.f۱۰۴۷۰D.f۱۰۵۶۸c;
        if (!(i3 == 1 || i3 == 3 || i3 == 2 || i3 == 4)) {
            d.R("subcompose can only be used inside the measure or layout blocks");
            throw null;
        }
        HashMap map = d3.f۱۰۰۲۴n;
        Object obj2 = map.get(obj);
        Object obj3 = obj2;
        if (obj2 == null) {
            E e5 = (E) d3.f۱۰۰۲۷q.remove(obj);
            if (e5 != null) {
                int i4 = d3.f۱۰۰۳۲v;
                if (i4 <= 0) {
                    d.R("Check failed.");
                    throw null;
                }
                d3.f۱۰۰۳۲v = i4 - 1;
                e3 = e5;
            } else {
                E eJ = d3.j(obj);
                if (eJ == null) {
                    int i5 = d3.f۱۰۰۲۱k;
                    E e6 = new E(2, 0, true);
                    e4.f۱۰۴۹۰r = true;
                    e4.x(i5, e6);
                    e4.f۱۰۴۹۰r = false;
                    e3 = e6;
                } else {
                    e3 = eJ;
                }
            }
            map.put(obj, e3);
            obj3 = e3;
        }
        E e7 = (E) obj3;
        if (n.g0(d3.f۱۰۰۲۱k, e4.p()) != e7) {
            int iIndexOf = e4.p().indexOf(e7);
            int i6 = d3.f۱۰۰۲۱k;
            if (iIndexOf < i6) {
                throw new IllegalArgumentException(("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
            }
            if (i6 != iIndexOf) {
                e4.f۱۰۴۹۰r = true;
                e4.H(iIndexOf, i6, 1);
                e4.f۱۰۴۹۰r = false;
            }
        }
        d3.f۱۰۰۲۱k++;
        d3.h(e7, obj, eVar);
        return (i3 == 1 || i3 == 3) ? e7.m() : e7.l();
    }

    @Override // N0.b
    public final float r() {
        return this.f۱۰۱۱۶j;
    }

    @Override // p۰۵۶q0.J
    public final I s(int i3, int i4, Map map, c cVar) {
        if ((i3 & (-16777216)) == 0 && ((-16777216) & i4) == 0) {
            return new C۰۷۳۸x(i3, i4, map, this, this.f۱۰۱۱۷k, cVar);
        }
        d.R("Size(" + i3 + " x " + i4 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }
}
