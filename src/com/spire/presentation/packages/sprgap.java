package com.spire.presentation.packages;

@sprtea
public class sprgap {
   public sprzso[] spr_u2031_;

   public static sprgap spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo sprujo, long i) {
      sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
      sprgap sprgap = new sprgap();
      int j;
      int[] aint = sprrzo.spr_u00AC__u251D_/* $VF was: spr¬┝ */(sprujo, (j = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */()) & 65535);
      sprzso[] asprzso1 = new sprzso[j];
      boolean flag = true;
      sprzso[] asprzso = asprzso1;
      int l = 0;
      sprgap.spr_u2031_ = asprzso;

      for (int k = 0; l < (j & 65535); l = k) {
         sprzso sprzso = new sprzso();
         int i1 = k;
         sprzso.spr_u2121__u2525_/* $VF was: spr℡┥ */(sprujo, i + (aint[k] & 65535));
         k++;
         asprzso[i1] = sprzso;
      }

      return sprgap;
   }
}
