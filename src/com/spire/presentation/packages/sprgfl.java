package com.spire.presentation.packages;


import com.spire.presentation.packages.spranm;
import com.spire.presentation.packages.sprbtm;
import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprcum;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdhl;
import com.spire.presentation.packages.sprdl;
import com.spire.presentation.packages.sprdul;
import com.spire.presentation.packages.sprenm;
import com.spire.presentation.packages.sprfhl;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprgei;
import com.spire.presentation.packages.spriom;
import com.spire.presentation.packages.sprjmm;
import com.spire.presentation.packages.sprjrl;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprlgg;
import com.spire.presentation.packages.sprlyl;
import com.spire.presentation.packages.sprmz;
import com.spire.presentation.packages.sprnfg;
import com.spire.presentation.packages.sprni;
import com.spire.presentation.packages.sprobi;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sproul;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpfl;
import com.spire.presentation.packages.sprqo;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprseca;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprwci;
import com.spire.presentation.packages.sprwkl;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprymm;
import com.spire.presentation.packages.sprzw;
import java.security.AlgorithmParameters;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.SecretKey;

public class sprgfl extends sprwkl {
   private SecureRandom spr_u00A9_;
   private static sprzw spr_u2019_ = new sprfhl();
   private sprni spr_u00B6_ ;
   private PrivateKey spr_u201C_;
   private PublicKey spr_u2018_;
   private List spr_u2020_;
   private byte[] spr_u2026_;
   private sprdul spr_u203C_;
   private KeyPair spr_u201D_;
   private List spr_u2031_ ;

      public sprgfl(com.spire.presentation.packages.sprlem arg0, java.security.PrivateKey arg1, java.security.PublicKey arg2, com.spire.presentation.packages.sprlem arg3) {
      byte[] recoveredValue0 = ((java.security.PublicKey)(arg2)).getEncoded();
      com.spire.presentation.packages.sprvhm recoveredValue1 = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      super((com.spire.presentation.packages.sprlem)(arg0), (com.spire.presentation.packages.sprvhm)(recoveredValue1), (com.spire.presentation.packages.sprlem)(arg3));
      com.spire.presentation.packages.sprlgg recoveredValue3 = new com.spire.presentation.packages.sprlgg();
      this.spr_u00B6_ = recoveredValue3;
      java.util.ArrayList recoveredValue5 = new java.util.ArrayList();
      this.spr_u2031_ = recoveredValue5;
      java.util.ArrayList recoveredValue7 = new java.util.ArrayList();
      this.spr_u2020_ = recoveredValue7;
      com.spire.presentation.packages.sprdul recoveredValue11 = new com.spire.presentation.packages.sprdul((com.spire.presentation.packages.sprmz)((new com.spire.presentation.packages.sprjrl())));
      this.spr_u203C_ = recoveredValue11;
      this.spr_u2018_ = arg2;
      java.security.PrivateKey recoveredValue12 = com.spire.presentation.packages.sproul.spr_u2550__u244A_((java.security.PrivateKey)(arg1));
      this.spr_u201C_ = recoveredValue12;
      return;
   }


