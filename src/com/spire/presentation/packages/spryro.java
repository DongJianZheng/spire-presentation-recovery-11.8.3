package com.spire.presentation.packages;

@sprtea
public class spryro {
   @sprtea
   public sprsqo[] spr_u201D_;
   @sprtea
   public short[] spr_u2031_;

   @sprtea
   public sprsqo spr_u2102__u251D_/* $VF was: sprℂ┝ */(int i) {
      if (i < this.spr_u201D_.length) {
         return this.spr_u201D_[i];
      }

      sprsqo sprsqo = this.spr_u201D_[this.spr_u201D_.length - 1];
      short short1 = this.spr_u2031_[i - this.spr_u201D_.length];
      return new sprsqo(sprsqo.spr_u201D_, short1);
   }

   @sprtea
   public spryro(sprmzo sprmzo, int i, int j) {
      sprsqo[] asprsqo1 = new sprsqo[i];
      boolean flag = true;
      this.spr_u201D_ = asprsqo1;

      int k;
      for (int l1 = k = 0; l1 < this.spr_u201D_.length; l1 = k) {
         sprsqo[] asprsqo = this.spr_u201D_;
         int j1 = k;
         sprsqo sprsqo = new sprsqo(sprmzo);
         k++;
         asprsqo[j1] = sprsqo;
      }

      k = j - i;
      int i1 = 0;
      short[] ashort1 = new short[k];
      boolean flag1 = true;
      this.spr_u2031_ = ashort1;

      for (int l = 0; i1 < this.spr_u2031_.length; i1 = l) {
         short[] ashort = this.spr_u2031_;
         int k1 = l;
         short short1 = sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         l++;
         ashort[k1] = short1;
      }
   }
}
