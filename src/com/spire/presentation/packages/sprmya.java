package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class sprmya {
   private static final Map spr_u203C_ = new HashMap();
   private static final Set spr_u201D_ = new HashSet();
   private static final Set spr_u2031_ = new HashSet();

   static {
      spr_u2031_.add(sprm.spr_u2242__uFEFF__u2014_);
      spr_u2031_.add(sprm.spr_u2447_);
      spr_u2031_.add(sprm.spr_u2339_);
      spr_u2031_.add(sprm.spr_u2031_);
      spr_u2031_.add(sprm.spr_u00B6_);
      spr_u2031_.add(sprm.spr_u2243_);
      spr_u201D_.add(sprm.spr_u2524_);
      spr_u201D_.add(sprm.spr_u246B_);
      spr_u201D_.add(sprdg.spr_u224C_);
      spr_u201D_.add(sprdg.spr_u2019_);
      spr_u201D_.add(sprdg.spr_u2022_);
      spr_u203C_.put(sprm.spr_u246B_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u203C_.put(sprdg.spr_u224C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u203C_.put(sprdg.spr_u2019_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u203C_.put(sprdg.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
   }

   public static boolean spr_u2584__u2042_/* $VF was: spr▄⁂ */(sprtzd sprtzd) {
      return spr_u201D_.contains(sprtzd);
   }

   public static boolean spr_u203B__u203B_/* $VF was: spr※※ */(sprtzd sprtzd) {
      return sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */().startsWith(sprm.spr_u2525_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }

   public static boolean spr_u2026__u203B_/* $VF was: spr…※ */(sprtzd sprtzd) {
      return spr_u2031_.contains(sprtzd);
   }

   public static int spr_u2501__u203B_/* $VF was: spr━※ */(String s) {
      if (!spr_u203C_.containsKey(s)) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprakia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007ZI^\fLIF\u0000O\f\u0015\u000fZ\u001b\u0015\bY\u000eZ\u001b\\\u001d]\u0004\u000fI"))
               .append(s)
               .toString()
         );
      } else {
         return (Integer)spr_u203C_.get(s);
      }
   }
}
