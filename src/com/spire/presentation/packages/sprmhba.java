package com.spire.presentation.packages;

public final class sprmhba {
   private String spr_u203C_;
   private sprgeja spr_u201D_;
   private spreoaa spr_u2031_;

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u203C_;
   }

   public sprgeja spr_u2505__u2581_/* $VF was: spr┅▁ */() {
      return this.spr_u201D_;
   }

   public sprmhba(String s, sprgeja sprgeja, spreoaa spreoaa) {
      this.spr_u203C_ = s;
      this.spr_u201D_ = sprgeja;
      this.spr_u2031_ = spreoaa;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 5 << 4 ^ 5 << 1;
      int k1 = 4 << 4 ^ 5;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 5;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public spreoaa spr_u3180__u322C__u20DD_/* $VF was: sprㆀ㈬⃝ */() {
      return this.spr_u2031_;
   }
}
