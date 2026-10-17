package com.spire.presentation.packages;

@sprtea
public class sprsip {
   @sprtea
   public sprfcp[] spr_u2031_;

   public static sprsip spr_u25A7__u2525_/* $VF was: spr▧┥ */(sprujo sprujo, long i, int j) {
      sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
      sprsip sprsip = new sprsip();
      int k = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
      sprfcp[] asprfcp = new sprfcp[k];
      boolean flag1 = true;
      sprsip.spr_u2031_ = asprfcp;
      int[] aint = sprrzo.spr_u00AC__u251D_/* $VF was: spr¬┝ */(sprujo, (j & 65535) * (k & 65535));

      int l;
      for (int l1 = l = 0; l1 < (k & 65535); l1 = l) {
         sprdep[] asprdep1 = new sprdep[j];
         boolean flag = true;
         sprdep[] asprdep = asprdep1;
         sprfcp sprfcp = new sprfcp(asprdep);

         int i1;
         for (int k1 = i1 = 0; k1 < (j & 65535); k1 = ++i1) {
            int j1;
            if (((j1 = aint[l * (j & 65535) + i1]) & 65535) > 0) {
               asprdep[i1] = sprdep.spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo, i + (j1 & 65535));
            }
         }

         sprsip.spr_u2031_[l++] = sprfcp;
      }

      return sprsip;
   }

   public sprfcp spr_u257B__u2525_/* $VF was: spr╻┥ */(int i) {
      return this.spr_u2031_[i];
   }
}
