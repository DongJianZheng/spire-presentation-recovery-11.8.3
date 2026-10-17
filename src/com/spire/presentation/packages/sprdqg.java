package com.spire.presentation.packages;

public class sprdqg {
   public static int spr_u2519__u2328_/* $VF was: spr┙⌨ */(int i, int j, sprvpg sprvpg) {
      int k = sprvpg.spr_u2326__u2328_/* $VF was: spr⌦⌨ */();
      int l = 8380417;
      return i > k && i <= l - k && (i != l - k || j != 0) ? 1 : 0;
   }

   public static int spr_u254B__u2247_/* $VF was: spr╋≇ */(int i, int j, int k) {
      int[] aint = spr_u2556__u2328_/* $VF was: spr╖⌨ */(i, k);
      int l = aint[0];
      int i1 = aint[1];
      if (j == 0) {
         return i1;
      }

      if (k == 261888) {
         return l > 0 ? i1 + 1 & 15 : i1 - 1 & 15;
      }

      if (k == 95232) {
         if (l > 0) {
            return i1 == 43 ? 0 : i1 + 1;
         } else {
            return i1 == 0 ? 43 : i1 - 1;
         }
      } else {
         throw new RuntimeException(sprkaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("8k\u0000w\b9(x\u0002t\u000e+N"));
      }
   }

   public static int[] spr_u2557__u2328_/* $VF was: spr╗⌨ */(int i) {
      int[] aint1 = new int[2];
      boolean flag = true;
      int[] aint = aint1;
      aint[0] = i + 4096 - 1 >> 13;
      aint[1] = i - (aint[0] << 13);
      return aint;
   }

   public static int[] spr_u2556__u2328_/* $VF was: spr╖⌨ */(int i, int j) {
      int k = i + 127 >> 7;
      int i1;
      if (j == 261888) {
         k = k * 1025 + 2097152 >> 22 & 15;
         i1 = i;
      } else {
         if (j != 95232) {
            throw new RuntimeException(sprjaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018J V(\u0018\bY\"U.\nn"));
         }

         k = k * 11275 + 8388608 >> 24;
         k ^= 43 - k >> 31 & k;
         i1 = i;
      }

      int l = i1 - k * 2 * j;
      l -= 4190208 - l >> 31 & 8380417;
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = l;
      aint[1] = k;
      return aint;
   }
}
