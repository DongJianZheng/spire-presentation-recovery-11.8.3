package com.spire.presentation.packages;


import com.spire.presentation.packages.spragm;
import com.spire.presentation.packages.sprar;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprcom;
import com.spire.presentation.packages.sprcyg;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdm;
import com.spire.presentation.packages.sprehm;
import com.spire.presentation.packages.spreuh;
import com.spire.presentation.packages.sprfcm;
import com.spire.presentation.packages.sprfim;
import com.spire.presentation.packages.sprfjm;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprfzg;
import com.spire.presentation.packages.sprgcm;
import com.spire.presentation.packages.sprgxh;
import com.spire.presentation.packages.sprhbm;
import com.spire.presentation.packages.sprhdf;
import com.spire.presentation.packages.sprhfm;
import com.spire.presentation.packages.sprhrm;
import com.spire.presentation.packages.sprifm;
import com.spire.presentation.packages.sprkhi;
import com.spire.presentation.packages.sprkrg;
import com.spire.presentation.packages.sprlam;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprmah;
import com.spire.presentation.packages.sprmwg;
import com.spire.presentation.packages.sprnhm;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sproyl;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpaz;
import com.spire.presentation.packages.sprprg;
import com.spire.presentation.packages.sprrim;
import com.spire.presentation.packages.sprrk;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprrul;
import com.spire.presentation.packages.sprtem;
import com.spire.presentation.packages.sprtqg;
import com.spire.presentation.packages.sprtu;
import com.spire.presentation.packages.sprvbh;
import com.spire.presentation.packages.sprvdm;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprwcm;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxil;
import com.spire.presentation.packages.sprxu;
import com.spire.presentation.packages.sprxyy;
import com.spire.presentation.packages.sprzkl;
import java.io.IOException;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPrivateKey;
import java.security.interfaces.DSAPublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.DSAPrivateKeySpec;
import java.security.spec.DSAPublicKeySpec;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPublicKeySpec;
import java.util.Date;
import javax.crypto.spec.DHPrivateKeySpec;
import javax.crypto.spec.DHPublicKeySpec;

public class sprjzg {
   private static final int spr_u2020_ = 32;
   private sprcyg spr_u2026_ = new sprcyg(new sprrul());
   private sprrk spr_u203C_ = new sprmwg();
   private static final sprfzg spr_u201D_ = new sprfzg(8, 7);
   private static final int spr_u2031_ = 32;

