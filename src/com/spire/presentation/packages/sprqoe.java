package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprbne;
import com.spire.presentation.packages.sprdsk;
import com.spire.presentation.packages.sprfoe;
import com.spire.presentation.packages.sprkra;
import com.spire.presentation.packages.sprlre;
import com.spire.presentation.packages.sprpse;
import com.spire.presentation.packages.sprrre;
import com.spire.presentation.packages.sprvva;
import com.spire.presentation.packages.spryte;
import com.spire.presentation.packages.sprzpe;
import java.util.Enumeration;
public class sprqoe extends sprkra {
   private sprzpe spr_u203C_;
   private sprbne spr_u201D_;
   private sprrre spr_u2031_;

   public sprfoe[] spr_u2019__u222B_/* $VF was: spr’∫ */() {
      if (this.spr_u201D_ == null) {
         return null;
      }

      sprfoe[] asprfoe1 = new sprfoe[this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprfoe[] asprfoe = asprfoe1;

      int i;
      for (int j = i = 0; j != asprfoe.length; j = i) {
         int k = i;
         sprfoe sprfoe = com.spire.presentation.packages.sprfoe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprfoe[k] = sprfoe;
      }

      return asprfoe;
   }

   /** @deprecated */
   public sprzpe spr_u25A7__u222B_/* $VF was: spr▧∫ */() {
      return this.spr_u203C_;
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local48_14 = sprlrex = new sprlre();
      sprlrex__local48_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      this.spr_u2580__u222B_/* $VF was: spr▀∫ */(sprlrex__local48_14, this.spr_u203C_);
      this.spr_u2580__u222B_/* $VF was: spr▀∫ */(sprlrex__local48_14, this.spr_u201D_);
      return new sprpse(sprlrex__local48_14);
   }

   public sprrre spr_u2046__u201D_/* $VF was: spr⁆” */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprqoe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprqoe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprqoe)(null);
         } else {
            com.spire.presentation.packages.sprqoe recoveredValue3 = new com.spire.presentation.packages.sprqoe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprqoe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprqoe recoveredValue4 = (com.spire.presentation.packages.sprqoe)(arg0);
         return (com.spire.presentation.packages.sprqoe)(recoveredValue4);
      }
   }

   public sprzpe spr_u2122__u21C6_/* $VF was: spr™⇆ */() {
      return this.spr_u203C_;
   }

   private /* synthetic */ void spr_u2580__u222B_(sprlre arg0, spra arg1) {
        if (arg1 != null) {
            arg0.spr_u2557__u222B_(arg1);
        }
    }


   public sprqoe(com.spire.presentation.packages.sprrre arg0, com.spire.presentation.packages.sprzpe arg1, com.spire.presentation.packages.sprfoe[] arg2) {
      super();
      if (!(arg0 != null)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdsk.spr_u2156__u201C_((java.lang.String)(("d\u0006&\u001777&\u0014dE \u0004-\u000b,\u0011c\u0007&E-\u0010/\t"))))));
         throw recoveredValue3;
      }
      this.spr_u2031_ = arg0;
      this.spr_u203C_ = arg1;
      if (arg2 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprpse recoveredValue5 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra[])(arg2));
         this.spr_u201D_ = recoveredValue5;
         return;
      }
   }

   private sprqoe(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprrre recoveredValue3 = com.spire.presentation.packages.sprrre.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u2031_ = recoveredValue3;
      looprecoveredValue4: while (true) {
         boolean recoveredValue5 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue6 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            java.lang.Object recoveredValue7 = recoveredValue6;
            boolean recoveredValue8 = ((java.lang.Object)(recoveredValue6) instanceof com.spire.presentation.packages.spryte);
            if ((recoveredValue8 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprzpe recoveredValue9 = com.spire.presentation.packages.sprzpe.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
               this.spr_u203C_ = recoveredValue9;
               continue looprecoveredValue4;
            } else {
               boolean recoveredValue10 = ((java.lang.Object)(recoveredValue7) instanceof com.spire.presentation.packages.sprzpe);
               if ((recoveredValue10 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprbne recoveredValue11 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
                  this.spr_u201D_ = recoveredValue11;
                  continue looprecoveredValue4;
               } else {
                  com.spire.presentation.packages.sprzpe recoveredValue12 = com.spire.presentation.packages.sprzpe.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
                  this.spr_u203C_ = recoveredValue12;
                  continue looprecoveredValue4;
               }
            }
         }
      }
   }
}
