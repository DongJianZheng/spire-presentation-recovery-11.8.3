package com.spire.presentation.packages;

import java.security.Key;
import java.security.Provider;
import javax.crypto.SecretKey;

public abstract class sprkwd implements sprle {
   public sprzxd spr_u2026_ = new sprzxd(new sprypd());
   public sprzxd spr_u203C_ = this.spr_u2026_;
   private SecretKey spr_u201D_;
   public boolean spr_u2031_ = false;

   public sprkwd spr_u253E__u21A1_/* $VF was: spr┾↡ */(String s) {
      this.spr_u203C_ = new sprzxd(new sprbqd(s));
      return this;
   }

   public sprkwd(SecretKey secretkey) {
      this.spr_u201D_ = secretkey;
   }

   public sprkwd spr_u253A__u21A0_/* $VF was: spr┺↠ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
      return this;
   }

      public java.security.Key spr_u2541__u21A0_(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprije arg1, byte[] arg2) throws com.spire.presentation.packages.sprlqd {
      com.spire.presentation.packages.sprzxd recoveredValue0 = ((com.spire.presentation.packages.sprkwd)(this)).spr_u2026_;
      javax.crypto.SecretKey recoveredValue1 = ((com.spire.presentation.packages.sprkwd)(this)).spr_u201D_;
      com.spire.presentation.packages.sprqhb recoveredValue2 = ((com.spire.presentation.packages.sprzxd)(recoveredValue0)).spr_u2103_((com.spire.presentation.packages.sprije)(arg0), (javax.crypto.SecretKey)(recoveredValue1));
      com.spire.presentation.packages.sprqhb recoveredValue3 = recoveredValue2;
      try {
         com.spire.presentation.packages.sprzxd recoveredValue4 = ((com.spire.presentation.packages.sprkwd)(this)).spr_u2026_;
         com.spire.presentation.packages.sprtzd recoveredValue5 = ((com.spire.presentation.packages.sprije)(arg1)).spr_u250F_();
         com.spire.presentation.packages.spreya recoveredValue6 = ((com.spire.presentation.packages.sprqhb)(recoveredValue3)).spr_u251C_((com.spire.presentation.packages.sprije)(arg1), (byte[])(arg2));
         java.security.Key recoveredValue7 = ((com.spire.presentation.packages.sprzxd)(recoveredValue4)).spr_u2120__u21A1_((com.spire.presentation.packages.sprtzd)(recoveredValue5), (com.spire.presentation.packages.spreya)(recoveredValue6));
         java.security.Key recoveredValue8 = recoveredValue7;
         boolean recoveredValue9 = ((com.spire.presentation.packages.sprkwd)(this)).spr_u2031_;
         joinrecoveredValue10: {
   if ((recoveredValue9 ? 1 : 0) == 0) {
            
            break joinrecoveredValue10;
         } else {
            com.spire.presentation.packages.sprzxd recoveredValue12 = ((com.spire.presentation.packages.sprkwd)(this)).spr_u2026_;
            ((com.spire.presentation.packages.sprzxd)(recoveredValue12)).spr_u252F__u21A1_((com.spire.presentation.packages.sprije)(arg1), (java.security.Key)(recoveredValue8));
            
            break joinrecoveredValue10;
         }
         }
         return (java.security.Key)(recoveredValue8);
      } catch (com.spire.presentation.packages.sprmfb recoveredValue14) {
         com.spire.presentation.packages.sprlqd recoveredValue24 = new com.spire.presentation.packages.sprlqd((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spridb.spr_u2156__u201C_((java.lang.String)(("{_}BnSwHp\u0007kIiU\u007fWnNp@>L{^$\u0007"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprmfb)(recoveredValue14)).getMessage())))))).toString())), (java.lang.Exception)(recoveredValue14));
         throw recoveredValue24;
      }
   }


   public sprkwd spr_u252A__u21A0_/* $VF was: spr┪↠ */(Provider provider) {
      this.spr_u203C_ = new sprzxd(new sprqrd(provider));
      return this;
   }

   public sprkwd spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2026_ = new sprzxd(new sprqrd(provider));
      this.spr_u203C_ = this.spr_u2026_;
      return this;
   }

   public sprkwd spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2026_ = new sprzxd(new sprbqd(s));
      this.spr_u203C_ = this.spr_u2026_;
      return this;
   }
}
