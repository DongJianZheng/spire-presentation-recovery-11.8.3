package com.spire.presentation.packages;

@sprtea
public final class sprmoo {
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 0;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3 ^ 3;
      int l1 = 5 << 3 ^ 4;
      int i2 = (2 ^ 5) << 4 ^ 5;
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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0019a\u0004w\u0013[\u0000q\u0004");
         case 1:
            return sprfhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("M'k:}-]'n1");
         default:
            return sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("#z\u001dz\u0019c\u001841p\u001fW\u0019y\u0006{\u0005}\u0002}\u0018s;{\u0012qVb\u0017x\u0003qX");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprfhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("M'k:}-Q>{:").equals(s)) {
         return 0;
      } else if (sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0019a\u0004w\u0013W\u0019d\u000f").equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(sprfhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("K&u&q?phY,w\u000bq%n'm!j!p/S'z->&\u007f%{f"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0019a\u0004w\u0013[\u0000q\u0004");
         case 1:
            return sprfhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("M'k:}-]'n1");
         default:
            return sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("#z\u001dz\u0019c\u001841p\u001fW\u0019y\u0006{\u0005}\u0002}\u0018s;{\u0012qVb\u0017x\u0003qX");
      }
   }
}
