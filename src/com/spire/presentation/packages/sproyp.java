package com.spire.presentation.packages;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public final class sproyp {
   private final Map<String, Set<sprvrp>> spr_u2031_ = new LinkedHashMap<>();

   public sprhyp spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprhyp(this, null);
   }

   public sproyp spr_u322C__u20DD__u2534_/* $VF was: spr㈬⃝┴ */(String s, String... astring) {
      if (s == null) {
         throw new IllegalArgumentException(sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("e<~'c2`6-n0sc&a?"));
      }

      LinkedHashSet linkedhashset = new LinkedHashSet();
      Set set;
      if ((set = this.spr_u2031_.put(s, Collections.unmodifiableSet(linkedhashset))) != null) {
         linkedhashset.addAll(set);
      }

      String[] astring1 = astring;
      int i = astring.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         String s1;
         if (!(s1 = astring1[j]).startsWith(sprcxm.spr_u2156__u201C_/* $VF was: spr⅖“ */("*J8\u0013v"))) {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("}:c ->x ys~'l!ysz:y;-t~;lb\"t7s")).append(s1).toString()
            );
         }

         sprvrp sprvrp;
         if ((sprvrp = com.spire.presentation.packages.sprvrp.spr_u322C__u20DD__u2536_/* $VF was: spr㈬⃝┶ */(s1.substring(sprcxm.spr_u2156__u201C_/* $VF was: spr⅖“ */("*J8\u0013v").length()))) == null) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("#d=~s`&~'-1hso2~6;g7s")).append(s1).toString());
         }

         j++;
         linkedhashset.add(sprvrp);
      }

      return this;
   }

   public static java.util.Map spr_u2153__u2534_(com.spire.presentation.packages.sproyp arg0) {
      java.util.Map recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }
}
