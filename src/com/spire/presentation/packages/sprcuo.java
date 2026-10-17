package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprcuo extends sproyo {
   private spriqo[] spr_u201D_;
   private sprzhp spr_u2031_;

   @Override
   public void spr_u2158__u2525_/* $VF was: spr⅘┥ */(sprvrx sprvrx) {
      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u251C__u251E_/* $VF was: spr├┞ */().spr_u2546__u2525_/* $VF was: spr╆┥ */().iterator(); iterator1.hasNext(); iterator1 = iterator) {
         int i = (Integer)iterator.next();
         int j = this.spr_u251C__u251E_/* $VF was: spr├┞ */().spr_u2520__u2525_/* $VF was: spr┠┥ */(i);
         sprvrx.spr_u2500__u2584_/* $VF was: spr─▄ */((sprqq)sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2122__u251E_/* $VF was: spr™┞ */()[j].spr_u2031_).iterator());
      }
   }

   public void spr_u2544__u2525_/* $VF was: spr╄┥ */(sprzhp sprzhp) {
      this.spr_u2031_ = sprzhp;
   }

   public sprzhp spr_u251C__u251E_/* $VF was: spr├┞ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u2521__u251E_/* $VF was: spr┡┞ */(sprlt sprlt, int i, int j) {
      int k;
      if ((k = this.spr_u251C__u251E_/* $VF was: spr├┞ */().spr_u2520__u2525_/* $VF was: spr┠┥ */(sprlt.spr_u2534_/* $VF was: spr┴ */(i))) > -1) {
         spriqo spriqo = this.spr_u2122__u251E_/* $VF was: spr™┞ */()[k];
         sprlt.spr_u2536__u00AC_/* $VF was: spr┶¬ */(i, spriqo.spr_u2031_);
         return true;
      } else {
         return false;
      }
   }

   public void spr_u2501__u2525_/* $VF was: spr━┥ */(spriqo[] aspriqo) {
      this.spr_u201D_ = aspriqo;
   }

   public spriqo[] spr_u2122__u251E_/* $VF was: spr™┞ */() {
      return this.spr_u201D_;
   }
}
