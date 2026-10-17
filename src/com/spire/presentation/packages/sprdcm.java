package com.spire.presentation.packages;

public class sprdcm extends sprqqe {
   private sprlem spr_u201D_;
   private sprszm spr_u2031_;

   

   public static com.spire.presentation.packages.sprdcm spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprdcm recoveredValue0 = (com.spire.presentation.packages.sprdcm)(arg0);
         return (com.spire.presentation.packages.sprdcm)(recoveredValue0);
      } else {
         boolean recoveredValue1 = (arg0 instanceof com.spire.presentation.packages.sprdcm);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprdcm recoveredValue4 = new com.spire.presentation.packages.sprdcm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprdcm)(recoveredValue4);
         } else {
            com.spire.presentation.packages.sprdcm recoveredValue5 = (com.spire.presentation.packages.sprdcm)(arg0);
            return (com.spire.presentation.packages.sprdcm)(recoveredValue5);
         }
      }
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      }

      return new sprcen(sprrvm);
   }

   public sprlem spr_u222B__u21C7_/* $VF was: spr∫⇇ */() {
      return this.spr_u201D_;
   }

   public sprszm spr_u2527__u21AE_/* $VF was: spr┧↮ */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer()).append(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("D2x4w$44z;{/y<`4{3.}"));
      stringbuffer.append(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         StringBuffer stringbuffer1 = new StringBuffer();

         int i;
         for (int j = i = 0; j < this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
            if (stringbuffer1.length() != 0) {
               stringbuffer1.append(sprxvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("<3"));
            }

            stringbuffer1.append(sprobm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i++)));
         }

         stringbuffer.append("[");
         stringbuffer.append(stringbuffer1);
         stringbuffer.append("]");
      }

      return stringbuffer.toString();
   }


   public sprdcm(com.spire.presentation.packages.sprlem arg0) {
      super();
      this.spr_u201D_ = arg0;
      return;
   }

   public sprdcm(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprszm arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   private sprdcm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue0 < 1) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("Qqw0`ubev~pu3czjv*3"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (!(recoveredValue11 <= 2)) {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("Qqw0`ubev~pu3czjv*3"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
            throw recoveredValue21;
         }
         com.spire.presentation.packages.sprco recoveredValue22 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprlem recoveredValue23 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue22));
         this.spr_u201D_ = recoveredValue23;
         int recoveredValue24 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue24 <= 1) {
            return;
         } else {
            com.spire.presentation.packages.sprco recoveredValue25 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprszm recoveredValue26 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue25));
            this.spr_u2031_ = recoveredValue26;
            return;
         }
      }
   }
}
