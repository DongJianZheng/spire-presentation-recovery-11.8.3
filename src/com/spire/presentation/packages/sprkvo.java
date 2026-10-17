package com.spire.presentation.packages;

@sprtea
public class sprkvo extends sprtyo {
   public static sprkvo spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo sprujo, long i) {
      sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
      int j = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
      sprkvo sprkvo = new sprkvo();
      long[] along1 = new long[j];
      boolean flag = true;
      long[] along = along1;
      int[] aint1 = new int[j];
      flag = true;
      int[] aint = aint1;
      int k = 0;

      for (int k1 = k; k1 < (j & 65535); k1 = k) {
         int i1 = k;
         along[k] = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
         int l1 = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
         k++;
         aint[i1] = l1;
      }

      for (int l = k = 0; l < (j & 65535); l = k) {
         sprgzo sprgzo = com.spire.presentation.packages.sprgzo.spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo, i + (aint[k] & 65535));
         sprgzo.spr_u21AE__u2525_/* $VF was: spr↮┥ */(along[k]);
         long j1 = along[k];
         k++;
         sprkvo.spr_u2545__u00AC_/* $VF was: spr╅¬ */(j1, sprgzo);
      }

      return sprkvo;
   }

   public sprgzo spr_u251D__u251E_/* $VF was: spr┝┞ */(long i) {
      sprgzo sprgzo = null;
      sprgzo[] asprgzo1 = new sprgzo[1];
      boolean flag1 = true;
      asprgzo1[0] = sprgzo;
      sprgzo[] asprgzo = asprgzo1;
      boolean flag = this.spr_u257B__u00AC_/* $VF was: spr╻¬ */(i, asprgzo);
      sprgzo = asprgzo[0];
      return flag ? sprgzo : null;
   }
}
