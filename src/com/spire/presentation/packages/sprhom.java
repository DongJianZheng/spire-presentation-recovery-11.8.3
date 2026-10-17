package com.spire.presentation.packages;

public class sprhom extends sprqqe {
   private final sprktm[] spr_u203C_;
   private final spruqm[] spr_u201D_;
   private final sprktm[] spr_u2031_;

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.length;
   }

   public static com.spire.presentation.packages.sprhom spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprhom);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprhom)(null);
         } else {
            com.spire.presentation.packages.sprhom recoveredValue3 = new com.spire.presentation.packages.sprhom((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprhom)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprhom recoveredValue4 = (com.spire.presentation.packages.sprhom)(arg0);
         return (com.spire.presentation.packages.sprhom)(recoveredValue4);
      }
   }

   public sprktm spr_u222C__u222B_/* $VF was: spr∬∫ */(int i) {
      return this.spr_u2031_[i];
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmxx = new sprrvm(this.spr_u2031_.length);

      int i;
      for (int j = i = 0; j != this.spr_u2031_.length; j = i) {
         sprrvm sprrvmx;
         sprrvm sprrvmxx__local35_17 = sprrvmx = new sprrvm(3);
         sprrvmx.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_[i]);
         sprrvmxx__local35_17.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_[i]);
         if (this.spr_u201D_[i] != null) {
            sprrvmx.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_[i]);
         }

         i++;
         sprrvmxx__local35_17.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprcen(sprrvmx));
      }

      return new sprcen(sprrvmxx);
   }

   public spruqm spr_u251A__u222B_/* $VF was: spr┚∫ */(int i) {
      return this.spr_u201D_[i];
   }

   

   public sprktm spr_u2555__u222B_/* $VF was: spr╕∫ */(int i) {
      return this.spr_u203C_[i];
   }


   public sprhom(com.spire.presentation.packages.sprktm arg0, com.spire.presentation.packages.sprktm arg1) {
      this((com.spire.presentation.packages.sprktm)(arg0), (com.spire.presentation.packages.sprktm)(arg1), (com.spire.presentation.packages.spruqm)(null));
      return;
   }

   private sprhom(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      com.spire.presentation.packages.sprktm[] recoveredValue1 = new com.spire.presentation.packages.sprktm[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      com.spire.presentation.packages.sprktm[] recoveredValue3 = new com.spire.presentation.packages.sprktm[recoveredValue2];
      this.spr_u203C_ = recoveredValue3;
      int recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      com.spire.presentation.packages.spruqm[] recoveredValue5 = new com.spire.presentation.packages.spruqm[recoveredValue4];
      this.spr_u201D_ = recoveredValue5;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         int recoveredValue10 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue8 == recoveredValue10) {
            return;
         } else {
            com.spire.presentation.packages.sprco recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue7));
            com.spire.presentation.packages.sprszm recoveredValue12 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
            com.spire.presentation.packages.sprszm recoveredValue13 = recoveredValue12;
            com.spire.presentation.packages.sprktm[] recoveredValue14 = ((com.spire.presentation.packages.sprhom)(this)).spr_u2031_;
            com.spire.presentation.packages.sprco recoveredValue15 = ((com.spire.presentation.packages.sprszm)(recoveredValue13)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.sprktm recoveredValue16 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue15));
            ((java.lang.Object[])(recoveredValue14))[recoveredValue7] = recoveredValue16;
            com.spire.presentation.packages.sprktm[] recoveredValue17 = ((com.spire.presentation.packages.sprhom)(this)).spr_u203C_;
            com.spire.presentation.packages.sprco recoveredValue18 = ((com.spire.presentation.packages.sprszm)(recoveredValue13)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprktm recoveredValue19 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue18));
            ((java.lang.Object[])(recoveredValue17))[recoveredValue7] = recoveredValue19;
            int recoveredValue20 = ((com.spire.presentation.packages.sprszm)(recoveredValue13)).spr_u2339_();
            if (recoveredValue20 <= 2) {
               int recoveredValue21 = recoveredValue7 + (1);
               int recoveredValue22 = (int)(recoveredValue21);
               int recoveredValue23 = (int)(recoveredValue21);
               recoveredValue7 = recoveredValue22;
               recoveredValue8 = recoveredValue23;
               continue looprecoveredValue9;
            } else {
               com.spire.presentation.packages.spruqm[] recoveredValue24 = ((com.spire.presentation.packages.sprhom)(this)).spr_u201D_;
               com.spire.presentation.packages.sprco recoveredValue25 = ((com.spire.presentation.packages.sprszm)(recoveredValue13)).spr_u2026__u222B_((int)(2));
               com.spire.presentation.packages.spruqm recoveredValue26 = com.spire.presentation.packages.spruqm.spr_u2531__u201C_((java.lang.Object)(recoveredValue25));
               ((java.lang.Object[])(recoveredValue24))[recoveredValue7] = recoveredValue26;
               int recoveredValue27 = recoveredValue7 + (1);
               int recoveredValue28 = (int)(recoveredValue27);
               int recoveredValue29 = (int)(recoveredValue27);
               recoveredValue7 = recoveredValue28;
               recoveredValue8 = recoveredValue29;
               continue looprecoveredValue9;
            }
         }
      }
   }

   public sprhom(com.spire.presentation.packages.sprktm arg0, com.spire.presentation.packages.sprktm arg1, com.spire.presentation.packages.spruqm arg2) {
      super();
      com.spire.presentation.packages.sprktm[] recoveredValue0 = new com.spire.presentation.packages.sprktm[1];
      this.spr_u2031_ = recoveredValue0;
      com.spire.presentation.packages.sprktm[] recoveredValue1 = new com.spire.presentation.packages.sprktm[1];
      this.spr_u203C_ = recoveredValue1;
      com.spire.presentation.packages.spruqm[] recoveredValue2 = new com.spire.presentation.packages.spruqm[1];
      this.spr_u201D_ = recoveredValue2;
      com.spire.presentation.packages.sprktm[] recoveredValue3 = ((com.spire.presentation.packages.sprhom)(this)).spr_u2031_;
      ((java.lang.Object[])(recoveredValue3))[0] = arg0;
      com.spire.presentation.packages.sprktm[] recoveredValue4 = ((com.spire.presentation.packages.sprhom)(this)).spr_u203C_;
      ((java.lang.Object[])(recoveredValue4))[0] = arg1;
      com.spire.presentation.packages.spruqm[] recoveredValue5 = ((com.spire.presentation.packages.sprhom)(this)).spr_u201D_;
      ((java.lang.Object[])(recoveredValue5))[0] = arg2;
      return;
   }
}
