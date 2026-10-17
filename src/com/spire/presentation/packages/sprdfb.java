package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.ShortBufferException;

public abstract class sprdfb extends spregb {
   public AlgorithmParameterSpec spr_u2031_;

   @Override
   public final void spr_u3181__u2046_/* $VF was: sprㆁ⁆ */(String s) {
   }

   public final void spr_u2122__u2020_/* $VF was: spr™† */(Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.spr_uFE3C__u2046_/* $VF was: spr︼⁆ */(key, null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidParameterException(
            sprxwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Lvqm8}qnp{j>v{}zk>yr\u007fqjwlvu>h\u007fj\u007fu{l{jm8xwl8wvwlwyrqdyjqqv>0}ypvql>z{8pmrt76")
         );
      }
   }

   public abstract int spr_u215F__u2046_/* $VF was: spr⅟⁆ */(int i);

   @Override
   public final void spr_u252C__u2046_/* $VF was: spr┬⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException {
      this.spr_u203C_ = 2;
      this.spr_u3004__u2020_/* $VF was: spr〄† */(key, algorithmparameterspec);
   }

   public abstract int spr_u2583__u2046_/* $VF was: spr▃⁆ */(int i);

   @Override
   public final byte[] spr_u252A_/* $VF was: spr┪ */() {
      return null;
   }

   @Override
   public abstract byte[] spr_u2543__u2013_/* $VF was: spr╃– */(byte[] abyte, int i, int j) throws BadPaddingException;

   @Override
   public final void spr_u251A__u2046_/* $VF was: spr┚⁆ */(String s) {
   }

   public abstract void spr_u3004__u2020_/* $VF was: spr〄† */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException;

   @Override
   public final AlgorithmParameterSpec spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }

   @Override
   public final int spr_u3004__u2046_/* $VF was: spr〄⁆ */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, BadPaddingException {
      if (abyte1.length < this.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(j)) {
         throw new ShortBufferException(sprndda.spr_u2156__u201C_/* $VF was: spr⅖“ */("mbVgWc\u0002uWqDrP7VxM7Q\u007fMeV9"));
      }

      byte[] abyte2;
      System.arraycopy(abyte2 = this.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, j), 0, abyte1, k, abyte2.length);
      return abyte2.length;
   }

   @Override
   public final int spr_u2586__u2046_/* $VF was: spr▆⁆ */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      if (abyte1.length < this.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(j)) {
         throw new ShortBufferException(sprxwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("qmjhkl"));
      }

      byte[] abyte2;
      System.arraycopy(abyte2 = this.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j), 0, abyte1, k, abyte2.length);
      return abyte2.length;
   }

   public abstract void spr_u2328__u2046_/* $VF was: spr⌨⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException;

   public final void spr_u222F__u2046_/* $VF was: spr∯⁆ */(Key key) throws InvalidKeyException {
      try {
         Object object = null;
         this.spr_uFE3C__u2046_/* $VF was: spr︼⁆ */(key, null, new SecureRandom());
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidParameterException(
            sprndda.spr_u2156__u201C_/* $VF was: spr⅖“ */("CJ~Q7A~R\u007fGe\u0002yGrFd\u0002vNpMeKcJz\u0002gCeCzGcGeQ7DxP7KyKcKvN~XvV~My\u0002?AvLyMc\u0002uG7LbN{\u000b9")
         );
      }
   }

   @Override
   public abstract byte[] spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j);

   @Override
   public final void spr_uFE3C__u2046_/* $VF was: spr︼⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      this.spr_u203C_ = 1;
      this.spr_u2328__u2046_/* $VF was: spr⌨⁆ */(key, algorithmparameterspec, securerandom);
   }

   public final void spr_u2555__u2046_/* $VF was: spr╕⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException {
      this.spr_uFE3C__u2046_/* $VF was: spr︼⁆ */(key, algorithmparameterspec, new SecureRandom());
   }

   public final void spr_u21C6__u2046_/* $VF was: spr⇆⁆ */(Key key) throws InvalidKeyException {
      try {
         this.spr_u252C__u2046_/* $VF was: spr┬⁆ */(key, null);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidParameterException(
            sprxwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Lvqm8}qnp{j>v{}zk>yr\u007fqjwlvu>h\u007fj\u007fu{l{jm8xwl8wvwlwyrqdyjqqv>0}ypvql>z{8pmrt76")
         );
      }
   }

   @Override
   public final int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return this.spr_u203C_ == 1 ? this.spr_u2583__u2046_/* $VF was: spr▃⁆ */(i) : this.spr_u215F__u2046_/* $VF was: spr⅟⁆ */(i);
   }

   @Override
   public final int spr_u257C_/* $VF was: spr╼ */() {
      return 0;
   }
}
