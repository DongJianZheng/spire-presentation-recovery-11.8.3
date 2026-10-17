package com.spire.presentation.packages;

public class spridr {
   public byte[] spr_u2506__u2538_/* $VF was: spr┆┸ */(sprsfr sprsfr, sprfar sprfar) throws Exception {
      int i = 0;
      int j = 0;
      sprddr sprddr = new sprddr(sprfar.spr_u2520__u2538_/* $VF was: spr┠┸ */());

      int a;
      for (int l = a = 0; l < sprfar.spr_u2120__u250D_/* $VF was: spr℠┍ */(); l = a) {
         int[] aint2 = new int[1];
         boolean flag = true;
         aint2[0] = i;
         int[] aint = aint2;
         int[] aint3 = new int[1];
         flag = true;
         aint3[0] = j;
         int[] ax = aint3;
         sprfar.spr_u2157__u2538_/* $VF was: spr⅗┸ */(a, aint, ax);
         i = aint[0];
         j = aint3[0];
         sprabr sprabr = new sprabr();
         sprxbr axx = new sprxbr(sprabr, new sprjer(), true);
         axx.spr_u2535__u2538_/* $VF was: spr┵┸ */(sprsfr);
         sprabr.spr_u2595__u252F_/* $VF was: spr▕┯ */(axx);
         sprabr.spr_u25CD__u00A9_/* $VF was: spr◍© */(new sprqdr(sprfar.spr_u2121__u2538_/* $VF was: spr℡┸ */(), i, j));
         axx.spr_u25A9__u00A9_/* $VF was: spr▩© */().spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
         axx.spr_u25A9__u00A9_/* $VF was: spr▩© */().spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         a++;
         sprddr.spr_u232D__u2539_/* $VF was: spr⌭┹ */(axx.spr_u25A9__u00A9_/* $VF was: spr▩© */().spr_u2584__u222B_/* $VF was: spr▄∫ */());
      }

      sprpdja sprpdja = new sprpdja();

      try {
         sprdwq sprdwq = new sprdwq(sprpdja);
         sprxyq sprxyq = new sprxyq(sprdwq);
         sprxyq.spr_u2554__u2538_/* $VF was: spr╔┸ */(sprddr.spr_u252E__u2538_/* $VF was: spr┮┸ */(), 0L);
         sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 2 << 1;
      int l1 = 2 << 3 ^ 2 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ 5 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }
}
