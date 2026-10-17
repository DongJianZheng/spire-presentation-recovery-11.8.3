package com.spire.presentation.packages;

public class sprnvg implements sprde {
   public sprqbm[] spr_u2031_;

   @Override
   public int hashCode() {
      int i = 0;

      int j;
      for (int k = j = 0; k != this.spr_u2031_.length; k = j) {
         sprqbm sprqbm = this.spr_u2031_[j];
         j++;
         i ^= sprqbm.hashCode();
      }

      return i;
   }

   public static sprnvg spr_u2523__u232C_/* $VF was: spr┣⌬ */(sprqbm[] asprqbm) {
      if (asprqbm == null) {
         sprqbm[] asprqbm1 = new sprqbm[0];
         boolean flag = true;
         asprqbm = asprqbm1;
      }

      return new sprnvg(asprqbm);
   }

   public sprqbm[] spr_u2121__u232B_/* $VF was: spr℡⌫ */() {
      return this.spr_u2031_;
   }

   public sprqbm spr_u2528__u232C_/* $VF was: spr┨⌬ */(int i) {
      int j;
      for (int k = j = 0; k != this.spr_u2031_.length; k = ++j) {
         if (this.spr_u2031_[j].spr_u2583_/* $VF was: spr▃ */() == i) {
            return this.spr_u2031_[j];
         }
      }

      return null;
   }

   public sprqcm spr_u215E__u232B_/* $VF was: spr⅞⌫ */() {
      sprqbm sprqbm;
      return (sprqbm = this.spr_u2528__u232C_/* $VF was: spr┨⌬ */(1)) == null ? null : (sprqcm)sprqbm;
   }

   public sprnvg(sprqbm[] asprqbm) {
      this.spr_u2031_ = asprqbm;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (object instanceof sprnvg) {
         sprnvg sprnvg;
         if ((sprnvg = (sprnvg)object).spr_u2031_.length != this.spr_u2031_.length) {
            return false;
         }

         int i;
         for (int j = i = 0; j != this.spr_u2031_.length; j = ++i) {
            if (!sprnvg.spr_u2031_[i].equals(this.spr_u2031_[i])) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }
}
