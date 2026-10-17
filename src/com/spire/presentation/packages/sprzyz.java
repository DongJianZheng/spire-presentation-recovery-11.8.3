package com.spire.presentation.packages;

@sprtea
public final class sprzyz {
   public static final int spr_u00B6_ = 1;
   public static final int spr_u201C_ = 1;
   public static final int spr_u2018_ = 5;
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 7;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[7];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 1;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("w*H,S%");
         case 1:
            return sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015U\"QeHep R$A)@");
         case 2:
            return "TopMargin";
         case 3:
            return "BottomMargin";
         case 4:
            return sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("s%I\"^.w*H,S%");
         case 5:
            return sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("{0@6]!Q\bU7S,Z");
         default:
            return sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eT T$M%\u001a\u0019_'[?S=_\u0003_\"]#NkL*V>_e");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bU7S,Z");
         case 1:
            return sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("j*].\u001a7\u001a\u000f_-[>V?");
         case 2:
            return "TopMargin";
         case 3:
            return "BottomMargin";
         case 4:
            return sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fZ6]!Q\bU7S,Z");
         case 5:
            return sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004O?I\"^.w*H,S%");
         default:
            return sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("a+_+[2Zef X$@,B | ]\"\\1\u00143U)A \u001a");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("w*H,S%").equals(s)) {
         return 0;
      } else if (sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015U\"Q").equals(s)) {
         return 1;
      } else if ("TopMargin".equals(s)) {
         return 2;
      } else if ("BottomMargin".equals(s)) {
         return 3;
      } else if (sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("s%I\"^.w*H,S%").equals(s)) {
         return 4;
      } else if (sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("{0@6]!Q\bU7S,Z").equals(s)) {
         return 5;
      } else if ("Default".equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("o%Q%U<Tkh.V*N\"L.r.S,R?\u001a%[&_e"));
      }
   }
}
