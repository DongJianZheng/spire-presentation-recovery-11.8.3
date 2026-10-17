package com.spire.presentation.packages;

@sprtea
public abstract class sprzhp {
   public static sprzhp spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo sprujo, long i) {
      sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
      switch (sprujo.spr_u201C__u2514_/* $VF was: spr“└ */()) {
         case 1:

            return sprzfp.spr_u250D__u2525_/* $VF was: spr┍┥ */(sprujo);
         case 2:
            return sprocp.spr_u250D__u2525_/* $VF was: spr┍┥ */(sprujo);
         default:
            throw new UnsupportedOperationException();
      }
   }

   public static sprzhp[] spr_u2545__u2525_/* $VF was: spr╅┥ */(long i, int[] aint, sprujo sprujo) {
      sprzhp[] asprzhp1 = new sprzhp[aint.length];
      boolean flag = true;
      sprzhp[] asprzhp = asprzhp1;

      int j;
      for (int k = j = 0; k < asprzhp.length; k = j) {
         int l = j;
         sprzhp sprzhp = spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo, i + (aint[j] & 65535));
         j++;
         asprzhp[l] = sprzhp;
      }

      return asprzhp;
   }

   public abstract int spr_u2520__u2525_/* $VF was: spr┠┥ */(int i);

   public abstract Iterable spr_u2546__u2525_/* $VF was: spr╆┥ */();
}
