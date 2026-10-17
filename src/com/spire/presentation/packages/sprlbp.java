package com.spire.presentation.packages;

@sprtea
public class sprlbp {
   private sprzhp spr_u201D_;
   private sprbcp[] spr_u2031_;

   public sprzhp spr_u251C__u251E_/* $VF was: spr├┞ */() {
      return this.spr_u201D_;
   }

   public static sprlbp spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo sprujo, long i) {
      sprlbp sprlbp = new sprlbp();
      sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
      int j = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
      int k;
      int[] aint = sprrzo.spr_u00AC__u251D_/* $VF was: spr¬┝ */(sprujo, (k = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */()) & 65535);
      sprlbp.spr_u2544__u2525_/* $VF was: spr╄┥ */(sprzhp.spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo, i + (j & 65535)));
      sprbcp[] asprbcp = new sprbcp[k];
      boolean flag = true;
      sprlbp.spr_u2031_ = asprbcp;

      int l;
      for (int j1 = l = 0; j1 < (k & 65535); j1 = l) {
         sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i + (aint[l] & 65535), 0);
         int i1 = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
         sprlbp.spr_u2031_[l] = new sprbcp();
         sprbcp sprbcp = sprlbp.spr_u2031_[l];
         l++;
         sprbcp.spr_u2031_ = sprrzo.spr_u00AC__u251D_/* $VF was: spr¬┝ */(sprujo, i1 & 65535);
      }

      return sprlbp;
   }
   private void spr_u2544__u2525_(sprzhp value) {
      this.spr_u201D_ = value;
   }

}
