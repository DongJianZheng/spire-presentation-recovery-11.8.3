package com.spire.presentation.packages;

import java.security.Key;
import java.security.Provider;
import javax.crypto.SecretKey;

public abstract class sprjhl implements sprez {
   public sprdul spr_u2026_;
   private SecretKey spr_u203C_;
   public sprdul spr_u201D_ = new sprdul(new sprjrl());
   public boolean spr_u2031_;

   public sprjhl spr_u253E__u21A1_/* $VF was: spr┾↡ */(String s) {
      this.spr_u2026_ = new sprdul(new sprpfl(s));
      return this;
   }

   public sprjhl spr_u252A__u21A0_/* $VF was: spr┪↠ */(Provider provider) {
      this.spr_u2026_ = new sprdul(new sprdhl(provider));
      return this;
   }

   public sprjhl spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u201D_ = new sprdul(new sprdhl(provider));
      this.spr_u2026_ = this.spr_u201D_;
      return this;
   }

      public java.security.Key spr_u2519__u246B_(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1, byte[] arg2) throws com.spire.presentation.packages.sprlyl {
      com.spire.presentation.packages.sprdul recoveredValue0 = ((com.spire.presentation.packages.sprjhl)(this)).spr_u201D_;
      javax.crypto.SecretKey recoveredValue1 = ((com.spire.presentation.packages.sprjhl)(this)).spr_u203C_;
      com.spire.presentation.packages.sprjlg recoveredValue2 = ((com.spire.presentation.packages.sprdul)(recoveredValue0)).spr_u2592__u2013_((com.spire.presentation.packages.sprddm)(arg0), (javax.crypto.SecretKey)(recoveredValue1));
      com.spire.presentation.packages.sprjlg recoveredValue3 = recoveredValue2;
      try {
         com.spire.presentation.packages.sprdul recoveredValue4 = ((com.spire.presentation.packages.sprjhl)(this)).spr_u201D_;
         com.spire.presentation.packages.sprlem recoveredValue5 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u250F_();
         com.spire.presentation.packages.sprnfg recoveredValue6 = ((com.spire.presentation.packages.sprjlg)(recoveredValue3)).spr_u2326__u2013_((com.spire.presentation.packages.sprddm)(arg1), (byte[])(arg2));
         java.security.Key recoveredValue7 = ((com.spire.presentation.packages.sprdul)(recoveredValue4)).spr_u2583__u244A_((com.spire.presentation.packages.sprlem)(recoveredValue5), (com.spire.presentation.packages.sprnfg)(recoveredValue6));
         java.security.Key recoveredValue8 = recoveredValue7;
         boolean recoveredValue9 = ((com.spire.presentation.packages.sprjhl)(this)).spr_u2031_;
         joinrecoveredValue10: {
   if ((recoveredValue9 ? 1 : 0) == 0) {
            
            break joinrecoveredValue10;
         } else {
            com.spire.presentation.packages.sprdul recoveredValue12 = ((com.spire.presentation.packages.sprjhl)(this)).spr_u201D_;
            ((com.spire.presentation.packages.sprdul)(recoveredValue12)).spr_u00A9__u246B_((com.spire.presentation.packages.sprddm)(arg1), (java.security.Key)(recoveredValue8));
            
            break joinrecoveredValue10;
         }
         }
         return (java.security.Key)(recoveredValue8);
      } catch (com.spire.presentation.packages.spryhg recoveredValue14) {
         com.spire.presentation.packages.sprlyl recoveredValue24 = new com.spire.presentation.packages.sprlyl((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlp.spr_u2156__u201C_((java.lang.String)(("\u0011w\u0017j\u0004{\u001d`\u001a/\u0001a\u0003}\u0015\u007f\u0004f\u001ahTd\u0011vN/"))))))))).append((java.lang.String)((((com.spire.presentation.packages.spryhg)(recoveredValue14)).getMessage())))))).toString())), (java.lang.Exception)(recoveredValue14));
         throw recoveredValue24;
      }
   }


   public sprjhl spr_u253A__u21A0_/* $VF was: spr┺↠ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
      return this;
   }

   public sprjhl spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u201D_ = new sprdul(new sprpfl(s));
      this.spr_u2026_ = this.spr_u201D_;
      return this;
   }

   public sprjhl(SecretKey secretkey) {
      this.spr_u2026_ = this.spr_u201D_;
      this.spr_u2031_ = false;
      this.spr_u203C_ = secretkey;
   }
}
