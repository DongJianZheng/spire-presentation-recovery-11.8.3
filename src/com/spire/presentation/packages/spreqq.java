/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprchm
 *  com.spire.presentation.packages.sprerz
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprchm;
import com.spire.presentation.packages.sprerz;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
public final class spreqq
extends recovery.build.EnumBase<spreqq> {
    public static final /* enum */ spreqq spr_u2019_;
    public static final /* enum */ spreqq spr_u00B6_;
    private static final /* synthetic */ spreqq[] spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ spreqq spr_u2020_;
    public static final /* enum */ spreqq spr_u2026_;
    private String spr_u203C_;
    public static final /* enum */ spreqq spr_u201D_;
    public static final /* enum */ spreqq spr_u2031_;

    private spreqq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2018_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    static {
        spr_u00B6_ = new spreqq(sprerz.spr_u2156__u201C_("W\u0006u\u0004{\u001bz7S\u0005w\u001a{\u000bs\u0006"), 0, sprchm.spr_u2156__u201C_("Q\u001fs\u001d}\u0002|.U\u001cq\u0003}\u0012u\u001f"), 1033);
        spr_u2020_ = new spreqq(sprerz.spr_u2156__u201C_("-|\u000f~\u0001a\u0000M*`\u0001f\u0001a\u0000"), 1, sprchm.spr_u2156__u201C_("4z\u0016x\u0018g\u0019K3f\u0018`\u0018g\u0019"), 2057);
        spr_u2019_ = new spreqq(sprerz.spr_u2156__u201C_("W\u0006u\u0004{\u001bz7S\u001da\u001c`\t~\u0001s\u0006"), 2, sprchm.spr_u2156__u201C_("Q\u001fs\u001d}\u0002|.U\u0004g\u0005f\u0010x\u0018u\u001f"), 3081);
        spr_u201D_ = new spreqq(sprerz.spr_u2156__u201C_("W\u0006u\u0004{\u001bz7Q\t|\tv\u0001s\u0006"), 3, sprchm.spr_u2156__u201C_("Q\u001fs\u001d}\u0002|.W\u0010z\u0010p\u0018u\u001f"), 4105);
        spr_u2026_ = new spreqq(sprerz.spr_u2156__u201C_("W\u0006u\u0004{\u001bz7\\\re2w\t~\t|\f"), 4, sprchm.spr_u2156__u201C_("Q\u001fs\u001d}\u0002|.Z\u0014c+q\u0010x\u0010z\u0015"), 5129);
        spr_u2031_ = new spreqq(sprerz.spr_u2156__u201C_("+z\u0001|\ra\rM+z\u0001|\t"), 5, sprchm.spr_u2156__u201C_("2|\u0018z\u0014g\u0014K2|\u0018z\u0010"), 2052);
        spreqq[] spreqqArray = new spreqq[6];
        spreqqArray[0] = spr_u00B6_;
        spreqqArray[1] = spr_u2020_;
        spreqqArray[2] = spr_u2019_;
        spreqqArray[3] = spr_u201D_;
        spreqqArray[4] = spr_u2026_;
        spreqqArray[5] = spr_u2031_;
        spr_u201C_ = spreqqArray;
    }

    public static spreqq[] values() {
        return (spreqq[])spr_u201C_.clone();
    }

    public static spreqq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spreqq.class, name);
    }
}
