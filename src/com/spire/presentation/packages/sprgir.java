package com.spire.presentation.packages;

public class sprgir {
   public sprsmr[] spr_u201D_;
   public short[] spr_u2031_;

   public sprgir(sprmzo sprmzo, int i, int j) {
      sprsmr[] asprsmr = new sprsmr[i];
      boolean flag = true;
      this.spr_u201D_ = asprsmr;

      int a;
      for (int k1 = a = 0; k1 < this.spr_u201D_.length; k1 = a) {
         this.spr_u201D_[a] = new sprsmr();
         this.spr_u201D_[a].spr_u2031_ = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
         sprsmr sprsmr = this.spr_u201D_[a];
         a++;
         sprsmr.spr_u201D_ = sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      }

      a = j - i;
      int i1 = 0;
      short[] ashort1 = new short[a];
      boolean flag1 = true;
      this.spr_u2031_ = ashort1;

      for (int ax = 0; i1 < this.spr_u2031_.length; i1 = ax) {
         short[] ashort = this.spr_u2031_;
         int j1 = ax;
         short short1 = sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         ax++;
         ashort[j1] = short1;
      }
   }

   public sprsmr spr_u2102__u251D_/* $VF was: sprℂ┝ */(int i) {
      if (i < this.spr_u201D_.length) {
         return this.spr_u201D_[i];
      } else {
         sprsmr sprsmr = this.spr_u201D_[this.spr_u201D_.length - 1];
         if (i - this.spr_u201D_.length < this.spr_u2031_.length) {
            int j = this.spr_u2031_[i - this.spr_u201D_.length];
            return new sprsmr(sprsmr.spr_u2031_, (short)j);
         } else {
            return new sprsmr(sprsmr.spr_u2031_, (short)0);
         }
      }
   }
}
