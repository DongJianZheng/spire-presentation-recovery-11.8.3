package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprkkk;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprkuh;
import com.spire.presentation.packages.sprtpk;
public class sprrqk extends sprkuh {
   private final sprgf spr_u2031_;

   public sprrqk(sprgf sprgf) {
      this.spr_u2031_ = sprgf;
   }

   @Override
   public sprbj spr_u257D__u2030_/* $VF was: spr╽‰ */(int i) {
      return this.spr_u2122__u2031_/* $VF was: spr™‱ */(i);
   }

   public sprrqk() {
      this(sprkkk.spr_u222B__u2446_/* $VF was: spr∫⑆ */());
   }

   public void spr_u2517__u2447_/* $VF was: spr┗⑇ */(byte[] abyte, byte[] abyte1) {
      super.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte, abyte1, 1);
   }

   @Override
   public sprbj spr_u2122__u2031_/* $VF was: spr™‱ */(int i) {
      i /= 8;
      byte[] abyte = this.spr_u2031__u2447_/* $VF was: spr‱⑇ */(i);
      return new sprtpk(abyte, 0, i);
   }

   @Override
   public sprbj spr_u222F__u2030_/* $VF was: spr∯‰ */(int i, int j) {
      i /= 8;
      j /= 8;
      byte[] abyte = this.spr_u2031__u2447_/* $VF was: spr‱⑇ */(i + j);
      return new sprkpk(new sprtpk(abyte, 0, i), abyte, i, j);
   }

   private /* synthetic */ byte[] spr_u2031__u2447_(int arg0) {
        sprrqk sprrqk2 = this;
        sprrqk sprrqk3 = sprrqk2;
        byte[] byArray = new byte[sprrqk2.spr_u2031_.spr_u2522__uFEFF__u2014_()];
        byte[] byArray2 = new byte[arg0];
        int n = 0;
        while (true) {
            sprrqk3.spr_u2031_.spr_u2449_(this.spr_u201D_, 0, this.spr_u201D_.length);
            sprrqk sprrqk4 = this;
            sprrqk4.spr_u2031_.spr_u2449_(sprrqk4.spr_u203C_, 0, this.spr_u203C_.length);
            this.spr_u2031_.spr_u257E_(byArray, 0);
            int n2 = arg0 > byArray.length ? byArray.length : arg0;
            System.arraycopy(byArray, 0, byArray2, n, n2);
            n += n2;
            if ((arg0 -= n2) == 0) {
                return byArray2;
            }
            sprrqk sprrqk5 = this;
            sprrqk5.spr_u2031_.spr_u2504_();
            sprrqk5.spr_u2031_.spr_u2449_(byArray, 0, byArray.length);
            sprrqk3 = this;
        }
    }
}
