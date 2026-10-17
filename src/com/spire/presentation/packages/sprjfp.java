package com.spire.presentation.packages;

@sprtea
public class sprjfp {
   @sprtea
   public spracp[] spr_u2031_;

   public void spr_u2511__u2525_/* $VF was: spr┑┥ */(sprujo sprujo, int i, int j) {
      int k;
      spracp[] aspracp1 = new spracp[k = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */()];
      boolean flag = true;
      this.spr_u2031_ = aspracp1;

      int l;
      for (int k1 = l = 0; k1 < (k & 65535); k1 = l) {
         int i1 = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
         sprezo sprezox = sprezo.spr_uFE3B__u2525_/* $VF was: spr︻┥ */(sprujo, i);
         sprezo sprezox__local18_17 = sprezo.spr_uFE3B__u2525_/* $VF was: spr︻┥ */(sprujo, j);
         spracp[] aspracp = this.spr_u2031_;
         int j1 = l;
         spracp spracp = new spracp(i1, sprezox__local18_17, sprezox__local18_17);
         l++;
         aspracp[j1] = spracp;
      }
   }

   public boolean spr_u250D__u251E_/* $VF was: spr┍┞ */(int i, spracp[] aspracp) {
      int j = this.spr_u2031_.length;

      int k;
      for (int l = k = 0; l < j; l = ++k) {
         if (this.spr_u2031_[k].spr_u203C_ == i) {
            aspracp[0] = this.spr_u2031_[k];
            return true;
         }
      }

      boolean flag = false;
      aspracp[0] = new spracp();
      return false;
   }
}
