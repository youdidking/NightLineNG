package I1;

import io.nekohasekai.libbox.NetworkInterface;
import io.nekohasekai.libbox.NetworkInterfaceIterator;
import io.nekohasekai.libbox.StringIterator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class P implements StringIterator, NetworkInterfaceIterator {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۳۵۶۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۳۵۶۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f۳۵۶۳j;

    public /* synthetic */ P(ArrayList arrayList, int i3) {
        this.f۳۵۶۱h = i3;
        this.f۳۵۶۳j = arrayList;
    }

    @Override // io.nekohasekai.libbox.StringIterator, io.nekohasekai.libbox.NetworkInterfaceIterator
    public final boolean hasNext() {
        switch (this.f۳۵۶۱h) {
            case 0:
                return this.f۳۵۶۲i < this.f۳۵۶۳j.size();
            default:
                return this.f۳۵۶۲i < this.f۳۵۶۳j.size();
        }
    }

    @Override // io.nekohasekai.libbox.StringIterator
    public int len() {
        return this.f۳۵۶۳j.size();
    }

    @Override // io.nekohasekai.libbox.NetworkInterfaceIterator
    public NetworkInterface next() {
        int i3 = this.f۳۵۶۲i;
        this.f۳۵۶۲i = i3 + 1;
        return (NetworkInterface) this.f۳۵۶۳j.get(i3);
    }

    @Override // io.nekohasekai.libbox.StringIterator
    /* JADX INFO: renamed from: next, reason: collision with other method in class */
    public String mo۵next() {
        int i3 = this.f۳۵۶۲i;
        this.f۳۵۶۲i = i3 + 1;
        return (String) this.f۳۵۶۳j.get(i3);
    }
}
