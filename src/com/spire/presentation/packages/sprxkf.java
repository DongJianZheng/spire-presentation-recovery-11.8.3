package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;

public abstract class sprxkf extends CipherSpi {
   public static final int spr_u203C_ = 1;
   public int spr_u201D_;
   public static final int spr_u2031_ = 2;

   public final byte[] spr_u2157__u2046_/* $VF was: spr⅗⁆ */(byte[] abyte) throws IllegalBlockSizeException, BadPaddingException {
      return this.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, 0, abyte.length);
   }

   public abstract void spr_u3181__u2046_/* $VF was: sprㆁ⁆ */(String s) throws NoSuchPaddingException;

   @Override
   public final int engineUpdate(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      return this.spr_u2586__u2046_/* $VF was: spr▆⁆ */(abyte, i, j, abyte1, k);
   }

   public abstract void spr_u251A__u2046_/* $VF was: spr┚⁆ */(String s) throws NoSuchAlgorithmException;

   public abstract byte[] spr_u252A_/* $VF was: spr┪ */();

   public abstract void spr_u252C__u2046_/* $VF was: spr┬⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException;

   @Override
   public final void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      if (algorithmparameters == null) {
         this.engineInit(i, key, securerandom);
      } else {
         Object object = null;
         this.engineInit(i, key, (AlgorithmParameterSpec)object, securerandom);
      }
   }

   @Override
   public final AlgorithmParameters engineGetParameters() {
      return null;
   }

   public abstract int spr_u3004__u2046_/* $VF was: spr〄⁆ */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException;

   @Override
   public final int engineGetOutputSize(int i) {
      return this.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(i);
   }

   public abstract int spr_u246B__u2046_/* $VF was: spr⑫⁆ */(Key key) throws InvalidKeyException;

   public abstract byte[] spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j);

   @Override
   public final int engineGetBlockSize() {
      return this.spr_u257C_/* $VF was: spr╼ */();
   }

   public abstract AlgorithmParameterSpec spr_u25D1_/* $VF was: spr◑ */();

   public abstract int spr_u2586__u2046_/* $VF was: spr▆⁆ */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException;

   @Override
   public final byte[] engineGetIV() {
      return this.spr_u252A_/* $VF was: spr┪ */();
   }

   @Override
   public final byte[] engineUpdate(byte[] abyte, int i, int j) {
      return this.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public final void engineInit(int i, Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidParameterException(invalidalgorithmparameterexception.getMessage());
      }
   }

   public final byte[] spr_u25A2__u2046_/* $VF was: spr▢⁆ */(byte[] abyte) {
      return this.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
   }

   public abstract int spr_u257C_/* $VF was: spr╼ */();

   @Override
   public final int engineGetKeySize(Key key) throws InvalidKeyException {
      if (!(key instanceof Key)) {
         throw new InvalidKeyException(sprhxa.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0014D\u000fG\nX\bC\u001fSZ\\\u001fNT"));
      } else {
         return this.spr_u246B__u2046_/* $VF was: spr⑫⁆ */(key);
      }
   }

   public abstract int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i);

   @Override
   public final byte[] engineDoFinal(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException {
      return this.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, j);
   }

   public abstract byte[] spr_u2543__u2013_/* $VF was: spr╃– */(byte[] abyte, int i, int j) throws IllegalBlockSizeException, BadPaddingException;

   public final byte[] spr_u253F__u2046_/* $VF was: spr┿⁆ */() throws IllegalBlockSizeException, BadPaddingException {
      return this.spr_u2543__u2013_/* $VF was: spr╃– */(null, 0, 0);
   }

   @Override
   public final int engineDoFinal(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
      return this.spr_u3004__u2046_/* $VF was: spr〄⁆ */(abyte, i, j, abyte1, k);
   }

   public abstract void spr_uFE3C__u2046_/* $VF was: spr︼⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException;

   @Override
   public final void engineSetPadding(String s) throws NoSuchPaddingException {
      this.spr_u3181__u2046_/* $VF was: sprㆁ⁆ */(s);
   }

   @Override
   public final void engineSetMode(String s) throws NoSuchAlgorithmException {
      this.spr_u251A__u2046_/* $VF was: spr┚⁆ */(s);
   }

   @Override
   public void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      if (algorithmparameterspec != null && !(algorithmparameterspec instanceof AlgorithmParameterSpec)) {
         throw new InvalidAlgorithmParameterException();
      }

      if (key != null && key instanceof Key) {
         this.spr_u201D_ = i;
         if (i == 1) {
            SecureRandom securerandom1 = securerandom;
            this.spr_uFE3C__u2046_/* $VF was: spr︼⁆ */(key, algorithmparameterspec, securerandom1);
         } else {
            if (i == 2) {
               this.spr_u252C__u2046_/* $VF was: spr┬⁆ */(key, algorithmparameterspec);
            }
         }
      } else {
         throw new InvalidKeyException();
      }
   }

   public abstract String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
}
