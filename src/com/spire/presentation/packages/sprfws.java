package com.spire.presentation.packages;

public final class sprfws {
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 1;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("}|glwvuz}vw").equals(s)) {
         return 0;
      } else if (sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0006`\u0014d\ta\t\u0003").equals(s)) {
         return 1;
      } else if (sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("{cdq`lel\u0000").equals(s)) {
         return 2;
      } else if (sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0006`\u0014d\ta\t\u0004\ta\t\u0003").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("f]X]\\D]\u0013Cl{G^_cFQ_Z@[dVQqA\\D@VA`FCC\\AG\u0013]R^V\u001d"));
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0019c\ts\u0013q\u001fy\u0013s");
         case 1:
            return sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("{cdq`lel\u0007");
         case 2:
            return sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0006`\u0014d\ta\t\u0004");
         case 3:
            return sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("{cdq`lel\u0000lel\u0007");
         default:
            return sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("b8\\8X!YvG\t\u007f\"Z:g#U:^%_\u0001R4u$X!D3E\u0005B&G9E\"\u0017 V:B3\u0019");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\\GwVUZ]VW");
         case 1:
            return sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("_&@4D\u0000\u0003");
         case 2:
            return sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("[CDQ@e\u0000");
         case 3:
            return sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("_&@4D\u0000\u0004 \u0003");
         default:
            return sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("f]X]\\D]\u0013Cl{G^_cFQ_Z@[dVQqA\\D@VA`FCC\\AG\u0013ER_FV\u001d");
      }
   }
}
