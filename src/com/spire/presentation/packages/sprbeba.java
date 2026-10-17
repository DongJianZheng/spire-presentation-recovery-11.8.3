/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbcca
 *  com.spire.presentation.packages.sprdih
 *  com.spire.presentation.packages.sprdmia
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbcca;
import com.spire.presentation.packages.sprdih;
import com.spire.presentation.packages.sprdmia;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprbeba
extends recovery.build.EnumBase<sprbeba> {
    private String spr_u2019_;
    public static final /* enum */ sprbeba spr_u00B6_ = new sprbeba(sprbcca.spr_u2156__u201C_("\u0013K\u001aT\nL\u0005I\u0010K\nU\u0010_\u0001F\u0016V\u0007W\u0010K"), 0, sprdih.spr_u2156__u201C_("bPKO{wTRAP{nADP}gMVLAP"), 0);
    public static final /* enum */ sprbeba spr_u201C_;
    private static final /* synthetic */ sprbeba[] spr_u2018_;
    public static final /* enum */ sprbeba spr_u2020_;
    public static final /* enum */ sprbeba spr_u2026_;
    private int spr_u203C_;
    public static final /* enum */ sprbeba spr_u201D_;
    public static final /* enum */ sprbeba spr_u2031_;

    static {
        spr_u2020_ = new sprbeba(sprbcca.spr_u2156__u201C_("_\u0007V\u0018F\u0000I\u0005\\\u0007F\u0007P\u0012Q\u0001F\u0016V\u0007W\u0010K"), 1, sprdih.spr_u2156__u201C_("dVMI}qRTGV}vKCJP}gMVLAP"), 1);
        spr_u201D_ = new sprbeba(sprbcca.spr_u2156__u201C_("\u0013K\u001aT\nU\u001aN\u0010K\nU\u0010_\u0001F\u0016V\u0007W\u0010K"), 2, sprdih.spr_u2156__u201C_("bPKO{nKUAP{nADP}gMVLAP"), 2);
        spr_u2031_ = new sprbeba(sprbcca.spr_u2156__u201C_("_\u0007V\u0018F\u0019V\u0002\\\u0007F\u0007P\u0012Q\u0001F\u0016V\u0007W\u0010K"), 3, sprdih.spr_u2156__u201C_("dVMI}hMSGV}vKCJP}gMVLAP"), 3);
        spr_u2026_ = new sprbeba(sprbcca.spr_u2156__u201C_("_\u0007V\u0018F\u0016\\\u001bM\u0010K"), 4, sprdih.spr_u2156__u201C_("dVMI}gGJVAP"), 4);
        spr_u201C_ = new sprbeba(sprbcca.spr_u2156__u201C_("L\u001bR\u001bV\u0002W"), 5, sprdih.spr_u2156__u201C_("wJIJMSL"), 5);
        sprbeba[] sprbebaArray = new sprbeba[6];
        sprbebaArray[0] = spr_u00B6_;
        sprbebaArray[1] = spr_u2020_;
        sprbebaArray[2] = spr_u201D_;
        sprbebaArray[3] = spr_u2031_;
        sprbebaArray[4] = spr_u2026_;
        sprbebaArray[5] = spr_u201C_;
        spr_u2018_ = sprbebaArray;
    }

    public static sprbeba spr_u2328__u322B__u20E1_(int value) {
        int a;
        sprbeba[] a2 = sprbeba.values();
        int a3 = a2.length;
        int n = a = 0;
        while (n < a3) {
            sprbeba a4 = a2[a];
            if (a4.spr_u2540_() == value) {
                return a4;
            }
            n = ++a;
        }
        throw new sprdmia(sprbcca.spr_u2156__u201C_("\u001bvuq4o09!q<juX }<v\u0001`%|"));
    }

    public static sprbeba[] values() {
        return (sprbeba[])spr_u2018_.clone();
    }

    private sprbeba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2019_ = displayName;
        this.spr_u203C_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2019_;
    }

    public static sprbeba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprbeba.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }
}

