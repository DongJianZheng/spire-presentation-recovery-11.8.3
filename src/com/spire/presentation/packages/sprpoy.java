package com.spire.presentation.packages;

@sprtea
public class sprpoy {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 4 << 1;
      int k1 = 2 << 3 ^ 2;
      int l1 = 2 << 3 ^ 1;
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

   public static void spr_u253F__u258C_/* $VF was: spr┿▌ */(spryft spryft, sprphy sprphy, int i, spryvx spryvx) {
      if (spryft != null && spryft.spr_u2501__u2554_/* $VF was: spr━╔ */().length != 0) {
         sprjit[] a;
         int j = (a = spryft.spr_u2501__u2554_/* $VF was: spr━╔ */()).length;

         int ax;
         for (int l = ax = 0; l < j; l = ax) {
            sprjit sprjit = a[ax];
            ax++;
            spryqy.spr_u2554__u258C_/* $VF was: spr╔▌ */(sprjit, sprphy, i, spryvx);
         }
      }
   }
}
