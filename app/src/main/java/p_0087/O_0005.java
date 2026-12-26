package p_0087;

import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0005 extends p_0047.O_0001 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ int f1864O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final /* synthetic */ p_0024.O_0006 f1865O_0009;

    public /* synthetic */ O_0005(p_0024.O_0006 o_0006, int i) {
        this.f1864O_0005 = i;
        this.f1865O_0009 = o_0006;
    }

    @Override // p_0047.O_0001
    public final void O_0002(p_0024.O_0001 o_0001) throws Throwable {
        switch (this.f1864O_0005) {
            case 0:
                O_0009 o_0009 = (O_0009) this.f1865O_0009;
                if (o_0009.O_0040) {
                    o_0009.O_0040 = false;
                    o_0009.O_0008();
                }
                break;
            default:
                org.eclipse.jetty.client.O_0016 o_0016 = ((org.eclipse.jetty.client.O_0002) this.f1865O_0009).f4210O_0010;
                if (o_0016 != null) {
                    o_0016.getEventListener().O_0008(o_0001);
                }
                break;
        }
    }

    @Override // p_0047.O_0001
    public final void O_0008() {
        switch (this.f1864O_0005) {
            case 0:
                ((O_0009) this.f1865O_0009).f1888O_0026 = true;
                break;
            default:
                org.eclipse.jetty.client.O_0016 o_0016 = ((org.eclipse.jetty.client.O_0002) this.f1865O_0009).f4210O_0010;
                if (o_0016 != null && !o_0016.isDone() && o_0016.setStatus(9)) {
                    o_0016.getEventListener().O_0009(new p_0024.O_0017("early EOF"));
                    break;
                }
                break;
        }
    }

    @Override // p_0047.O_0001
    public final void O_0015() {
        try {
            O_0015Impl();
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void O_0015Impl() throws Throwable {
        switch (this.f1864O_0005) {
            case 0:
                O_0009 o_0009 = (O_0009) this.f1865O_0009;
                p_0024.O_0016 o_0016 = o_0009.f1726O_0002;
                if (!o_0016.O_0007()) {
                    o_0009.f1867O_0006++;
                    int i = o_0009.f1881O_0022;
                    org.eclipse.jetty.http.O_0014 o_0014 = o_0009.f1875O_0013;
                    o_0014.O_0004(i);
                    int i2 = o_0009.f1881O_0022;
                    org.eclipse.jetty.http.O_0015 o_0015 = o_0009.f1871O_0010;
                    O_0017 o_0017 = o_0009.f1873O_0012;
                    O_0021 o_0021 = o_0009.f1869O_0009;
                    org.eclipse.jetty.http.O_0012 o_0012 = o_0009.f1876O_0004;
                    if (i2 == 10) {
                        o_0014.f4281O_0013 = o_0009.f1886O_0025;
                        if (o_0015.f4352O_0013) {
                            o_0012.O_0001(org.eclipse.jetty.http.O_0004.f4335O_0010, org.eclipse.jetty.http.O_0013.f4331O_0008);
                            o_0014.O_0014(true);
                        } else if ("CONNECT".equals(o_0017.f1918O_0013)) {
                            o_0014.O_0014(true);
                            o_0015.f4352O_0013 = true;
                            if (o_0015 instanceof org.eclipse.jetty.http.O_0015) {
                                o_0015.f4354O_0011 = 0;
                                o_0015.f4357O_0017 = -3L;
                            }
                        }
                        o_0021.getClass();
                    } else if (i2 == 11) {
                        o_0014.f4281O_0013 = o_0009.f1886O_0025;
                        if (!o_0015.f4352O_0013) {
                            o_0012.O_0001(org.eclipse.jetty.http.O_0004.f4335O_0010, org.eclipse.jetty.http.O_0013.f4330O_0009);
                            o_0014.O_0014(false);
                        }
                        o_0021.getClass();
                        boolean z = o_0009.f1887O_0031;
                        p_0034.O_0006 o_0006 = O_0009.f1866O_0028;
                        if (!z) {
                            ((p_0034.O_0005) o_0006).O_0006("!host {}", o_0009);
                            o_0014.O_0013(TbsListener.ErrorCode.INFO_CODE_BASE, null);
                            o_0012.O_0009(org.eclipse.jetty.http.O_0004.f4335O_0010, org.eclipse.jetty.http.O_0013.f4330O_0009);
                            o_0014.O_0015(o_0012, true);
                            o_0014.O_0002();
                        } else if (o_0009.f1883O_0021) {
                            ((p_0034.O_0005) o_0006).O_0006("!expectation {}", o_0009);
                            o_0014.O_0013(TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, null);
                            o_0012.O_0009(org.eclipse.jetty.http.O_0004.f4335O_0010, org.eclipse.jetty.http.O_0013.f4330O_0009);
                            o_0014.O_0015(o_0012, true);
                            o_0014.O_0002();
                        }
                    }
                    if (o_0009.f1882O_0018 != null) {
                        o_0017.getClass();
                    }
                    long j = o_0015.f4357O_0017;
                    if ((j <= 0 && j != -2) || o_0009.f1884O_0019) {
                        o_0009.O_0008();
                    } else {
                        o_0009.O_0040 = true;
                    }
                } else {
                    o_0016.close();
                }
                break;
            default:
                org.eclipse.jetty.client.O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0001 = ((org.eclipse.jetty.client.O_0002) this.f1865O_0009).f4210O_0010;
                if (o00000OOoOOO00O00o0ooooooooO000ooooO0001 != null) {
                    o00000OOoOOO00O00o0ooooooooO000ooooO0001.setStatus(6);
                    if ("CONNECT".equalsIgnoreCase(o00000OOoOOO00O00o0ooooooooO000ooooO0001.getMethod())) {
                        ((org.eclipse.jetty.client.O_0002) this.f1865O_0009).f4208O_0009.f4352O_0013 = true;
                    }
                }
                break;
        }
    }

    @Override // p_0047.O_0001
    public final void O_0021() {
        try {
            O_0021Impl();
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void O_0021Impl() throws Throwable {
        switch (this.f1864O_0005) {
            case 0:
                O_0009 o_0009 = (O_0009) this.f1865O_0009;
                if (o_0009.O_0040) {
                    o_0009.O_0040 = false;
                    o_0009.O_0008();
                }
                break;
            default:
                org.eclipse.jetty.client.O_0016 o_0016 = ((org.eclipse.jetty.client.O_0002) this.f1865O_0009).f4210O_0010;
                if (o_0016 != null) {
                    o_0016.setStatus(7);
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0159  */
    /* JADX WARN: Code duplicated, block: B:101:0x015b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x015e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0161 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x0163  */
    /* JADX WARN: Code duplicated, block: B:109:0x016a  */
    /* JADX WARN: Code duplicated, block: B:110:0x017a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x0101 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:69:0x0116  */
    /* JADX WARN: Code duplicated, block: B:71:0x0119 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x011b  */
    /* JADX WARN: Code duplicated, block: B:73:0x011f A[PHI: r8 r10
  0x011f: PHI (r8v12 char) = (r8v1 char), (r8v14 char) binds: [B:103:0x015e, B:72:0x011b] A[DONT_GENERATE, DONT_INLINE]
  0x011f: PHI (r10v2 int) = (r10v1 int), (r10v4 int) binds: [B:103:0x015e, B:72:0x011b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x0121  */
    /* JADX WARN: Code duplicated, block: B:75:0x0125  */
    /* JADX WARN: Code duplicated, block: B:77:0x0129  */
    /* JADX WARN: Code duplicated, block: B:78:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x012e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0130  */
    /* JADX WARN: Code duplicated, block: B:82:0x0134  */
    /* JADX WARN: Code duplicated, block: B:83:0x0137  */
    /* JADX WARN: Code duplicated, block: B:85:0x013b  */
    /* JADX WARN: Code duplicated, block: B:86:0x013d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0141  */
    /* JADX WARN: Code duplicated, block: B:89:0x0143  */
    /* JADX WARN: Code duplicated, block: B:91:0x0147  */
    /* JADX WARN: Code duplicated, block: B:92:0x0149  */
    /* JADX WARN: Code duplicated, block: B:94:0x014d  */
    /* JADX WARN: Code duplicated, block: B:95:0x014f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0153  */
    /* JADX WARN: Code duplicated, block: B:98:0x0155  */
    /* JADX WARN: Failed to find 'out' block for switch in B:61:0x00f6. Please report as an issue. */
    @Override // p_0047.O_0001
    public final void O_0020(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        int i;
        int i2;
        char c;
        boolean z;
        int i3;
        p_0015.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002;
        byte bO_0008;
        p_0024.O_0008 o_0008O_0018 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
        switch (this.f1864O_0005) {
            case 0:
                O_0009 o_0009 = (O_0009) this.f1865O_0009;
                o_0009.getClass();
                int iO_0017 = org.eclipse.jetty.http.O_0004.f4332O_0005.O_0017(o_0008);
                if (iO_0017 == 16) {
                    o_0008O_0018 = org.eclipse.jetty.http.O_0020.f4386O_0003.O_0018(o_0008O_0018);
                    String strO_0032 = "UTF-8";
                    if (o_0008O_0018 instanceof p_0024.O_0010) {
                        switch (((p_0024.O_0010) o_0008O_0018).f1727O_0011) {
                            case 8:
                            case 9:
                            case 10:
                                strO_0032 = "ISO-8859-1";
                                break;
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                                break;
                            default:
                                p_0024.O_0001 o_0001 = (p_0024.O_0001) o_0008O_0018;
                                i = o_0001.f1710O_0003;
                                i2 = o_0001.f1711O_0006;
                                c = 0;
                                z = false;
                                i3 = 0;
                                while (true) {
                                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = org.eclipse.jetty.http.O_0020.f4386O_0003;
                                    if (i < i2) {
                                        bO_0008 = o_0008O_0018.O_0008(i);
                                        if (z || c == '\n') {
                                            switch (c) {
                                                case 0:
                                                    if (34 == bO_0008) {
                                                        z = true;
                                                    } else if (59 == bO_0008) {
                                                        c = 1;
                                                    }
                                                    break;
                                                case 1:
                                                    if (99 == bO_0008) {
                                                        c = 2;
                                                    } else if (32 != bO_0008) {
                                                        c = 0;
                                                    }
                                                    break;
                                                case 2:
                                                    if (104 == bO_0008) {
                                                        c = 3;
                                                    } else {
                                                        c = 0;
                                                    }
                                                    break;
                                                case 3:
                                                    if (97 == bO_0008) {
                                                        c = 4;
                                                    } else {
                                                        c = 0;
                                                    }
                                                    break;
                                                case 4:
                                                    if (114 == bO_0008) {
                                                        c = 5;
                                                    } else {
                                                        c = 0;
                                                    }
                                                    break;
                                                case 5:
                                                    if (115 == bO_0008) {
                                                        c = 6;
                                                    } else {
                                                        c = 0;
                                                    }
                                                    break;
                                                case 6:
                                                    if (101 == bO_0008) {
                                                        c = 7;
                                                    } else {
                                                        c = 0;
                                                    }
                                                    break;
                                                case 7:
                                                    if (116 == bO_0008) {
                                                        c = '\b';
                                                    } else {
                                                        c = 0;
                                                    }
                                                    break;
                                                case '\b':
                                                    if (61 == bO_0008) {
                                                        c = '\t';
                                                    } else if (32 != bO_0008) {
                                                        c = 0;
                                                    }
                                                    break;
                                                case '\t':
                                                    if (32 != bO_0008) {
                                                        if (34 == bO_0008) {
                                                            i3 = i + 1;
                                                            c = '\n';
                                                            z = true;
                                                        } else {
                                                            i3 = i;
                                                            c = '\n';
                                                        }
                                                    }
                                                    break;
                                                case '\n':
                                                    if ((z && (59 == bO_0008 || 32 == bO_0008)) || (z && 34 == bO_0008)) {
                                                        strO_0032 = ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002.O_0018(o_0008O_0018.O_0005(i3, i - i3))).O_0032("UTF-8");
                                                    }
                                                    break;
                                                default:
                                                    continue;
                                            }
                                        } else if (34 == bO_0008) {
                                            z = false;
                                        }
                                        i++;
                                    } else if (c == '\n') {
                                        strO_0032 = ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002.O_0018(o_0008O_0018.O_0005(i3, i - i3))).O_0032("UTF-8");
                                    } else {
                                        strO_0032 = (String) org.eclipse.jetty.http.O_0020.f4400O_0017.get(o_0008O_0018);
                                    }
                                    break;
                                }
                                break;
                        }
                    } else {
                        p_0024.O_0001 o_00012 = (p_0024.O_0001) o_0008O_0018;
                        i = o_00012.f1710O_0003;
                        i2 = o_00012.f1711O_0006;
                        c = 0;
                        z = false;
                        i3 = 0;
                        while (true) {
                            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = org.eclipse.jetty.http.O_0020.f4386O_0003;
                            if (i < i2) {
                                bO_0008 = o_0008O_0018.O_0008(i);
                                if (z) {
                                    switch (c) {
                                        case 0:
                                            if (34 == bO_0008) {
                                                z = true;
                                            } else if (59 == bO_0008) {
                                                c = 1;
                                            }
                                            break;
                                        case 1:
                                            if (99 == bO_0008) {
                                                c = 2;
                                            } else if (32 != bO_0008) {
                                                c = 0;
                                            }
                                            break;
                                        case 2:
                                            if (104 == bO_0008) {
                                                c = 3;
                                            } else {
                                                c = 0;
                                            }
                                            break;
                                        case 3:
                                            if (97 == bO_0008) {
                                                c = 4;
                                            } else {
                                                c = 0;
                                            }
                                            break;
                                        case 4:
                                            if (114 == bO_0008) {
                                                c = 5;
                                            } else {
                                                c = 0;
                                            }
                                            break;
                                        case 5:
                                            if (115 == bO_0008) {
                                                c = 6;
                                            } else {
                                                c = 0;
                                            }
                                            break;
                                        case 6:
                                            if (101 == bO_0008) {
                                                c = 7;
                                            } else {
                                                c = 0;
                                            }
                                            break;
                                        case 7:
                                            if (116 == bO_0008) {
                                                c = '\b';
                                            } else {
                                                c = 0;
                                            }
                                            break;
                                        case '\b':
                                            if (61 == bO_0008) {
                                                c = '\t';
                                            } else if (32 != bO_0008) {
                                                c = 0;
                                            }
                                            break;
                                        case '\t':
                                            if (32 != bO_0008) {
                                                if (34 == bO_0008) {
                                                    i3 = i + 1;
                                                    c = '\n';
                                                    z = true;
                                                } else {
                                                    i3 = i;
                                                    c = '\n';
                                                }
                                            }
                                            break;
                                        case '\n':
                                            if (z) {
                                            }
                                            break;
                                        default:
                                            continue;
                                    }
                                } else {
                                    switch (c) {
                                        case 0:
                                            if (34 == bO_0008) {
                                                z = true;
                                            } else if (59 == bO_0008) {
                                                c = 1;
                                            }
                                            break;
                                        case 1:
                                            if (99 == bO_0008) {
                                                c = 2;
                                            } else if (32 != bO_0008) {
                                                c = 0;
                                            }
                                            break;
                                        case 2:
                                            if (104 == bO_0008) {
                                                c = 3;
                                            } else {
                                                c = 0;
                                            }
                                            break;
                                        case 3:
                                            if (97 == bO_0008) {
                                                c = 4;
                                            } else {
                                                c = 0;
                                            }
                                            break;
                                        case 4:
                                            if (114 == bO_0008) {
                                                c = 5;
                                            } else {
                                                c = 0;
                                            }
                                            break;
                                        case 5:
                                            if (115 == bO_0008) {
                                                c = 6;
                                            } else {
                                                c = 0;
                                            }
                                            break;
                                        case 6:
                                            if (101 == bO_0008) {
                                                c = 7;
                                            } else {
                                                c = 0;
                                            }
                                            break;
                                        case 7:
                                            if (116 == bO_0008) {
                                                c = '\b';
                                            } else {
                                                c = 0;
                                            }
                                            break;
                                        case '\b':
                                            if (61 == bO_0008) {
                                                c = '\t';
                                            } else if (32 != bO_0008) {
                                                c = 0;
                                            }
                                            break;
                                        case '\t':
                                            if (32 != bO_0008) {
                                                if (34 == bO_0008) {
                                                    i3 = i + 1;
                                                    c = '\n';
                                                    z = true;
                                                } else {
                                                    i3 = i;
                                                    c = '\n';
                                                }
                                            }
                                            break;
                                        case '\n':
                                            if (z) {
                                            }
                                            break;
                                        default:
                                            continue;
                                    }
                                }
                                i++;
                            } else if (c == '\n') {
                                strO_0032 = ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002.O_0018(o_0008O_0018.O_0005(i3, i - i3))).O_0032("UTF-8");
                            } else {
                                strO_0032 = (String) org.eclipse.jetty.http.O_0020.f4400O_0017.get(o_0008O_0018);
                            }
                        }
                    }
                    o_0009.f1882O_0018 = strO_0032;
                } else if (iO_0017 == 21) {
                    o_0008O_0018 = org.eclipse.jetty.http.O_0013.f4329O_0005.O_0018(o_0008O_0018);
                } else if (iO_0017 != 24) {
                    if (iO_0017 == 27) {
                        o_0009.f1887O_0031 = true;
                    } else if (iO_0017 == 40) {
                        o_0008O_0018 = org.eclipse.jetty.http.O_0013.f4329O_0005.O_0018(o_0008O_0018);
                    }
                } else if (o_0009.f1881O_0022 >= 11) {
                    org.eclipse.jetty.http.O_0013 o_0013 = org.eclipse.jetty.http.O_0013.f4329O_0005;
                    o_0008O_0018 = o_0013.O_0018(o_0008O_0018);
                    int iO_00172 = o_0013.O_0017(o_0008O_0018);
                    org.eclipse.jetty.http.O_0014 o_0014 = o_0009.f1875O_0013;
                    if (iO_00172 == 6) {
                        o_0009.f1884O_0019 = o_0014 instanceof org.eclipse.jetty.http.O_0014;
                    } else if (iO_00172 != 7) {
                        String[] strArrSplit = o_0008O_0018.toString().split(",");
                        for (int i4 = 0; strArrSplit != null && i4 < strArrSplit.length; i4++) {
                            p_0024.O_0010 o_0010O_0011 = org.eclipse.jetty.http.O_0013.f4329O_0005.O_0011(strArrSplit[i4].trim());
                            if (o_0010O_0011 == null) {
                                o_0009.f1883O_0021 = true;
                            } else {
                                int i5 = o_0010O_0011.f1727O_0011;
                                if (i5 == 6) {
                                    o_0009.f1884O_0019 = o_0014 instanceof org.eclipse.jetty.http.O_0014;
                                } else if (i5 != 7) {
                                    o_0009.f1883O_0021 = true;
                                } else {
                                    o_0009.f1885O_0020 = o_0014 instanceof org.eclipse.jetty.http.O_0014;
                                }
                            }
                        }
                    } else {
                        o_0009.f1885O_0020 = o_0014 instanceof org.eclipse.jetty.http.O_0014;
                    }
                }
                o_0009.f1872O_0007.O_0001(o_0008, o_0008O_0018);
                break;
            default:
                org.eclipse.jetty.client.O_0016 o_0016 = ((org.eclipse.jetty.client.O_0002) this.f1865O_0009).f4210O_0010;
                if (o_0016 != null) {
                    if (org.eclipse.jetty.http.O_0004.f4332O_0005.O_0017(o_0008) == 1) {
                        org.eclipse.jetty.client.O_0002 o_0002 = (org.eclipse.jetty.client.O_0002) this.f1865O_0009;
                        org.eclipse.jetty.http.O_0013.f4329O_0005.O_0018(o_0008O_0018);
                        o_0002.getClass();
                    }
                    o_0016.getEventListener().O_0005(o_0008, o_0008O_0018);
                }
                break;
        }
    }

    @Override // p_0047.O_0001
    public final void O_0040(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002) {
        try {
            O_0040Impl(o_0008, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002);
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void O_0040Impl(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002) throws org.eclipse.jetty.http.O_0005 {
        switch (this.f1864O_0005) {
            case 0:
                O_0009 o_0009 = (O_0009) this.f1865O_0009;
                o_0009.getClass();
                p_0024.O_0001 o_0001O_0022 = ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).O_0022();
                o_0009.f1887O_0031 = false;
                o_0009.f1883O_0021 = false;
                o_0009.f1884O_0019 = false;
                o_0009.f1885O_0020 = false;
                o_0009.O_0040 = false;
                o_0009.f1882O_0018 = null;
                O_0017 o_0017 = o_0009.f1873O_0012;
                if (o_0017.f1929O_0025 == 0) {
                    o_0017.f1929O_0025 = System.currentTimeMillis();
                }
                o_0017.f1918O_0013 = o_0008.toString();
                try {
                    o_0009.f1886O_0025 = false;
                    int iO_0017 = org.eclipse.jetty.http.O_0011.f4338O_0001.O_0017(o_0008);
                    org.eclipse.jetty.http.O_0021 o_0021 = o_0009.f1870O_0008;
                    if (iO_0017 == 3) {
                        o_0009.f1886O_0025 = true;
                        byte[] bArrO_0010 = o_0001O_0022.O_0010();
                        int i = o_0001O_0022.f1710O_0003;
                        int iO_0020 = o_0001O_0022.O_0020();
                        o_0021.f4369O_0002 = null;
                        o_0021.O_0010(bArrO_0010, i, iO_0020);
                    } else if (iO_0017 != 8) {
                        byte[] bArrO_00102 = o_0001O_0022.O_0010();
                        int i2 = o_0001O_0022.f1710O_0003;
                        int iO_00202 = o_0001O_0022.O_0020();
                        o_0021.f4369O_0002 = null;
                        o_0021.O_0010(bArrO_00102, i2, iO_00202);
                    } else {
                        o_0021.O_0007(o_0001O_0022.O_0010(), o_0001O_0022.f1710O_0003, o_0001O_0022.O_0020());
                    }
                    o_0017.f1930O_0031 = o_0021;
                    if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 == null) {
                        o_0017.f1921O_0015 = "";
                        o_0009.f1881O_0022 = 9;
                        return;
                    }
                    p_0015.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003 = org.eclipse.jetty.http.O_0019.f4381O_0001;
                    p_0024.O_0010 o_0010 = (p_0024.O_0010) ((HashMap) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003.f232O_0002).get(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002);
                    if (o_0010 == null) {
                        throw new org.eclipse.jetty.http.O_0005(TbsListener.ErrorCode.INFO_CODE_BASE, null);
                    }
                    int iO_00172 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003.O_0017(o_0010);
                    o_0009.f1881O_0022 = iO_00172;
                    if (iO_00172 <= 0) {
                        o_0009.f1881O_0022 = 10;
                    }
                    o_0017.f1921O_0015 = o_0010.toString();
                    return;
                } catch (Exception e) {
                    ((p_0034.O_0005) O_0009.f1866O_0028).O_0005(e);
                    if (!(e instanceof org.eclipse.jetty.http.O_0005)) {
                        throw new org.eclipse.jetty.http.O_0005(TbsListener.ErrorCode.INFO_CODE_BASE, null, e);
                    }
                    throw ((org.eclipse.jetty.http.O_0005) e);
                }
            default:
                return;
        }
    }

    @Override // p_0047.O_0001
    public final void O_0026(p_0024.O_0008 o_0008, int i, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        switch (this.f1864O_0005) {
            case 0:
                p_0034.O_0006 o_0006 = O_0009.f1866O_0028;
                if (((p_0034.O_0005) o_0006).O_0004()) {
                    ((p_0034.O_0005) o_0006).O_0006("Bad request!: " + o_0008 + " " + i + " " + o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001, new Object[0]);
                }
                break;
            default:
                org.eclipse.jetty.client.O_0016 o_0016 = ((org.eclipse.jetty.client.O_0002) this.f1865O_0009).f4210O_0010;
                if (o_0016 != null) {
                    if (i == 100 || i == 102) {
                        o_0016.setEventListener(new p_0015.O_0008((org.eclipse.jetty.client.O_0002) this.f1865O_0009, o_0016));
                    } else if (i == 200 && "CONNECT".equalsIgnoreCase(o_0016.getMethod())) {
                        ((org.eclipse.jetty.client.O_0002) this.f1865O_0009).f4208O_0009.f4361O_0019 = true;
                    }
                    org.eclipse.jetty.client.O_0002 o_0002 = (org.eclipse.jetty.client.O_0002) this.f1865O_0009;
                    org.eclipse.jetty.http.O_0019.f4383O_0003.equals(o_0008);
                    o_0002.getClass();
                    ((org.eclipse.jetty.client.O_0002) this.f1865O_0009).f4209O_0008 = i;
                    o_0016.getEventListener().O_0014(o_0008, i, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
                    o_0016.setStatus(5);
                } else {
                    ((p_0034.O_0005) org.eclipse.jetty.client.O_0002.f4205O_0013).O_0015("No exchange for response", new Object[0]);
                    ((org.eclipse.jetty.client.O_0002) this.f1865O_0009).f1726O_0002.close();
                }
                break;
        }
    }

    private final void O_0043(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002) {
    }

    @Override // p_0047.O_0001
    public final int O_0005(com.google.common.util.concurrent.O_0031 o_0031) {
        return 0;
    }
}
