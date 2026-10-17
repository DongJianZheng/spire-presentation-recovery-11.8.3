/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprqpp
 *  com.spire.presentation.packages.sprvfo
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprqpp;
import com.spire.presentation.packages.sprvfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprzpy
extends recovery.build.EnumBase<sprzpy> {
    public static final /* enum */ sprzpy spr_u2122_;
    public static final /* enum */ sprzpy spr_u2021_;
    public static final /* enum */ sprzpy spr_u2022_;
    public static final /* enum */ sprzpy spr_u00AE_;
    public static final /* enum */ sprzpy spr_u00A9_;
    private String spr_u2019_;
    public static final /* enum */ sprzpy spr_u00B6_;
    public static final /* enum */ sprzpy spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ sprzpy spr_u2020_;
    private static final /* synthetic */ sprzpy[] spr_u2026_;
    public static final /* enum */ sprzpy spr_u203C_;
    public static final /* enum */ sprzpy spr_u201D_;
    public static final /* enum */ sprzpy spr_u2031_;

    public static sprzpy[] values() {
        return (sprzpy[])spr_u2026_.clone();
    }

    public static sprzpy valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprzpy.class, name);
    }

    public void spr_u2503__u00AC_(String name) {
        this.spr_u2019_ = name;
    }

    public static sprzpy spr_u215D__u2584_(int value) {
        int a;
        sprzpy[] a2 = sprzpy.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprqpp.spr_u2156__u201C_(",;B<\u0003\"\u0007t\u0016<\u000b'B'\u001b9\u0000;\u000e;\u0005-6-\u00121"));
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    private sprzpy(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2019_ = displayName;
        this.spr_u2018_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2019_;
    }

    public void spr_u224C__u252C_(int value) {
        this.spr_u2018_ = value;
    }

    static {
        spr_u2031_ = new sprzpy(sprvfo.spr_u2156__u201C_("_,]3[1W\u0000a0^6V"), 0, sprqpp.spr_u2156__u201C_("9\u0011;\u000e=\f1=\u0007\r8\u000b0"), 0);
        spr_u00AE_ = new sprzpy(sprvfo.spr_u2156__u201C_("2A0^6\\:m\u001bS,Z\u0000a&A"), 1, sprqpp.spr_u2156__u201C_("\u000f'\r8\u000b:\u0007\u000b&5\u0011<=\u0007\u001b'"), 1);
        spr_u00A9_ = new sprzpy(sprvfo.spr_u2156__u201C_("_,]3[1W\u0000v0F\u0000a&A"), 2, sprqpp.spr_u2156__u201C_("9\u0011;\u000e=\f1=\u0010\r =\u0007\u001b'"), 2);
        spr_u201C_ = new sprzpy(sprvfo.spr_u2156__u201C_("2A0^6\\:m\u001bS,Z\u0000v0F\u0000a&A"), 3, sprqpp.spr_u2156__u201C_("\u000f'\r8\u000b:\u0007\u000b&5\u0011<=\u0010\r =\u0007\u001b'"), 3);
        spr_u201D_ = new sprzpy(sprvfo.spr_u2156__u201C_("2A0^6\\:m\u001bS,Z\u0000v0F\u0000v0F\u0000a&A"), 4, sprqpp.spr_u2156__u201C_("\u000f'\r8\u000b:\u0007\u000b&5\u0011<=\u0010\r =\u0010\r =\u0007\u001b'"), 4);
        spr_u2020_ = new sprzpy(sprvfo.spr_u2156__u201C_("_,]3[1W\u0000v0F\u0000u\u001a~"), 5, sprqpp.spr_u2156__u201C_("9\u0011;\u000e=\f1=\u0010\r =\u0013'\u0018"), 5);
        spr_u2022_ = new sprzpy(sprvfo.spr_u2156__u201C_("2A0^6\\:m\u001bS,Z\u0000u\u001a~"), 6, sprqpp.spr_u2156__u201C_("\u000f'\r8\u000b:\u0007\u000b&5\u0011<=\u0013'\u0018"), 6);
        spr_u2021_ = new sprzpy(sprvfo.spr_u2156__u201C_("_,]3[1W\u0000~0\\8m\u001bS,Z\u0000u\u001a~"), 7, sprqpp.spr_u2156__u201C_("9\u0011;\u000e=\f1=\u0018\r:\u0005\u000b&5\u0011<=\u0013'\u0018"), 7);
        spr_u2122_ = new sprzpy(sprvfo.spr_u2156__u201C_("2A0^6\\:m\u001bS,Z\u0000v0F\u0000u\u001a~"), 8, sprqpp.spr_u2156__u201C_("\u000f'\r8\u000b:\u0007\u000b&5\u0011<=\u0010\r =\u0013'\u0018"), 8);
        spr_u203C_ = new sprzpy(sprvfo.spr_u2156__u201C_("_,]3[1W\u0000~0\\8m\u001bS,Z\u0000v0F\u0000u\u001a~"), 9, sprqpp.spr_u2156__u201C_("9\u0011;\u000e=\f1=\u0018\r:\u0005\u000b&5\u0011<=\u0010\r =\u0013'\u0018"), 9);
        spr_u00B6_ = new sprzpy(sprvfo.spr_u2156__u201C_("_,]3[1W\u0000~0\\8m\u001bS,Z\u0000v0F\u0000v0F\u0000u\u001a~"), 10, sprqpp.spr_u2156__u201C_("9\u0011;\u000e=\f1=\u0018\r:\u0005\u000b&5\u0011<=\u0010\r =\u0010\r =\u0013'\u0018"), 10);
        sprzpy[] sprzpyArray = new sprzpy[11];
        sprzpyArray[0] = spr_u2031_;
        sprzpyArray[1] = spr_u00AE_;
        sprzpyArray[2] = spr_u00A9_;
        sprzpyArray[3] = spr_u201C_;
        sprzpyArray[4] = spr_u201D_;
        sprzpyArray[5] = spr_u2020_;
        sprzpyArray[6] = spr_u2022_;
        sprzpyArray[7] = spr_u2021_;
        sprzpyArray[8] = spr_u2122_;
        sprzpyArray[9] = spr_u203C_;
        sprzpyArray[10] = spr_u00B6_;
        spr_u2026_ = sprzpyArray;
    }
}

