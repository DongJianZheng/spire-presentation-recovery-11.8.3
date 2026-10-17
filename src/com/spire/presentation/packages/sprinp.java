package com.spire.presentation.packages;

import java.util.Comparator;

public final class sprinp implements Comparator<String> {
   public int spr_u3004__u252B_/* $VF was: spr〄┫ */(String s, String s1) {
      if (s == s1) {
         return 0;
      } else if (s == null) {
         return -1;
      } else {
         return s1 == null ? 1 : String.CASE_INSENSITIVE_ORDER.compare(s, s1);
      }
   }
   @Override
   public int compare(String left, String right) { return this.spr_u3004__u252B_(left, right); }
}
