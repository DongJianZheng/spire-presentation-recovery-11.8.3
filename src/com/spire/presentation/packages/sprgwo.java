package com.spire.presentation.packages;

@sprtea
public class sprgwo {
   private sprbto[] spr_u2031_;

   public void spr_u3028__u2525_/* $VF was: spr〨┥ */(sprbto[] asprbto) {
      this.spr_u2031_ = asprbto;
   }

   public static sprgwo spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo sprujo, long i) {
      sprgwo sprgwo = new sprgwo();
      sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
      int j;
      int[] aint = sprrzo.spr_u00AC__u251D_/* $VF was: spr¬┝ */(sprujo, (j = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */()) & 65535);
      sprbto[] asprbto1 = new sprbto[j];
      boolean flag = true;
      sprgwo.spr_u3028__u2525_/* $VF was: spr〨┥ */(asprbto1);
      sprbto[] asprbto = sprgwo.spr_u2511__u251E_/* $VF was: spr┑┞ */();

      int k;
      for (int i1 = k = 0; i1 < (j & 65535); i1 = k) {
         int l = k;
         sprbto sprbto = com.spire.presentation.packages.sprbto.spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo, i + (aint[k] & 65535));
         k++;
         asprbto[l] = sprbto;
      }

      return sprgwo;
   }

   public sprbto[] spr_u2511__u251E_/* $VF was: spr┑┞ */() {
      return this.spr_u2031_;
   }
}