   public com.spire.presentation.packages.sprmah spr_u21C7__u232B_(com.spire.presentation.packages.sprvbh arg0, java.security.PrivateKey arg1) throws com.spire.presentation.packages.sprtqg {
      com.spire.presentation.packages.sprar recoveredValue0 = this.spr_u322C__u20DD__u2326_((com.spire.presentation.packages.sprvbh)(arg0), (java.security.PrivateKey)(arg1));
      com.spire.presentation.packages.sprar recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprmah recoveredValue5 = new com.spire.presentation.packages.sprmah((long)((((com.spire.presentation.packages.sprvbh)(arg0)).spr_u2595__u2013_())), (com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprvbh)(arg0)).spr_u2504__u2326_())), (com.spire.presentation.packages.sprar)(recoveredValue1));
      return (com.spire.presentation.packages.sprmah)(recoveredValue5);
   }

   public com.spire.presentation.packages.sprvbh spr_u224B__u232B_(int arg0, com.spire.presentation.packages.sprdm arg1, java.security.PublicKey arg2, java.util.Date arg3) throws com.spire.presentation.packages.sprtqg {
      com.spire.presentation.packages.sprar recoveredValue0 = this.spr_u2546__u2326_((int)(arg0), (com.spire.presentation.packages.sprdm)(arg1), (java.security.PublicKey)(arg2), (java.util.Date)(arg3));
      com.spire.presentation.packages.sprar recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprvbh recoveredValue6 = new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprifm)((new com.spire.presentation.packages.sprifm((int)(arg0), (java.util.Date)(arg3), (com.spire.presentation.packages.sprar)(recoveredValue1)))), (com.spire.presentation.packages.sprrk)((this.spr_u203C_)));
      return (com.spire.presentation.packages.sprvbh)(recoveredValue6);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public java.security.PublicKey spr_u2527__u2326_(com.spire.presentation.packages.sprvbh arg0) throws com.spire.presentation.packages.sprtqg {
      com.spire.presentation.packages.sprifm recoveredValue0 = ((com.spire.presentation.packages.sprvbh)(arg0)).spr_u2504__u2326_();
      com.spire.presentation.packages.sprifm recoveredValue1 = recoveredValue0;
      try {
         int recoveredValue2 = ((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u250F_();
         switch (recoveredValue2) {
            case 1: case 2: case 3: {
            if (0 != 0) {
               com.spire.presentation.packages.sprifm recoveredValue3 = (com.spire.presentation.packages.sprifm)(recoveredValue1);
               looprecoveredValue4: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprifm recoveredValue5 = (com.spire.presentation.packages.sprifm)(recoveredValue3);
                     recoveredValue3 = recoveredValue5;
                     continue looprecoveredValue4;
                  } else {
                     com.spire.presentation.packages.sprar recoveredValue6 = ((com.spire.presentation.packages.sprifm)(recoveredValue3)).spr_u2447_();
                     com.spire.presentation.packages.sprwcm recoveredValue7 = (com.spire.presentation.packages.sprwcm)((java.lang.Object)(recoveredValue6));
                     com.spire.presentation.packages.sprwcm recoveredValue8 = recoveredValue7;
                     java.security.spec.RSAPublicKeySpec recoveredValue12 = new java.security.spec.RSAPublicKeySpec((java.math.BigInteger)((((com.spire.presentation.packages.sprwcm)(recoveredValue8)).spr_u2542__uFE3B_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwcm)(recoveredValue8)).spr_u2157__uFE34_())));
                     java.security.spec.RSAPublicKeySpec recoveredValue13 = recoveredValue12;
                     java.lang.String recoveredValue14 = "RSA";
                     java.security.PublicKey recoveredValue15 = this.spr_u2519__u2326_((java.lang.String)(recoveredValue14), (java.security.spec.KeySpec)(recoveredValue13));
                     return (java.security.PublicKey)(recoveredValue15);
                  }
               }
            } else {
               com.spire.presentation.packages.sprar recoveredValue16 = ((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u2447_();
               com.spire.presentation.packages.sprwcm recoveredValue17 = (com.spire.presentation.packages.sprwcm)((java.lang.Object)(recoveredValue16));
               com.spire.presentation.packages.sprwcm recoveredValue18 = recoveredValue17;
               java.security.spec.RSAPublicKeySpec recoveredValue22 = new java.security.spec.RSAPublicKeySpec((java.math.BigInteger)((((com.spire.presentation.packages.sprwcm)(recoveredValue18)).spr_u2542__uFE3B_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwcm)(recoveredValue18)).spr_u2157__uFE34_())));
               java.security.spec.RSAPublicKeySpec recoveredValue23 = recoveredValue22;
               java.lang.String recoveredValue24 = "RSA";
               java.security.PublicKey recoveredValue25 = this.spr_u2519__u2326_((java.lang.String)(recoveredValue24), (java.security.spec.KeySpec)(recoveredValue23));
               return (java.security.PublicKey)(recoveredValue25);
            }
            }
            case 4: case 5: case 6: case 7: case 8: case 9: case 10: case 11: case 12: case 13: case 14: case 15: case 21: default: {
            com.spire.presentation.packages.sprtqg recoveredValue35 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprpaz.spr_u2156__u201C_((java.lang.String)(("4J*J.S/\u00041Q#H(GaO$]aE-C.V(P)IaA/G.Q/P$V$@{\u0004"))))))))).append((int)((((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u250F_())))))).toString())));
            throw recoveredValue35;
            }
            case 16: case 20: {
            com.spire.presentation.packages.sprar recoveredValue36 = ((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u2447_();
            com.spire.presentation.packages.sprehm recoveredValue37 = (com.spire.presentation.packages.sprehm)((java.lang.Object)(recoveredValue36));
            com.spire.presentation.packages.sprehm recoveredValue38 = recoveredValue37;
            javax.crypto.spec.DHPublicKeySpec recoveredValue43 = new javax.crypto.spec.DHPublicKeySpec((java.math.BigInteger)((((com.spire.presentation.packages.sprehm)(recoveredValue38)).spr_u3181_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprehm)(recoveredValue38)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprehm)(recoveredValue38)).spr_u2584__u2020_())));
            javax.crypto.spec.DHPublicKeySpec recoveredValue44 = recoveredValue43;
            java.lang.String recoveredValue45 = "uOwB]B\\";
            java.lang.String recoveredValue46 = com.spire.presentation.packages.sprxyy.spr_u2156__u201C_((java.lang.String)(recoveredValue45));
            java.security.PublicKey recoveredValue47 = this.spr_u2519__u2326_((java.lang.String)(recoveredValue46), (java.security.spec.KeySpec)(recoveredValue44));
            return (java.security.PublicKey)(recoveredValue47);
            }
            case 17: {
            com.spire.presentation.packages.sprar recoveredValue48 = ((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u2447_();
            com.spire.presentation.packages.sprfjm recoveredValue49 = (com.spire.presentation.packages.sprfjm)((java.lang.Object)(recoveredValue48));
            com.spire.presentation.packages.sprfjm recoveredValue50 = recoveredValue49;
            java.security.spec.DSAPublicKeySpec recoveredValue56 = new java.security.spec.DSAPublicKeySpec((java.math.BigInteger)((((com.spire.presentation.packages.sprfjm)(recoveredValue50)).spr_u3181_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprfjm)(recoveredValue50)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprfjm)(recoveredValue50)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprfjm)(recoveredValue50)).spr_u2584__u2020_())));
            java.security.spec.DSAPublicKeySpec recoveredValue57 = recoveredValue56;
            java.lang.String recoveredValue58 = "DSA";
            java.security.PublicKey recoveredValue59 = this.spr_u2519__u2326_((java.lang.String)(recoveredValue58), (java.security.spec.KeySpec)(recoveredValue57));
            return (java.security.PublicKey)(recoveredValue59);
            }
            case 18: {
            com.spire.presentation.packages.sprar recoveredValue60 = ((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u2447_();
            com.spire.presentation.packages.sprvdm recoveredValue61 = (com.spire.presentation.packages.sprvdm)((java.lang.Object)(recoveredValue60));
            com.spire.presentation.packages.sprvdm recoveredValue62 = recoveredValue61;
            com.spire.presentation.packages.sprlem recoveredValue63 = ((com.spire.presentation.packages.sprvdm)(recoveredValue61)).spr_u3027__u2476_();
            com.spire.presentation.packages.sprlem recoveredValue64 = com.spire.presentation.packages.sprhrm.spr_u203C_;
            boolean recoveredValue65 = ((com.spire.presentation.packages.sprlem)(recoveredValue63)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue64));
            if (!((recoveredValue65 ? 1 : 0) == 0)) {
               java.math.BigInteger recoveredValue66 = ((com.spire.presentation.packages.sprvdm)(recoveredValue62)).spr_u250C__u232D_();
               byte[] recoveredValue67 = com.spire.presentation.packages.sprhdf.spr_u2508__u201D_((java.math.BigInteger)(recoveredValue66));
               byte[] recoveredValue68 = recoveredValue67;
               int recoveredValue69 = recoveredValue67.length;
               if (recoveredValue69 < 1) {
                  java.lang.IllegalArgumentException recoveredValue73 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxyy.spr_u2156__u201C_((java.lang.String)(("yMFB\\JT\u0003sVBUU\u0011\u0005\u0016\u0001\u001a\u0010SEA\\JS\u0003[FI"))))));
                  throw recoveredValue73;
               } else {
                  byte recoveredValue74 = recoveredValue68[0];
                  if (!(64 == recoveredValue74)) {
                     java.lang.IllegalArgumentException recoveredValue78 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxyy.spr_u2156__u201C_((java.lang.String)(("yMFB\\JT\u0003sVBUU\u0011\u0005\u0016\u0001\u001a\u0010SEA\\JS\u0003[FI"))))));
                     throw recoveredValue78;
                  }
                  java.lang.String recoveredValue79 = "|\u0005l";
                  java.lang.String recoveredValue80 = com.spire.presentation.packages.sprpaz.spr_u2156__u201C_((java.lang.String)(recoveredValue79));
                  com.spire.presentation.packages.sprvhm recoveredValue87 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprtu.spr_u201D_))))), (byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue68), (int)(1), (int)((recoveredValue68.length))))));
                  java.security.PublicKey recoveredValue88 = this.spr_u2531__u232B_((java.lang.String)(recoveredValue80), (com.spire.presentation.packages.sprvhm)(recoveredValue87));
                  return (java.security.PublicKey)(recoveredValue88);
               }
            }
            java.lang.String recoveredValue89 = "fsgx";
            java.lang.String recoveredValue90 = com.spire.presentation.packages.sprxyy.spr_u2156__u201C_((java.lang.String)(recoveredValue89));
            java.security.PublicKey recoveredValue91 = this.spr_u2518__u232B_((java.lang.String)(recoveredValue90), (com.spire.presentation.packages.sprtem)(recoveredValue62));
            return (java.security.PublicKey)(recoveredValue91);
            }
            case 19: {
            java.lang.String recoveredValue92 = "a\u0002`\u0012e";
            java.lang.String recoveredValue93 = com.spire.presentation.packages.sprpaz.spr_u2156__u201C_((java.lang.String)(recoveredValue92));
            com.spire.presentation.packages.sprar recoveredValue94 = ((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u2447_();
            com.spire.presentation.packages.sprrim recoveredValue95 = (com.spire.presentation.packages.sprrim)((java.lang.Object)(recoveredValue94));
            java.security.PublicKey recoveredValue96 = this.spr_u2518__u232B_((java.lang.String)(recoveredValue93), (com.spire.presentation.packages.sprtem)(recoveredValue95));
            return (java.security.PublicKey)(recoveredValue96);
            }
            case 22: {
            com.spire.presentation.packages.sprar recoveredValue97 = ((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u2447_();
            com.spire.presentation.packages.sprfcm recoveredValue98 = (com.spire.presentation.packages.sprfcm)((java.lang.Object)(recoveredValue97));
            com.spire.presentation.packages.sprfcm recoveredValue99 = recoveredValue98;
            java.math.BigInteger recoveredValue100 = ((com.spire.presentation.packages.sprfcm)(recoveredValue98)).spr_u250C__u232D_();
            byte[] recoveredValue101 = com.spire.presentation.packages.sprhdf.spr_u2508__u201D_((java.math.BigInteger)(recoveredValue100));
            byte[] recoveredValue102 = recoveredValue101;
            int recoveredValue103 = recoveredValue101.length;
            if (recoveredValue103 < 1) {
               java.lang.IllegalArgumentException recoveredValue107 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxyy.spr_u2156__u201C_((java.lang.String)(("j^UQOYG\u0010fT\u0011\u0005\u0016\u0001\u001a\u0010SEA\\JS\u0003[FI"))))));
               throw recoveredValue107;
            } else {
               byte recoveredValue108 = recoveredValue102[0];
               if (!(64 == recoveredValue108)) {
                  java.lang.IllegalArgumentException recoveredValue112 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxyy.spr_u2156__u201C_((java.lang.String)(("j^UQOYG\u0010fT\u0011\u0005\u0016\u0001\u001a\u0010SEA\\JS\u0003[FI"))))));
                  throw recoveredValue112;
               }
               java.lang.String recoveredValue113 = "a%`\u0012e";
               java.lang.String recoveredValue114 = com.spire.presentation.packages.sprpaz.spr_u2156__u201C_((java.lang.String)(recoveredValue113));
               com.spire.presentation.packages.sprvhm recoveredValue121 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprtu.spr_u2020_))))), (byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue102), (int)(1), (int)((recoveredValue102.length))))));
               java.security.PublicKey recoveredValue122 = this.spr_u2531__u232B_((java.lang.String)(recoveredValue114), (com.spire.presentation.packages.sprvhm)(recoveredValue121));
               return (java.security.PublicKey)(recoveredValue122);
            }
            }
         }
      } catch (com.spire.presentation.packages.sprtqg recoveredValue123) {
         throw recoveredValue123;
      } catch (java.lang.Exception recoveredValue124) {
         com.spire.presentation.packages.sprtqg recoveredValue128 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprxyy.spr_u2156__u201C_((java.lang.String)(("U[SF@WYL^\u0003SL^PDQE@DJ^D\u0010SEA\\JS\u0003[FI"))))), (java.lang.Exception)(recoveredValue124));
         throw recoveredValue128;
      }
   }

   public sprjzg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2026_ = new sprcyg(new sprxil(s));
      return this;
   }

   public sprvbh spr_u2530__u232B_/* $VF was: spr┰⌫ */(int i, PublicKey publickey, Date date) throws sprtqg {
      return this.spr_u224B__u232B_/* $VF was: spr≋⌫ */(i, null, publickey, date);
   }

   public sprjzg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2026_ = new sprcyg(new sprkhi(provider));
      return this;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public java.security.PrivateKey spr_u258F__u2326_(com.spire.presentation.packages.sprmah arg0) throws com.spire.presentation.packages.sprtqg {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprprg);
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprprg recoveredValue1 = (com.spire.presentation.packages.sprprg)((java.lang.Object)(arg0));
         java.security.PrivateKey recoveredValue2 = ((com.spire.presentation.packages.sprprg)(recoveredValue1)).spr_u25D1__u2042_();
         return (java.security.PrivateKey)(recoveredValue2);
      }
      com.spire.presentation.packages.sprifm recoveredValue3 = ((com.spire.presentation.packages.sprmah)(arg0)).spr_u2504__u2326_();
      com.spire.presentation.packages.sprifm recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprar recoveredValue5 = ((com.spire.presentation.packages.sprmah)(arg0)).spr_u2586__u2326_();
      com.spire.presentation.packages.sprar recoveredValue6 = recoveredValue5;
      try {
         int recoveredValue7 = ((com.spire.presentation.packages.sprifm)(recoveredValue4)).spr_u250F_();
         switch (recoveredValue7) {
            case 1: case 2: case 3: {
            if (0 != 0) {
               com.spire.presentation.packages.sprifm recoveredValue8 = (com.spire.presentation.packages.sprifm)(recoveredValue4);
               looprecoveredValue9: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprifm recoveredValue10 = (com.spire.presentation.packages.sprifm)(recoveredValue8);
                     recoveredValue8 = recoveredValue10;
                     continue looprecoveredValue9;
                  } else {
                     com.spire.presentation.packages.sprar recoveredValue11 = ((com.spire.presentation.packages.sprifm)(recoveredValue8)).spr_u2447_();
                     com.spire.presentation.packages.sprwcm recoveredValue12 = (com.spire.presentation.packages.sprwcm)((java.lang.Object)(recoveredValue11));
                     com.spire.presentation.packages.sprwcm recoveredValue13 = recoveredValue12;
                     com.spire.presentation.packages.sprhbm recoveredValue14 = (com.spire.presentation.packages.sprhbm)((java.lang.Object)(recoveredValue6));
                     com.spire.presentation.packages.sprhbm recoveredValue15 = recoveredValue14;
                     java.security.spec.RSAPrivateCrtKeySpec recoveredValue25 = new java.security.spec.RSAPrivateCrtKeySpec((java.math.BigInteger)((((com.spire.presentation.packages.sprhbm)(recoveredValue15)).spr_u2542__uFE3B_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwcm)(recoveredValue13)).spr_u2157__uFE34_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhbm)(recoveredValue15)).spr_u257C__u21C7_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhbm)(recoveredValue15)).spr_uFE34__u2476_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhbm)(recoveredValue15)).spr_u233E__u2500_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhbm)(recoveredValue15)).spr_u2592__u2476_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhbm)(recoveredValue15)).spr_u2581__u2476_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhbm)(recoveredValue15)).spr_u252C__u2476_())));
                     java.security.spec.RSAPrivateCrtKeySpec recoveredValue26 = recoveredValue25;
                     java.lang.String recoveredValue27 = "RSA";
                     java.security.PrivateKey recoveredValue28 = this.spr_u2327__u2326_((java.lang.String)(recoveredValue27), (java.security.spec.KeySpec)(recoveredValue26));
                     return (java.security.PrivateKey)(recoveredValue28);
                  }
               }
            } else {
               com.spire.presentation.packages.sprar recoveredValue29 = ((com.spire.presentation.packages.sprifm)(recoveredValue4)).spr_u2447_();
               com.spire.presentation.packages.sprwcm recoveredValue30 = (com.spire.presentation.packages.sprwcm)((java.lang.Object)(recoveredValue29));
               com.spire.presentation.packages.sprwcm recoveredValue31 = recoveredValue30;
               com.spire.presentation.packages.sprhbm recoveredValue32 = (com.spire.presentation.packages.sprhbm)((java.lang.Object)(recoveredValue6));
               com.spire.presentation.packages.sprhbm recoveredValue33 = recoveredValue32;
               java.security.spec.RSAPrivateCrtKeySpec recoveredValue43 = new java.security.spec.RSAPrivateCrtKeySpec((java.math.BigInteger)((((com.spire.presentation.packages.sprhbm)(recoveredValue33)).spr_u2542__uFE3B_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprwcm)(recoveredValue31)).spr_u2157__uFE34_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhbm)(recoveredValue33)).spr_u257C__u21C7_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhbm)(recoveredValue33)).spr_uFE34__u2476_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhbm)(recoveredValue33)).spr_u233E__u2500_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhbm)(recoveredValue33)).spr_u2592__u2476_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhbm)(recoveredValue33)).spr_u2581__u2476_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhbm)(recoveredValue33)).spr_u252C__u2476_())));
               java.security.spec.RSAPrivateCrtKeySpec recoveredValue44 = recoveredValue43;
               java.lang.String recoveredValue45 = "RSA";
               java.security.PrivateKey recoveredValue46 = this.spr_u2327__u2326_((java.lang.String)(recoveredValue45), (java.security.spec.KeySpec)(recoveredValue44));
               return (java.security.PrivateKey)(recoveredValue46);
            }
            }
            case 4: case 5: case 6: case 7: case 8: case 9: case 10: case 11: case 12: case 13: case 14: case 15: case 21: default: {
            com.spire.presentation.packages.sprtqg recoveredValue56 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxyy.spr_u2156__u201C_((java.lang.String)(("V^H^LGM\u0010SEA\\JS\u0003[FI\u0003QOWLBJDK]\u0003UMSLEMDFBFT\u0019\u0010"))))))))).append((int)((((com.spire.presentation.packages.sprifm)(recoveredValue4)).spr_u250F_())))))).toString())));
            throw recoveredValue56;
            }
            case 16: case 20: {
            com.spire.presentation.packages.sprar recoveredValue57 = ((com.spire.presentation.packages.sprifm)(recoveredValue4)).spr_u2447_();
            com.spire.presentation.packages.sprehm recoveredValue58 = (com.spire.presentation.packages.sprehm)((java.lang.Object)(recoveredValue57));
            com.spire.presentation.packages.sprehm recoveredValue59 = recoveredValue58;
            com.spire.presentation.packages.sprlam recoveredValue60 = (com.spire.presentation.packages.sprlam)((java.lang.Object)(recoveredValue6));
            com.spire.presentation.packages.sprlam recoveredValue61 = recoveredValue60;
            javax.crypto.spec.DHPrivateKeySpec recoveredValue66 = new javax.crypto.spec.DHPrivateKeySpec((java.math.BigInteger)((((com.spire.presentation.packages.sprlam)(recoveredValue61)).spr_u2546__uFEFF__u2014_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprehm)(recoveredValue59)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprehm)(recoveredValue59)).spr_u2584__u2020_())));
            javax.crypto.spec.DHPrivateKeySpec recoveredValue67 = recoveredValue66;
            java.lang.String recoveredValue68 = "a-c I H";
            java.lang.String recoveredValue69 = com.spire.presentation.packages.sprpaz.spr_u2156__u201C_((java.lang.String)(recoveredValue68));
            java.security.PrivateKey recoveredValue70 = this.spr_u2327__u2326_((java.lang.String)(recoveredValue69), (java.security.spec.KeySpec)(recoveredValue67));
            return (java.security.PrivateKey)(recoveredValue70);
            }
            case 17: {
            com.spire.presentation.packages.sprar recoveredValue71 = ((com.spire.presentation.packages.sprifm)(recoveredValue4)).spr_u2447_();
            com.spire.presentation.packages.sprfjm recoveredValue72 = (com.spire.presentation.packages.sprfjm)((java.lang.Object)(recoveredValue71));
            com.spire.presentation.packages.sprfjm recoveredValue73 = recoveredValue72;
            com.spire.presentation.packages.sproyl recoveredValue74 = (com.spire.presentation.packages.sproyl)((java.lang.Object)(recoveredValue6));
            com.spire.presentation.packages.sproyl recoveredValue75 = recoveredValue74;
            java.security.spec.DSAPrivateKeySpec recoveredValue81 = new java.security.spec.DSAPrivateKeySpec((java.math.BigInteger)((((com.spire.presentation.packages.sproyl)(recoveredValue75)).spr_u2546__uFEFF__u2014_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprfjm)(recoveredValue73)).spr_u2523__u2046_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprfjm)(recoveredValue73)).spr_u322C__u20DD_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprfjm)(recoveredValue73)).spr_u2584__u2020_())));
            java.security.spec.DSAPrivateKeySpec recoveredValue82 = recoveredValue81;
            java.lang.String recoveredValue83 = "DSA";
            java.security.PrivateKey recoveredValue84 = this.spr_u2327__u2326_((java.lang.String)(recoveredValue83), (java.security.spec.KeySpec)(recoveredValue82));
            return (java.security.PrivateKey)(recoveredValue84);
            }
            case 18: {
            com.spire.presentation.packages.sprar recoveredValue85 = ((com.spire.presentation.packages.sprifm)(recoveredValue4)).spr_u2447_();
            com.spire.presentation.packages.sprvdm recoveredValue86 = (com.spire.presentation.packages.sprvdm)((java.lang.Object)(recoveredValue85));
            com.spire.presentation.packages.sprvdm recoveredValue87 = recoveredValue86;
            com.spire.presentation.packages.sprgcm recoveredValue88 = (com.spire.presentation.packages.sprgcm)((java.lang.Object)(recoveredValue6));
            com.spire.presentation.packages.sprgcm recoveredValue89 = recoveredValue88;
            com.spire.presentation.packages.sprlem recoveredValue90 = com.spire.presentation.packages.sprhrm.spr_u203C_;
            com.spire.presentation.packages.sprlem recoveredValue91 = ((com.spire.presentation.packages.sprvdm)(recoveredValue87)).spr_u3027__u2476_();
            boolean recoveredValue92 = ((com.spire.presentation.packages.sprlem)(recoveredValue90)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue91));
            if (!((recoveredValue92 ? 1 : 0) == 0)) {
               java.lang.String recoveredValue93 = "|\u0005l";
               java.lang.String recoveredValue94 = com.spire.presentation.packages.sprpaz.spr_u2156__u201C_((java.lang.String)(recoveredValue93));
               com.spire.presentation.packages.sprcom recoveredValue104 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprtu.spr_u201D_))))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])((com.spire.presentation.packages.sproze.spr_u201C__u222C_((byte[])((com.spire.presentation.packages.sprhdf.spr_u2508__u201D_((java.math.BigInteger)((((com.spire.presentation.packages.sprgcm)(recoveredValue89)).spr_u2546__uFEFF__u2014_()))))))))))));
               java.security.PrivateKey recoveredValue105 = this.spr_u2509__u232B_((java.lang.String)(recoveredValue94), (com.spire.presentation.packages.sprcom)(recoveredValue104));
               return (java.security.PrivateKey)(recoveredValue105);
            }
            java.lang.String recoveredValue106 = "fsgx";
            java.lang.String recoveredValue107 = com.spire.presentation.packages.sprxyy.spr_u2156__u201C_((java.lang.String)(recoveredValue106));
            java.security.PrivateKey recoveredValue108 = this.spr_u258C__u2326_((java.lang.String)(recoveredValue107), (com.spire.presentation.packages.sprtem)(recoveredValue87), (com.spire.presentation.packages.sprgcm)(recoveredValue89));
            return (java.security.PrivateKey)(recoveredValue108);
            }
            case 19: {
            java.lang.String recoveredValue109 = "a\u0002`\u0012e";
            java.lang.String recoveredValue110 = com.spire.presentation.packages.sprpaz.spr_u2156__u201C_((java.lang.String)(recoveredValue109));
            com.spire.presentation.packages.sprar recoveredValue111 = ((com.spire.presentation.packages.sprifm)(recoveredValue4)).spr_u2447_();
            com.spire.presentation.packages.sprrim recoveredValue112 = (com.spire.presentation.packages.sprrim)((java.lang.Object)(recoveredValue111));
            com.spire.presentation.packages.sprgcm recoveredValue113 = (com.spire.presentation.packages.sprgcm)((java.lang.Object)(recoveredValue6));
            java.security.PrivateKey recoveredValue114 = this.spr_u258C__u2326_((java.lang.String)(recoveredValue110), (com.spire.presentation.packages.sprtem)(recoveredValue112), (com.spire.presentation.packages.sprgcm)(recoveredValue113));
            return (java.security.PrivateKey)(recoveredValue114);
            }
            case 22: {
            com.spire.presentation.packages.spragm recoveredValue115 = (com.spire.presentation.packages.spragm)((java.lang.Object)(recoveredValue6));
            com.spire.presentation.packages.spragm recoveredValue116 = recoveredValue115;
            java.lang.String recoveredValue117 = "uGtpq";
            java.lang.String recoveredValue118 = com.spire.presentation.packages.sprxyy.spr_u2156__u201C_((java.lang.String)(recoveredValue117));
            com.spire.presentation.packages.sprcom recoveredValue127 = new com.spire.presentation.packages.sprcom((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprtu.spr_u2020_))))), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])((com.spire.presentation.packages.sprhdf.spr_u2517__u201D_((int)(32), (java.math.BigInteger)((((com.spire.presentation.packages.spragm)(recoveredValue116)).spr_u2546__uFEFF__u2014_())))))))));
            java.security.PrivateKey recoveredValue128 = this.spr_u2509__u232B_((java.lang.String)(recoveredValue118), (com.spire.presentation.packages.sprcom)(recoveredValue127));
            return (java.security.PrivateKey)(recoveredValue128);
            }
         }
      } catch (com.spire.presentation.packages.sprtqg recoveredValue129) {
         throw recoveredValue129;
      } catch (java.lang.Exception recoveredValue130) {
         com.spire.presentation.packages.sprtqg recoveredValue134 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprpaz.spr_u2156__u201C_((java.lang.String)(("\u0004\\\"A1P(K/\u0004\"K/W5V4G5M/CaO$]"))))), (java.lang.Exception)(recoveredValue130));
         throw recoveredValue134;
      }
   }

   private PublicKey spr_u2519__u2326_(String arg0, KeySpec arg1) throws GeneralSecurityException, sprtqg {
      return this.spr_u2026_.spr_u2158_(arg0).generatePublic(arg1);
   }

   private PrivateKey spr_u2327__u2326_(String arg0, KeySpec arg1) throws GeneralSecurityException, sprtqg {
      return this.spr_u2026_.spr_u2158_(arg0).generatePrivate(arg1);
   }

   private /* synthetic */ PublicKey spr_u2531__u232B_(String arg0, sprvhm arg1) throws GeneralSecurityException, IOException, sprtqg {
        X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(arg1.spr_u2018_());
        return this.spr_u2519__u2326_(arg0, x509EncodedKeySpec);
    }

   private java.security.PublicKey spr_u2518__u232B_(java.lang.String arg0, com.spire.presentation.packages.sprtem arg1) throws java.security.GeneralSecurityException, java.io.IOException, com.spire.presentation.packages.sprtqg {
      com.spire.presentation.packages.sprlem recoveredValue0 = ((com.spire.presentation.packages.sprtem)(arg1)).spr_u3027__u2476_();
      com.spire.presentation.packages.sprlem recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprhfm recoveredValue2 = com.spire.presentation.packages.sprkrg.spr_u2328__u2326_((com.spire.presentation.packages.sprlem)(recoveredValue0));
      com.spire.presentation.packages.sprhfm recoveredValue3 = recoveredValue2;
      java.math.BigInteger recoveredValue4 = ((com.spire.presentation.packages.sprtem)(arg1)).spr_u250C__u232D_();
      com.spire.presentation.packages.sprgxh recoveredValue5 = ((com.spire.presentation.packages.sprhfm)(recoveredValue3)).spr_u00AC__u203C_();
      com.spire.presentation.packages.spreuh recoveredValue6 = com.spire.presentation.packages.sprkrg.spr_u2557__u2326_((java.math.BigInteger)(recoveredValue4), (com.spire.presentation.packages.sprgxh)(recoveredValue5));
      com.spire.presentation.packages.spreuh recoveredValue7 = recoveredValue6;
      java.security.spec.ECPublicKeySpec recoveredValue16 = new java.security.spec.ECPublicKeySpec((java.security.spec.ECPoint)((new java.security.spec.ECPoint((java.math.BigInteger)((((com.spire.presentation.packages.sprlsh)((((com.spire.presentation.packages.spreuh)(recoveredValue7)).spr_u25A8__u203B_()))).spr_u2158__u203C_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprlsh)((((com.spire.presentation.packages.spreuh)(recoveredValue7)).spr_u2578__u203C_()))).spr_u2158__u203C_()))))), (java.security.spec.ECParameterSpec)((this.spr_u222B__u232B_((com.spire.presentation.packages.sprlem)(recoveredValue1), (com.spire.presentation.packages.sprhfm)(recoveredValue3)))));
      java.security.spec.ECPublicKeySpec recoveredValue17 = recoveredValue16;
      java.security.PublicKey recoveredValue18 = this.spr_u2519__u2326_((java.lang.String)(arg0), (java.security.spec.KeySpec)(recoveredValue17));
      return (java.security.PublicKey)(recoveredValue18);
   }

   private /* synthetic */ PrivateKey spr_u2509__u232B_(String arg0, sprcom arg1) throws GeneralSecurityException, IOException, sprtqg {
        PKCS8EncodedKeySpec pKCS8EncodedKeySpec = new PKCS8EncodedKeySpec(arg1.spr_u2018_());
        return this.spr_u2327__u2326_(arg0, pKCS8EncodedKeySpec);
    }

   private /* synthetic */ PrivateKey spr_u258C__u2326_(String arg0, sprtem arg1, sprgcm arg2) throws GeneralSecurityException, sprtqg {
        ECPrivateKeySpec eCPrivateKeySpec = new ECPrivateKeySpec(arg2.spr_u2546__uFEFF__u2014_(), this.spr_u2513__u2326_(arg1.spr_u3027__u2476_()));
        return this.spr_u2327__u2326_(arg0, eCPrivateKeySpec);
    }

   private java.security.spec.ECParameterSpec spr_u2513__u2326_(com.spire.presentation.packages.sprlem arg0) throws java.security.NoSuchAlgorithmException, java.security.NoSuchProviderException, java.security.spec.InvalidParameterSpecException {
      com.spire.presentation.packages.sprhfm recoveredValue0 = com.spire.presentation.packages.sprkrg.spr_u2328__u2326_((com.spire.presentation.packages.sprlem)(arg0));
      java.security.spec.ECParameterSpec recoveredValue1 = this.spr_u222B__u232B_((com.spire.presentation.packages.sprlem)(arg0), (com.spire.presentation.packages.sprhfm)(recoveredValue0));
      return recoveredValue1;
   }

   private com.spire.presentation.packages.sprar spr_u2546__u2326_(int arg0, com.spire.presentation.packages.sprdm arg1, java.security.PublicKey arg2, java.util.Date arg3) throws com.spire.presentation.packages.sprtqg {
      boolean recoveredValue0 = ((java.lang.Object)(arg2) instanceof java.security.interfaces.RSAPublicKey);
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         java.security.interfaces.RSAPublicKey recoveredValue1 = (java.security.interfaces.RSAPublicKey)((java.lang.Object)(arg2));
         java.security.interfaces.RSAPublicKey recoveredValue2 = recoveredValue1;
         com.spire.presentation.packages.sprwcm recoveredValue6 = new com.spire.presentation.packages.sprwcm((java.math.BigInteger)((((java.security.interfaces.RSAPublicKey)(recoveredValue2)).getModulus())), (java.math.BigInteger)((((java.security.interfaces.RSAPublicKey)(recoveredValue2)).getPublicExponent())));
         return (com.spire.presentation.packages.sprar)(recoveredValue6);
      }
      boolean recoveredValue7 = ((java.lang.Object)(arg2) instanceof java.security.interfaces.DSAPublicKey);
      if (!((recoveredValue7 ? 1 : 0) == 0)) {
         java.security.interfaces.DSAPublicKey recoveredValue8 = (java.security.interfaces.DSAPublicKey)((java.lang.Object)(arg2));
         java.security.interfaces.DSAPublicKey recoveredValue9 = recoveredValue8;
         java.security.interfaces.DSAParams recoveredValue10 = ((java.security.interfaces.DSAPublicKey)(recoveredValue8)).getParams();
         java.security.interfaces.DSAParams recoveredValue11 = recoveredValue10;
         com.spire.presentation.packages.sprfjm recoveredValue17 = new com.spire.presentation.packages.sprfjm((java.math.BigInteger)((((java.security.interfaces.DSAParams)(recoveredValue11)).getP())), (java.math.BigInteger)((((java.security.interfaces.DSAParams)(recoveredValue11)).getQ())), (java.math.BigInteger)((((java.security.interfaces.DSAParams)(recoveredValue11)).getG())), (java.math.BigInteger)((((java.security.interfaces.DSAPublicKey)(recoveredValue9)).getY())));
         return (com.spire.presentation.packages.sprar)(recoveredValue17);
      }
      boolean recoveredValue18 = ((java.lang.Object)(arg2) instanceof javax.crypto.interfaces.DHPublicKey);
      if (!((recoveredValue18 ? 1 : 0) == 0)) {
         javax.crypto.interfaces.DHPublicKey recoveredValue19 = (javax.crypto.interfaces.DHPublicKey)((java.lang.Object)(arg2));
         javax.crypto.interfaces.DHPublicKey recoveredValue20 = recoveredValue19;
         javax.crypto.spec.DHParameterSpec recoveredValue21 = ((javax.crypto.interfaces.DHPublicKey)(recoveredValue19)).getParams();
         javax.crypto.spec.DHParameterSpec recoveredValue22 = recoveredValue21;
         com.spire.presentation.packages.sprehm recoveredValue27 = new com.spire.presentation.packages.sprehm((java.math.BigInteger)((((javax.crypto.spec.DHParameterSpec)(recoveredValue22)).getP())), (java.math.BigInteger)((((javax.crypto.spec.DHParameterSpec)(recoveredValue22)).getG())), (java.math.BigInteger)((((javax.crypto.interfaces.DHPublicKey)(recoveredValue20)).getY())));
         return (com.spire.presentation.packages.sprar)(recoveredValue27);
      }
      boolean recoveredValue28 = ((java.lang.Object)(arg2) instanceof java.security.interfaces.ECPublicKey);
      if (!((recoveredValue28 ? 1 : 0) == 0)) {
         byte[] recoveredValue29 = ((java.security.PublicKey)(arg2)).getEncoded();
         com.spire.presentation.packages.sprvhm recoveredValue30 = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_((java.lang.Object)(recoveredValue29));
         com.spire.presentation.packages.sprvhm recoveredValue31 = recoveredValue30;
         com.spire.presentation.packages.sprddm recoveredValue32 = ((com.spire.presentation.packages.sprvhm)(recoveredValue30)).spr_u250F_();
         com.spire.presentation.packages.sprco recoveredValue33 = ((com.spire.presentation.packages.sprddm)(recoveredValue32)).spr_u25D1_();
         com.spire.presentation.packages.sprlem recoveredValue34 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue33));
         com.spire.presentation.packages.sprlem recoveredValue35 = recoveredValue34;
         com.spire.presentation.packages.sprzkl recoveredValue36 = com.spire.presentation.packages.sprnhm.spr_u2539__u244A_((com.spire.presentation.packages.sprlem)(recoveredValue34));
         com.spire.presentation.packages.sprzkl recoveredValue37 = recoveredValue36;
         com.spire.presentation.packages.sprfvg recoveredValue41 = new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprgbf)((((com.spire.presentation.packages.sprvhm)(recoveredValue31)).spr_u2153__u21A0_()))).spr_u00A7__u00AC_())));
         com.spire.presentation.packages.sprfvg recoveredValue42 = recoveredValue41;
         com.spire.presentation.packages.sprfim recoveredValue45 = new com.spire.presentation.packages.sprfim((com.spire.presentation.packages.sprgxh)((((com.spire.presentation.packages.sprzkl)(recoveredValue37)).spr_u00AC__u203C_())), (com.spire.presentation.packages.sproug)(recoveredValue42));
         com.spire.presentation.packages.sprfim recoveredValue46 = recoveredValue45;
         if (!(arg0 != 18)) {
            com.spire.presentation.packages.sprfzg recoveredValue47 = this.spr_u2529__u232B_((com.spire.presentation.packages.sprdm)(arg1));
            com.spire.presentation.packages.sprfzg recoveredValue48 = recoveredValue47;
            com.spire.presentation.packages.sprvdm recoveredValue53 = new com.spire.presentation.packages.sprvdm((com.spire.presentation.packages.sprlem)(recoveredValue35), (com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprfim)(recoveredValue46)).spr_u25A8__u21A0_())), (int)((((com.spire.presentation.packages.sprfzg)(recoveredValue48)).spr_u2541__u2013_())), (int)((((com.spire.presentation.packages.sprfzg)(recoveredValue48)).spr_uFE3C__u232C_())));
            return (com.spire.presentation.packages.sprar)(recoveredValue53);
         }
         if (!(arg0 != 19)) {
            com.spire.presentation.packages.sprrim recoveredValue56 = new com.spire.presentation.packages.sprrim((com.spire.presentation.packages.sprlem)(recoveredValue35), (com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprfim)(recoveredValue46)).spr_u25A8__u21A0_())));
            return (com.spire.presentation.packages.sprar)(recoveredValue56);
         }
         com.spire.presentation.packages.sprtqg recoveredValue60 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprxyy.spr_u2156__u201C_((java.lang.String)(("V^H^LGM\u0010fs\u0003QOWLBJDK]"))))));
         throw recoveredValue60;
      }
      java.lang.String recoveredValue61 = ((java.security.PublicKey)(arg2)).getAlgorithm();
      java.lang.String recoveredValue62 = "a\u0005\u0016";
      java.lang.String recoveredValue63 = com.spire.presentation.packages.sprpaz.spr_u2156__u201C_((java.lang.String)(recoveredValue62));
      boolean recoveredValue64 = ((java.lang.String)(recoveredValue61)).regionMatches((boolean)(((1 & 1) != 0)), (int)(0), (java.lang.String)(recoveredValue63), (int)(0), (int)(3));
      if (!((recoveredValue64 ? 1 : 0) == 0)) {
         byte[] recoveredValue65 = ((java.security.PublicKey)(arg2)).getEncoded();
         com.spire.presentation.packages.sprvhm recoveredValue66 = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_((java.lang.Object)(recoveredValue65));
         com.spire.presentation.packages.sprvhm recoveredValue67 = recoveredValue66;
         byte[] recoveredValue68 = new byte[33];
         byte[] recoveredValue69 = recoveredValue68;
         recoveredValue69[0] = (byte)(64);
         com.spire.presentation.packages.sprgbf recoveredValue70 = ((com.spire.presentation.packages.sprvhm)(recoveredValue67)).spr_u2153__u21A0_();
         byte[] recoveredValue71 = ((com.spire.presentation.packages.sprgbf)(recoveredValue70)).spr_u00A7__u00AC_();
         int recoveredValue72 = recoveredValue69.length;
         int recoveredValue73 = (recoveredValue72 - 1);
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue71), (int)(0), (java.lang.Object)(recoveredValue69), (int)(1), (int)(recoveredValue73));
         com.spire.presentation.packages.sprfcm recoveredValue78 = new com.spire.presentation.packages.sprfcm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprxu.spr_uFE3C_)), (java.math.BigInteger)((new java.math.BigInteger((int)(1), (byte[])(recoveredValue69)))));
         return (com.spire.presentation.packages.sprar)(recoveredValue78);
      }
      java.lang.String recoveredValue79 = ((java.security.PublicKey)(arg2)).getAlgorithm();
      java.lang.String recoveredValue80 = "{\u0002";
      java.lang.String recoveredValue81 = com.spire.presentation.packages.sprxyy.spr_u2156__u201C_((java.lang.String)(recoveredValue80));
      boolean recoveredValue82 = ((java.lang.String)(recoveredValue79)).regionMatches((boolean)(((1 & 1) != 0)), (int)(0), (java.lang.String)(recoveredValue81), (int)(0), (int)(2));
      if (!((recoveredValue82 ? 1 : 0) == 0)) {
         byte[] recoveredValue83 = ((java.security.PublicKey)(arg2)).getEncoded();
         com.spire.presentation.packages.sprvhm recoveredValue84 = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_((java.lang.Object)(recoveredValue83));
         com.spire.presentation.packages.sprvhm recoveredValue85 = recoveredValue84;
         byte[] recoveredValue86 = new byte[33];
         byte[] recoveredValue87 = recoveredValue86;
         recoveredValue87[0] = (byte)(64);
         com.spire.presentation.packages.sprgbf recoveredValue88 = ((com.spire.presentation.packages.sprvhm)(recoveredValue85)).spr_u2153__u21A0_();
         byte[] recoveredValue89 = ((com.spire.presentation.packages.sprgbf)(recoveredValue88)).spr_u00A7__u00AC_();
         int recoveredValue90 = recoveredValue87.length;
         int recoveredValue91 = (recoveredValue90 - 1);
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue89), (int)(0), (java.lang.Object)(recoveredValue87), (int)(1), (int)(recoveredValue91));
         com.spire.presentation.packages.sprfzg recoveredValue92 = this.spr_u2529__u232B_((com.spire.presentation.packages.sprdm)(arg1));
         com.spire.presentation.packages.sprfzg recoveredValue93 = recoveredValue92;
         com.spire.presentation.packages.sprvdm recoveredValue100 = new com.spire.presentation.packages.sprvdm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprhrm.spr_u203C_)), (java.math.BigInteger)((new java.math.BigInteger((int)(1), (byte[])(recoveredValue87)))), (int)((((com.spire.presentation.packages.sprfzg)(recoveredValue93)).spr_u2541__u2013_())), (int)((((com.spire.presentation.packages.sprfzg)(recoveredValue93)).spr_uFE3C__u232C_())));
         return (com.spire.presentation.packages.sprar)(recoveredValue100);
      }
      com.spire.presentation.packages.sprtqg recoveredValue104 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprpaz.spr_u2156__u201C_((java.lang.String)(("Q/O/K6JaO$]aG-E2W"))))));
      throw recoveredValue104;
   }

   private com.spire.presentation.packages.sprfzg spr_u2529__u232B_(com.spire.presentation.packages.sprdm arg0) {
      if (((java.lang.Object)(null)) != ((java.lang.Object)(arg0))) {
         com.spire.presentation.packages.sprfzg recoveredValue0 = (com.spire.presentation.packages.sprfzg)(arg0);
         return (com.spire.presentation.packages.sprfzg)(recoveredValue0);
      } else {
         com.spire.presentation.packages.sprfzg recoveredValue1 = com.spire.presentation.packages.sprjzg.spr_u201D_;
         return (com.spire.presentation.packages.sprfzg)(recoveredValue1);
      }
   }

   private java.security.spec.ECParameterSpec spr_u222B__u232B_(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprhfm arg1) throws java.security.spec.InvalidParameterSpecException, java.security.NoSuchProviderException, java.security.NoSuchAlgorithmException {
      com.spire.presentation.packages.sprcyg recoveredValue0 = ((com.spire.presentation.packages.sprjzg)(this)).spr_u2026_;
      java.lang.String recoveredValue1 = "EC";
      java.security.AlgorithmParameters recoveredValue2 = ((com.spire.presentation.packages.sprcyg)(recoveredValue0)).spr_u258F__uFEFF__u2014_((java.lang.String)(recoveredValue1));
      java.security.AlgorithmParameters recoveredValue3 = recoveredValue2;
      java.lang.Class recoveredValue4 = java.security.spec.ECParameterSpec.class;
      java.security.spec.ECGenParameterSpec recoveredValue7 = new java.security.spec.ECGenParameterSpec((java.lang.String)((com.spire.presentation.packages.sprnhm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)(arg0)))));
      ((java.security.AlgorithmParameters)(recoveredValue3)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue7));
      java.security.spec.AlgorithmParameterSpec recoveredValue8 = ((java.security.AlgorithmParameters)(recoveredValue3)).getParameterSpec((java.lang.Class)(recoveredValue4));
      java.security.spec.ECParameterSpec recoveredValue9 = (java.security.spec.ECParameterSpec)((java.lang.Object)(recoveredValue8));
      return (java.security.spec.ECParameterSpec)(recoveredValue9);
   }

   private com.spire.presentation.packages.sprar spr_u322C__u20DD__u2326_(com.spire.presentation.packages.sprvbh arg0, java.security.PrivateKey arg1) throws com.spire.presentation.packages.sprtqg {
      int recoveredValue0 = ((com.spire.presentation.packages.sprvbh)(arg0)).spr_u250F_();
      switch (recoveredValue0) {
         case 1: case 2: case 3: {
         if (0 != 0) {
            java.security.PrivateKey recoveredValue1 = (java.security.PrivateKey)(arg1);
            looprecoveredValue2: while (true) {
               if (0 != 0) {
                  java.security.PrivateKey recoveredValue3 = (java.security.PrivateKey)(recoveredValue1);
                  recoveredValue1 = recoveredValue3;
                  continue looprecoveredValue2;
               } else {
                  java.security.interfaces.RSAPrivateCrtKey recoveredValue4 = (java.security.interfaces.RSAPrivateCrtKey)((java.lang.Object)(recoveredValue1));
                  java.security.interfaces.RSAPrivateCrtKey recoveredValue5 = recoveredValue4;
                  com.spire.presentation.packages.sprhbm recoveredValue10 = new com.spire.presentation.packages.sprhbm((java.math.BigInteger)((((java.security.interfaces.RSAPrivateCrtKey)(recoveredValue5)).getPrivateExponent())), (java.math.BigInteger)((((java.security.interfaces.RSAPrivateCrtKey)(recoveredValue5)).getPrimeP())), (java.math.BigInteger)((((java.security.interfaces.RSAPrivateCrtKey)(recoveredValue5)).getPrimeQ())));
                  return (com.spire.presentation.packages.sprar)(recoveredValue10);
               }
            }
         } else {
            java.security.interfaces.RSAPrivateCrtKey recoveredValue11 = (java.security.interfaces.RSAPrivateCrtKey)((java.lang.Object)(arg1));
            java.security.interfaces.RSAPrivateCrtKey recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprhbm recoveredValue17 = new com.spire.presentation.packages.sprhbm((java.math.BigInteger)((((java.security.interfaces.RSAPrivateCrtKey)(recoveredValue12)).getPrivateExponent())), (java.math.BigInteger)((((java.security.interfaces.RSAPrivateCrtKey)(recoveredValue12)).getPrimeP())), (java.math.BigInteger)((((java.security.interfaces.RSAPrivateCrtKey)(recoveredValue12)).getPrimeQ())));
            return (com.spire.presentation.packages.sprar)(recoveredValue17);
         }
         }
         case 4: case 5: case 6: case 7: case 8: case 9: case 10: case 11: case 12: case 13: case 14: case 15: case 21: default: {
         com.spire.presentation.packages.sprtqg recoveredValue21 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprpaz.spr_u2156__u201C_((java.lang.String)(("Q/O/K6JaO$]aG-E2W"))))));
         throw recoveredValue21;
         }
         case 16: case 20: {
         javax.crypto.interfaces.DHPrivateKey recoveredValue22 = (javax.crypto.interfaces.DHPrivateKey)((java.lang.Object)(arg1));
         javax.crypto.interfaces.DHPrivateKey recoveredValue23 = recoveredValue22;
         com.spire.presentation.packages.sprlam recoveredValue26 = new com.spire.presentation.packages.sprlam((java.math.BigInteger)((((javax.crypto.interfaces.DHPrivateKey)(recoveredValue23)).getX())));
         return (com.spire.presentation.packages.sprar)(recoveredValue26);
         }
         case 17: {
         java.security.interfaces.DSAPrivateKey recoveredValue27 = (java.security.interfaces.DSAPrivateKey)((java.lang.Object)(arg1));
         java.security.interfaces.DSAPrivateKey recoveredValue28 = recoveredValue27;
         com.spire.presentation.packages.sproyl recoveredValue31 = new com.spire.presentation.packages.sproyl((java.math.BigInteger)((((java.security.interfaces.DSAPrivateKey)(recoveredValue28)).getX())));
         return (com.spire.presentation.packages.sprar)(recoveredValue31);
         }
         case 18: {
         boolean recoveredValue32 = ((java.lang.Object)(arg1) instanceof java.security.interfaces.ECPrivateKey);
         if (!((recoveredValue32 ? 1 : 0) == 0)) {
            java.security.interfaces.ECPrivateKey recoveredValue33 = (java.security.interfaces.ECPrivateKey)((java.lang.Object)(arg1));
            java.security.interfaces.ECPrivateKey recoveredValue34 = recoveredValue33;
            com.spire.presentation.packages.sprgcm recoveredValue37 = new com.spire.presentation.packages.sprgcm((java.math.BigInteger)((((java.security.interfaces.ECPrivateKey)(recoveredValue34)).getS())));
            return (com.spire.presentation.packages.sprar)(recoveredValue37);
         }
         byte[] recoveredValue38 = ((java.security.PrivateKey)(arg1)).getEncoded();
         com.spire.presentation.packages.sprcom recoveredValue39 = com.spire.presentation.packages.sprcom.spr_u2531__u201C_((java.lang.Object)(recoveredValue38));
         com.spire.presentation.packages.sprcom recoveredValue40 = recoveredValue39;
         try {
            com.spire.presentation.packages.sprgcm recoveredValue48 = new com.spire.presentation.packages.sprgcm((java.math.BigInteger)((new java.math.BigInteger((int)(1), (byte[])((com.spire.presentation.packages.sproze.spr_u222D__u201D_((byte[])((((com.spire.presentation.packages.sproug)((com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)((((com.spire.presentation.packages.sprcom)(recoveredValue40)).spr_u2518__u21C7_())))))).spr_u222D__u21C6_())))))))));
            return (com.spire.presentation.packages.sprar)(recoveredValue48);
         } catch (java.io.IOException recoveredValue49) {
            com.spire.presentation.packages.sprtqg recoveredValue52 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.io.IOException)(recoveredValue49)).getMessage())), (java.lang.Exception)(recoveredValue49));
            throw recoveredValue52;
         }
         }
         case 19: {
         java.security.interfaces.ECPrivateKey recoveredValue53 = (java.security.interfaces.ECPrivateKey)((java.lang.Object)(arg1));
         java.security.interfaces.ECPrivateKey recoveredValue54 = recoveredValue53;
         com.spire.presentation.packages.sprgcm recoveredValue57 = new com.spire.presentation.packages.sprgcm((java.math.BigInteger)((((java.security.interfaces.ECPrivateKey)(recoveredValue54)).getS())));
         return (com.spire.presentation.packages.sprar)(recoveredValue57);
         }
         case 22: {
         byte[] recoveredValue58 = ((java.security.PrivateKey)(arg1)).getEncoded();
         com.spire.presentation.packages.sprcom recoveredValue59 = com.spire.presentation.packages.sprcom.spr_u2531__u201C_((java.lang.Object)(recoveredValue58));
         com.spire.presentation.packages.sprcom recoveredValue60 = recoveredValue59;
         try {
            com.spire.presentation.packages.spragm recoveredValue67 = new com.spire.presentation.packages.spragm((java.math.BigInteger)((new java.math.BigInteger((int)(1), (byte[])((((com.spire.presentation.packages.sproug)((com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)((((com.spire.presentation.packages.sprcom)(recoveredValue60)).spr_u2518__u21C7_())))))).spr_u222D__u21C6_()))))));
            return (com.spire.presentation.packages.sprar)(recoveredValue67);
         } catch (java.io.IOException recoveredValue68) {
            com.spire.presentation.packages.sprtqg recoveredValue71 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.io.IOException)(recoveredValue68)).getMessage())), (java.lang.Exception)(recoveredValue68));
            throw recoveredValue71;
         }
         }
      }
   }
}
