package com.spire.presentation.packages;

@sprtea
public final class sprhap {
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = -1;
   public static final int spr_u2031_ = 2;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case -1:

            return sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("0X\u000eX\nA\u000b");
         case 0:
         case 3:
         default:
            return sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("0X\u000eX\nA\u000b\u0016&U\fB\u0011q\u0017Y\u0010FVy\u0015BE@\u0004Z\u0010SK");
         case 1:
            return sprhhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004t\"u%s/}s^");
         case 2:
            return sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u000bU\n[\u0015D\u0000E\u0016S\u0001");
         case 4:
            return sprhhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007s-v#s5i");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case -1:

            return sprhhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("O/q/u6t");
         case 0:
         case 3:
         default:
            return sprhhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("O/q/u6taY\"s5n\u0006h.o1)\u000ej5:7{-o$4");
         case 1:
            return sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u000bU\nR\fX\u0002\u0004!");
         case 2:
            return sprhhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014t\"u,j3\u007f2i$~");
         case 4:
            return sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\fZ\tT\fB\u0016");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("0X\u000eX\nA\u000b").equals(s)) {
         return -1;
      } else if (sprhhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004t\"u%s/}s^").equals(s)) {
         return 1;
      } else if (sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u000bU\n[\u0015D\u0000E\u0016S\u0001").equals(s)) {
         return 2;
      } else if (sprhhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007s-v#s5i").equals(s)) {
         return 4;
      } else {
         throw new IllegalArgumentException(
            sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u000b]\u000bY\u0012XEu\u0006_\u0011B\"D\nC\u0015\u0005*F\u0011\u0016\u000bW\bSK")
         );
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = -1;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 4;
      return aint;
   }
}
