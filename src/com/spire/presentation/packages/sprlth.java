package com.spire.presentation.packages;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;

public class sprlth extends sprsvh {
   private sprale spr_u2031_;

   @Override
   public Collection spr_u257A__u233B_/* $VF was: spr╺⌻ */(sprhd sprhd) throws sprine {
      if (!(sprhd instanceof sprcqe)) {
         return Collections.EMPTY_SET;
      }

      sprcqe sprcqe = (sprcqe)sprhd;
      HashSet hashset = new HashSet();
      hashset.addAll(this.spr_u2031_.spr_u2586__u222C_/* $VF was: spr▆∬ */(sprcqe));
      return hashset;
   }

   @Override
   public void spr_u253A__u233C_/* $VF was: spr┺⌼ */(sprxi sprxi) {
      if (!(sprxi instanceof sprrai)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprrze.spr_u2156__u201C_/* $VF was: spr⅖“ */("fXFBFWC_UW[_@X\u000fFNDN[JBJD\\\u0016BC\\B\u000fTJ\u0016NX\u000f_AE[WAUJ\u0016@P\u000f"))
               .append(sprrai.class.getName())
               .append(".")
               .toString()
         );
      }

      this.spr_u2031_ = new sprale((sprrai)sprxi);
   }
}
