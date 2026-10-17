package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public abstract class sprhrb extends CipherSpi implements sprgb {
   private int spr_u2023_;
   private byte[] spr_u2013_;
   public AlgorithmParameters spr_uFEFF__u2014_;
   public int spr_u00AC_;
   private Class[] spr_uFE3B_;
   public int spr_u203B_;
   public int spr_u00A7_;
   public spryn spr_u2046_;
   public int spr_u2122_;

   @Override
   public int engineGetOutputSize(int i) {
      return -1;
   }

   @Override
   public int engineGetBlockSize() {
      return 0;
   }

   @Override
   public Key engineUnwrap(byte[] abyte, String s, int i) throws InvalidKeyException, NoSuchAlgorithmException {
      byte[] abyte1;
      try {
         if (this.spr_u2046_ == null) {
            abyte1 = this.engineDoFinal(abyte, 0, abyte.length);
         } else {
            abyte1 = this.spr_u2046_.spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(abyte, 0, abyte.length);
         }
      } catch (sprpjd sprpjd) {
         throw new InvalidKeyException(sprpjd.getMessage());
      } catch (BadPaddingException badpaddingexception) {
         throw new InvalidKeyException(badpaddingexception.getMessage());
      } catch (IllegalBlockSizeException illegalblocksizeexception) {
         throw new InvalidKeyException(illegalblocksizeexception.getMessage());
      }

      if (i == 3) {
         return new SecretKeySpec(abyte1, s);
      }

      if (s.equals("") && i == 2) {
         try {
            PrivateKey privatekey;
            sprmke sprmke;
            if ((privatekey = sprbrb.spr_u2018__u2046_/* $VF was: spr‘⁆ */(sprmke = com.spire.presentation.packages.sprmke.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte1))) != null) {
               return privatekey;
            } else {
               throw new InvalidKeyException(
                  new StringBuilder()
                     .insert(0, sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011^\u0017]\u0002[\u0004Z\u001d\u0012"))
                     .append(sprmke.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */())
                     .append(sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("08\u007f\"0%e&`9b\"u2"))
                     .toString()
               );
            }
         } catch (Exception exception) {
            throw new InvalidKeyException(sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u001eD\u0011^\u0019VPY\u0015KPW\u001eQ\u001fV\u0019\\\u0017\u001c"));
         }
      } else {
         try {
            KeyFactory keyfactory = KeyFactory.getInstance(s, "BC");
            if (i == 1) {
               return keyfactory.generatePublic(new X509EncodedKeySpec(abyte1));
            }

            if (i == 2) {
               return keyfactory.generatePrivate(new PKCS8EncodedKeySpec(abyte1));
            }
         } catch (NoSuchProviderException nosuchproviderexception) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003~=~9g80=u/0\"i&uv"))
                  .append(nosuchproviderexception.getMessage())
                  .toString()
            );
         } catch (InvalidKeySpecException invalidkeyspecexception) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u001eY\u001e]\u0007\\PY\u0015KPF\tB\u0015\u0012"))
                  .append(invalidkeyspecexception.getMessage())
                  .toString()
            );
         }

         throw new InvalidKeyException(new StringBuilder().insert(0, sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003~=~9g80=u/0\"i&uv")).append(i).toString());
      }
   }

   @Override
   public int engineGetKeySize(Key key) {
      return key.getEncoded().length;
   }

   @Override
   public byte[] engineUpdate(byte[] abyte, int i, int j) {
      throw new RuntimeException(
         sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e]\u0004\u0012\u0003G\u0000B\u001f@\u0004W\u0014\u0012\u0016]\u0002\u0012\u0007@\u0011B\u0000[\u001eU")
      );
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      return null;
   }

   @Override
   public int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      throw new RuntimeException(sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("~9dvc#`&\u007f$d3tvv9bvg$q&`?~1"));
   }

   public sprhrb() {
      Class[] aclass = new Class[4];
      boolean flag = true;
      aclass[0] = IvParameterSpec.class;
      aclass[1] = PBEParameterSpec.class;
      aclass[2] = RC2ParameterSpec.class;
      aclass[3] = RC5ParameterSpec.class;
      this.spr_uFE3B_ = aclass;
      this.spr_u00A7_ = 2;
      this.spr_u2122_ = 1;
      this.spr_uFEFF__u2014_ = null;
      this.spr_u2046_ = null;
   }

   public sprhrb(spryn spryn) {
      this(spryn, 0);
   }

   @Override
   public int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws IllegalBlockSizeException, BadPaddingException, ShortBufferException {
      return 0;
   }

   @Override
   public byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      return null;
   }

   @Override
   public byte[] engineWrap(Key key) throws IllegalBlockSizeException, InvalidKeyException {
      byte[] abyte;
      if ((abyte = key.getEncoded()) == null) {
         throw new InvalidKeyException(
            sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u0011\\\u001e]\u0004\u0012\u0007@\u0011BPY\u0015K\\\u0012\u001eG\u001c^PW\u001eQ\u001fV\u0019\\\u0017\u001c")
         );
      }

      try {
         return this.spr_u2046_ == null ? this.engineDoFinal(abyte, 0, abyte.length) : this.spr_u2046_.spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(abyte, 0, abyte.length);
      } catch (BadPaddingException badpaddingexception) {
         throw new IllegalBlockSizeException(badpaddingexception.getMessage());
      }
   }

   @Override
   public void engineSetMode(String s) throws NoSuchAlgorithmException {
      throw new NoSuchAlgorithmException(new StringBuilder().insert(0, sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("5q87\"0%e&`9b\"0;\u007f2uv")).append(s).toString());
   }

   public sprhrb(spryn spryn, int i) {
      Class[] aclass = new Class[4];
      boolean flag = true;
      aclass[0] = IvParameterSpec.class;
      aclass[1] = PBEParameterSpec.class;
      aclass[2] = RC2ParameterSpec.class;
      aclass[3] = RC5ParameterSpec.class;
      this.spr_uFE3B_ = aclass;
      this.spr_u00A7_ = 2;
      this.spr_u2122_ = 1;
      this.spr_uFEFF__u2014_ = null;
      this.spr_u2046_ = null;
      this.spr_u2046_ = spryn;
      this.spr_u2023_ = i;
   }

   @Override
   public void engineSetPadding(String s) throws NoSuchPaddingException {
      throw new NoSuchPaddingException(
         new StringBuilder()
            .insert(0, sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" S\u0014V\u0019\\\u0017\u0012"))
            .append(s)
            .append(sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("ve8{8\u007f!~x"))
            .toString()
      );
   }

   @Override
   public void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new IllegalArgumentException(invalidalgorithmparameterexception.getMessage());
      }
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      AlgorithmParameterSpec algorithmparameterspec = null;
      if (algorithmparameters != null) {
         int j;
         int k = j = 0;

         while (true) {
            if (k != this.spr_uFE3B_.length) {
               try {
                  algorithmparameterspec = algorithmparameters.getParameterSpec(this.spr_uFE3B_[j]);
               } catch (Exception exception) {
                  k = ++j;
                  continue;
               }

               break;
            }

            break;
         }

         if (algorithmparameterspec == null) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0011\\WFPZ\u0011\\\u0014^\u0015\u0012\u0000S\u0002S\u001dW\u0004W\u0002\u0012"))
                  .append(algorithmparameters.toString())
                  .toString()
            );
         }
      }

      this.spr_uFEFF__u2014_ = algorithmparameters;
      this.engineInit(i, key, algorithmparameterspec, securerandom);
   }

   @Override
   public byte[] engineGetIV() {
      return (byte[])this.spr_u2013_.clone();
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      sprt sprt;
      if (key instanceof sprmpb) {
         sprmpb sprmpb = (sprmpb)key;
         if (algorithmparameterspec instanceof PBEParameterSpec) {
            sprt = sprvqb.spr_u06E9__u2022_/* $VF was: spr۩• */(sprmpb, algorithmparameterspec, this.spr_u2046_.spr_u2589_/* $VF was: spr▉ */());
         } else {
            if (sprmpb.spr_u2544__u2022_/* $VF was: spr╄• */() == null) {
               throw new InvalidAlgorithmParameterException(sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0014Uvb3a#y$u%0\u0006R\u00130&q$q;u\"u$cvd904uvc3dx"));
            }

            sprt = sprmpb.spr_u2544__u2022_/* $VF was: spr╄• */();
         }
      } else {
         sprt = new sprnld(key.getEncoded());
      }

      if (algorithmparameterspec instanceof IvParameterSpec) {
         IvParameterSpec ivparameterspec = (IvParameterSpec)algorithmparameterspec;
         sprt = new sprnjd(sprt, ivparameterspec.getIV());
      }

      if (sprt instanceof sprnld && this.spr_u2023_ != 0) {
         byte[] abyte = new byte[this.spr_u2023_];
         boolean flag = true;
         this.spr_u2013_ = abyte;
         securerandom.nextBytes(this.spr_u2013_);
         sprt = new sprnjd(sprt, this.spr_u2013_);
      }

      if (securerandom != null) {
         sprt = new spraed(sprt, securerandom);
      }

      switch (i) {
         case 1:
         case 2:
            throw new IllegalArgumentException(
               sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0015\\\u0017[\u001eWP]\u001e^\t\u0012\u0006S\u001c[\u0014\u0012\u0016]\u0002\u0012\u0007@\u0011B\u0000[\u001eU"
               )
            );
         case 3:

            this.spr_u2046_.spr_u2510_/* $VF was: spr┐ */(true, sprt);
            return;
         case 4:
            this.spr_u2046_.spr_u2510_/* $VF was: spr┐ */(false, sprt);
            return;
         default:
            System.out.println(sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("3u3{w"));
      }
   }
}
