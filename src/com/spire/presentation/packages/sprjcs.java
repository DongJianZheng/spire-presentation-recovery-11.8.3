package com.spire.presentation.packages;

public final class sprjcs {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 1 << 1;
      int k1 = (2 ^ 5) << 4 ^ 2 << 1;
      int l1 = 1 << 3 ^ 2 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static void spr_u2242__u2547_/* $VF was: spr≂╇ */(sprbyr sprbyr, sprwur sprwur, boolean i) {
      int a;
      for (int j1 = a = 0; j1 < 2; j1 = a) {
         int ax;
         for (int l = ax = 0; l < 3 && sprwur.spr_u2526__u2544_/* $VF was: spr┦╄ */()[a] != null; l = ++ax) {
            if (sprwur.spr_u2526__u2544_/* $VF was: spr┦╄ */()[a].spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[ax] != sprwur) {
               if (sprwur.spr_u2526__u2544_/* $VF was: spr┦╄ */()[a].spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[ax].spr_u2526__u2544_/* $VF was: spr┦╄ */()[0]
                  == sprwur.spr_u2526__u2544_/* $VF was: spr┦╄ */()[a]) {
                  sprwur.spr_u2526__u2544_/* $VF was: spr┦╄ */()[a].spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[ax].spr_u2526__u2544_/* $VF was: spr┦╄ */()[0] = null;
                  if (!i && sprwur.spr_u2526__u2544_/* $VF was: spr┦╄ */()[a].spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[ax].spr_u2526__u2544_/* $VF was: spr┦╄ */()[1] == null) {
                     sprbyr.spr_u3180__u2544_/* $VF was: sprㆀ╄ */().spr_u201D__u2547_/* $VF was: spr”╇ */(sprwur.spr_u2526__u2544_/* $VF was: spr┦╄ */()[a].spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[ax]);
                  }
               } else if (sprwur.spr_u2526__u2544_/* $VF was: spr┦╄ */()[a].spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[ax].spr_u2526__u2544_/* $VF was: spr┦╄ */()[1]
                  == sprwur.spr_u2526__u2544_/* $VF was: spr┦╄ */()[a]) {
                  sprwur.spr_u2526__u2544_/* $VF was: spr┦╄ */()[a].spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[ax].spr_u2526__u2544_/* $VF was: spr┦╄ */()[1] = null;
                  if (!i && sprwur.spr_u2526__u2544_/* $VF was: spr┦╄ */()[a].spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[ax].spr_u2526__u2544_/* $VF was: spr┦╄ */()[0] == null) {
                     sprbyr.spr_u3180__u2544_/* $VF was: sprㆀ╄ */().spr_u201D__u2547_/* $VF was: spr”╇ */(sprwur.spr_u2526__u2544_/* $VF was: spr┦╄ */()[a].spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[ax]);
                  }
               }
            }
         }

         for (int i1 = ax = 0; i1 < 3; i1 = ++ax) {
            if (sprwur.spr_u2526__u2544_/* $VF was: spr┦╄ */()[a] != null) {
               sprwur.spr_u2526__u2544_/* $VF was: spr┦╄ */()[a].spr_u252D__u2544_/* $VF was: spr┭╄ */()[ax]
                  .spr_u2526__u2544_/* $VF was: spr┦╄ */()
                  .spr_u2103__u2546_/* $VF was: spr℃╆ */(sprwur.spr_u2526__u2544_/* $VF was: spr┦╄ */()[a]);
            }
         }

         sprbyr.spr_u2526__u2544_/* $VF was: spr┦╄ */().spr_u2103__u2546_/* $VF was: spr℃╆ */(sprwur.spr_u2526__u2544_/* $VF was: spr┦╄ */()[a++]);
      }

      sprbyr.spr_u3180__u2544_/* $VF was: sprㆀ╄ */().spr_u201D__u2547_/* $VF was: spr”╇ */(sprwur);
   }

   public static void spr_u2120__u2545_/* $VF was: spr℠╅ */(sprbyr sprbyr, sprkbs sprkbs, boolean i) {
      int a;
      for (int l = a = 0; l < 3; l = ++a) {
         if (sprkbs == sprkbs.spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[a].spr_u2526__u2544_/* $VF was: spr┦╄ */()[0]) {
            sprkbs.spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[a].spr_u2526__u2544_/* $VF was: spr┦╄ */()[0] = null;
            if (!i && sprkbs.spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[a].spr_u2526__u2544_/* $VF was: spr┦╄ */()[1] == null) {
               sprbyr.spr_u3180__u2544_/* $VF was: sprㆀ╄ */().spr_u201D__u2547_/* $VF was: spr”╇ */(sprkbs.spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[a]);
            }
         } else if (sprkbs == sprkbs.spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[a].spr_u2526__u2544_/* $VF was: spr┦╄ */()[1]) {
            sprkbs.spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[a].spr_u2526__u2544_/* $VF was: spr┦╄ */()[1] = null;
            if (!i && sprkbs.spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[a].spr_u2526__u2544_/* $VF was: spr┦╄ */()[0] == null) {
               sprbyr.spr_u3180__u2544_/* $VF was: sprㆀ╄ */().spr_u201D__u2547_/* $VF was: spr”╇ */(sprkbs.spr_u3180__u2544_/* $VF was: sprㆀ╄ */()[a]);
            }
         }
      }

      for (int k = a = 0; k < 3; k = a) {
         spracs spracs = sprkbs.spr_u252D__u2544_/* $VF was: spr┭╄ */()[a];
         a++;
         spracs.spr_u2526__u2544_/* $VF was: spr┦╄ */().spr_u2103__u2546_/* $VF was: spr℃╆ */(sprkbs);
      }

      sprbyr.spr_u2526__u2544_/* $VF was: spr┦╄ */().spr_u2103__u2546_/* $VF was: spr℃╆ */(sprkbs);
   }
}
