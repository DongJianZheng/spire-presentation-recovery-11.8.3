package com.spire.presentation.packages;

public class sprghr {
   public static int spr_u2585__u2540_/* $VF was: spr▅╀ */(int i, int j) {
      int k = 1;
      if (i < 0) {
         i = -i;
         k = -1;
      }

      if (j < 0) {
         j = -j;
         k = -k;
      }

      long l;
      int i1;
      if (j == 0) {
         l = 2147483647L;
         i1 = k;
      } else {
         l = (((long)i << 16) + (j >> 1)) / j;
         i1 = k;
      }

      return i1 < 0 ? -((int)(l & 4294967295L)) : (int)(l & 4294967295L);
   }

   public static int spr_u2440__u2541_/* $VF was: spr⑀╁ */(int i, int j) {
      int k = 1;
      if (i < 0) {
         i = -i;
         k = -1;
      }

      if (j < 0) {
         j = -j;
         k = -k;
      }

      int l = (int)((long)i * j + 32768L >> 16);
      return k > 0 ? l : -l;
   }

   public static int spr_u2122__u2541_/* $VF was: spr™╁ */(int i) {
      return i & -64;
   }

   public static int spr_u2328__u2541_/* $VF was: spr⌨╁ */(int i) {
      return i + 32 & -64;
   }

   public static int spr_u2102__u2540_/* $VF was: sprℂ╀ */(int i) {
      return i + 63 & -64;
   }
}
