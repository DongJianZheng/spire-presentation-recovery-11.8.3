package com.spire.presentation.packages;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;

public class spryob extends sprwlb {
   private sprmua spr_u2031_;

   @Override
   public Collection spr_u2159__u2030_/* $VF was: spr⅙‰ */(sprb sprb) throws sprzwa {
      if (!(sprb instanceof sprkna)) {
         return Collections.EMPTY_SET;
      }

      sprkna sprkna = (sprkna)sprb;
      HashSet hashset;
      (hashset = new HashSet()).addAll(this.spr_u2031_.spr_u2556__u201C_/* $VF was: spr╖“ */(sprkna));
      hashset.addAll(this.spr_u2031_.spr_u258A__u201C_/* $VF was: spr▊“ */(sprkna));
      hashset.addAll(this.spr_u2031_.spr_u232E__u201C_/* $VF was: spr⌮“ */(sprkna));
      return hashset;
   }

   @Override
   public void spr_u2510__u2031_/* $VF was: spr┐‱ */(sprw sprw) {
      if (!(sprw instanceof sprblb)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "=:\u001d \u001d5\u0018=\u000e5\u0000=\u001b:T$\u0015&\u00159\u0011 \u0011&\u0007t\u0019!\u0007 T6\u0011t\u0015:T=\u001a'\u00005\u001a7\u0011t\u001b2T"
                  )
               )
               .append(sprblb.class.getName())
               .append(".")
               .toString()
         );
      }

      this.spr_u2031_ = new sprmua((sprblb)sprw);
   }
}
