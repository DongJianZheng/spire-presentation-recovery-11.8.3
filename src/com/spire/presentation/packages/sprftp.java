package com.spire.presentation.packages;

@sprtea
public final class sprftp {
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 1;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("y$B5E [");
         case 1:
            return sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0002{");
         case 2:
            return sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0015e");
         default:
            return sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003Y=Y9@8\u0017\u0012^$R5C?X8V:x R$E?S3d\"V\"B%\u0017 V:B3\u0019");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("y$B5E [");
         case 1:
            return sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0002{");
         case 2:
            return sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0015e");
         default:
            return sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003Y=Y9@8\u0017\u0012^$R5C?X8V:x R$E?S3d\"V\"B%\u0017 V:B3\u0019");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("y$B5E [").equals(s)) {
         return 0;
      } else if (sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0002{").equals(s)) {
         return 1;
      } else if (sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0015e").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("b8\\8X!Yvs?E3T\"^9Y7[\u0019A3E$^2R\u0005C7C#DvY7Z3\u0019"));
      }
   }
}
