package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Hashtable;
import javax.crypto.KeyAgreementSpi;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class sprhvc extends KeyAgreementSpi {
   private static final Hashtable spr_u2020_ = new Hashtable();
   private BigInteger spr_u2026_;
   private BigInteger spr_u203C_;
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   @Override
   public void engineInit(Key key, SecureRandom securerandom) throws InvalidKeyException {
      if (!(key instanceof DHPrivateKey)) {
         throw new InvalidKeyException(sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u001ez3H\u0017V$T3\\3_\"\u0011$T'D?C3Bvu\u001ea$X P\"T\u001dT/"));
      }

      DHPrivateKey dhprivatekey;
      DHPrivateKey dhprivatekey1 = dhprivatekey = (DHPrivateKey)key;
      this.spr_u201D_ = dhprivatekey.getParams().getP();
      this.spr_u2031_ = dhprivatekey.getParams().getG();
      this.spr_u203C_ = this.spr_u2026_ = dhprivatekey1.getX();
   }

   @Override
   public int engineGenerateSecret(byte[] abyte, int i) throws IllegalStateException, ShortBufferException {
      if (this.spr_u203C_ == null) {
         throw new IllegalStateException(
            sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */("1Q\u0013^\u001c]Xp\u0010T\u0019U\u0014VUV\u001aLUQ\u001bQ\u0001Q\u0014T\u001cK\u0010\\[")
         );
      }

      byte[] abyte1 = this.spr_u25CD__u2031_/* $VF was: spr◍‱ */(this.spr_u2026_);
      if (abyte.length - i < abyte1.length) {
         throw new ShortBufferException(sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012y\u001dT/p1C3T;T8Ev\u001cvS#W0T$\u0011\"^9\u0011%Y9C\""));
      }

      System.arraycopy(abyte1, 0, abyte, i, abyte1.length);
      return abyte1.length;
   }

   @Override
   public byte[] engineGenerateSecret() throws IllegalStateException {
      if (this.spr_u203C_ == null) {
         throw new IllegalStateException(
            sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */("1Q\u0013^\u001c]Xp\u0010T\u0019U\u0014VUV\u001aLUQ\u001bQ\u0001Q\u0014T\u001cK\u0010\\[")
         );
      } else {
         return this.spr_u25CD__u2031_/* $VF was: spr◍‱ */(this.spr_u2026_);
      }
   }

   @Override
   public void engineInit(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      if (!(key instanceof DHPrivateKey)) {
         throw new InvalidKeyException(sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012y\u001dT/p1C3T;T8EvC3@#X$T%\u0011\u0012y\u0006C?G7E3z3HvW9CvX8X\"X7]?B7E?^8"));
      }

      DHPrivateKey dhprivatekey = (DHPrivateKey)key;
      sprhvc sprhvc;
      if (algorithmparameterspec != null) {
         if (!(algorithmparameterspec instanceof DHParameterSpec)) {
            throw new InvalidAlgorithmParameterException(
               sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "1p>]\fy\u0012J\u0010]\u0018]\u001bLUW\u001bT\f\u0018\u0014[\u0016]\u0005L\u0006\u00181p%Y\u0007Y\u0018]\u0001]\u0007k\u0005]\u0016"
               )
            );
         }

         DHParameterSpec dhparameterspec;
         DHParameterSpec dhparameterspec1 = dhparameterspec = (DHParameterSpec)algorithmparameterspec;
         sprhvc = this;
         this.spr_u201D_ = dhparameterspec.getP();
         this.spr_u2031_ = dhparameterspec1.getG();
      } else {
         sprhvc = this;
         this.spr_u201D_ = dhprivatekey.getParams().getP();
         this.spr_u2031_ = dhprivatekey.getParams().getG();
      }

      sprhvc.spr_u203C_ = this.spr_u2026_ = dhprivatekey.getX();
   }

   @Override
   public javax.crypto.SecretKey engineGenerateSecret(java.lang.String arg0) {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprhvc)(this)).spr_u203C_;
      if (!(recoveredValue0 != null)) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprfhi.spr_u2156__u201C_((java.lang.String)(("\u0012X0W?T{y3]:\\7_v_9EvX8X\"X7]?B3Ux"))))));
         throw recoveredValue4;
      }
      java.lang.String recoveredValue5 = com.spire.presentation.packages.sprywa.spr_u2543__u201D_((java.lang.String)(arg0));
      java.lang.String recoveredValue6 = recoveredValue5;
      java.math.BigInteger recoveredValue7 = ((com.spire.presentation.packages.sprhvc)(this)).spr_u2026_;
      byte[] recoveredValue8 = this.spr_u25CD__u2031_((java.math.BigInteger)(recoveredValue7));
      byte[] recoveredValue9 = recoveredValue8;
      java.util.Hashtable recoveredValue10 = com.spire.presentation.packages.sprhvc.spr_u2020_;
      boolean recoveredValue11 = ((java.util.Hashtable)(recoveredValue10)).containsKey((java.lang.Object)(recoveredValue6));
      if (!((recoveredValue11 ? 1 : 0) == 0)) {
         java.util.Hashtable recoveredValue12 = com.spire.presentation.packages.sprhvc.spr_u2020_;
         java.lang.Object recoveredValue13 = ((java.util.Hashtable)(recoveredValue12)).get((java.lang.Object)(recoveredValue6));
         java.lang.Integer recoveredValue14 = (java.lang.Integer)((java.lang.Object)(recoveredValue13));
         int recoveredValue15 = ((java.lang.Integer)(recoveredValue14)).intValue();
         int recoveredValue16 = (recoveredValue15 / 8);
         byte[] recoveredValue17 = new byte[recoveredValue16];
         byte[] recoveredValue18 = recoveredValue17;
         int recoveredValue19 = recoveredValue18.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(0), (java.lang.Object)(recoveredValue18), (int)(0), (int)(recoveredValue19));
         java.lang.String recoveredValue20 = "DES";
         boolean recoveredValue21 = ((java.lang.String)(recoveredValue6)).startsWith((java.lang.String)(recoveredValue20));
         if ((recoveredValue21 ? 1 : 0) == 0) {
            javax.crypto.spec.SecretKeySpec recoveredValue23 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue18), (java.lang.String)(arg0));
            return (javax.crypto.SecretKey)(recoveredValue23);
         } else {
            com.spire.presentation.packages.sprtdd.spr_u2509__u2030_((byte[])(recoveredValue18));
            javax.crypto.spec.SecretKeySpec recoveredValue25 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue18), (java.lang.String)(arg0));
            return (javax.crypto.SecretKey)(recoveredValue25);
         }
      }
      javax.crypto.spec.SecretKeySpec recoveredValue27 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue9), (java.lang.String)(arg0));
      return (javax.crypto.SecretKey)(recoveredValue27);
   }

   @Override
   public Key engineDoPhase(Key key, boolean i) throws InvalidKeyException, IllegalStateException {
      if (this.spr_u203C_ == null) {
         throw new IllegalStateException(
            sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */("1Q\u0013^\u001c]Xp\u0010T\u0019U\u0014VUV\u001aLUQ\u001bQ\u0001Q\u0014T\u001cK\u0010\\[")
         );
      } else if (!(key instanceof DHPublicKey)) {
         throw new InvalidKeyException(sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012y\u001dT/p1C3T;T8EvU9a>P%TvC3@#X$T%\u0011\u0012y\u0006D4]?R\u001dT/"));
      } else {
         DHPublicKey dhpublickey;
         if (!(dhpublickey = (DHPublicKey)key).getParams().getG().equals(this.spr_u2031_) || !dhpublickey.getParams().getP().equals(this.spr_u201D_)) {
            throw new InvalidKeyException(
               sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */("|=h\u0000Z\u0019Q\u0016s\u0010AUV\u001aLU^\u001aJUL\u001dQ\u0006\u0018>]\fy\u0012J\u0010]\u0018]\u001bLT")
            );
         } else if (i) {
            this.spr_u2026_ = ((DHPublicKey)key).getY().modPow(this.spr_u203C_, this.spr_u201D_);
            return null;
         } else {
            this.spr_u2026_ = ((DHPublicKey)key).getY().modPow(this.spr_u203C_, this.spr_u201D_);
            return new sprksc(this.spr_u2026_, dhpublickey.getParams());
         }
      }
   }

   static {
      Integer integer = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(64);
      Integer integer1 = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(192);
      Integer integer2 = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(128);
      Integer integer3 = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(256);
      spr_u2020_.put("DES", integer);
      spr_u2020_.put(sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u0013b\u0013u\u0013"), integer1);
      spr_u2020_.put(sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */("z9w\"~<k="), integer2);
      spr_u2020_.put(sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017t\u0005"), integer3);
   }

   private byte[] spr_u25CD__u2031_(BigInteger arg0) {
      int var2 = (this.spr_u201D_.bitLength() + 7) / 8;
      byte[] var3;
      if ((var3 = arg0.toByteArray()).length == var2) {
         return var3;
      } else if (var3[0] == 0 && var3.length == var2 + 1) {
         byte[] var6 = new byte[var3.length - 1];
         boolean var7 = true;
         byte[] var5 = var6;
         System.arraycopy(var3, 1, var5, 0, var5.length);
         return var5;
      } else {
         byte[] var10000 = new byte[var2];
         boolean var10002 = true;
         byte[] var4 = var10000;
         System.arraycopy(var3, 0, var4, var4.length - var3.length, var3.length);
         return var4;
      }
   }
}
