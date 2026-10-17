package com.spire.presentation.packages;

public class sprlhz {
   private sprqgz spr_u2026_;
   private String spr_u203C_;
   private byte[] spr_u201D_;
   private String spr_u2031_;

   public String spr_u250A__u21C7_/* $VF was: spr┊⇇ */() {
      return this.spr_u2031_;
   }

   public sprlhz(String s, String s1, sprqgz sprqgz) {
      this.spr_u203C_ = s1;
      this.spr_u2026_ = sprqgz;
      this.spr_u2031_ = s;
   }

   public byte[] spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u201D_;
   }

   public void spr_u3004__u2516_/* $VF was: spr〄┖ */(String s) {
      this.spr_u2031_ = s;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 4;
      int k1 = (2 ^ 5) << 3 ^ 5;
      int l1 = 5 << 4 ^ 2 << 2 ^ 3;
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
}
