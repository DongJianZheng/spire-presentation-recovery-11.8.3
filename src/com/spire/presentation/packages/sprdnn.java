package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcrn;
import com.spire.presentation.packages.sprgdo;
import com.spire.presentation.packages.sprjsr;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.spryeo;
import com.spire.presentation.packages.spryjn;
public abstract class sprdnn extends sprcrn {
   private float[] spr_u2026_;
   private float[] spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public abstract int spr_u2555__u250B_/* $VF was: spr╕┋ */();

   @sprtea
   public int spr_u2589__u250C_/* $VF was: spr▉┌ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public sprdnn(sprgdo sprgdo, int i, int j, float[] afloat, float[] afloat1) {
      super(sprgdo);
      this.spr_u201D_ = i;
      this.spr_u2031_ = j;
      spr_u2504__u250C_/* $VF was: spr┄┌ */(afloat, this.spr_u2508__u250C_/* $VF was: spr┈┌ */());
      this.spr_u2026_ = afloat;
      spr_u2504__u250C_/* $VF was: spr┄┌ */(afloat1, this.spr_u2589__u250C_/* $VF was: spr▉┌ */());
      this.spr_u203C_ = afloat1;
   }

   @sprtea
   @Override
   public void spr_u2476__u250C_/* $VF was: spr⑶┌ */(spryjn spryjn) {
      spryjn.spr_u2525__u250B_/* $VF was: spr┥┋ */(sprjsr.spr_u2156__u201C_/* $VF was: spr⅖“ */("t7.\u001f8\u00052\u001e5%\"\u0001>"), this.spr_u2555__u250B_/* $VF was: spr╕┋ */());
      spryjn.spr_u2545__u250A_/* $VF was: spr╅┊ */(spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t0I\u0019G\u001dH"), this.spr_u2026_);
      spryjn.spr_u2545__u250A_/* $VF was: spr╅┊ */(sprjsr.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\t\u00105\u0016>"), this.spr_u203C_);
      super.spr_u2476__u250C_/* $VF was: spr⑶┌ */(spryjn);
   }

   @sprtea
   public float[] spr_u2580__u250A_/* $VF was: spr▀┊ */() {
      return this.spr_u2026_;
   }

   @sprtea
   public float[] spr_u2121__u250A_/* $VF was: spr℡┊ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public int spr_u2508__u250C_/* $VF was: spr┈┌ */() {
      return this.spr_u201D_;
   }

   private static /* synthetic */ void spr_u2504__u250C_(float[] arg0, int arg1) {
        int n;
        if (arg0.length % arg1 != 0) {
            throw new IllegalArgumentException(spryeo.spr_u2156__u201C_((String)"=H\u0017I\u0006T\u0011E\u0000\u0006\u0015T\u0006G\r\u0006\u0010O\u0019C\u001aU\u001dI\u001a\b"));
        }
        int n2 = n = 0;
        while (n2 < arg1) {
            if (arg0[n * 2] > arg0[n * 2 + 1]) {
                throw new IllegalArgumentException(sprjsr.spr_u2156__u201C_((String)"<2\u001f{\u0018(Q<\u0003>\u0010/\u0014)Q/\u0019:\u001f{<:\tu"));
            }
            n2 = ++n;
        }
    }
}
