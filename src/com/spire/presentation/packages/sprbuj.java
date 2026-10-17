package com.spire.presentation.packages;

import java.security.PrivateKey;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class sprbuj extends sprjmf {
   private spreai spr_u00A9_;
   private static final BigInteger spr_u2019_ = BigInteger.valueOf(2L);
   private BigInteger spr_u00B6_;
   private byte[] spr_u201C_;
   private sprgei spr_u2018_;
   private final spruy spr_u2020_;
   private BigInteger spr_u2026_;
   private static final BigInteger spr_u203C_ = BigInteger.valueOf(1L);
   private final sprshl spr_u201D_;
   private BigInteger spr_u2031_;

   @Override
   public Key engineDoPhase(Key key, boolean i) throws InvalidKeyException, IllegalStateException {
      if (this.spr_u00B6_ == null) {
         throw new IllegalStateException(
            sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u0015:\u001a5\u0019q49\u00100\u0011=\u0012|\u00123\b|\u00152\u0015(\u0015=\u00105\u000f9\u0018r")
         );
      }

      if (!(key instanceof DHPublicKey)) {
         throw new InvalidKeyException(
            sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */("5J:g\bC\u0016p\u0014g\u001cg\u001fvQf\u001eR\u0019c\u0002gQp\u0014s\u0004k\u0003g\u0002\"5J!w\u0013n\u0018a:g\b")
         );
      }

      DHPublicKey dhpublickey;
      if (!(dhpublickey = (DHPublicKey)key).getParams().getG().equals(this.spr_u2031_) || !dhpublickey.getParams().getP().equals(this.spr_u2026_)) {
         throw new InvalidKeyException(
            sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0014,)\u001e0\u0015?79\u0005|\u00123\b|\u001a3\u000e|\b4\u0015/\\\u0017\u0019%=;\u000e9\u00191\u00192\b}")
         );
      }

      BigInteger biginteger;
      if ((biginteger = ((DHPublicKey)key).getY()) == null || biginteger.compareTo(spr_u2019_) < 0 || biginteger.compareTo(this.spr_u2026_.subtract(spr_u203C_)) >= 0) {
         throw new InvalidKeyException(sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u001ft\u0010n\u0018fQF9\"!w\u0013n\u0018a:g\b"));
      }

      if (this.spr_u201D_ != null) {
         if (!i) {
            throw new IllegalStateException(
               sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ")\u00125\u001a5\u00198\\\u0018\u0015:\u001a5\u0019q49\u00100\u0011=\u0012|\u001f=\u0012|\t/\u0019|\u00132\u0010%\\(\u000b3\\7\u0019%\\,\u001d5\u000e/"
               )
            );
         }

         sprryk sprrykx = this.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
         sprryk sprrykx__local66_17 = this.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(this.spr_u00A9_.spr_u2109__u233C_/* $VF was: spr℉⌼ */());
         sprwyk sprwyk = new sprwyk(sprrykx__local66_17, sprrykx__local66_17);
         this.spr_u201C_ = this.spr_u201D_.spr_u2531__u2013_/* $VF was: spr┱– */(sprwyk);
         return null;
      } else if (this.spr_u2020_ != null) {
         if (!i) {
            throw new IllegalStateException(
               sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "<S'\"5k\u0017d\u0018g\\J\u0014n\u001do\u0010lQa\u0010lQw\u0002gQm\u001fn\b\"\u0005u\u001e\"\u001ag\b\"\u0001c\u0018p\u0002"
               )
            );
         }

         sprryk sprrykxx = this.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
         sprryk sprrykx = this.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(this.spr_u2018_.spr_u2109__u233C_/* $VF was: spr℉⌼ */());
         sprmbl sprmbl = new sprmbl(sprrykxx, sprrykx);
         this.spr_u201C_ = this.spr_u25CD__u2031_/* $VF was: spr◍‱ */(this.spr_u2020_.spr_u2531__u2013_/* $VF was: spr┱– */(sprmbl));
         return null;
      } else {
         BigInteger biginteger1;
         if ((biginteger1 = biginteger.modPow(this.spr_u00B6_, this.spr_u2026_)).compareTo(spr_u203C_) == 0) {
            throw new InvalidKeyException(sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u0014=\u000e9\u0018|\u00179\u0005|\u001f=\u0012{\b|\u001e9\\m"));
         }

         this.spr_u201C_ = this.spr_u25CD__u2031_/* $VF was: spr◍‱ */(biginteger1);
         return i ? null : new sprczj(biginteger1, dhpublickey.getParams());
      }
   }

   @Override
   public byte[] engineGenerateSecret() throws IllegalStateException {
      if (this.spr_u00B6_ == null) {
         throw new IllegalStateException(
            sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */("5k\u0017d\u0018g\\J\u0014n\u001do\u0010lQl\u001evQk\u001fk\u0005k\u0010n\u0018q\u0014f_")
         );
      } else {
         return super.engineGenerateSecret();
      }
   }

   @Override
   public void engineInit(Key key, SecureRandom securerandom) throws InvalidKeyException {
      if (!(key instanceof DHPrivateKey)) {
         throw new InvalidKeyException(
            sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "8\u001479\u0005\u001d\u001b.\u00199\u00119\u0012(\\.\u0019-\t5\u000e9\u000f|8\u0014,.\u0015*\u001d(\u0019\u0017\u0019%"
            )
         );
      }

      DHPrivateKey dhprivatekey = (DHPrivateKey)key;
      this.spr_u2026_ = dhprivatekey.getParams().getP();
      this.spr_u2031_ = dhprivatekey.getParams().getG();
      this.spr_u00B6_ = dhprivatekey.getX();
      this.spr_u201C_ = this.spr_u25CD__u2031_/* $VF was: spr◍‱ */(this.spr_u00B6_);
   }

   @Override
   public SecretKey engineGenerateSecret(String s) throws NoSuchAlgorithmException {
      if (this.spr_u00B6_ == null) {
         throw new IllegalStateException(
            sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */("5k\u0017d\u0018g\\J\u0014n\u001do\u0010lQl\u001evQk\u001fk\u0005k\u0010n\u0018q\u0014f_")
         );
      } else {
         return s.equals(sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("(0\u000f\f\u000e9\u0011=\u000f(\u0019./9\u001f.\u0019("))
            ? new SecretKeySpec(spr_u2594__u222F_/* $VF was: spr▔∯ */(this.spr_u201C_), s)
            : super.engineGenerateSecret(s);
      }
   }

   public byte[] spr_u25CD__u2031_/* $VF was: spr◍‱ */(BigInteger biginteger) {
      return sprhdf.spr_u2517__u201D_/* $VF was: spr┗” */((this.spr_u2026_.bitLength() + 7) / 8, biginteger);
   }

   @Override
   public void spr_u2326__u222F_(java.security.Key arg0, java.security.spec.AlgorithmParameterSpec arg1, java.security.SecureRandom arg2) throws java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof javax.crypto.interfaces.DHPrivateKey);
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.security.InvalidKeyException recoveredValue4 = new java.security.InvalidKeyException((java.lang.String)((com.spire.presentation.packages.sprwys.spr_u2156__u201C_((java.lang.String)(("5J:g\bC\u0016p\u0014g\u001cg\u001fvQp\u0014s\u0004k\u0003g\u0002\"5J!p\u0018t\u0010v\u0014I\u0014{Qd\u001epQk\u001fk\u0005k\u0010n\u0018q\u0010v\u0018m\u001f"))))));
         throw recoveredValue4;
      }
      javax.crypto.interfaces.DHPrivateKey recoveredValue5 = (javax.crypto.interfaces.DHPrivateKey)((java.lang.Object)(arg0));
      javax.crypto.interfaces.DHPrivateKey recoveredValue6 = recoveredValue5;
      if (arg1 == null) {
         javax.crypto.spec.DHParameterSpec recoveredValue7 = ((javax.crypto.interfaces.DHPrivateKey)(recoveredValue6)).getParams();
         java.math.BigInteger recoveredValue8 = ((javax.crypto.spec.DHParameterSpec)(recoveredValue7)).getP();
         ((com.spire.presentation.packages.sprbuj)(this)).spr_u2026_ = recoveredValue8;
         javax.crypto.spec.DHParameterSpec recoveredValue9 = ((javax.crypto.interfaces.DHPrivateKey)(recoveredValue6)).getParams();
         java.math.BigInteger recoveredValue10 = ((javax.crypto.spec.DHParameterSpec)(recoveredValue9)).getG();
         ((com.spire.presentation.packages.sprbuj)(this)).spr_u2031_ = recoveredValue10;
         java.math.BigInteger recoveredValue11 = ((javax.crypto.interfaces.DHPrivateKey)(recoveredValue6)).getX();
         ((com.spire.presentation.packages.sprbuj)(this)).spr_u00B6_ = recoveredValue11;
         java.math.BigInteger recoveredValue12 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u00B6_;
         byte[] recoveredValue13 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u25CD__u2031_((java.math.BigInteger)(recoveredValue12));
         ((com.spire.presentation.packages.sprbuj)(this)).spr_u201C_ = recoveredValue13;
         return;
      } else {
         boolean recoveredValue14 = ((java.lang.Object)(arg1) instanceof javax.crypto.spec.DHParameterSpec);
         if ((recoveredValue14 ? 1 : 0) == 0) {
            boolean recoveredValue15 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.spreai);
            if ((recoveredValue15 ? 1 : 0) == 0) {
               boolean recoveredValue16 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprgei);
               if ((recoveredValue16 ? 1 : 0) == 0) {
                  boolean recoveredValue17 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprobi);
                  if ((recoveredValue17 ? 1 : 0) == 0) {
                     java.security.InvalidAlgorithmParameterException recoveredValue21 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprwys.spr_u2156__u201C_((java.lang.String)(("5J:g\bC\u0016p\u0014g\u001cg\u001fvQm\u001fn\b\"\u0010a\u0012g\u0001v\u0002\"5J!c\u0003c\u001cg\u0005g\u0003Q\u0001g\u0012"))))));
                     throw recoveredValue21;
                  } else {
                     com.spire.presentation.packages.sprjs recoveredValue22 = ((com.spire.presentation.packages.sprjmf)(this)).spr_u2018_;
                     if (!(recoveredValue22 != null)) {
                        java.security.InvalidAlgorithmParameterException recoveredValue26 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprcwq.spr_u2156__u201C_((java.lang.String)(("2\u0013|7\u0018:|\u000f,\u0019?\u0015:\u00159\u0018|\u001a3\u000e|)/\u0019.79\u00055\u0012;1=\b9\u000e5\u001d0/,\u0019?"))))));
                        throw recoveredValue26;
                     }
                     javax.crypto.spec.DHParameterSpec recoveredValue27 = ((javax.crypto.interfaces.DHPrivateKey)(recoveredValue6)).getParams();
                     java.math.BigInteger recoveredValue28 = ((javax.crypto.spec.DHParameterSpec)(recoveredValue27)).getP();
                     ((com.spire.presentation.packages.sprbuj)(this)).spr_u2026_ = recoveredValue28;
                     javax.crypto.spec.DHParameterSpec recoveredValue29 = ((javax.crypto.interfaces.DHPrivateKey)(recoveredValue6)).getParams();
                     java.math.BigInteger recoveredValue30 = ((javax.crypto.spec.DHParameterSpec)(recoveredValue29)).getG();
                     ((com.spire.presentation.packages.sprbuj)(this)).spr_u2031_ = recoveredValue30;
                     ((com.spire.presentation.packages.sprbuj)(this)).spr_u00A9_ = null;
                     com.spire.presentation.packages.sprobi recoveredValue31 = (com.spire.presentation.packages.sprobi)((java.lang.Object)(arg1));
                     byte[] recoveredValue32 = ((com.spire.presentation.packages.sprobi)(recoveredValue31)).spr_u2578__u222B_();
                     ((com.spire.presentation.packages.sprjmf)(this)).spr_u2031_ = recoveredValue32;
                     java.math.BigInteger recoveredValue33 = ((javax.crypto.interfaces.DHPrivateKey)(recoveredValue6)).getX();
                     ((com.spire.presentation.packages.sprbuj)(this)).spr_u00B6_ = recoveredValue33;
                     java.math.BigInteger recoveredValue34 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u00B6_;
                     byte[] recoveredValue35 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u25CD__u2031_((java.math.BigInteger)(recoveredValue34));
                     ((com.spire.presentation.packages.sprbuj)(this)).spr_u201C_ = recoveredValue35;
                     return;
                  }
               } else {
                  com.spire.presentation.packages.spruy recoveredValue36 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u2020_;
                  if (!(recoveredValue36 != null)) {
                     java.security.InvalidAlgorithmParameterException recoveredValue40 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprwys.spr_u2156__u201C_((java.lang.String)(("\u0010e\u0003g\u0014o\u0014l\u0005\"\u0010n\u0016m\u0003k\u0005j\u001c\"\u001fm\u0005\"<S'\"\u0013c\u0002g\u0015"))))));
                     throw recoveredValue40;
                  }
                  javax.crypto.spec.DHParameterSpec recoveredValue41 = ((javax.crypto.interfaces.DHPrivateKey)(recoveredValue6)).getParams();
                  java.math.BigInteger recoveredValue42 = ((javax.crypto.spec.DHParameterSpec)(recoveredValue41)).getP();
                  ((com.spire.presentation.packages.sprbuj)(this)).spr_u2026_ = recoveredValue42;
                  javax.crypto.spec.DHParameterSpec recoveredValue43 = ((javax.crypto.interfaces.DHPrivateKey)(recoveredValue6)).getParams();
                  java.math.BigInteger recoveredValue44 = ((javax.crypto.spec.DHParameterSpec)(recoveredValue43)).getG();
                  ((com.spire.presentation.packages.sprbuj)(this)).spr_u2031_ = recoveredValue44;
                  com.spire.presentation.packages.sprgei recoveredValue45 = (com.spire.presentation.packages.sprgei)((java.lang.Object)(arg1));
                  ((com.spire.presentation.packages.sprbuj)(this)).spr_u2018_ = recoveredValue45;
                  com.spire.presentation.packages.sprgei recoveredValue46 = (com.spire.presentation.packages.sprgei)((java.lang.Object)(arg1));
                  byte[] recoveredValue47 = ((com.spire.presentation.packages.sprgei)(recoveredValue46)).spr_u2578__u222B_();
                  ((com.spire.presentation.packages.sprjmf)(this)).spr_u2031_ = recoveredValue47;
                  com.spire.presentation.packages.sprgei recoveredValue48 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u2018_;
                  java.security.PublicKey recoveredValue49 = ((com.spire.presentation.packages.sprgei)(recoveredValue48)).spr_u2541__uFEFF__u2014_();
                  if (recoveredValue49 == null) {
                     com.spire.presentation.packages.spruy recoveredValue50 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u2020_;
                     com.spire.presentation.packages.sprdxk recoveredValue56 = new com.spire.presentation.packages.sprdxk((com.spire.presentation.packages.sprquk)((this.spr_u222B__u2046_((java.security.PrivateKey)(recoveredValue6)))), (com.spire.presentation.packages.sprquk)((this.spr_u222B__u2046_((java.security.PrivateKey)((((com.spire.presentation.packages.sprgei)((((com.spire.presentation.packages.sprbuj)(this)).spr_u2018_))).spr_u251D__uFEFF__u2014_()))))));
                     ((com.spire.presentation.packages.spruy)(recoveredValue50)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue56));
                     java.math.BigInteger recoveredValue57 = ((javax.crypto.interfaces.DHPrivateKey)(recoveredValue6)).getX();
                     ((com.spire.presentation.packages.sprbuj)(this)).spr_u00B6_ = recoveredValue57;
                     java.math.BigInteger recoveredValue58 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u00B6_;
                     byte[] recoveredValue59 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u25CD__u2031_((java.math.BigInteger)(recoveredValue58));
                     ((com.spire.presentation.packages.sprbuj)(this)).spr_u201C_ = recoveredValue59;
                     return;
                  } else {
                     com.spire.presentation.packages.spruy recoveredValue60 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u2020_;
                     com.spire.presentation.packages.sprdxk recoveredValue69 = new com.spire.presentation.packages.sprdxk((com.spire.presentation.packages.sprquk)((this.spr_u222B__u2046_((java.security.PrivateKey)(recoveredValue6)))), (com.spire.presentation.packages.sprquk)((this.spr_u222B__u2046_((java.security.PrivateKey)((((com.spire.presentation.packages.sprgei)((((com.spire.presentation.packages.sprbuj)(this)).spr_u2018_))).spr_u251D__uFEFF__u2014_()))))), (com.spire.presentation.packages.sprryk)((this.spr_u215A__u2046_((java.security.PublicKey)((((com.spire.presentation.packages.sprgei)((((com.spire.presentation.packages.sprbuj)(this)).spr_u2018_))).spr_u2541__uFEFF__u2014_()))))));
                     ((com.spire.presentation.packages.spruy)(recoveredValue60)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue69));
                     java.math.BigInteger recoveredValue70 = ((javax.crypto.interfaces.DHPrivateKey)(recoveredValue6)).getX();
                     ((com.spire.presentation.packages.sprbuj)(this)).spr_u00B6_ = recoveredValue70;
                     java.math.BigInteger recoveredValue71 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u00B6_;
                     byte[] recoveredValue72 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u25CD__u2031_((java.math.BigInteger)(recoveredValue71));
                     ((com.spire.presentation.packages.sprbuj)(this)).spr_u201C_ = recoveredValue72;
                     return;
                  }
               }
            } else {
               com.spire.presentation.packages.sprshl recoveredValue73 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u201D_;
               if (!(recoveredValue73 != null)) {
                  java.security.InvalidAlgorithmParameterException recoveredValue77 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprcwq.spr_u2156__u201C_((java.lang.String)(("=\u001b.\u00199\u00119\u0012(\\=\u0010;\u0013.\u0015(\u00141\\2\u0013(\\\u00184\t\\>\u001d/\u00198"))))));
                  throw recoveredValue77;
               }
               javax.crypto.spec.DHParameterSpec recoveredValue78 = ((javax.crypto.interfaces.DHPrivateKey)(recoveredValue6)).getParams();
               java.math.BigInteger recoveredValue79 = ((javax.crypto.spec.DHParameterSpec)(recoveredValue78)).getP();
               ((com.spire.presentation.packages.sprbuj)(this)).spr_u2026_ = recoveredValue79;
               javax.crypto.spec.DHParameterSpec recoveredValue80 = ((javax.crypto.interfaces.DHPrivateKey)(recoveredValue6)).getParams();
               java.math.BigInteger recoveredValue81 = ((javax.crypto.spec.DHParameterSpec)(recoveredValue80)).getG();
               ((com.spire.presentation.packages.sprbuj)(this)).spr_u2031_ = recoveredValue81;
               com.spire.presentation.packages.spreai recoveredValue82 = (com.spire.presentation.packages.spreai)((java.lang.Object)(arg1));
               ((com.spire.presentation.packages.sprbuj)(this)).spr_u00A9_ = recoveredValue82;
               com.spire.presentation.packages.spreai recoveredValue83 = (com.spire.presentation.packages.spreai)((java.lang.Object)(arg1));
               byte[] recoveredValue84 = ((com.spire.presentation.packages.spreai)(recoveredValue83)).spr_u2578__u222B_();
               ((com.spire.presentation.packages.sprjmf)(this)).spr_u2031_ = recoveredValue84;
               com.spire.presentation.packages.spreai recoveredValue85 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u00A9_;
               java.security.PublicKey recoveredValue86 = ((com.spire.presentation.packages.spreai)(recoveredValue85)).spr_u2541__uFEFF__u2014_();
               if (recoveredValue86 == null) {
                  com.spire.presentation.packages.sprshl recoveredValue87 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprywk recoveredValue93 = new com.spire.presentation.packages.sprywk((com.spire.presentation.packages.sprquk)((this.spr_u222B__u2046_((java.security.PrivateKey)(recoveredValue6)))), (com.spire.presentation.packages.sprquk)((this.spr_u222B__u2046_((java.security.PrivateKey)((((com.spire.presentation.packages.spreai)((((com.spire.presentation.packages.sprbuj)(this)).spr_u00A9_))).spr_u251D__uFEFF__u2014_()))))));
                  ((com.spire.presentation.packages.sprshl)(recoveredValue87)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue93));
                  java.math.BigInteger recoveredValue94 = ((javax.crypto.interfaces.DHPrivateKey)(recoveredValue6)).getX();
                  ((com.spire.presentation.packages.sprbuj)(this)).spr_u00B6_ = recoveredValue94;
                  java.math.BigInteger recoveredValue95 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u00B6_;
                  byte[] recoveredValue96 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u25CD__u2031_((java.math.BigInteger)(recoveredValue95));
                  ((com.spire.presentation.packages.sprbuj)(this)).spr_u201C_ = recoveredValue96;
                  return;
               } else {
                  com.spire.presentation.packages.sprshl recoveredValue97 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprywk recoveredValue106 = new com.spire.presentation.packages.sprywk((com.spire.presentation.packages.sprquk)((this.spr_u222B__u2046_((java.security.PrivateKey)(recoveredValue6)))), (com.spire.presentation.packages.sprquk)((this.spr_u222B__u2046_((java.security.PrivateKey)((((com.spire.presentation.packages.spreai)((((com.spire.presentation.packages.sprbuj)(this)).spr_u00A9_))).spr_u251D__uFEFF__u2014_()))))), (com.spire.presentation.packages.sprryk)((this.spr_u215A__u2046_((java.security.PublicKey)((((com.spire.presentation.packages.spreai)((((com.spire.presentation.packages.sprbuj)(this)).spr_u00A9_))).spr_u2541__uFEFF__u2014_()))))));
                  ((com.spire.presentation.packages.sprshl)(recoveredValue97)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue106));
                  java.math.BigInteger recoveredValue107 = ((javax.crypto.interfaces.DHPrivateKey)(recoveredValue6)).getX();
                  ((com.spire.presentation.packages.sprbuj)(this)).spr_u00B6_ = recoveredValue107;
                  java.math.BigInteger recoveredValue108 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u00B6_;
                  byte[] recoveredValue109 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u25CD__u2031_((java.math.BigInteger)(recoveredValue108));
                  ((com.spire.presentation.packages.sprbuj)(this)).spr_u201C_ = recoveredValue109;
                  return;
               }
            }
         } else {
            javax.crypto.spec.DHParameterSpec recoveredValue110 = (javax.crypto.spec.DHParameterSpec)((java.lang.Object)(arg1));
            javax.crypto.spec.DHParameterSpec recoveredValue111 = recoveredValue110;
            java.math.BigInteger recoveredValue112 = ((javax.crypto.spec.DHParameterSpec)(recoveredValue111)).getP();
            ((com.spire.presentation.packages.sprbuj)(this)).spr_u2026_ = recoveredValue112;
            java.math.BigInteger recoveredValue113 = ((javax.crypto.spec.DHParameterSpec)(recoveredValue111)).getG();
            ((com.spire.presentation.packages.sprbuj)(this)).spr_u2031_ = recoveredValue113;
            ((com.spire.presentation.packages.sprbuj)(this)).spr_u00A9_ = null;
            ((com.spire.presentation.packages.sprjmf)(this)).spr_u2031_ = null;
            java.math.BigInteger recoveredValue114 = ((javax.crypto.interfaces.DHPrivateKey)(recoveredValue6)).getX();
            ((com.spire.presentation.packages.sprbuj)(this)).spr_u00B6_ = recoveredValue114;
            java.math.BigInteger recoveredValue115 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u00B6_;
            byte[] recoveredValue116 = ((com.spire.presentation.packages.sprbuj)(this)).spr_u25CD__u2031_((java.math.BigInteger)(recoveredValue115));
            ((com.spire.presentation.packages.sprbuj)(this)).spr_u201C_ = recoveredValue116;
            return;
         }
      }
   }

   @Override
   public int engineGenerateSecret(byte[] abyte, int i) throws IllegalStateException, ShortBufferException {
      if (this.spr_u00B6_ == null) {
         throw new IllegalStateException(
            sprcwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u0015:\u001a5\u0019q49\u00100\u0011=\u0012|\u00123\b|\u00152\u0015(\u0015=\u00105\u000f9\u0018r")
         );
      } else {
         return super.engineGenerateSecret(abyte, i);
      }
   }

   public sprbuj(String s, sprjs sprjs) {
      super(s, sprjs);
      this.spr_u201D_ = null;
      this.spr_u2020_ = null;
   }

   @Override
   public byte[] spr_u257D__u222F_/* $VF was: spr╽∯ */() {
      return this.spr_u201C_;
   }

   public sprbuj(String s, spruy spruy, sprjs sprjs) {
      super(s, sprjs);
      this.spr_u201D_ = null;
      this.spr_u2020_ = spruy;
   }

   public sprbuj(String s, sprshl sprshl, sprjs sprjs) {
      super(s, sprjs);
      this.spr_u201D_ = sprshl;
      this.spr_u2020_ = null;
   }

   public sprbuj() {
      this(sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0018d\u0017k\u0014/9g\u001dn\u001cc\u001f"), null);
   }

   private sprquk spr_u222B__u2046_(PrivateKey arg0) throws InvalidKeyException {
      if (arg0 instanceof DHPrivateKey) {
         if (arg0 instanceof sprzbk) {
            return ((sprzbk)arg0).spr_u2158__u233C_();
         } else {
            DHPrivateKey var2;
            DHParameterSpec var3 = (var2 = (DHPrivateKey)arg0).getParams();
            return new sprquk(var2.getX(), new sprwsk(var3.getP(), var3.getG(), (BigInteger)null, var3.getL()));
         }
      } else {
         throw new InvalidKeyException(sprcwq.spr_u2156__u201C_("\f.\u0015*\u001d(\u0019|\u00179\u0005|\u00123\b|\u001d|8\u0014,.\u0015*\u001d(\u0019\u0017\u0019%"));
      }
   }

   private sprryk spr_u215A__u2046_(PublicKey arg0) throws InvalidKeyException {
      if (arg0 instanceof DHPublicKey) {
         if (arg0 instanceof sprczj) {
            return ((sprczj)arg0).spr_u2158__u233C_();
         } else {
            DHPublicKey var2;
            DHParameterSpec var3;
            return (var3 = (var2 = (DHPublicKey)arg0).getParams()) instanceof sprrhi ? new sprryk(var2.getY(), ((sprrhi)var3).spr_u2121__uFE3B_()) : new sprryk(var2.getY(), new sprwsk(var3.getP(), var3.getG(), (BigInteger)null, var3.getL()));
         }
      } else {
         throw new InvalidKeyException(sprwys.spr_u2156__u201C_("r\u0004`\u001dk\u0012\"\u001ag\b\"\u001fm\u0005\"\u0010\"5J!w\u0013n\u0018a:g\b"));
      }
   }
}
