package com.spire.presentation.packages;

@sprtea
public class sprvto {
   private sprvap[] spr_u2031_;

   public static sprvto spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo sprujo, long i) {
      sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
      sprvto sprvto = new sprvto();
      int j;
      int[] aint = sprrzo.spr_u00AC__u251D_/* $VF was: spr¬┝ */(sprujo, (j = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */()) & 65535);
      sprvap[] asprvap1 = new sprvap[j];
      boolean flag = true;
      sprvap[] asprvap = sprvto.spr_u2031_ = asprvap1;

      int k;
      for (int i1 = k = 0; i1 < (j & 65535); i1 = k) {
         int l = k;
         sprvap sprvap = com.spire.presentation.packages.sprvap.spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo, i + (aint[k] & 65535));
         k++;
         asprvap[l] = sprvap;
      }

      return sprvto;
   }
}
