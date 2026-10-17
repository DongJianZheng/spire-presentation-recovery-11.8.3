package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

public abstract class sprtrd implements sprei {
   public sprzxd spr_u203C_ = new sprzxd(new sprypd());
   public sprzxd spr_u201D_ = this.spr_u203C_;
   private PrivateKey spr_u2031_;

   @Override
   public sprije spr_u253F__uFEFF__u2014_/* $VF was: spr┿﻿— */() {
      return sprmke.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.getEncoded()).spr_u25D1__u21C7_/* $VF was: spr◑⇇ */();
   }

   public sprtrd spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u203C_ = new sprzxd(new sprbqd(s));
      this.spr_u201D_ = this.spr_u203C_;
      return this;
   }

      public java.security.Key spr_u3180__u21A1_(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprije arg1, com.spire.presentation.packages.sprdce arg2, com.spire.presentation.packages.sprxue arg3, byte[] arg4) throws com.spire.presentation.packages.sprlqd {
      try {
         com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u25D1_();
         com.spire.presentation.packages.sprije recoveredValue1 = com.spire.presentation.packages.sprije.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
         com.spire.presentation.packages.sprtzd recoveredValue2 = ((com.spire.presentation.packages.sprije)(recoveredValue1)).spr_u250F_();
         com.spire.presentation.packages.sprtzd recoveredValue3 = recoveredValue2;
         java.security.spec.X509EncodedKeySpec recoveredValue6 = new java.security.spec.X509EncodedKeySpec((byte[])((((com.spire.presentation.packages.sprdce)(arg2)).spr_u2018_())));
         java.security.spec.X509EncodedKeySpec recoveredValue7 = recoveredValue6;
         com.spire.presentation.packages.sprzxd recoveredValue8 = ((com.spire.presentation.packages.sprtrd)(this)).spr_u203C_;
         com.spire.presentation.packages.sprtzd recoveredValue9 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u250F_();
         java.security.KeyFactory recoveredValue10 = ((com.spire.presentation.packages.sprzxd)(recoveredValue8)).spr_u00A7__u21A0_((com.spire.presentation.packages.sprtzd)(recoveredValue9));
         java.security.PublicKey recoveredValue11 = ((java.security.KeyFactory)(recoveredValue10)).generatePublic((java.security.spec.KeySpec)(recoveredValue7));
         java.security.PublicKey recoveredValue12 = recoveredValue11;
         java.security.PrivateKey recoveredValue13 = ((com.spire.presentation.packages.sprtrd)(this)).spr_u2031_;
         javax.crypto.SecretKey recoveredValue14 = this.spr_u25A2__u21A1_((com.spire.presentation.packages.sprije)(arg0), (com.spire.presentation.packages.sprtzd)(recoveredValue3), (java.security.PublicKey)(recoveredValue12), (com.spire.presentation.packages.sprxue)(arg3), (java.security.PrivateKey)(recoveredValue13));
         javax.crypto.SecretKey recoveredValue15 = recoveredValue14;
         com.spire.presentation.packages.sprtzd recoveredValue16 = ((com.spire.presentation.packages.sprije)(arg1)).spr_u250F_();
         java.security.Key recoveredValue17 = this.spr_u253B__u21A0_((com.spire.presentation.packages.sprtzd)(recoveredValue3), (javax.crypto.SecretKey)(recoveredValue15), (com.spire.presentation.packages.sprtzd)(recoveredValue16), (byte[])(arg4));
         return (java.security.Key)(recoveredValue17);
      } catch (java.security.NoSuchAlgorithmException recoveredValue18) {
         com.spire.presentation.packages.sprlqd recoveredValue22 = new com.spire.presentation.packages.sprlqd((java.lang.String)((com.spire.presentation.packages.sprizc.spr_u2156__u201C_((java.lang.String)(("}}p;j<xupx>}r{qnwhvq0"))))), (java.lang.Exception)(recoveredValue18));
         throw recoveredValue22;
      } catch (java.security.InvalidKeyException recoveredValue23) {
         com.spire.presentation.packages.sprlqd recoveredValue27 = new com.spire.presentation.packages.sprlqd((java.lang.String)((com.spire.presentation.packages.sprhah.spr_u2156__u201C_((java.lang.String)((";\u0002)G9\t&\u0006<\u000e4G9\tp\n5\u0014#\u00067\u0002~"))))), (java.lang.Exception)(recoveredValue23));
         throw recoveredValue27;
      } catch (java.security.spec.InvalidKeySpecException recoveredValue28) {
         com.spire.presentation.packages.sprlqd recoveredValue32 = new com.spire.presentation.packages.sprlqd((java.lang.String)((com.spire.presentation.packages.sprizc.spr_u2156__u201C_((java.lang.String)(("sluyup}jsl<uyg<ml{\u007f>upj\u007fpwx0"))))), (java.lang.Exception)(recoveredValue28));
         throw recoveredValue32;
      } catch (javax.crypto.NoSuchPaddingException recoveredValue33) {
         com.spire.presentation.packages.sprlqd recoveredValue37 = new com.spire.presentation.packages.sprlqd((java.lang.String)((com.spire.presentation.packages.sprhah.spr_u2156__u201C_((java.lang.String)(("\"\u0002!\u00129\u00155\u0003p\u00171\u00034\u000e>\u0000p\t?\u0013p\u0014%\u0017 \b\"\u00135\u0003~"))))), (java.lang.Exception)(recoveredValue33));
         throw recoveredValue37;
      } catch (java.lang.Exception recoveredValue38) {
         com.spire.presentation.packages.sprlqd recoveredValue42 = new com.spire.presentation.packages.sprlqd((java.lang.String)((com.spire.presentation.packages.sprizc.spr_u2156__u201C_((java.lang.String)(("qnw{wr\u007fhqn>w{e>upj\u007fpwx0"))))), (java.lang.Exception)(recoveredValue38));
         throw recoveredValue42;
      }
   }


   public sprtrd spr_u252A__u21A0_/* $VF was: spr┪↠ */(Provider provider) {
      this.spr_u201D_ = sprwrd.spr_u2326__u21A0_/* $VF was: spr⌦↠ */(provider);
      return this;
   }

   public sprtrd(PrivateKey privatekey) {
      this.spr_u2031_ = privatekey;
   }

   public sprtrd spr_u253E__u21A1_/* $VF was: spr┾↡ */(String s) {
      this.spr_u201D_ = sprwrd.spr_u215C__u21A1_/* $VF was: spr⅜↡ */(s);
      return this;
   }

   public sprtrd spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u203C_ = new sprzxd(new sprqrd(provider));
      this.spr_u201D_ = this.spr_u203C_;
      return this;
   }

   private java.security.Key spr_u253B__u21A0_(com.spire.presentation.packages.sprtzd arg0, javax.crypto.SecretKey arg1, com.spire.presentation.packages.sprtzd arg2, byte[] arg3) throws com.spire.presentation.packages.sprlqd, java.security.InvalidKeyException, java.security.NoSuchAlgorithmException {
      com.spire.presentation.packages.sprzxd recoveredValue0 = this.spr_u203C_;
      javax.crypto.Cipher recoveredValue1 = ((com.spire.presentation.packages.sprzxd)(recoveredValue0)).spr_u25CF__u21A1_((com.spire.presentation.packages.sprtzd)(arg0));
      javax.crypto.Cipher recoveredValue2 = recoveredValue1;
      ((javax.crypto.Cipher)(recoveredValue2)).init((int)(4), (java.security.Key)(arg1));
      com.spire.presentation.packages.sprzxd recoveredValue4 = this.spr_u203C_;
      java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprzxd)(recoveredValue4)).spr_u257A__u21A0_((com.spire.presentation.packages.sprtzd)(arg2));
      java.security.Key recoveredValue6 = ((javax.crypto.Cipher)(recoveredValue2)).unwrap((byte[])(arg3), (java.lang.String)(recoveredValue5), (int)(3));
      return recoveredValue6;
   }

   private javax.crypto.SecretKey spr_u25A2__u21A1_(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprtzd arg1, java.security.PublicKey arg2, com.spire.presentation.packages.sprxue arg3, java.security.PrivateKey arg4) throws com.spire.presentation.packages.sprlqd, java.security.GeneralSecurityException, java.io.IOException {
      com.spire.presentation.packages.sprtzd recoveredValue0 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u250F_();
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprtzd)(recoveredValue0)).spr_u2539__u2018_();
      java.lang.String recoveredValue2 = com.spire.presentation.packages.sprswd.spr_u00B6_;
      boolean recoveredValue3 = ((java.lang.String)(recoveredValue1)).equals((java.lang.Object)(recoveredValue2));
      if ((recoveredValue3 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprzxd recoveredValue4 = ((com.spire.presentation.packages.sprtrd)(this)).spr_u203C_;
         com.spire.presentation.packages.sprtzd recoveredValue5 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u250F_();
         javax.crypto.KeyAgreement recoveredValue6 = ((com.spire.presentation.packages.sprzxd)(recoveredValue4)).spr_u222F__u21A0_((com.spire.presentation.packages.sprtzd)(recoveredValue5));
         javax.crypto.KeyAgreement recoveredValue7 = recoveredValue6;
         ((javax.crypto.KeyAgreement)(recoveredValue7)).init((java.security.Key)(arg4));
         java.security.Key recoveredValue8 = ((javax.crypto.KeyAgreement)(recoveredValue7)).doPhase((java.security.Key)(arg2), (boolean)(((1 & 1) != 0)));
         java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprtzd)(arg1)).spr_u2539__u2018_();
         javax.crypto.SecretKey recoveredValue10 = ((javax.crypto.KeyAgreement)(recoveredValue7)).generateSecret((java.lang.String)(recoveredValue9));
         return (javax.crypto.SecretKey)(recoveredValue10);
      } else {
         byte[] recoveredValue11 = ((com.spire.presentation.packages.sprxue)(arg3)).spr_u222D__u21C6_();
         byte[] recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.sprvva recoveredValue13 = com.spire.presentation.packages.sprvva.spr_u25D1__u2019_((byte[])(recoveredValue11));
         com.spire.presentation.packages.sprxme recoveredValue14 = com.spire.presentation.packages.sprxme.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
         com.spire.presentation.packages.sprxme recoveredValue15 = recoveredValue14;
         com.spire.presentation.packages.sprdce recoveredValue21 = new com.spire.presentation.packages.sprdce((com.spire.presentation.packages.sprije)((((com.spire.presentation.packages.sprtrd)(this)).spr_u253F__uFEFF__u2014_())), (byte[])((((com.spire.presentation.packages.sprmra)((((com.spire.presentation.packages.sprvqe)((((com.spire.presentation.packages.sprxme)(recoveredValue15)).spr_u2541__uFEFF__u2014_()))).spr_u2157_()))).spr_u00A7__u00AC_())));
         com.spire.presentation.packages.sprdce recoveredValue22 = recoveredValue21;
         java.security.spec.X509EncodedKeySpec recoveredValue25 = new java.security.spec.X509EncodedKeySpec((byte[])((((com.spire.presentation.packages.sprdce)(recoveredValue22)).spr_u2018_())));
         java.security.spec.X509EncodedKeySpec recoveredValue26 = recoveredValue25;
         com.spire.presentation.packages.sprzxd recoveredValue27 = ((com.spire.presentation.packages.sprtrd)(this)).spr_u203C_;
         com.spire.presentation.packages.sprtzd recoveredValue28 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u250F_();
         java.security.KeyFactory recoveredValue29 = ((com.spire.presentation.packages.sprzxd)(recoveredValue27)).spr_u00A7__u21A0_((com.spire.presentation.packages.sprtzd)(recoveredValue28));
         java.security.PublicKey recoveredValue30 = ((java.security.KeyFactory)(recoveredValue29)).generatePublic((java.security.spec.KeySpec)(recoveredValue26));
         java.security.PublicKey recoveredValue31 = recoveredValue30;
         com.spire.presentation.packages.spraqb recoveredValue33 = new com.spire.presentation.packages.spraqb((java.security.PublicKey)(arg2), (java.security.PublicKey)(recoveredValue31));
         com.spire.presentation.packages.spraqb recoveredValue34 = recoveredValue33;
         com.spire.presentation.packages.sprdsb recoveredValue36 = new com.spire.presentation.packages.sprdsb((java.security.PrivateKey)(arg4), (java.security.PrivateKey)(arg4));
         com.spire.presentation.packages.sprdsb recoveredValue37 = recoveredValue36;
         com.spire.presentation.packages.sprzxd recoveredValue38 = ((com.spire.presentation.packages.sprtrd)(this)).spr_u203C_;
         com.spire.presentation.packages.sprtzd recoveredValue39 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u250F_();
         javax.crypto.KeyAgreement recoveredValue40 = ((com.spire.presentation.packages.sprzxd)(recoveredValue38)).spr_u222F__u21A0_((com.spire.presentation.packages.sprtzd)(recoveredValue39));
         javax.crypto.KeyAgreement recoveredValue41 = recoveredValue40;
         ((javax.crypto.KeyAgreement)(recoveredValue41)).init((java.security.Key)(recoveredValue37));
         java.security.Key recoveredValue42 = ((javax.crypto.KeyAgreement)(recoveredValue41)).doPhase((java.security.Key)(recoveredValue34), (boolean)(((1 & 1) != 0)));
         java.lang.String recoveredValue43 = ((com.spire.presentation.packages.sprtzd)(arg1)).spr_u2539__u2018_();
         javax.crypto.SecretKey recoveredValue44 = ((javax.crypto.KeyAgreement)(recoveredValue41)).generateSecret((java.lang.String)(recoveredValue43));
         return (javax.crypto.SecretKey)(recoveredValue44);
      }
   }
}
