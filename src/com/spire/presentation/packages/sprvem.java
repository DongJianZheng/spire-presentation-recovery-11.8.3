package com.spire.presentation.packages;

import java.io.IOException;

public class sprvem extends spraam {
   @Override
   public sprxgf spr_u2524__u2501_/* $VF was: spr┤━ */(sprlem sprlem, String s) {
      if (s.length() != 0 && s.charAt(0) == '#') {
         try {
            return this.spr_u00AE__u21AE_/* $VF was: spr®↮ */(s, 1);
         } catch (IOException ioexception) {
            throw new RuntimeException(
               new StringBuilder()
                  .insert(0, spruuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("N4CrYu_0N:I0\r#L9X0\r3B'\r:D1\r"))
                  .append(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */())
                  .toString()
            );
         }
      } else {
         if (s.length() != 0 && s.charAt(0) == '\\') {
            s = s.substring(1);
         }

         if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprebm.spr_u232B_) || sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprebm.spr_u224C_)) {
            return new sprnrm(s);
         } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprebm.spr_u2020_)) {
            return new sprkxm(s);
         } else {
            return !sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprebm.spr_u2243_)
                  && !sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprebm.spr_u2019_)
                  && !sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprebm.spr_u222B_)
                  && !sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprebm.spr_u203B_)
               ? new spraen(s)
               : new sprldn(s);
         }
      }
   }
}
