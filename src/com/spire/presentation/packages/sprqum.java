package com.spire.presentation.packages;

import java.io.UnsupportedEncodingException;

public class sprqum {
   private String spr_u2026_;
   private String spr_u203C_;
   private static final String spr_u201D_ = "ISO-8859-1";
   private String spr_u2031_;

   public String spr_u2102__u21C7_/* $VF was: sprℂ⇇ */() {
      return this.spr_u2031_;
   }

   public sprqum(byte[] abyte) {
      try {
         String s;
         String s1 = s = new String(abyte, "ISO-8859-1");
         this.spr_u2026_ = s.substring(0, 2);
         this.spr_u203C_ = s.substring(2, s.length() - 5);
         this.spr_u2031_ = s1.substring(s1.length() - 5);
      } catch (UnsupportedEncodingException unsupportedencodingexception) {
         throw new IllegalStateException(unsupportedencodingexception.toString());
      }
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      String s = new StringBuilder().insert(0, this.spr_u2026_).append(this.spr_u203C_).append(this.spr_u2031_).toString();

      try {
         return s.getBytes("ISO-8859-1");
      } catch (UnsupportedEncodingException unsupportedencodingexception) {
         throw new IllegalStateException(unsupportedencodingexception.toString());
      }
   }

   public String spr_u233A__u21C7_/* $VF was: spr⌺⇇ */() {
      return this.spr_u2026_;
   }

   public sprqum(String s, String s1, String s2) {
      this.spr_u2026_ = s;
      this.spr_u203C_ = s1;
      this.spr_u2031_ = s2;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 4 << 1;
      int l1 = (2 ^ 5) << 4 ^ 1;
      int i2 = (2 ^ 5) << 3 ^ 5;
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

   public String spr_u251D__u21C6_/* $VF was: spr┝⇆ */() {
      return this.spr_u203C_;
   }
}
