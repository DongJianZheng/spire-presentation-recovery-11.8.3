package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;

public class sprrgh extends sprddh {
   public sprrr spr_u2031_ ;

   public java.security.PublicKey spr_u2157_() throws java.security.NoSuchAlgorithmException, java.security.NoSuchProviderException, java.security.InvalidKeyException {
      try {
         com.spire.presentation.packages.sprlum recoveredValue0 = ((com.spire.presentation.packages.sprddh)(this)).spr_u2031_;
         com.spire.presentation.packages.sprfom recoveredValue1 = ((com.spire.presentation.packages.sprlum)(recoveredValue0)).spr_u251D__u203B_();
         com.spire.presentation.packages.sprvhm recoveredValue2 = ((com.spire.presentation.packages.sprfom)(recoveredValue1)).spr_u2503__u203B_();
         com.spire.presentation.packages.sprvhm recoveredValue3 = recoveredValue2;
         java.security.spec.X509EncodedKeySpec recoveredValue6 = new java.security.spec.X509EncodedKeySpec((byte[])((((com.spire.presentation.packages.sprvhm)(recoveredValue3)).spr_u2018_())));
         java.security.spec.X509EncodedKeySpec recoveredValue7 = recoveredValue6;
         com.spire.presentation.packages.sprddm recoveredValue8 = ((com.spire.presentation.packages.sprvhm)(recoveredValue3)).spr_u250F_();
         com.spire.presentation.packages.sprddm recoveredValue9 = recoveredValue8;
         com.spire.presentation.packages.sprrr recoveredValue10 = ((com.spire.presentation.packages.sprrgh)(this)).spr_u2031_;
         com.spire.presentation.packages.sprlem recoveredValue11 = ((com.spire.presentation.packages.sprddm)(recoveredValue9)).spr_u250F_();
         java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprlem)(recoveredValue11)).spr_u2539__u2018_();
         java.security.KeyFactory recoveredValue13 = ((com.spire.presentation.packages.sprrr)(recoveredValue10)).spr_u2158_((java.lang.String)(recoveredValue12));
         java.security.PublicKey recoveredValue14 = ((java.security.KeyFactory)(recoveredValue13)).generatePublic((java.security.spec.KeySpec)(recoveredValue7));
         return (java.security.PublicKey)(recoveredValue14);
      } catch (java.lang.Exception recoveredValue15) {
         java.security.InvalidKeyException recoveredValue19 = new java.security.InvalidKeyException((java.lang.String)((com.spire.presentation.packages.sprdxba.spr_u2156__u201C_((java.lang.String)(("\bB\u001f_\u001f\u0010\b^\u000e_\tY\u0003WM@\u0018R\u0001Y\u000e\u0010\u0006U\u0014"))))));
         throw recoveredValue19;
      }
   }

   public com.spire.presentation.packages.sprrgh spr_u253B__u2042_(java.lang.String arg0) {
      com.spire.presentation.packages.sprrgh recoveredValue4 = new com.spire.presentation.packages.sprrgh((com.spire.presentation.packages.sprlum)((((com.spire.presentation.packages.sprddh)(this)).spr_u2031_)), (com.spire.presentation.packages.sprrr)((new com.spire.presentation.packages.sprxil((java.lang.String)(arg0)))));
      return (com.spire.presentation.packages.sprrgh)(recoveredValue4);
   }

   

   public com.spire.presentation.packages.sprrgh spr_u3180__u2042_(java.security.Provider arg0) {
      com.spire.presentation.packages.sprrgh recoveredValue4 = new com.spire.presentation.packages.sprrgh((com.spire.presentation.packages.sprlum)((((com.spire.presentation.packages.sprddh)(this)).spr_u2031_)), (com.spire.presentation.packages.sprrr)((new com.spire.presentation.packages.sprkhi((java.security.Provider)(arg0)))));
      return (com.spire.presentation.packages.sprrgh)(recoveredValue4);
   }


   private sprrgh(com.spire.presentation.packages.sprlum arg0, com.spire.presentation.packages.sprrr arg1) {
      super((com.spire.presentation.packages.sprlum)(arg0));
      com.spire.presentation.packages.sprrul recoveredValue1 = new com.spire.presentation.packages.sprrul();
      this.spr_u2031_ = recoveredValue1;
      this.spr_u2031_ = arg1;
      return;
   }

   public sprrgh(byte[] arg0) {
      super((byte[])(arg0));
      com.spire.presentation.packages.sprrul recoveredValue1 = new com.spire.presentation.packages.sprrul();
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
