package com.spire.presentation.packages;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;

public class sprbjb extends sprwlb {
   private sprmua spr_u2031_;

   @Override
   public Collection spr_u2159__u2030_/* $VF was: spr⅙‰ */(sprb sprb) throws sprzwa {
      if (!(sprb instanceof sprcwa)) {
         return Collections.EMPTY_SET;
      }

      sprcwa sprcwa = (sprcwa)sprb;
      HashSet hashset = new HashSet();
      hashset.addAll(this.spr_u2031_.spr_u215A__u201C_/* $VF was: spr⅚“ */(sprcwa));
      return hashset;
   }

   @Override
   public void spr_u2510__u2031_/* $VF was: spr┐‱ */(sprw sprw) {
      if (!(sprw instanceof sprblb)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "!T\u0001N\u0001[\u0004S\u0012[\u001cS\u0007THJ\tH\tW\rN\rH\u001b\u001a\u0005O\u001bNHX\r\u001a\tTHS\u0006I\u001c[\u0006Y\r\u001a\u0007\\H"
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
