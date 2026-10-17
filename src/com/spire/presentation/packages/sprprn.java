package com.spire.presentation.packages;

@sprtea
public class sprprn {
   private sprfoha spr_u2026_;
   private String spr_u203C_;
   private String spr_u201D_;
   private String spr_u2031_;

   public String spr_u2522_/* $VF was: spr┢ */() {
      return this.spr_u2031_;
   }

   public sprprn(String s, String s1, String s2, sprfoha sprfoha) {
      this.spr_u201D_ = s;
      this.spr_u203C_ = s1;
      this.spr_u2031_ = s2;
      this.spr_u2026_ = sprfoha;
   }

   public sprfoha spr_u2530__u00AE_/* $VF was: spr┰® */() {
      return this.spr_u2026_;
   }

   public String spr_u251B__u250C_/* $VF was: spr┛┌ */() {
      return this.spr_u201D_;
   }

   public String spr_u257D__u250C_/* $VF was: spr╽┌ */() {
      return this.spr_u203C_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 5 << 3 ^ 2 ^ 5;
      int k1 = 2 << 3 ^ 2 ^ 5;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 1;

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
}
