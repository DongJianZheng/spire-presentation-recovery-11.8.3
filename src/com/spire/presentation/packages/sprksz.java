package com.spire.presentation.packages;

public class sprksz {
   public sprkwz spr_u2026_;
   public float spr_u203C_;
   public sprclja spr_u201D_;
   public sprrpaa spr_u2031_;

   public static sprksz spr_u322C__u20DD__u25A0_/* $VF was: spr㈬⃝■ */(sprrpaa sprrpaa) {
      sprksz a = new sprksz();
      a.spr_u2026_ = sprkwz.spr_u2031_;
      a.spr_u2031_ = sprrpaa;
      return a;
   }

   public static sprksz spr_u257A__u25A1_/* $VF was: spr╺□ */(float f, sprclja sprclja) {
      sprksz a = new sprksz();
      a.spr_u2026_ = sprkwz.spr_u203C_;
      a.spr_u203C_ = f;
      a.spr_u201D_ = sprclja;
      return a;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 3 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int i2 = (2 ^ 5) << 3 ^ 3;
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
