package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class sprflb {
   private static Set spr_u201C_ = new HashSet();
   private static Set spr_u2018_ = new HashSet();
   private static Set spr_u2020_ = new HashSet();
   private static Set spr_u2026_ = new HashSet();
   private static Set spr_u203C_ = new HashSet();
   private static Map spr_u201D_ = new HashMap();
   private static Set spr_u2031_ = new HashSet();

   static {
      spr_u201C_.add("MD5");
      spr_u201C_.add(sprm.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      spr_u203C_.add("SHA1");
      spr_u203C_.add("SHA-1");
      spr_u203C_.add(sprdh.spr_u00A9_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      spr_u2020_.add(sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("0T\".Q("));
      spr_u2020_.add("SHA-224");
      spr_u2020_.add(sprdg.spr_uFE34_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      spr_u2031_.add("SHA256");
      spr_u2031_.add("SHA-256");
      spr_u2031_.add(sprdg.spr_u201C_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      spr_u2018_.add("SHA384");
      spr_u2018_.add("SHA-384");
      spr_u2018_.add(sprdg.spr_u00B6_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      spr_u2026_.add("SHA512");
      spr_u2026_.add("SHA-512");
      spr_u2026_.add(sprdg.spr_u2122_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      spr_u201D_.put("MD5", sprm.spr_u2022_);
      spr_u201D_.put(sprm.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprm.spr_u2022_);
      spr_u201D_.put("SHA1", sprdh.spr_u00A9_);
      spr_u201D_.put("SHA-1", sprdh.spr_u00A9_);
      spr_u201D_.put(sprdh.spr_u00A9_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprdh.spr_u00A9_);
      spr_u201D_.put(sprvmz.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u0019]c.e"), sprdg.spr_uFE34_);
      spr_u201D_.put("SHA-224", sprdg.spr_uFE34_);
      spr_u201D_.put(sprdg.spr_uFE34_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprdg.spr_uFE34_);
      spr_u201D_.put("SHA256", sprdg.spr_u201C_);
      spr_u201D_.put("SHA-256", sprdg.spr_u201C_);
      spr_u201D_.put(sprdg.spr_u201C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprdg.spr_u201C_);
      spr_u201D_.put("SHA384", sprdg.spr_u00B6_);
      spr_u201D_.put("SHA-384", sprdg.spr_u00B6_);
      spr_u201D_.put(sprdg.spr_u00B6_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprdg.spr_u00B6_);
      spr_u201D_.put("SHA512", sprdg.spr_u2122_);
      spr_u201D_.put("SHA-512", sprdg.spr_u2122_);
      spr_u201D_.put(sprdg.spr_u2122_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprdg.spr_u2122_);
   }

   public static boolean spr_u2532__u2022_/* $VF was: spr┲• */(String s, String s1) {
      return spr_u203C_.contains(s) && spr_u203C_.contains(s1)
         || spr_u2020_.contains(s) && spr_u2020_.contains(s1)
         || spr_u2031_.contains(s) && spr_u2031_.contains(s1)
         || spr_u2018_.contains(s) && spr_u2018_.contains(s1)
         || spr_u2026_.contains(s) && spr_u2026_.contains(s1)
         || spr_u201C_.contains(s) && spr_u201C_.contains(s1);
   }

   public static sprlc spr_u257B__u2022_/* $VF was: spr╻• */(String s) {
      s = sprywa.spr_u2543__u201D_/* $VF was: spr╃” */(s);
      if (spr_u203C_.contains(s)) {
         return new sprlid();
      } else if (spr_u201C_.contains(s)) {
         return new sprfmd();
      } else if (spr_u2020_.contains(s)) {
         return new sprued();
      } else if (spr_u2031_.contains(s)) {
         return new sprtfd();
      } else if (spr_u2018_.contains(s)) {
         return new sproed();
      } else {
         return spr_u2026_.contains(s) ? new sprvhd() : null;
      }
   }

   public static sprtzd spr_u215B__u2031_/* $VF was: spr⅛‱ */(String s) {
      return (sprtzd)spr_u201D_.get(s);
   }
}
