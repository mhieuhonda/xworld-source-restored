package y0;

import Sudthrow.Sudcase;
import Sudthrow.Sudfor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public final class e implements b {

    /* JADX INFO: renamed from: Sudbreak, reason: collision with root package name */
    public static final /* synthetic */ boolean f47805Sudbreak = true;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final d f47808Sudif;
    public final b1.b Sudnew;
    public final int Sudtry;
    public c0.e Sudvoid;
    public volatile boolean Sudfor = false;
    public int Sudint = 1;
    public ByteBuffer Sudbyte = ByteBuffer.allocate(0);
    public m0.d Sudcase = null;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public String f47806Sudchar = null;
    public Integer Sudelse = null;
    public Boolean Sudgoto = null;
    public long Sudlong = System.currentTimeMillis();
    public final Object Sudthis = new Object();

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final LinkedBlockingQueue f47807Suddo = new LinkedBlockingQueue();

    public e(d dVar, b1.b bVar) {
        int i10 = 0;
        this.Sudnew = null;
        new LinkedBlockingQueue();
        this.f47808Sudif = dVar;
        this.Sudtry = 1;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = bVar.Sudfor;
        int size = arrayList2.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList2.get(i11);
            i11++;
            ((k1.a) obj).getClass();
            arrayList.add(new k1.a());
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = bVar.Sudnew;
        int size2 = arrayList4.size();
        while (i10 < size2) {
            Object obj2 = arrayList4.get(i10);
            i10++;
            ((r0.a) obj2).getClass();
            arrayList3.add(new r0.a());
        }
        this.Sudnew = new b1.b(arrayList, arrayList3);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Suddo(java.nio.ByteBuffer r12) {
        /*
            Method dump skipped, instruction units count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.e.Suddo(java.nio.ByteBuffer):void");
    }

    public final synchronized void Sudfor(int i10, String str, boolean z10) {
        if (this.Sudfor) {
            return;
        }
        this.Sudelse = Integer.valueOf(i10);
        this.f47806Sudchar = str;
        this.Sudgoto = Boolean.valueOf(z10);
        this.Sudfor = true;
        this.f47808Sudif.a(this);
        try {
            this.f47808Sudif.b(this, i10, str, z10);
        } catch (RuntimeException e10) {
            this.f47808Sudif.a(this, e10);
        }
        b1.b bVar = this.Sudnew;
        if (bVar != null) {
            bVar.Sudcase = null;
            bVar.f16076Sudif = new k1.a();
            bVar.Sudint = null;
        }
        this.Sudcase = null;
    }

    public final void Sudif(ByteBuffer byteBuffer) {
        try {
            Iterator it = this.Sudnew.Sudfor(byteBuffer).iterator();
            while (it.hasNext()) {
                this.Sudnew.Suddo(this, (c0.a) it.next());
            }
        } catch (Sudfor e10) {
            this.f47808Sudif.a(this, e10);
            Suddo(e10.f78Suddo, e10.getMessage(), false);
        }
    }

    @Override // y0.b
    public final void a(c0.a aVar) {
        Suddo(Collections.singletonList(aVar));
    }

    public final void Sudif(List list) {
        synchronized (this.Sudthis) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    this.f47807Suddo.add((ByteBuffer) it.next());
                    this.f47808Sudif.a(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final synchronized void Sudif(int i10, String str, boolean z10) {
        int i11 = this.Sudint;
        if (i11 == 5) {
            return;
        }
        if (i11 == 3 && i10 == 1006) {
            this.Sudint = 4;
        }
        try {
            this.f47808Sudif.a(this, i10, str, z10);
        } catch (RuntimeException e10) {
            this.f47808Sudif.a(this, e10);
        }
        b1.b bVar = this.Sudnew;
        if (bVar != null) {
            bVar.Sudcase = null;
            bVar.f16076Sudif = new k1.a();
            bVar.Sudint = null;
        }
        this.Sudcase = null;
        this.Sudint = 5;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0042 A[Catch: all -> 0x001e, Sudfor -> 0x0035, TryCatch #2 {Sudfor -> 0x0035, blocks: (B:24:0x002f, B:30:0x003e, B:32:0x0042, B:36:0x004d, B:37:0x0051, B:38:0x0057, B:40:0x007b, B:41:0x0083, B:42:0x0085, B:43:0x008b, B:45:0x00b4, B:46:0x00b9, B:48:0x00bb, B:49:0x00c0, B:29:0x0039), top: B:74:0x002f, outer: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void Suddo(int r9, java.lang.String r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.e.Suddo(int, java.lang.String, boolean):void");
    }

    public final void Suddo(List list) {
        String str;
        byte b10;
        int i10 = 3;
        if (this.Sudint != 3) {
            throw new Sudcase();
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c0.a aVar = (c0.a) it.next();
                b1.b bVar = this.Sudnew;
                k1.a aVar2 = bVar.f16076Sudif;
                ByteBuffer byteBufferD = aVar.d();
                int i11 = 0;
                boolean z10 = bVar.f16074Suddo == 1;
                int i12 = byteBufferD.remaining() <= 125 ? 1 : byteBufferD.remaining() <= 65535 ? 2 : 8;
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBufferD.remaining() + (i12 > 1 ? i12 + 1 : i12) + 1 + (z10 ? 4 : 0));
                c0.c cVar = (c0.c) aVar;
                int i13 = cVar.f16371Sudif;
                if (i13 == 1) {
                    b10 = 0;
                } else if (i13 == 2) {
                    b10 = 1;
                } else if (i13 == i10) {
                    b10 = 2;
                } else if (i13 == 6) {
                    b10 = 8;
                } else if (i13 == 4) {
                    b10 = 9;
                } else {
                    if (i13 != 5) {
                        switch (i13) {
                            case 1:
                                str = "CONTINUOUS";
                                break;
                            case 2:
                                str = "TEXT";
                                break;
                            case 3:
                                str = "BINARY";
                                break;
                            case 4:
                                str = "PING";
                                break;
                            case 5:
                                str = "PONG";
                                break;
                            case 6:
                                str = "CLOSING";
                                break;
                            default:
                                throw null;
                        }
                        throw new IllegalArgumentException("Don't know how to handle ".concat(str));
                    }
                    b10 = 10;
                }
                byteBufferAllocate.put((byte) (b10 | ((byte) (cVar.f16370Suddo ? -128 : 0))));
                long jRemaining = byteBufferD.remaining();
                byte[] bArr = new byte[i12];
                int i14 = (i12 * 8) - 8;
                int i15 = 0;
                while (i15 < i12) {
                    bArr[i15] = (byte) (r18 >>> (i14 - (i15 * 8)));
                    i15++;
                    jRemaining = jRemaining;
                }
                if (i12 == 1) {
                    byteBufferAllocate.put((byte) (bArr[0] | (z10 ? (byte) -128 : (byte) 0)));
                } else if (i12 == 2) {
                    byteBufferAllocate.put((byte) ((z10 ? -128 : 0) | WebSocketProtocol.PAYLOAD_SHORT));
                    byteBufferAllocate.put(bArr);
                } else if (i12 == 8) {
                    byteBufferAllocate.put((byte) ((z10 ? -128 : 0) | 127));
                    byteBufferAllocate.put(bArr);
                } else {
                    throw new RuntimeException("Size representation not supported/specified");
                }
                if (z10) {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                    byteBufferAllocate2.putInt(bVar.f16075Sudchar.nextInt());
                    byteBufferAllocate.put(byteBufferAllocate2.array());
                    while (byteBufferD.hasRemaining()) {
                        byteBufferAllocate.put((byte) (byteBufferD.get() ^ byteBufferAllocate2.get(i11 % 4)));
                        i11++;
                    }
                } else {
                    byteBufferAllocate.put(byteBufferD);
                    byteBufferD.flip();
                }
                if (!b1.b.Sudelse && byteBufferAllocate.remaining() != 0) {
                    throw new AssertionError(byteBufferAllocate.remaining());
                }
                byteBufferAllocate.flip();
                arrayList.add(byteBufferAllocate);
                i10 = 3;
            }
            Sudif(arrayList);
            return;
        }
        throw new IllegalArgumentException();
    }
}