   public sprgfl spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u00A9_ = securerandom;
      return this;
   }

   public sprgfl spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u203C_ = new sprdul(new sprpfl(s));
      return this;
   }

   public sprgfl spr_u2530__u21A0_/* $VF was: spr┰↠ */(X509Certificate x509certificate) throws CertificateEncodingException {
      this.spr_u2031_.add(new spranm(sproul.spr_u232E__u21A0_/* $VF was: spr⌮↠ */(x509certificate)));
      this.spr_u2020_.add(x509certificate.getPublicKey());
      return this;
   }

   public sprgfl spr_u2579__u244A_/* $VF was: spr╹⑊ */(byte[] abyte) {
      this.spr_u2026_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      return this;
   }

   public sprgfl spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u203C_ = new sprdul(new sprdhl(provider));
      return this;
   }

   @Override
   public byte[] spr_u232D__u246B_/* $VF was: spr⌭⑫ */(sprddm sprddm) throws sprlyl {
      this.spr_u2154__u246B_/* $VF was: spr⅔⑫ */(sprddm.spr_u250F_/* $VF was: spr┏ */());
      if (this.spr_u201D_ != null) {
         spriom spriom = this.spr_u2157__u244A_/* $VF was: spr⅗⑊ */(sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.getPublic().getEncoded()));

         try {
            return this.spr_u2026_ != null ? new sprenm(spriom, new sprfvg(this.spr_u2026_)).spr_u2018_/* $VF was: spr‘ */() : new sprenm(spriom, null).spr_u2018_/* $VF was: spr‘ */();
         } catch (IOException ioexception) {
            throw new sprlyl(
               new StringBuilder()
                  .insert(
                     0,
                     sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0003z\u0017v\u001aqV`\u00194\u0013z\u0015{\u0012qVa\u0005q\u00044\u001dq\u000f}\u0018sVy\u0017`\u0013f\u001fu\u001a.V"
                     )
                  )
                  .append(ioexception.getMessage())
                  .toString(),
               ioexception
            );
         }
      } else {
         return this.spr_u2026_;
      }
   }

   @Override
   public com.spire.presentation.packages.sprszm spr_u2589__u244A_(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1, com.spire.presentation.packages.sprnfg arg2) throws com.spire.presentation.packages.sprlyl {
      java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u2031_;
      boolean recoveredValue1 = ((java.util.List)(recoveredValue0)).isEmpty();
      if (!((recoveredValue1 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprlyl recoveredValue5 = new com.spire.presentation.packages.sprlyl((java.lang.String)((com.spire.presentation.packages.sprbtm.spr_u2156__u201C_((java.lang.String)(("\u001a\nt\u00171\u0006=\u0015=\u0000:\u0011'E5\u0016'\n7\f5\u00111\u0001t\u0012=\u0011<E3\u0000:\u0000&\u0004 \n&EyE!\u00161E5\u0001071\u0006=\u0015=\u0000:\u0011|L"))))));
         throw recoveredValue5;
      }
      com.spire.presentation.packages.sprlem recoveredValue6 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
      this.spr_u2154__u246B_((com.spire.presentation.packages.sprlem)(recoveredValue6));
      java.security.PrivateKey recoveredValue7 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u201C_;
      java.security.PrivateKey recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprlem recoveredValue9 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
      com.spire.presentation.packages.sprlem recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprrvm recoveredValue12 = new com.spire.presentation.packages.sprrvm();
      com.spire.presentation.packages.sprrvm recoveredValue13 = recoveredValue12;
      int recoveredValue14 = 0;
      int recoveredValue15 = (int)(recoveredValue14);
      int recoveredValue16 = (int)(0);
      looprecoveredValue17: while (true) {
         java.util.List recoveredValue18 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u2031_;
         int recoveredValue19 = ((java.util.List)(recoveredValue18)).size();
         if (recoveredValue16 == recoveredValue19) {
            com.spire.presentation.packages.sprcen recoveredValue21 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue13));
            return (com.spire.presentation.packages.sprszm)(recoveredValue21);
         } else {
            java.util.List recoveredValue22 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u2020_;
            java.lang.Object recoveredValue23 = ((java.util.List)(recoveredValue22)).get((int)(recoveredValue15));
            java.security.PublicKey recoveredValue24 = (java.security.PublicKey)((java.lang.Object)(recoveredValue23));
            java.security.PublicKey recoveredValue25 = recoveredValue24;
            java.util.List recoveredValue26 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u2031_;
            java.lang.Object recoveredValue27 = ((java.util.List)(recoveredValue26)).get((int)(recoveredValue15));
            com.spire.presentation.packages.spranm recoveredValue28 = (com.spire.presentation.packages.spranm)((java.lang.Object)(recoveredValue27));
            com.spire.presentation.packages.spranm recoveredValue29 = recoveredValue28;
            java.lang.Object recoveredValue493;
            com.spire.presentation.packages.sprlem recoveredValue494;
            javax.crypto.KeyAgreement recoveredValue495;
            javax.crypto.SecretKey recoveredValue496;
            javax.crypto.Cipher recoveredValue497;
            com.spire.presentation.packages.sprfvg recoveredValue498;
            byte[] recoveredValue499;
            tryExitrecoveredValue30: {
      try {
               com.spire.presentation.packages.sprlem recoveredValue31 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u250F_();
               com.spire.presentation.packages.sprlem recoveredValue32 = recoveredValue31;
               boolean recoveredValue33 = com.spire.presentation.packages.sproul.spr_u258C__u246B_((com.spire.presentation.packages.sprlem)(recoveredValue10));
               if ((recoveredValue33 ? 1 : 0) == 0) {
                  boolean recoveredValue34 = com.spire.presentation.packages.sproul.spr_u222E__u246B_((com.spire.presentation.packages.sprlem)(recoveredValue10));
                  if ((recoveredValue34 ? 1 : 0) == 0) {
                     boolean recoveredValue35 = com.spire.presentation.packages.sproul.spr_u257A__u246B_((com.spire.presentation.packages.sprlem)(recoveredValue10));
                     if ((recoveredValue35 ? 1 : 0) == 0) {
                        boolean recoveredValue36 = com.spire.presentation.packages.sproul.spr_u3181__u2327_((com.spire.presentation.packages.sprlem)(recoveredValue10));
                        if ((recoveredValue36 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprlyl recoveredValue45 = new com.spire.presentation.packages.sprlyl((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprseca.spr_u2156__u201C_((java.lang.String)(("#z\u001dz\u0019c\u00184\u001dq\u000f4\u0017s\u0004q\u0013y\u0013z\u00024\u0017x\u0011{\u0004}\u0002|\u001b.V"))))))))).append((java.lang.Object)(recoveredValue10))))).toString())));
                           throw recoveredValue45;
                        } else {
                           byte[] recoveredValue46 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u2026_;
                           if (recoveredValue46 == null) {
                              com.spire.presentation.packages.sprlyl recoveredValue50 = new com.spire.presentation.packages.sprlyl((java.lang.String)((com.spire.presentation.packages.sprbtm.spr_u2156__u201C_((java.lang.String)(("0'\u0000&E?\u0000-\f:\u0002t\b5\u00111\u0017=\u00048E9\u0010'\u0011t\u00071E'\u0000 E2\n&E'\u00115\u0011=\u0006t\u000e1\u001c'K"))))));
                              throw recoveredValue50;
                           } else {
                              com.spire.presentation.packages.sprobi recoveredValue53 = new com.spire.presentation.packages.sprobi((byte[])((((com.spire.presentation.packages.sprgfl)(this)).spr_u2026_)));
                              com.spire.presentation.packages.sprobi recoveredValue54 = recoveredValue53;
                              com.spire.presentation.packages.sprdul recoveredValue55 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                              javax.crypto.KeyAgreement recoveredValue56 = ((com.spire.presentation.packages.sprdul)(recoveredValue55)).spr_u2554__u2327_((com.spire.presentation.packages.sprlem)(recoveredValue10));
                              javax.crypto.KeyAgreement recoveredValue57 = recoveredValue56;
                              java.security.SecureRandom recoveredValue58 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u00A9_;
                              ((javax.crypto.KeyAgreement)(recoveredValue57)).init((java.security.Key)(recoveredValue8), (java.security.spec.AlgorithmParameterSpec)(recoveredValue54), (java.security.SecureRandom)(recoveredValue58));
                              java.security.Key recoveredValue59 = ((javax.crypto.KeyAgreement)(recoveredValue57)).doPhase((java.security.Key)(recoveredValue25), (boolean)(((1 & 1) != 0)));
                              java.lang.String recoveredValue60 = ((com.spire.presentation.packages.sprlem)(recoveredValue32)).spr_u2539__u2018_();
                              javax.crypto.SecretKey recoveredValue61 = ((javax.crypto.KeyAgreement)(recoveredValue57)).generateSecret((java.lang.String)(recoveredValue60));
                              javax.crypto.SecretKey recoveredValue62 = recoveredValue61;
                              com.spire.presentation.packages.sprdul recoveredValue63 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                              javax.crypto.Cipher recoveredValue64 = ((com.spire.presentation.packages.sprdul)(recoveredValue63)).spr_u253C__u2327_((com.spire.presentation.packages.sprlem)(recoveredValue32));
                              javax.crypto.Cipher recoveredValue65 = recoveredValue64;
                              com.spire.presentation.packages.sprlem recoveredValue66 = com.spire.presentation.packages.sprqo.spr_u201C_;
                              boolean recoveredValue67 = ((com.spire.presentation.packages.sprlem)(recoveredValue32)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue66));
                              com.spire.presentation.packages.sprfvg recoveredValue128;
                              byte[] recoveredValue129;
                              joinrecoveredValue68: {
                        if ((recoveredValue67 ? 1 : 0) != 0) {
                                 com.spire.presentation.packages.sprwci recoveredValue72 = new com.spire.presentation.packages.sprwci((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_uFEFF__u2014_)), (byte[])((((com.spire.presentation.packages.sprgfl)(this)).spr_u2026_)));
                                 ((javax.crypto.Cipher)(recoveredValue65)).init((int)(3), (java.security.Key)(recoveredValue62), (java.security.spec.AlgorithmParameterSpec)(recoveredValue72));
                                 com.spire.presentation.packages.sprdul recoveredValue73 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                                 java.security.Key recoveredValue74 = ((com.spire.presentation.packages.sprdul)(recoveredValue73)).spr_u3027__u2328_((com.spire.presentation.packages.sprnfg)(arg2));
                                 byte[] recoveredValue75 = ((javax.crypto.Cipher)(recoveredValue65)).wrap((java.security.Key)(recoveredValue74));
                                 byte[] recoveredValue76 = recoveredValue75;
                                 com.spire.presentation.packages.sprymm recoveredValue85 = new com.spire.presentation.packages.sprymm((byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue76), (int)(0), (int)((((recoveredValue76.length) - 4)))))), (byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue76), (int)((((recoveredValue76.length) - 4))), (int)((recoveredValue76.length))))));
                                 com.spire.presentation.packages.sprymm recoveredValue86 = recoveredValue85;
                                 com.spire.presentation.packages.sprfvg recoveredValue90 = new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprymm)(recoveredValue86)).spr_u2339__u201C_((java.lang.String)(("DER"))))));
                                 com.spire.presentation.packages.sprfvg recoveredValue91 = recoveredValue90;
                                 recoveredValue128 = (com.spire.presentation.packages.sprfvg)(recoveredValue91);
                        recoveredValue129 = (byte[])(recoveredValue76);
                                 break joinrecoveredValue68;
                              } else {
                                 com.spire.presentation.packages.sprlem recoveredValue93 = com.spire.presentation.packages.sprqo.spr_u201D_;
                                 boolean recoveredValue94 = ((com.spire.presentation.packages.sprlem)(recoveredValue32)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue93));
                                 if ((recoveredValue94 ? 1 : 0) == 0) {
                                    java.security.SecureRandom recoveredValue95 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u00A9_;
                                    ((javax.crypto.Cipher)(recoveredValue65)).init((int)(3), (java.security.Key)(recoveredValue62), (java.security.SecureRandom)(recoveredValue95));
                                    com.spire.presentation.packages.sprdul recoveredValue96 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                                    java.security.Key recoveredValue97 = ((com.spire.presentation.packages.sprdul)(recoveredValue96)).spr_u3027__u2328_((com.spire.presentation.packages.sprnfg)(arg2));
                                    byte[] recoveredValue98 = ((javax.crypto.Cipher)(recoveredValue65)).wrap((java.security.Key)(recoveredValue97));
                                    byte[] recoveredValue99 = recoveredValue98;
                                    com.spire.presentation.packages.sprfvg recoveredValue101 = new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue99));
                                    com.spire.presentation.packages.sprfvg recoveredValue102 = recoveredValue101;
                                    recoveredValue128 = (com.spire.presentation.packages.sprfvg)(recoveredValue102);
                        recoveredValue129 = (byte[])(recoveredValue99);
                                    break joinrecoveredValue68;
                                 } else {
                                    com.spire.presentation.packages.sprwci recoveredValue107 = new com.spire.presentation.packages.sprwci((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_uFEFF__u2014_)), (byte[])((((com.spire.presentation.packages.sprgfl)(this)).spr_u2026_)));
                                    ((javax.crypto.Cipher)(recoveredValue65)).init((int)(3), (java.security.Key)(recoveredValue62), (java.security.spec.AlgorithmParameterSpec)(recoveredValue107));
                                    com.spire.presentation.packages.sprdul recoveredValue108 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                                    java.security.Key recoveredValue109 = ((com.spire.presentation.packages.sprdul)(recoveredValue108)).spr_u3027__u2328_((com.spire.presentation.packages.sprnfg)(arg2));
                                    byte[] recoveredValue110 = ((javax.crypto.Cipher)(recoveredValue65)).wrap((java.security.Key)(recoveredValue109));
                                    byte[] recoveredValue111 = recoveredValue110;
                                    com.spire.presentation.packages.sprymm recoveredValue120 = new com.spire.presentation.packages.sprymm((byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue111), (int)(0), (int)((((recoveredValue111.length) - 4)))))), (byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue111), (int)((((recoveredValue111.length) - 4))), (int)((recoveredValue111.length))))));
                                    com.spire.presentation.packages.sprymm recoveredValue121 = recoveredValue120;
                                    com.spire.presentation.packages.sprfvg recoveredValue125 = new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprymm)(recoveredValue121)).spr_u2339__u201C_((java.lang.String)(("DER"))))));
                                    com.spire.presentation.packages.sprfvg recoveredValue126 = recoveredValue125;
                                    recoveredValue128 = (com.spire.presentation.packages.sprfvg)(recoveredValue126);
                        recoveredValue129 = (byte[])(recoveredValue111);
                                    break joinrecoveredValue68;
                                 }
                              }
                              }
                              com.spire.presentation.packages.sprjmm recoveredValue131 = new com.spire.presentation.packages.sprjmm((com.spire.presentation.packages.spranm)(recoveredValue29), (com.spire.presentation.packages.sproug)(recoveredValue128));
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue13)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue131));
                              recoveredValue493 = (java.lang.Object)(recoveredValue54);
      recoveredValue494 = (com.spire.presentation.packages.sprlem)(recoveredValue32);
      recoveredValue495 = (javax.crypto.KeyAgreement)(recoveredValue57);
      recoveredValue496 = (javax.crypto.SecretKey)(recoveredValue62);
      recoveredValue497 = (javax.crypto.Cipher)(recoveredValue65);
      recoveredValue498 = (com.spire.presentation.packages.sprfvg)(recoveredValue128);
      recoveredValue499 = (byte[])(recoveredValue129);
                              break tryExitrecoveredValue30;
                           }
                        }
                     } else {
                        byte[] recoveredValue133 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u2026_;
                        if (recoveredValue133 == null) {
                           com.spire.presentation.packages.sprlem recoveredValue134 = com.spire.presentation.packages.sprdl.spr_u2529_;
                           boolean recoveredValue135 = ((com.spire.presentation.packages.sprlem)(recoveredValue10)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue134));
                           if (!((recoveredValue135 ? 1 : 0) == 0)) {
                              com.spire.presentation.packages.sprlyl recoveredValue139 = new com.spire.presentation.packages.sprlyl((java.lang.String)((com.spire.presentation.packages.sprseca.spr_u2156__u201C_((java.lang.String)(("#g\u0013fV\u007f\u0013m\u001fz\u00114\u001bu\u0002q\u0004}\u0017xVy\u0003g\u00024\u0014qVg\u0013`Vr\u0019fVg\u0002u\u0002}\u00154\u001dq\u000fgX"))))));
                              throw recoveredValue139;
                           }
                           java.lang.Object recoveredValue140 = null;
                           com.spire.presentation.packages.sprdul recoveredValue141 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                           javax.crypto.KeyAgreement recoveredValue142 = ((com.spire.presentation.packages.sprdul)(recoveredValue141)).spr_u2554__u2327_((com.spire.presentation.packages.sprlem)(recoveredValue10));
                           javax.crypto.KeyAgreement recoveredValue143 = recoveredValue142;
                           java.security.SecureRandom recoveredValue144 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u00A9_;
                           ((javax.crypto.KeyAgreement)(recoveredValue143)).init((java.security.Key)(recoveredValue8), (java.security.spec.AlgorithmParameterSpec)((java.security.spec.AlgorithmParameterSpec)(recoveredValue140)), (java.security.SecureRandom)(recoveredValue144));
                           java.security.Key recoveredValue145 = ((javax.crypto.KeyAgreement)(recoveredValue143)).doPhase((java.security.Key)(recoveredValue25), (boolean)(((1 & 1) != 0)));
                           java.lang.String recoveredValue146 = ((com.spire.presentation.packages.sprlem)(recoveredValue32)).spr_u2539__u2018_();
                           javax.crypto.SecretKey recoveredValue147 = ((javax.crypto.KeyAgreement)(recoveredValue143)).generateSecret((java.lang.String)(recoveredValue146));
                           javax.crypto.SecretKey recoveredValue148 = recoveredValue147;
                           com.spire.presentation.packages.sprdul recoveredValue149 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                           javax.crypto.Cipher recoveredValue150 = ((com.spire.presentation.packages.sprdul)(recoveredValue149)).spr_u253C__u2327_((com.spire.presentation.packages.sprlem)(recoveredValue32));
                           javax.crypto.Cipher recoveredValue151 = recoveredValue150;
                           com.spire.presentation.packages.sprlem recoveredValue152 = com.spire.presentation.packages.sprqo.spr_u201C_;
                           boolean recoveredValue153 = ((com.spire.presentation.packages.sprlem)(recoveredValue32)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue152));
                           com.spire.presentation.packages.sprfvg recoveredValue214;
                           byte[] recoveredValue215;
                           joinrecoveredValue154: {
                     if ((recoveredValue153 ? 1 : 0) != 0) {
                              com.spire.presentation.packages.sprwci recoveredValue158 = new com.spire.presentation.packages.sprwci((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_uFEFF__u2014_)), (byte[])((((com.spire.presentation.packages.sprgfl)(this)).spr_u2026_)));
                              ((javax.crypto.Cipher)(recoveredValue151)).init((int)(3), (java.security.Key)(recoveredValue148), (java.security.spec.AlgorithmParameterSpec)(recoveredValue158));
                              com.spire.presentation.packages.sprdul recoveredValue159 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                              java.security.Key recoveredValue160 = ((com.spire.presentation.packages.sprdul)(recoveredValue159)).spr_u3027__u2328_((com.spire.presentation.packages.sprnfg)(arg2));
                              byte[] recoveredValue161 = ((javax.crypto.Cipher)(recoveredValue151)).wrap((java.security.Key)(recoveredValue160));
                              byte[] recoveredValue162 = recoveredValue161;
                              com.spire.presentation.packages.sprymm recoveredValue171 = new com.spire.presentation.packages.sprymm((byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue162), (int)(0), (int)((((recoveredValue162.length) - 4)))))), (byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue162), (int)((((recoveredValue162.length) - 4))), (int)((recoveredValue162.length))))));
                              com.spire.presentation.packages.sprymm recoveredValue172 = recoveredValue171;
                              com.spire.presentation.packages.sprfvg recoveredValue176 = new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprymm)(recoveredValue172)).spr_u2339__u201C_((java.lang.String)(("DER"))))));
                              com.spire.presentation.packages.sprfvg recoveredValue177 = recoveredValue176;
                              recoveredValue214 = (com.spire.presentation.packages.sprfvg)(recoveredValue177);
                     recoveredValue215 = (byte[])(recoveredValue162);
                              break joinrecoveredValue154;
                           } else {
                              com.spire.presentation.packages.sprlem recoveredValue179 = com.spire.presentation.packages.sprqo.spr_u201D_;
                              boolean recoveredValue180 = ((com.spire.presentation.packages.sprlem)(recoveredValue32)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue179));
                              if ((recoveredValue180 ? 1 : 0) == 0) {
                                 java.security.SecureRandom recoveredValue181 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u00A9_;
                                 ((javax.crypto.Cipher)(recoveredValue151)).init((int)(3), (java.security.Key)(recoveredValue148), (java.security.SecureRandom)(recoveredValue181));
                                 com.spire.presentation.packages.sprdul recoveredValue182 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                                 java.security.Key recoveredValue183 = ((com.spire.presentation.packages.sprdul)(recoveredValue182)).spr_u3027__u2328_((com.spire.presentation.packages.sprnfg)(arg2));
                                 byte[] recoveredValue184 = ((javax.crypto.Cipher)(recoveredValue151)).wrap((java.security.Key)(recoveredValue183));
                                 byte[] recoveredValue185 = recoveredValue184;
                                 com.spire.presentation.packages.sprfvg recoveredValue187 = new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue185));
                                 com.spire.presentation.packages.sprfvg recoveredValue188 = recoveredValue187;
                                 recoveredValue214 = (com.spire.presentation.packages.sprfvg)(recoveredValue188);
                     recoveredValue215 = (byte[])(recoveredValue185);
                                 break joinrecoveredValue154;
                              } else {
                                 com.spire.presentation.packages.sprwci recoveredValue193 = new com.spire.presentation.packages.sprwci((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_uFEFF__u2014_)), (byte[])((((com.spire.presentation.packages.sprgfl)(this)).spr_u2026_)));
                                 ((javax.crypto.Cipher)(recoveredValue151)).init((int)(3), (java.security.Key)(recoveredValue148), (java.security.spec.AlgorithmParameterSpec)(recoveredValue193));
                                 com.spire.presentation.packages.sprdul recoveredValue194 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                                 java.security.Key recoveredValue195 = ((com.spire.presentation.packages.sprdul)(recoveredValue194)).spr_u3027__u2328_((com.spire.presentation.packages.sprnfg)(arg2));
                                 byte[] recoveredValue196 = ((javax.crypto.Cipher)(recoveredValue151)).wrap((java.security.Key)(recoveredValue195));
                                 byte[] recoveredValue197 = recoveredValue196;
                                 com.spire.presentation.packages.sprymm recoveredValue206 = new com.spire.presentation.packages.sprymm((byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue197), (int)(0), (int)((((recoveredValue197.length) - 4)))))), (byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue197), (int)((((recoveredValue197.length) - 4))), (int)((recoveredValue197.length))))));
                                 com.spire.presentation.packages.sprymm recoveredValue207 = recoveredValue206;
                                 com.spire.presentation.packages.sprfvg recoveredValue211 = new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprymm)(recoveredValue207)).spr_u2339__u201C_((java.lang.String)(("DER"))))));
                                 com.spire.presentation.packages.sprfvg recoveredValue212 = recoveredValue211;
                                 recoveredValue214 = (com.spire.presentation.packages.sprfvg)(recoveredValue212);
                     recoveredValue215 = (byte[])(recoveredValue197);
                                 break joinrecoveredValue154;
                              }
                           }
                           }
                           com.spire.presentation.packages.sprjmm recoveredValue217 = new com.spire.presentation.packages.sprjmm((com.spire.presentation.packages.spranm)(recoveredValue29), (com.spire.presentation.packages.sproug)(recoveredValue214));
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue13)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue217));
                           recoveredValue493 = (java.lang.Object)((java.lang.Object)(recoveredValue140));
      recoveredValue494 = (com.spire.presentation.packages.sprlem)(recoveredValue32);
      recoveredValue495 = (javax.crypto.KeyAgreement)(recoveredValue143);
      recoveredValue496 = (javax.crypto.SecretKey)(recoveredValue148);
      recoveredValue497 = (javax.crypto.Cipher)(recoveredValue151);
      recoveredValue498 = (com.spire.presentation.packages.sprfvg)(recoveredValue214);
      recoveredValue499 = (byte[])(recoveredValue215);
                           break tryExitrecoveredValue30;
                        } else {
                           com.spire.presentation.packages.sprobi recoveredValue221 = new com.spire.presentation.packages.sprobi((byte[])((((com.spire.presentation.packages.sprgfl)(this)).spr_u2026_)));
                           com.spire.presentation.packages.sprobi recoveredValue222 = recoveredValue221;
                           com.spire.presentation.packages.sprdul recoveredValue223 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                           javax.crypto.KeyAgreement recoveredValue224 = ((com.spire.presentation.packages.sprdul)(recoveredValue223)).spr_u2554__u2327_((com.spire.presentation.packages.sprlem)(recoveredValue10));
                           javax.crypto.KeyAgreement recoveredValue225 = recoveredValue224;
                           java.security.SecureRandom recoveredValue226 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u00A9_;
                           ((javax.crypto.KeyAgreement)(recoveredValue225)).init((java.security.Key)(recoveredValue8), (java.security.spec.AlgorithmParameterSpec)(recoveredValue222), (java.security.SecureRandom)(recoveredValue226));
                           java.security.Key recoveredValue227 = ((javax.crypto.KeyAgreement)(recoveredValue225)).doPhase((java.security.Key)(recoveredValue25), (boolean)(((1 & 1) != 0)));
                           java.lang.String recoveredValue228 = ((com.spire.presentation.packages.sprlem)(recoveredValue32)).spr_u2539__u2018_();
                           javax.crypto.SecretKey recoveredValue229 = ((javax.crypto.KeyAgreement)(recoveredValue225)).generateSecret((java.lang.String)(recoveredValue228));
                           javax.crypto.SecretKey recoveredValue230 = recoveredValue229;
                           com.spire.presentation.packages.sprdul recoveredValue231 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                           javax.crypto.Cipher recoveredValue232 = ((com.spire.presentation.packages.sprdul)(recoveredValue231)).spr_u253C__u2327_((com.spire.presentation.packages.sprlem)(recoveredValue32));
                           javax.crypto.Cipher recoveredValue233 = recoveredValue232;
                           com.spire.presentation.packages.sprlem recoveredValue234 = com.spire.presentation.packages.sprqo.spr_u201C_;
                           boolean recoveredValue235 = ((com.spire.presentation.packages.sprlem)(recoveredValue32)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue234));
                           com.spire.presentation.packages.sprfvg recoveredValue296;
                           byte[] recoveredValue297;
                           joinrecoveredValue236: {
                     if ((recoveredValue235 ? 1 : 0) != 0) {
                              com.spire.presentation.packages.sprwci recoveredValue240 = new com.spire.presentation.packages.sprwci((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_uFEFF__u2014_)), (byte[])((((com.spire.presentation.packages.sprgfl)(this)).spr_u2026_)));
                              ((javax.crypto.Cipher)(recoveredValue233)).init((int)(3), (java.security.Key)(recoveredValue230), (java.security.spec.AlgorithmParameterSpec)(recoveredValue240));
                              com.spire.presentation.packages.sprdul recoveredValue241 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                              java.security.Key recoveredValue242 = ((com.spire.presentation.packages.sprdul)(recoveredValue241)).spr_u3027__u2328_((com.spire.presentation.packages.sprnfg)(arg2));
                              byte[] recoveredValue243 = ((javax.crypto.Cipher)(recoveredValue233)).wrap((java.security.Key)(recoveredValue242));
                              byte[] recoveredValue244 = recoveredValue243;
                              com.spire.presentation.packages.sprymm recoveredValue253 = new com.spire.presentation.packages.sprymm((byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue244), (int)(0), (int)((((recoveredValue244.length) - 4)))))), (byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue244), (int)((((recoveredValue244.length) - 4))), (int)((recoveredValue244.length))))));
                              com.spire.presentation.packages.sprymm recoveredValue254 = recoveredValue253;
                              com.spire.presentation.packages.sprfvg recoveredValue258 = new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprymm)(recoveredValue254)).spr_u2339__u201C_((java.lang.String)(("DER"))))));
                              com.spire.presentation.packages.sprfvg recoveredValue259 = recoveredValue258;
                              recoveredValue296 = (com.spire.presentation.packages.sprfvg)(recoveredValue259);
                     recoveredValue297 = (byte[])(recoveredValue244);
                              break joinrecoveredValue236;
                           } else {
                              com.spire.presentation.packages.sprlem recoveredValue261 = com.spire.presentation.packages.sprqo.spr_u201D_;
                              boolean recoveredValue262 = ((com.spire.presentation.packages.sprlem)(recoveredValue32)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue261));
                              if ((recoveredValue262 ? 1 : 0) == 0) {
                                 java.security.SecureRandom recoveredValue263 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u00A9_;
                                 ((javax.crypto.Cipher)(recoveredValue233)).init((int)(3), (java.security.Key)(recoveredValue230), (java.security.SecureRandom)(recoveredValue263));
                                 com.spire.presentation.packages.sprdul recoveredValue264 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                                 java.security.Key recoveredValue265 = ((com.spire.presentation.packages.sprdul)(recoveredValue264)).spr_u3027__u2328_((com.spire.presentation.packages.sprnfg)(arg2));
                                 byte[] recoveredValue266 = ((javax.crypto.Cipher)(recoveredValue233)).wrap((java.security.Key)(recoveredValue265));
                                 byte[] recoveredValue267 = recoveredValue266;
                                 com.spire.presentation.packages.sprfvg recoveredValue269 = new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue267));
                                 com.spire.presentation.packages.sprfvg recoveredValue270 = recoveredValue269;
                                 recoveredValue296 = (com.spire.presentation.packages.sprfvg)(recoveredValue270);
                     recoveredValue297 = (byte[])(recoveredValue267);
                                 break joinrecoveredValue236;
                              } else {
                                 com.spire.presentation.packages.sprwci recoveredValue275 = new com.spire.presentation.packages.sprwci((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_uFEFF__u2014_)), (byte[])((((com.spire.presentation.packages.sprgfl)(this)).spr_u2026_)));
                                 ((javax.crypto.Cipher)(recoveredValue233)).init((int)(3), (java.security.Key)(recoveredValue230), (java.security.spec.AlgorithmParameterSpec)(recoveredValue275));
                                 com.spire.presentation.packages.sprdul recoveredValue276 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                                 java.security.Key recoveredValue277 = ((com.spire.presentation.packages.sprdul)(recoveredValue276)).spr_u3027__u2328_((com.spire.presentation.packages.sprnfg)(arg2));
                                 byte[] recoveredValue278 = ((javax.crypto.Cipher)(recoveredValue233)).wrap((java.security.Key)(recoveredValue277));
                                 byte[] recoveredValue279 = recoveredValue278;
                                 com.spire.presentation.packages.sprymm recoveredValue288 = new com.spire.presentation.packages.sprymm((byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue279), (int)(0), (int)((((recoveredValue279.length) - 4)))))), (byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue279), (int)((((recoveredValue279.length) - 4))), (int)((recoveredValue279.length))))));
                                 com.spire.presentation.packages.sprymm recoveredValue289 = recoveredValue288;
                                 com.spire.presentation.packages.sprfvg recoveredValue293 = new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprymm)(recoveredValue289)).spr_u2339__u201C_((java.lang.String)(("DER"))))));
                                 com.spire.presentation.packages.sprfvg recoveredValue294 = recoveredValue293;
                                 recoveredValue296 = (com.spire.presentation.packages.sprfvg)(recoveredValue294);
                     recoveredValue297 = (byte[])(recoveredValue279);
                                 break joinrecoveredValue236;
                              }
                           }
                           }
                           com.spire.presentation.packages.sprjmm recoveredValue299 = new com.spire.presentation.packages.sprjmm((com.spire.presentation.packages.spranm)(recoveredValue29), (com.spire.presentation.packages.sproug)(recoveredValue296));
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue13)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue299));
                           recoveredValue493 = (java.lang.Object)(recoveredValue222);
      recoveredValue494 = (com.spire.presentation.packages.sprlem)(recoveredValue32);
      recoveredValue495 = (javax.crypto.KeyAgreement)(recoveredValue225);
      recoveredValue496 = (javax.crypto.SecretKey)(recoveredValue230);
      recoveredValue497 = (javax.crypto.Cipher)(recoveredValue233);
      recoveredValue498 = (com.spire.presentation.packages.sprfvg)(recoveredValue296);
      recoveredValue499 = (byte[])(recoveredValue297);
                           break tryExitrecoveredValue30;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprzw recoveredValue301 = com.spire.presentation.packages.sprgfl.spr_u2019_;
                     com.spire.presentation.packages.sprni recoveredValue302 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u00B6_;
                     int recoveredValue303 = ((com.spire.presentation.packages.sprni)(recoveredValue302)).spr_u2586__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue32));
                     byte[] recoveredValue304 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u2026_;
                     byte[] recoveredValue305 = ((com.spire.presentation.packages.sprzw)(recoveredValue301)).spr_u2500__u2013_((com.spire.presentation.packages.sprddm)(arg1), (int)(recoveredValue303), (byte[])(recoveredValue304));
                     byte[] recoveredValue306 = recoveredValue305;
                     com.spire.presentation.packages.sprobi recoveredValue308 = new com.spire.presentation.packages.sprobi((byte[])(recoveredValue306));
                     com.spire.presentation.packages.sprobi recoveredValue309 = recoveredValue308;
                     com.spire.presentation.packages.sprdul recoveredValue310 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                     javax.crypto.KeyAgreement recoveredValue311 = ((com.spire.presentation.packages.sprdul)(recoveredValue310)).spr_u2554__u2327_((com.spire.presentation.packages.sprlem)(recoveredValue10));
                     javax.crypto.KeyAgreement recoveredValue312 = recoveredValue311;
                     java.security.SecureRandom recoveredValue313 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u00A9_;
                     ((javax.crypto.KeyAgreement)(recoveredValue312)).init((java.security.Key)(recoveredValue8), (java.security.spec.AlgorithmParameterSpec)(recoveredValue309), (java.security.SecureRandom)(recoveredValue313));
                     java.security.Key recoveredValue314 = ((javax.crypto.KeyAgreement)(recoveredValue312)).doPhase((java.security.Key)(recoveredValue25), (boolean)(((1 & 1) != 0)));
                     java.lang.String recoveredValue315 = ((com.spire.presentation.packages.sprlem)(recoveredValue32)).spr_u2539__u2018_();
                     javax.crypto.SecretKey recoveredValue316 = ((javax.crypto.KeyAgreement)(recoveredValue312)).generateSecret((java.lang.String)(recoveredValue315));
                     javax.crypto.SecretKey recoveredValue317 = recoveredValue316;
                     com.spire.presentation.packages.sprdul recoveredValue318 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                     javax.crypto.Cipher recoveredValue319 = ((com.spire.presentation.packages.sprdul)(recoveredValue318)).spr_u253C__u2327_((com.spire.presentation.packages.sprlem)(recoveredValue32));
                     javax.crypto.Cipher recoveredValue320 = recoveredValue319;
                     com.spire.presentation.packages.sprlem recoveredValue321 = com.spire.presentation.packages.sprqo.spr_u201C_;
                     boolean recoveredValue322 = ((com.spire.presentation.packages.sprlem)(recoveredValue32)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue321));
                     com.spire.presentation.packages.sprfvg recoveredValue383;
                     byte[] recoveredValue384;
                     joinrecoveredValue323: {
               if ((recoveredValue322 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprwci recoveredValue327 = new com.spire.presentation.packages.sprwci((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_uFEFF__u2014_)), (byte[])((((com.spire.presentation.packages.sprgfl)(this)).spr_u2026_)));
                        ((javax.crypto.Cipher)(recoveredValue320)).init((int)(3), (java.security.Key)(recoveredValue317), (java.security.spec.AlgorithmParameterSpec)(recoveredValue327));
                        com.spire.presentation.packages.sprdul recoveredValue328 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                        java.security.Key recoveredValue329 = ((com.spire.presentation.packages.sprdul)(recoveredValue328)).spr_u3027__u2328_((com.spire.presentation.packages.sprnfg)(arg2));
                        byte[] recoveredValue330 = ((javax.crypto.Cipher)(recoveredValue320)).wrap((java.security.Key)(recoveredValue329));
                        byte[] recoveredValue331 = recoveredValue330;
                        com.spire.presentation.packages.sprymm recoveredValue340 = new com.spire.presentation.packages.sprymm((byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue331), (int)(0), (int)((((recoveredValue331.length) - 4)))))), (byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue331), (int)((((recoveredValue331.length) - 4))), (int)((recoveredValue331.length))))));
                        com.spire.presentation.packages.sprymm recoveredValue341 = recoveredValue340;
                        com.spire.presentation.packages.sprfvg recoveredValue345 = new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprymm)(recoveredValue341)).spr_u2339__u201C_((java.lang.String)(("DER"))))));
                        com.spire.presentation.packages.sprfvg recoveredValue346 = recoveredValue345;
                        recoveredValue383 = (com.spire.presentation.packages.sprfvg)(recoveredValue346);
               recoveredValue384 = (byte[])(recoveredValue331);
                        break joinrecoveredValue323;
                     } else {
                        com.spire.presentation.packages.sprlem recoveredValue348 = com.spire.presentation.packages.sprqo.spr_u201D_;
                        boolean recoveredValue349 = ((com.spire.presentation.packages.sprlem)(recoveredValue32)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue348));
                        if ((recoveredValue349 ? 1 : 0) == 0) {
                           java.security.SecureRandom recoveredValue350 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u00A9_;
                           ((javax.crypto.Cipher)(recoveredValue320)).init((int)(3), (java.security.Key)(recoveredValue317), (java.security.SecureRandom)(recoveredValue350));
                           com.spire.presentation.packages.sprdul recoveredValue351 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                           java.security.Key recoveredValue352 = ((com.spire.presentation.packages.sprdul)(recoveredValue351)).spr_u3027__u2328_((com.spire.presentation.packages.sprnfg)(arg2));
                           byte[] recoveredValue353 = ((javax.crypto.Cipher)(recoveredValue320)).wrap((java.security.Key)(recoveredValue352));
                           byte[] recoveredValue354 = recoveredValue353;
                           com.spire.presentation.packages.sprfvg recoveredValue356 = new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue354));
                           com.spire.presentation.packages.sprfvg recoveredValue357 = recoveredValue356;
                           recoveredValue383 = (com.spire.presentation.packages.sprfvg)(recoveredValue357);
               recoveredValue384 = (byte[])(recoveredValue354);
                           break joinrecoveredValue323;
                        } else {
                           com.spire.presentation.packages.sprwci recoveredValue362 = new com.spire.presentation.packages.sprwci((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_uFEFF__u2014_)), (byte[])((((com.spire.presentation.packages.sprgfl)(this)).spr_u2026_)));
                           ((javax.crypto.Cipher)(recoveredValue320)).init((int)(3), (java.security.Key)(recoveredValue317), (java.security.spec.AlgorithmParameterSpec)(recoveredValue362));
                           com.spire.presentation.packages.sprdul recoveredValue363 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                           java.security.Key recoveredValue364 = ((com.spire.presentation.packages.sprdul)(recoveredValue363)).spr_u3027__u2328_((com.spire.presentation.packages.sprnfg)(arg2));
                           byte[] recoveredValue365 = ((javax.crypto.Cipher)(recoveredValue320)).wrap((java.security.Key)(recoveredValue364));
                           byte[] recoveredValue366 = recoveredValue365;
                           com.spire.presentation.packages.sprymm recoveredValue375 = new com.spire.presentation.packages.sprymm((byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue366), (int)(0), (int)((((recoveredValue366.length) - 4)))))), (byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue366), (int)((((recoveredValue366.length) - 4))), (int)((recoveredValue366.length))))));
                           com.spire.presentation.packages.sprymm recoveredValue376 = recoveredValue375;
                           com.spire.presentation.packages.sprfvg recoveredValue380 = new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprymm)(recoveredValue376)).spr_u2339__u201C_((java.lang.String)(("DER"))))));
                           com.spire.presentation.packages.sprfvg recoveredValue381 = recoveredValue380;
                           recoveredValue383 = (com.spire.presentation.packages.sprfvg)(recoveredValue381);
               recoveredValue384 = (byte[])(recoveredValue366);
                           break joinrecoveredValue323;
                        }
                     }
                     }
                     com.spire.presentation.packages.sprjmm recoveredValue386 = new com.spire.presentation.packages.sprjmm((com.spire.presentation.packages.spranm)(recoveredValue29), (com.spire.presentation.packages.sproug)(recoveredValue383));
                     ((com.spire.presentation.packages.sprrvm)(recoveredValue13)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue386));
                     recoveredValue493 = (java.lang.Object)(recoveredValue309);
      recoveredValue494 = (com.spire.presentation.packages.sprlem)(recoveredValue32);
      recoveredValue495 = (javax.crypto.KeyAgreement)(recoveredValue312);
      recoveredValue496 = (javax.crypto.SecretKey)(recoveredValue317);
      recoveredValue497 = (javax.crypto.Cipher)(recoveredValue320);
      recoveredValue498 = (com.spire.presentation.packages.sprfvg)(recoveredValue383);
      recoveredValue499 = (byte[])(recoveredValue384);
                     break tryExitrecoveredValue30;
                  }
               } else {
                  com.spire.presentation.packages.sprgei recoveredValue391 = new com.spire.presentation.packages.sprgei((java.security.KeyPair)((((com.spire.presentation.packages.sprgfl)(this)).spr_u201D_)), (java.security.PublicKey)(recoveredValue25), (byte[])((((com.spire.presentation.packages.sprgfl)(this)).spr_u2026_)));
                  com.spire.presentation.packages.sprgei recoveredValue392 = recoveredValue391;
                  com.spire.presentation.packages.sprdul recoveredValue393 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                  javax.crypto.KeyAgreement recoveredValue394 = ((com.spire.presentation.packages.sprdul)(recoveredValue393)).spr_u2554__u2327_((com.spire.presentation.packages.sprlem)(recoveredValue10));
                  javax.crypto.KeyAgreement recoveredValue395 = recoveredValue394;
                  java.security.SecureRandom recoveredValue396 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u00A9_;
                  ((javax.crypto.KeyAgreement)(recoveredValue395)).init((java.security.Key)(recoveredValue8), (java.security.spec.AlgorithmParameterSpec)(recoveredValue392), (java.security.SecureRandom)(recoveredValue396));
                  java.security.Key recoveredValue397 = ((javax.crypto.KeyAgreement)(recoveredValue395)).doPhase((java.security.Key)(recoveredValue25), (boolean)(((1 & 1) != 0)));
                  java.lang.String recoveredValue398 = ((com.spire.presentation.packages.sprlem)(recoveredValue32)).spr_u2539__u2018_();
                  javax.crypto.SecretKey recoveredValue399 = ((javax.crypto.KeyAgreement)(recoveredValue395)).generateSecret((java.lang.String)(recoveredValue398));
                  javax.crypto.SecretKey recoveredValue400 = recoveredValue399;
                  com.spire.presentation.packages.sprdul recoveredValue401 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                  javax.crypto.Cipher recoveredValue402 = ((com.spire.presentation.packages.sprdul)(recoveredValue401)).spr_u253C__u2327_((com.spire.presentation.packages.sprlem)(recoveredValue32));
                  javax.crypto.Cipher recoveredValue403 = recoveredValue402;
                  com.spire.presentation.packages.sprlem recoveredValue404 = com.spire.presentation.packages.sprqo.spr_u201C_;
                  boolean recoveredValue405 = ((com.spire.presentation.packages.sprlem)(recoveredValue32)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue404));
                  com.spire.presentation.packages.sprfvg recoveredValue466;
                  byte[] recoveredValue467;
                  joinrecoveredValue406: {
            if ((recoveredValue405 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprwci recoveredValue410 = new com.spire.presentation.packages.sprwci((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_uFEFF__u2014_)), (byte[])((((com.spire.presentation.packages.sprgfl)(this)).spr_u2026_)));
                     ((javax.crypto.Cipher)(recoveredValue403)).init((int)(3), (java.security.Key)(recoveredValue400), (java.security.spec.AlgorithmParameterSpec)(recoveredValue410));
                     com.spire.presentation.packages.sprdul recoveredValue411 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                     java.security.Key recoveredValue412 = ((com.spire.presentation.packages.sprdul)(recoveredValue411)).spr_u3027__u2328_((com.spire.presentation.packages.sprnfg)(arg2));
                     byte[] recoveredValue413 = ((javax.crypto.Cipher)(recoveredValue403)).wrap((java.security.Key)(recoveredValue412));
                     byte[] recoveredValue414 = recoveredValue413;
                     com.spire.presentation.packages.sprymm recoveredValue423 = new com.spire.presentation.packages.sprymm((byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue414), (int)(0), (int)((((recoveredValue414.length) - 4)))))), (byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue414), (int)((((recoveredValue414.length) - 4))), (int)((recoveredValue414.length))))));
                     com.spire.presentation.packages.sprymm recoveredValue424 = recoveredValue423;
                     com.spire.presentation.packages.sprfvg recoveredValue428 = new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprymm)(recoveredValue424)).spr_u2339__u201C_((java.lang.String)(("DER"))))));
                     com.spire.presentation.packages.sprfvg recoveredValue429 = recoveredValue428;
                     recoveredValue466 = (com.spire.presentation.packages.sprfvg)(recoveredValue429);
            recoveredValue467 = (byte[])(recoveredValue414);
                     break joinrecoveredValue406;
                  } else {
                     com.spire.presentation.packages.sprlem recoveredValue431 = com.spire.presentation.packages.sprqo.spr_u201D_;
                     boolean recoveredValue432 = ((com.spire.presentation.packages.sprlem)(recoveredValue32)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue431));
                     if ((recoveredValue432 ? 1 : 0) == 0) {
                        java.security.SecureRandom recoveredValue433 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u00A9_;
                        ((javax.crypto.Cipher)(recoveredValue403)).init((int)(3), (java.security.Key)(recoveredValue400), (java.security.SecureRandom)(recoveredValue433));
                        com.spire.presentation.packages.sprdul recoveredValue434 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                        java.security.Key recoveredValue435 = ((com.spire.presentation.packages.sprdul)(recoveredValue434)).spr_u3027__u2328_((com.spire.presentation.packages.sprnfg)(arg2));
                        byte[] recoveredValue436 = ((javax.crypto.Cipher)(recoveredValue403)).wrap((java.security.Key)(recoveredValue435));
                        byte[] recoveredValue437 = recoveredValue436;
                        com.spire.presentation.packages.sprfvg recoveredValue439 = new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue437));
                        com.spire.presentation.packages.sprfvg recoveredValue440 = recoveredValue439;
                        recoveredValue466 = (com.spire.presentation.packages.sprfvg)(recoveredValue440);
            recoveredValue467 = (byte[])(recoveredValue437);
                        break joinrecoveredValue406;
                     } else {
                        com.spire.presentation.packages.sprwci recoveredValue445 = new com.spire.presentation.packages.sprwci((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqo.spr_uFEFF__u2014_)), (byte[])((((com.spire.presentation.packages.sprgfl)(this)).spr_u2026_)));
                        ((javax.crypto.Cipher)(recoveredValue403)).init((int)(3), (java.security.Key)(recoveredValue400), (java.security.spec.AlgorithmParameterSpec)(recoveredValue445));
                        com.spire.presentation.packages.sprdul recoveredValue446 = ((com.spire.presentation.packages.sprgfl)(this)).spr_u203C_;
                        java.security.Key recoveredValue447 = ((com.spire.presentation.packages.sprdul)(recoveredValue446)).spr_u3027__u2328_((com.spire.presentation.packages.sprnfg)(arg2));
                        byte[] recoveredValue448 = ((javax.crypto.Cipher)(recoveredValue403)).wrap((java.security.Key)(recoveredValue447));
                        byte[] recoveredValue449 = recoveredValue448;
                        com.spire.presentation.packages.sprymm recoveredValue458 = new com.spire.presentation.packages.sprymm((byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue449), (int)(0), (int)((((recoveredValue449.length) - 4)))))), (byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue449), (int)((((recoveredValue449.length) - 4))), (int)((recoveredValue449.length))))));
                        com.spire.presentation.packages.sprymm recoveredValue459 = recoveredValue458;
                        com.spire.presentation.packages.sprfvg recoveredValue463 = new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprymm)(recoveredValue459)).spr_u2339__u201C_((java.lang.String)(("DER"))))));
                        com.spire.presentation.packages.sprfvg recoveredValue464 = recoveredValue463;
                        recoveredValue466 = (com.spire.presentation.packages.sprfvg)(recoveredValue464);
            recoveredValue467 = (byte[])(recoveredValue449);
                        break joinrecoveredValue406;
                     }
                  }
                  }
                  com.spire.presentation.packages.sprjmm recoveredValue469 = new com.spire.presentation.packages.sprjmm((com.spire.presentation.packages.spranm)(recoveredValue29), (com.spire.presentation.packages.sproug)(recoveredValue466));
                  ((com.spire.presentation.packages.sprrvm)(recoveredValue13)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue469));
                  recoveredValue493 = (java.lang.Object)(recoveredValue392);
      recoveredValue494 = (com.spire.presentation.packages.sprlem)(recoveredValue32);
      recoveredValue495 = (javax.crypto.KeyAgreement)(recoveredValue395);
      recoveredValue496 = (javax.crypto.SecretKey)(recoveredValue400);
      recoveredValue497 = (javax.crypto.Cipher)(recoveredValue403);
      recoveredValue498 = (com.spire.presentation.packages.sprfvg)(recoveredValue466);
      recoveredValue499 = (byte[])(recoveredValue467);
                  break tryExitrecoveredValue30;
               }
            } catch (java.security.GeneralSecurityException recoveredValue471) {
               com.spire.presentation.packages.sprlyl recoveredValue481 = new com.spire.presentation.packages.sprlyl((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprbtm.spr_u2156__u201C_((java.lang.String)(("\u00065\u000b:\n E$\u0000&\u0003;\u00179E5\u0002&\u00001\b1\u000b E'\u00111\u0015nE"))))))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue471)).getMessage())))))).toString())), (java.lang.Exception)(recoveredValue471));
               throw recoveredValue481;
            } catch (java.io.IOException recoveredValue482) {
               com.spire.presentation.packages.sprlyl recoveredValue492 = new com.spire.presentation.packages.sprlyl((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprseca.spr_u2156__u201C_((java.lang.String)(("a\u0018u\u0014x\u00134\u0002{Vq\u0018w\u0019p\u00134\u0001f\u0017d\u0006q\u00124\u001dq\u000f.V"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue482)).getMessage())))))).toString())), (java.lang.Exception)(recoveredValue482));
               throw recoveredValue492;
            }
            }
            int recoveredValue500 = recoveredValue15 + (1);
            int recoveredValue501 = (int)(recoveredValue500);
            int recoveredValue502 = (int)(recoveredValue500);
            recoveredValue15 = recoveredValue501;
            recoveredValue16 = recoveredValue502;
            continue looprecoveredValue17;
         }
      }
   }

   public sprgfl spr_u203C__u21A0_/* $VF was: spr‼↠ */(byte[] abyte, PublicKey publickey) throws CertificateEncodingException {
      this.spr_u2031_.add(new spranm(new sprcum(abyte)));
      this.spr_u2020_.add(publickey);
      return this;
   }

   private /* synthetic */ void spr_u2154__u246B_(sprlem arg0) throws sprlyl {
        if (this.spr_u00A9_ == null) {
            sprgfl sprgfl2 = this;
            sprgfl2.spr_u00A9_ = new SecureRandom();
        }
        if (sproul.spr_u258C__u246B_((sprlem)arg0) && this.spr_u201D_ == null) {
            try {
                sprgfl sprgfl3 = this;
                sprvhm sprvhm2 = sprvhm.spr_u2531__u201C_((Object)sprgfl3.spr_u2018_.getEncoded());
                AlgorithmParameters algorithmParameters = sprgfl3.spr_u203C_.spr_u2545__u246B_(arg0);
                algorithmParameters.init(sprvhm2.spr_u250F_().spr_u25D1_().spr_u201C_().spr_u2018_());
                KeyPairGenerator keyPairGenerator = sprgfl3.spr_u203C_.spr_u2579__u2327_(arg0);
                keyPairGenerator.initialize(algorithmParameters.getParameterSpec(AlgorithmParameterSpec.class), this.spr_u00A9_);
                sprgfl3.spr_u201D_ = keyPairGenerator.generateKeyPair();
                return;
            }
            catch (Exception exception) {
                throw new sprlyl(new StringBuilder().insert(0, sprbtm.spr_u2156__u201C_((String)"7\u0004:\u000b;\u0011t\u00011\u00111\u00179\f:\u0000t(\u00053t\u0000$\r1\b1\u00175\tt\u000e1\u001ct\u00155\f&E$\u0004&\u00049\u0000 \u0000&\u0016t\u0003&\n9E$\u00106\t=\u0006t\u000e1\u001cnE")).append(exception).toString(), exception);
            }
        }
    }
}
