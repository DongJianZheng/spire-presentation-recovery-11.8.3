package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@sprtea
public final class spraoo {
   public static final int spr_u2046_ = 16;
   public static final int spr_u2122_ = 64;
   public static final int spr_u2021_ = 32;
   public static final int spr_u2022_ = 4096;
   public static final int spr_u00AE_ = 2;
   public static final int spr_u00A9_ = 2048;
   public static final int spr_u2019_ = 1;
   public static final int spr_u00B6_ = 8;
   public static final int spr_u201C_ = 1024;
   public static final int spr_u2018_ = 14;
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 128;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 256;
   public static final int spr_u2031_ = 512;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u001eh\u0014");
         case 1:
            return sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0018L9C\tC)P\u001cL\u000eD\u0012P\u0010");
         case 2:
            return sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001fB\u0010r\u0010U\u0005g\u0003r2g\u0001");
         case 4:
            return sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("-G\u0013f\u001cV\u001cg\u0013F>C\r");
         case 8:
            return sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001fB\u0010r\u0010L\u001eo\u001f");
         case 16:
            return sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("-G\u0013f\u001cV\u001co\u0014V\u0018P1K\u0010K\t");
         case 32:
            return sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0014h5g\u0005g=o\u001fc\"r\bj\u0014");
         case 64:
            return sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0018L9C\tC9C\u000eJ\u0018F1K\u0013G>C\r");
         case 128:
            return sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001fB\u0010r\u0010B\u0010u\u0019c\u0015J\u0018h\u0014I\u0017`\u0002c\u0005");
         case 256:
            return sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("-G\u0013f\u001cV\u001cf\u001cQ\u0015G\u0019n\u0014L\u0018");
         case 512:
            return sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0014h5g\u0005g?i\u001fE\u0014h\u0005c\u0003");
         case 1024:
            return sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("-G\u0013f\u001cV\u001ca\u0012O\rM\bL\u0019n\u0014L\u0018");
         case 2048:
            return sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001fB\u0010r\u0010E\u0004u\u0005i\u001cU\u0005g\u0003r2g\u0001");
         case 4096:
            return sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("-G\u0013f\u001cV\u001ca\bQ\tM\u0010g\u0013F>C\r");
         default:
            return sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u001fm\u001fi\u0006hQC\u001c`!j\u0004u!c\u001fB\u0010r\u0010@\u001dg\u0016uQp\u0010j\u0004c_");
      }
   }

   public static int spr_u3027__u2501_/* $VF was: spr〧━ */(Set<String> set) {
      int i = 0;

      Iterator iterator;
      for (Iterator iterator1 = iterator = set.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         String s = (String)iterator.next();
         i |= spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(s);
      }

      return i;
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[14];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 4;
      aint[4] = 8;
      aint[5] = 16;
      aint[6] = 32;
      aint[7] = 64;
      aint[8] = 128;
      aint[9] = 256;
      aint[10] = 512;
      aint[11] = 1024;
      aint[12] = 2048;
      aint[13] = 4096;
      return aint;
   }

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      HashSet hashset = new HashSet();
      if ((0 & i) == 0) {
         hashset.add(sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0012L\u0018"));
      }

      if ((1 & i) == 1) {
         hashset.add(sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0014h5g\u0005g%t\u0010h\u0002`\u001et\u001c"));
      }

      if ((2 & i) == 2) {
         hashset.add(sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("-G\u0013f\u001cV\u001cq\tC\u000fV>C\r"));
      }

      if ((4 & i) == 4) {
         hashset.add(sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001fB\u0010r\u0010C\u001fb2g\u0001"));
      }

      if ((8 & i) == 8) {
         hashset.add(sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("-G\u0013f\u001cV\u001ch\u0012K\u0013"));
      }

      if ((16 & i) == 16) {
         hashset.add(sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001fB\u0010r\u0010K\u0018r\u0014t=o\u001co\u0005"));
      }

      if ((32 & i) == 32) {
         hashset.add(sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0018L9C\tC1K\u0013G.V\u0004N\u0018"));
      }

      if ((64 & i) == 64) {
         hashset.add(sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0014h5g\u0005g5g\u0002n\u0014b=o\u001fc2g\u0001"));
      }

      if ((128 & i) == 128) {
         hashset.add(sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("-G\u0013f\u001cV\u001cf\u001cQ\u0015G\u0019n\u0014L\u0018m\u001bD\u000eG\t"));
      }

      if ((256 & i) == 256) {
         hashset.add(sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001fB\u0010r\u0010B\u0010u\u0019c\u0015J\u0018h\u0014"));
      }

      if ((512 & i) == 512) {
         hashset.add(sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0018L9C\tC3M\u0013a\u0018L\tG\u000f"));
      }

      if ((1024 & i) == 1024) {
         hashset.add(sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001fB\u0010r\u0010E\u001ek\u0001i\u0004h\u0015J\u0018h\u0014"));
      }

      if ((2048 & i) == 2048) {
         hashset.add(sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("-G\u0013f\u001cV\u001ca\bQ\tM\u0010q\tC\u000fV>C\r"));
      }

      if ((4096 & i) == 4096) {
         hashset.add(sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001fB\u0010r\u0010E\u0004u\u0005i\u001cC\u001fb2g\u0001"));
      }

      return hashset;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0012L\u0018");
         case 1:
            return sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0014h5g\u0005g%t\u0010h\u0002`\u001et\u001c");
         case 2:
            return sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("-G\u0013f\u001cV\u001cq\tC\u000fV>C\r");
         case 4:
            return sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001fB\u0010r\u0010C\u001fb2g\u0001");
         case 8:
            return sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("-G\u0013f\u001cV\u001ch\u0012K\u0013");
         case 16:
            return sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001fB\u0010r\u0010K\u0018r\u0014t=o\u001co\u0005");
         case 32:
            return sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0018L9C\tC1K\u0013G.V\u0004N\u0018");
         case 64:
            return sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0014h5g\u0005g5g\u0002n\u0014b=o\u001fc2g\u0001");
         case 128:
            return sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("-G\u0013f\u001cV\u001cf\u001cQ\u0015G\u0019n\u0014L\u0018m\u001bD\u000eG\t");
         case 256:
            return sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001fB\u0010r\u0010B\u0010u\u0019c\u0015J\u0018h\u0014");
         case 512:
            return sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0018L9C\tC3M\u0013a\u0018L\tG\u000f");
         case 1024:
            return sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001fB\u0010r\u0010E\u001ek\u0001i\u0004h\u0015J\u0018h\u0014");
         case 2048:
            return sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("-G\u0013f\u001cV\u001ca\bQ\tM\u0010q\tC\u000fV>C\r");
         case 4096:
            return sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001fB\u0010r\u0010E\u0004u\u0005i\u001cC\u001fb2g\u0001");
         default:
            return sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0013I\u0013M\nL]g\u0010D-N\bQ-G\u0013f\u001cV\u001cd\u0011C\u001aQ]T\u001cN\bGS");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u001eh\u0014").equals(s)) {
         return 0;
      } else if (sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0018L9C\tC)P\u001cL\u000eD\u0012P\u0010").equals(s)) {
         return 1;
      } else if (sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001fB\u0010r\u0010U\u0005g\u0003r2g\u0001").equals(s)) {
         return 2;
      } else if (sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("-G\u0013f\u001cV\u001cg\u0013F>C\r").equals(s)) {
         return 4;
      } else if (sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001fB\u0010r\u0010L\u001eo\u001f").equals(s)) {
         return 8;
      } else if (sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("-G\u0013f\u001cV\u001co\u0014V\u0018P1K\u0010K\t").equals(s)) {
         return 16;
      } else if (sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0014h5g\u0005g=o\u001fc\"r\bj\u0014").equals(s)) {
         return 32;
      } else if (sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0018L9C\tC9C\u000eJ\u0018F1K\u0013G>C\r").equals(s)) {
         return 64;
      } else if (sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001fB\u0010r\u0010B\u0010u\u0019c\u0015J\u0018h\u0014I\u0017`\u0002c\u0005").equals(s)) {
         return 128;
      } else if (sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("-G\u0013f\u001cV\u001cf\u001cQ\u0015G\u0019n\u0014L\u0018").equals(s)) {
         return 256;
      } else if (sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0014h5g\u0005g?i\u001fE\u0014h\u0005c\u0003").equals(s)) {
         return 512;
      } else if (sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("-G\u0013f\u001cV\u001ca\u0012O\rM\bL\u0019n\u0014L\u0018").equals(s)) {
         return 1024;
      } else if (sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001fB\u0010r\u0010E\u0004u\u0005i\u001cU\u0005g\u0003r2g\u0001").equals(s)) {
         return 2048;
      } else if (sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("-G\u0013f\u001cV\u001ca\bQ\tM\u0010g\u0013F>C\r").equals(s)) {
         return 4096;
      } else {
         throw new IllegalArgumentException(
            sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("$h\u001ah\u001eq\u001f&4k\u0017V\u001ds\u0002V\u0014h5g\u0005g7j\u0010a\u0002&\u001fg\u001cc_")
         );
      }
   }
}
