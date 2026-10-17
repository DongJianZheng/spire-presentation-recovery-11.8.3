package com.spire.presentation.packages;

import java.util.Iterator;

public class sprauca {
   private final sprmy spr_u201D_ = sprkeda.spr_u2587__u2159_/* $VF was: spr▇⅙ */();
   private final sprvz spr_u2031_;

   public sprww spr_u2591__u21A0_/* $VF was: spr░↠ */() {
      return sprkeda.spr_u233E__u2159_/* $VF was: spr⌾⅙ */(this.spr_u2031_);
   }

   public sprww spr_uFE3B__u215B_/* $VF was: spr︻⅛ */(sprhuca sprhuca) {
      sprvz sprvz;
      return (sprvz = (sprvz)this.spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprhuca)) == null
         ? sprkeda.spr_u2587__u2158_/* $VF was: spr▇⅘ */()
         : sprkeda.spr_u233E__u2159_/* $VF was: spr⌾⅙ */(sprvz);
   }

   public sprauca(sprjuca sprjuca) {
      this.spr_u2031_ = sprkeda.spr_u222C__u2159_/* $VF was: spr∬⅙ */(1);
      this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprjuca);
      sprhuca sprhuca = sprjuca.spr_u257A__u215A_/* $VF was: spr╺⅚ */();
      this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprhuca, this.spr_u2031_);
   }

   public sprauca(sprww sprww) {
      Iterator iterator;
      for (Iterator iterator1 = iterator = sprww.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprjuca sprjuca;
         sprhuca sprhuca = (sprjuca = (sprjuca)iterator.next()).spr_u257A__u215A_/* $VF was: spr╺⅚ */();
         sprvz sprvzx;
         if ((sprvzx = (sprvz)this.spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprhuca)) == null) {
            sprvz sprvzx__local34_19;
            sprvzx__local34_19 = sprvzx__local34_19 = sprkeda.spr_u222C__u2159_/* $VF was: spr∬⅙ */(1);
            this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprhuca, sprvzx__local34_19);
         }

         sprvzx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprjuca);
      }

      this.spr_u2031_ = sprkeda.spr_u233E__u2159_/* $VF was: spr⌾⅙ */(sprww);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public sprjuca spr_u3181__u215A_/* $VF was: sprㆁ⅚ */(sprhuca sprhuca) {
      sprvz sprvz;
      return (sprvz = (sprvz)this.spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprhuca)) == null ? null : (sprjuca)sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
   }
}
