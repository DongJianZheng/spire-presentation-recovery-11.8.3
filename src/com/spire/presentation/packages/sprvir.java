package com.spire.presentation.packages;

public class sprvir {
   private static final int spr_u224B_ = 1200;
   private static final int spr_uFE34_ = 0;
   private static final int spr_u2042_ = 2;
   private static final int spr_u2030_ = 14;
   private static final int spr_uFE3C_ = 1208;
   private static final int spr_u2023_ = 1205;
   private static final int spr_u2013_ = 1203;
   private static final int spr_uFEFF__u2014_ = 5;
   private static final int spr_u00AC_ = 13;
   private static final int spr_uFE3B_ = 18;
   private static final int spr_u203B_ = 17;
   private static final int spr_u00A7_ = 16;
   private static final int spr_u2046_ = 1230;
   private static final int spr_u2122_ = 1;
   private static final int spr_u2021_ = 1222;
   private static final int spr_u2022_ = 1204;
   private static final int spr_u00AE_ = 1206;
   private spralq spr_u00A9_ = new spralq();
   private static final int spr_u2019_ = 4;
   private static final int spr_u00B6_ = 1221;
   private static final int spr_u201C_ = 1202;
   private static final int spr_u2018_ = 15;
   private static final int spr_u2020_ = 1220;
   private static final int spr_u2026_ = 3;
   private static final int spr_u203C_ = 1207;
   private static final int spr_u201D_ = 1223;
   private static final int spr_u2031_ = 1201;

   public sprvir(spralq spralq) {
      this.spr_u00A9_ = spralq;
   }

   public sprwvn spr_u2120__u2540_/* $VF was: spr℠╀ */() {
      return (sprwvn)this.spr_u00A9_.get(1230);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 2 ^ 5;
      int l1 = (3 ^ 5) << 3 ^ 2;
      int i2 = (3 ^ 5) << 4 ^ 3;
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
