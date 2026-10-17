package com.spire.presentation.packages;

public class sprxjm extends sprqqe {
   private spridn spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   

   public boolean spr_u2504__u21C6_/* $VF was: spr┄⇆ */() {
      return this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */() > 1;
   }

   

   public boolean spr_u253D__u2500_/* $VF was: spr┽─ */(sprlem sprlem) {
      int i = this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */();

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if (sprmem.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(j)).spr_u2583_/* $VF was: spr▃ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprlem)) {
            return true;
         }
      }

      return false;
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */();
   }

   public int spr_u252B__u2501_/* $VF was: spr┫━ */(sprlem[] asprlem, int i) {
      int j = this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */();

      int k;
      for (int l = k = 0; l < j; l = k) {
         sprmem sprmem = com.spire.presentation.packages.sprmem.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(k));
         int i1 = i + k;
         sprlem sprlem = sprmem.spr_u2583_/* $VF was: spr▃ */();
         k++;
         asprlem[i1] = sprlem;
      }

      return j;
   }

   

   public sprmem[] spr_u2540__u21C6_/* $VF was: spr╀⇆ */() {
      sprmem[] asprmem1 = new sprmem[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprmem[] asprmem = asprmem1;

      int i;
      for (int j = i = 0; j != asprmem.length; j = i) {
         int k = i;
         sprmem sprmem = com.spire.presentation.packages.sprmem.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprmem[k] = sprmem;
      }

      return asprmem;
   }

   public sprmem spr_u2530__u21C7_/* $VF was: spr┰⇇ */() {
      return this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */() == 0 ? null : sprmem.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
   }

   public static com.spire.presentation.packages.sprxjm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprxjm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprxjm)(null);
         } else {
            com.spire.presentation.packages.sprxjm recoveredValue3 = new com.spire.presentation.packages.sprxjm((com.spire.presentation.packages.spridn)((com.spire.presentation.packages.spridn.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprxjm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprxjm recoveredValue4 = (com.spire.presentation.packages.sprxjm)(arg0);
         return (com.spire.presentation.packages.sprxjm)(recoveredValue4);
      }
   }


   public sprxjm(com.spire.presentation.packages.sprmem arg0) {
      super();
      com.spire.presentation.packages.sprocn recoveredValue1 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   public sprxjm(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      com.spire.presentation.packages.sprrvm recoveredValue1 = new com.spire.presentation.packages.sprrvm((int)(2));
      com.spire.presentation.packages.sprrvm recoveredValue2 = recoveredValue1;
      ((com.spire.presentation.packages.sprrvm)(recoveredValue2)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(arg0));
      ((com.spire.presentation.packages.sprrvm)(recoveredValue2)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(arg1));
      com.spire.presentation.packages.sprocn recoveredValue6 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue2)))));
      this.spr_u2031_ = recoveredValue6;
      return;
   }

   public sprxjm(com.spire.presentation.packages.sprmem[] arg0) {
      super();
      com.spire.presentation.packages.sprocn recoveredValue1 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco[])(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   private sprxjm(com.spire.presentation.packages.spridn arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }
}
