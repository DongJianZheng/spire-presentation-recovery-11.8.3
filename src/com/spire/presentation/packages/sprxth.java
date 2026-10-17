package com.spire.presentation.packages;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;

public class sprxth extends sprsvh {
   private sprale spr_u2031_;

   @Override
   public Collection spr_u257A__u233B_/* $VF was: spr╺⌻ */(sprhd sprhd) throws sprine {
      if (!(sprhd instanceof spryue)) {
         return Collections.EMPTY_SET;
      }

      spryue spryue = (spryue)sprhd;
      HashSet hashset;
      (hashset = new HashSet()).addAll(this.spr_u2031_.spr_u2580__u222C_/* $VF was: spr▀∬ */(spryue));
      hashset.addAll(this.spr_u2031_.spr_u21C7__u222C_/* $VF was: spr⇇∬ */(spryue));
      hashset.addAll(this.spr_u2031_.spr_u2591__u222C_/* $VF was: spr░∬ */(spryue));
      return hashset;
   }

   @Override
   public void spr_u253A__u233C_/* $VF was: spr┺⌼ */(sprxi sprxi) {
      if (!(sprxi instanceof sprrai)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("sdS~SkVc@kNcUd\u001az[x[g_~_xI*W\u007fI~\u001ah_*[d\u001acTyNkTi_*Ul\u001a"))
               .append(sprrai.class.getName())
               .append(".")
               .toString()
         );
      }

      this.spr_u2031_ = new sprale((sprrai)sprxi);
   }
}
