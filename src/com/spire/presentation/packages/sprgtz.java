package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@sprtea
public final class sprgtz {
   public static final int spr_u2018_ = 8;
   public static final int spr_u2020_ = 5;
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 2;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u000f\n\u0005").equals(s)) {
         return 0;
      } else if (sprpgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("+d\u0012M\fo\u0000C\u0017d\u0004j").equals(s)) {
         return 1;
      } else if (sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0005\u0019\u000b\u0015\u0010\"\u0016\u0005\u0005\u000b").equals(s)) {
         return 2;
      } else if (sprpgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("#h\u0017r\u0011Q\u0004s\u0004f\u0017`\u0015i)h\u000bd").equals(s)) {
         return 4;
      } else if (sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0005\u0013\u00100\u0005\u0012\u0005\u0007\u0016\u0001\u0014\b(\t\n\u0005").equals(s)) {
         return 8;
      } else {
         throw new IllegalArgumentException(sprpgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("0o\u000eo\nv\u000b!1d\u001du)h\u000bd1x\u0015dEo\u0004l\u0000/"));
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 4;
      aint[4] = 8;
      return aint;
   }

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      Set set = new HashSet();
      if ((0 & i) == 0) {
         set.add(sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u000f\n\u0005"));
      }

      if ((1 & i) == 1) {
         set.add(sprpgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("+d\u0012M\fo\u0000C\u0017d\u0004j"));
      }

      if ((2 & i) == 2) {
         set.add(sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0005\u0019\u000b\u0015\u0010\"\u0016\u0005\u0005\u000b"));
      }

      if ((4 & i) == 4) {
         set.add(sprpgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("#h\u0017r\u0011Q\u0004s\u0004f\u0017`\u0015i)h\u000bd"));
      }

      if ((8 & i) == 8) {
         set.add(sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0005\u0013\u00100\u0005\u0012\u0005\u0007\u0016\u0001\u0014\b(\t\n\u0005"));
      }

      return set;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprpgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("+n\u000bd");
         case 1:
            return sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u0005\u0013,\r\u000e\u0001\"\u0016\u0005\u0005\u000b");
         case 2:
            return sprpgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0004x\nt\u0011C\u0017d\u0004j");
         case 3:
         case 5:
         case 6:
         case 7:
         default:
            return sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "5\n\u000b\n\u000f\u0013\u000eD4\u0001\u0018\u0010,\r\u000e\u00014\u001d\u0010\u0001@\u0012\u0001\b\u0015\u0001N"
            );
         case 4:
            return sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\t\u0016\u0013\u00100\u0005\u0012\u0005\u0007\u0016\u0001\u0014\b(\t\n\u0005");
         case 8:
            return sprpgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0004r\u0011Q\u0004s\u0004f\u0017`\u0015i)h\u000bd");
      }
   }

   public static int spr_u3027__u2501_/* $VF was: spr〧━ */(Set<String> set) {
      int i = 0;

      Iterator a;
      for (Iterator iterator1 = a = set.iterator(); iterator1.hasNext(); iterator1 = a) {
         String s = (String)a.next();
         i |= spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(s);
      }

      return i;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprpgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("+n\u000bd");
         case 1:
            return sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u0005\u0013,\r\u000e\u0001\"\u0016\u0005\u0005\u000b");
         case 2:
            return sprpgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0004x\nt\u0011C\u0017d\u0004j");
         case 3:
         case 5:
         case 6:
         case 7:
         default:
            return sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "5\n\u000b\n\u000f\u0013\u000eD4\u0001\u0018\u0010,\r\u000e\u00014\u001d\u0010\u0001@\u0012\u0001\b\u0015\u0001N"
            );
         case 4:
            return sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\t\u0016\u0013\u00100\u0005\u0012\u0005\u0007\u0016\u0001\u0014\b(\t\n\u0005");
         case 8:
            return sprpgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0004r\u0011Q\u0004s\u0004f\u0017`\u0015i)h\u000bd");
      }
   }
}
