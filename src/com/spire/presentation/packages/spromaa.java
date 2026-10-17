package com.spire.presentation.packages;

public final class spromaa {
   public static final int spr_u201C_ = 0;
   public static final int spr_u2018_ = 6;
   public static final int spr_u2020_ = 5;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 4;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Horizontal";
         case 1:
            return "Vertical";
         case 2:
            return sprmuea.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\nw\u0004y\rw\u000fC\u0013");
         case 3:
            return sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Hsm}ctmvHu{t");
         case 4:
            return sprmuea.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0011y\u000eU\fd\rs\u0011");
         case 5:
            return sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("JhcwO\u007fbnih");
         default:
            return sprmuea.spr_u2156__u201C_/* $VF was: spr⅖“ */("6x\bx\fa\r6$d\u0002r\ns\rb0~\u0002r\nx\u0004E\u0017o\u000fsC`\u0002z\u0016sM");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Horizontal";
         case 1:
            return "Vertical";
         case 2:
            return sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Hsm}ctmvYj");
         case 3:
            return sprmuea.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\nw\u0004y\rw\u000fR\fa\r");
         case 4:
            return sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("JhcwOu~tih");
         case 5:
            return sprmuea.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0011y\u000eU\u0006x\u0017s\u0011");
         default:
            return sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Obqbu{t,]~{hsitxId{hsb}_nuvi:z{`oi4");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[6];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Horizontal".equals(s)) {
         return 0;
      } else if ("Vertical".equals(s)) {
         return 1;
      } else if (sprmuea.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\nw\u0004y\rw\u000fC\u0013").equals(s)) {
         return 2;
      } else if (sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Hsm}ctmvHu{t").equals(s)) {
         return 3;
      } else if (sprmuea.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0011y\u000eU\fd\rs\u0011").equals(s)) {
         return 4;
      } else if (sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("JhcwO\u007fbnih").equals(s)) {
         return 5;
      } else {
         throw new IllegalArgumentException(
            sprmuea.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\r}\ry\u0014xCQ\u0011w\u0007\u007f\u0006x\u0017E\u000bw\u0007\u007f\rq0b\u001az\u00066\rw\u000esM")
         );
      }
   }
}
