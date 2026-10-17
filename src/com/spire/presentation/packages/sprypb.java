package com.spire.presentation.packages;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;

public class sprypb extends sprwlb {
   private sprmua spr_u2031_;

   @Override
   public Collection spr_u2159__u2030_/* $VF was: spr⅙‰ */(sprb sprb) throws sprzwa {
      if (!(sprb instanceof sprgva)) {
         return Collections.EMPTY_SET;
      } else {
         sprgva sprgva = (sprgva)sprb;
         HashSet hashset = new HashSet();
         if (sprgva.spr_u2583__u201C_/* $VF was: spr▃“ */()) {
            hashset.addAll(this.spr_u2031_.spr_u00AC__u201C_/* $VF was: spr¬“ */(sprgva));
            return hashset;
         } else {
            hashset.addAll(this.spr_u2031_.spr_u00AC__u201C_/* $VF was: spr¬“ */(sprgva));
            hashset.addAll(this.spr_u2031_.spr_u250B__u201C_/* $VF was: spr┋“ */(sprgva));
            hashset.addAll(this.spr_u2031_.spr_u2545__u201C_/* $VF was: spr╅“ */(sprgva));
            hashset.addAll(this.spr_u2031_.spr_u21AE__u201C_/* $VF was: spr↮“ */(sprgva));
            hashset.addAll(this.spr_u2031_.spr_u215A__u2019_/* $VF was: spr⅚’ */(sprgva));
            return hashset;
         }
      }
   }

   @Override
   public void spr_u2510__u2031_/* $VF was: spr┐‱ */(sprw sprw) {
      if (!(sprw instanceof sprblb)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprgad.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "{\u0004[\u001e[\u000b^\u0003H\u000bF\u0003]\u0004\u0012\u001aS\u0018S\u0007W\u001eW\u0018AJ_\u001fA\u001e\u0012\bWJS\u0004\u0012\u0003\\\u0019F\u000b\\\tWJ]\f\u0012"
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
