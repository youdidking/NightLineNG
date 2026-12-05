package p۰۳۳j1;

import androidx.datastore.preferences.protobuf.AbstractC۰۴۶۴b;
import androidx.datastore.preferences.protobuf.AbstractC۰۴۸۰s;
import androidx.datastore.preferences.protobuf.AbstractC۰۴۸۲u;
import androidx.datastore.preferences.protobuf.AbstractC۰۴۸۴w;
import androidx.datastore.preferences.protobuf.B;
import androidx.datastore.preferences.protobuf.C۰۴۶۹g;
import androidx.datastore.preferences.protobuf.C۰۴۸۱t;
import androidx.datastore.preferences.protobuf.InterfaceC۰۴۸۳v;
import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.T;
import androidx.datastore.preferences.protobuf.V;
import androidx.datastore.preferences.protobuf.W;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC۰۴۸۲u {
    private static final g DEFAULT_INSTANCE;
    private static volatile S PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private InterfaceC۰۴۸۳v strings_ = V.f۷۳۱۳k;

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        AbstractC۰۴۸۲u.m(g.class, gVar);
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
    public static void o(g gVar, Iterable iterable) {
        InterfaceC۰۴۸۳v r3 = gVar.strings_;
        if (!((AbstractC۰۴۶۴b) r3).f۷۳۳۱h) {
            int size = r3.size();
            gVar.strings_ = r3.e(size == 0 ? 10 : size * 2);
        }
        List list = gVar.strings_;
        Charset charset = AbstractC۰۴۸۴w.f۷۴۱۴a;
        iterable.getClass();
        if (iterable instanceof B) {
            List listF = ((B) iterable).f();
            B b3 = (B) list;
            int size2 = list.size();
            for (Object obj : listF) {
                if (obj == null) {
                    String str = "Element at index " + (b3.size() - size2) + " is null.";
                    for (int size3 = b3.size() - 1; size3 >= size2; size3--) {
                        b3.remove(size3);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof C۰۴۶۹g) {
                    b3.h((C۰۴۶۹g) obj);
                } else {
                    b3.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof T) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size4 = list.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                String str2 = "Element at index " + (list.size() - size4) + " is null.";
                for (int size5 = list.size() - 1; size5 >= size4; size5--) {
                    list.remove(size5);
                }
                throw new NullPointerException(str2);
            }
            list.add(obj2);
        }
    }

    public static g p() {
        return DEFAULT_INSTANCE;
    }

    public static f r() {
        return (f) ((AbstractC۰۴۸۰s) DEFAULT_INSTANCE.f(5));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC۰۴۸۲u
    public final Object f(int i3) {
        switch (AbstractC۰۶۲۱j.c(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new W(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new g();
            case 4:
                return new f(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                S s3 = PARSER;
                if (s3 == null) {
                    synchronized (g.class) {
                        try {
                            s3 = PARSER;
                            if (s3 == null) {
                                s3 = new C۰۴۸۱t();
                                PARSER = s3;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return s3;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final InterfaceC۰۴۸۳v q() {
        return this.strings_;
    }
}
