package com.spire.presentation.packages;


import com.spire.presentation.packages.sprfmd;
import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.sprnjd;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprxsb;
public class sprcuca extends sprxsb {
   private sprlc spr_u2031_ = new sprfmd();

   @Override
   public sprt spr_u222F__u2030_/* $VF was: spr∯‰ */(int i, int j) {
      i /= 8;
      j /= 8;
      byte[] abyte = this.spr_u2031__u2447_/* $VF was: spr‱⑇ */(i + j);
      return new sprnjd(new sprnld(abyte, 0, i), abyte, i, j);
   }

   @Override
   public sprt spr_u257D__u2030_/* $VF was: spr╽‰ */(int i) {
      return this.spr_u2122__u2031_/* $VF was: spr™‱ */(i);
   }

   @Override
   public sprt spr_u2122__u2031_/* $VF was: spr™‱ */(int i) {
      i /= 8;
      byte[] abyte = this.spr_u2031__u2447_/* $VF was: spr‱⑇ */(i);
      return new sprnld(abyte, 0, i);
   }

   public void spr_u2517__u2447_/* $VF was: spr┗⑇ */(byte[] abyte, byte[] abyte1) {
      super.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte, abyte1, 1);
   }

   private /* synthetic */ byte[] spr_u2031__u2447_(int arg0) {
        sprcuca sprcuca2 = this;
        sprcuca sprcuca3 = sprcuca2;
        byte[] byArray = new byte[sprcuca2.spr_u2031_.spr_u2522__uFEFF__u2014_()];
        byte[] byArray2 = new byte[arg0];
        int n = 0;
        while (true) {
            sprcuca3.spr_u2031_.spr_u2449_(this.spr_u203C_, 0, this.spr_u203C_.length);
            sprcuca sprcuca4 = this;
            sprcuca4.spr_u2031_.spr_u2449_(sprcuca4.spr_u201D_, 0, this.spr_u201D_.length);
            this.spr_u2031_.spr_u257E_(byArray, 0);
            int n2 = arg0 > byArray.length ? byArray.length : arg0;
            System.arraycopy(byArray, 0, byArray2, n, n2);
            n += n2;
            if ((arg0 -= n2) == 0) {
                return byArray2;
            }
            sprcuca sprcuca5 = this;
            sprcuca5.spr_u2031_.spr_u2504_();
            sprcuca5.spr_u2031_.spr_u2449_(byArray, 0, byArray.length);
            sprcuca3 = this;
        }
    }
}
