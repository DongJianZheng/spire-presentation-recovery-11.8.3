package com.spire.presentation.packages;

import java.util.ArrayList;

public abstract class sprirca {
   public ArrayList spr_u201D_;
   public String spr_u2031_ = "";

   public abstract void spr_uFE3B__u2158_/* $VF was: spr︻⅘ */(String[] astring);

   public abstract void spr_u2504__u2158_/* $VF was: spr┄⅘ */(sprcoca sprcoca);

   public sprirca() {
      this.spr_u201D_ = new ArrayList();
   }

   public void spr_u2444__u2157_/* $VF was: spr⑄⅗ */(sprirca sprirca) {
      this.spr_u201D_.add(sprirca);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3;
      int l1 = 4 << 3 ^ 2;
      int i2 = (3 ^ 5) << 4 ^ 1 << 1;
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
