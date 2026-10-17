package com.spire.presentation.packages;

import com.spire.presentation.data.table.DataColumn;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@sprtea
public final class sprimo {
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 6;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 4;

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      HashSet hashset = new HashSet();
      if ((1 & i) == 1) {
         hashset.add(DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u001d\u001d\u0002\u00177\u001b\u0016\u0007\u0003\u0017"));
      }

      if ((2 & i) == 2) {
         hashset.add(sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u000f\u0002\u00038\t"));
      }

      if ((4 & i) == 4) {
         hashset.add(DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0017\u000b\u001b\u0014\u0000%\u001d"));
      }

      if ((6 & i) == 6) {
         hashset.add(sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\t\u001a\u00038\t"));
      }

      return hashset;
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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1:

            return DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u001d\u001d\u0002\u00177\u001b\u0016\u0007\u0003\u0017");
         case 2:
            return sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u000f\u0002\u00038\t");
         case 3:
         case 5:
         default:
            return DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "'\u001f\u0019\u001f\u001d\u0006\u001cQ5\u0015\u001b!\u001d\u001d\u000b!\u001d\u0018\u001c\u0005&\b\u0002\u0014R\u0007\u0013\u001d\u0007\u0014\\"
            );
         case 4:
            return DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0017\u000b\u001b\u0014\u0000%\u001d");
         case 6:
            return sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\t\u001a\u00038\t");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 1:

            return sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\u0000\t\u001f\u0003*\u000f\u000b\u0013\u001e\u0003");
         case 2:
            return DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u001b\u001f\u0017%\u001d");
         case 3:
         case 5:
         default:
            return sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "3\u0002\r\u0002\t\u001b\bL!\b\u000f<\t\u0000\u001f<\t\u0005\b\u00182\u0015\u0016\tF\u001a\u0007\u0000\u0013\tH"
            );
         case 4:
            return sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u0003\u0016\u000f\t\u00148\t");
         case 6:
            return DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u001d\u0007\u0017%\u001d");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2, 4, 6};
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u001d\u001d\u0002\u00177\u001b\u0016\u0007\u0003\u0017").equals(s)) {
         return 1;
      } else if (sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u000f\u0002\u00038\t").equals(s)) {
         return 2;
      } else if (DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0017\u000b\u001b\u0014\u0000%\u001d").equals(s)) {
         return 4;
      } else if (sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\t\u001a\u00038\t").equals(s)) {
         return 6;
      } else {
         throw new IllegalArgumentException(
            DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "$\u001c\u001a\u001c\u001e\u0005\u001fR6\u0016\u0018\"\u001e\u001e\b\"\u001e\u001b\u001f\u0006%\u000b\u0001\u0017Q\u001c\u0010\u001f\u0014\\"
            )
         );
      }
   }
}
