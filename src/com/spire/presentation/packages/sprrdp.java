package com.spire.presentation.packages;

@sprtea
public class sprrdp {
   private sprplp[] spr_u2031_;

   public sprplp spr_u2580__u2525_/* $VF was: spr▀┥ */(int i) {
      return this.spr_u2031_[i];
   }

   public void spr_u2591__u2525_/* $VF was: spr░┥ */(sprujo sprujo, int i) {
      long j = sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      int k;
      int[] aint = sprrzo.spr_u00AC__u251D_/* $VF was: spr¬┝ */(sprujo, (k = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */()) & 65535);
      sprplp[] asprplp = new sprplp[k];
      boolean flag = true;
      this.spr_u2031_ = asprplp;

      int l;
      for (int i1 = l = 0; i1 < (k & 65535); i1 = l) {
         sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(j + (aint[l] & 65535), 0);
         asprplp = this.spr_u2031_;
         int j1 = l;
         sprplp sprplp = com.spire.presentation.packages.sprplp.spr_u2591__u2525_/* $VF was: spr░┥ */(sprujo, i);
         l++;
         asprplp[j1] = sprplp;
      }
   }
}
