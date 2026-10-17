package com.spire.presentation.packages;

import java.io.IOException;

public class sprsde extends sprqje {
   @Override
   public sprvva spr_u322B__u20E1__u21AE_/* $VF was: spr㈫⃡↮ */(sprtzd sprtzd, String s) {
      if (s.length() != 0 && s.charAt(0) == '#') {
         try {
            return this.spr_u00AE__u21AE_/* $VF was: spr®↮ */(s, 1);
         } catch (IOException ioexception) {
            throw new RuntimeException(
               new StringBuilder()
                  .insert(0, sprulg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006#\u000be\u0011b\u0017'\u0006-\u0001'E4\u0004.\u0010'E$\n0E-\f&E"))
                  .append(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */())
                  .toString()
            );
         }
      } else {
         if (s.length() != 0 && s.charAt(0) == '\\') {
            s = s.substring(1);
         }

         if (sprtzd.equals(spruib.spr_u2013_) || sprtzd.equals(spruib.spr_u222D_)) {
            return new sprcae(s);
         } else if (sprtzd.equals(spruib.spr_u21AE_)) {
            return new spruqe(s);
         } else {
            return !sprtzd.equals(spruib.spr_u2020_) && !sprtzd.equals(spruib.spr_u00A9_) && !sprtzd.equals(spruib.spr_u06E9_) && !sprtzd.equals(spruib.spr_u232D_)
               ? new sprxte(s)
               : new spraoe(s);
         }
      }
   }
}
