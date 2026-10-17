package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.ShortBufferException;

public abstract class sprnsf extends sprxkf {
   public AlgorithmParameterSpec spr_u2031_;

   @Override
   public final void spr_u3181__u2046_/* $VF was: sprㆁ⁆ */(String s) {
   }

   @Override
   public abstract byte[] spr_u2543__u2013_/* $VF was: spr╃– */(byte[] abyte, int i, int j) throws BadPaddingException;

   @Override
   public final int spr_u257C_/* $VF was: spr╼ */() {
      return 0;
   }

   @Override
   public final void spr_uFE3C__u2046_/* $VF was: spr︼⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      this.spr_u201D_ = 1;
      this.spr_u2328__u2046_/* $VF was: spr⌨⁆ */(key, algorithmparameterspec, securerandom);
   }

   @Override
   public final int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return this.spr_u201D_ == 1 ? this.spr_u2583__u2046_/* $VF was: spr▃⁆ */(i) : this.spr_u215F__u2046_/* $VF was: spr⅟⁆ */(i);
   }

   @Override
   public abstract byte[] spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j);

   public abstract void spr_u3004__u2020_/* $VF was: spr〄† */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException;

   @Override
   public final void spr_u252C__u2046_/* $VF was: spr┬⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException {
      this.spr_u201D_ = 2;
      this.spr_u3004__u2020_/* $VF was: spr〄† */(key, algorithmparameterspec);
   }

   public abstract int spr_u2583__u2046_/* $VF was: spr▃⁆ */(int i);

   public abstract void spr_u2328__u2046_/* $VF was: spr⌨⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException;

   public final void spr_u222F__u2046_/* $VF was: spr∯⁆ */(Key key) throws InvalidKeyException {
      try {
         this.spr_uFE3C__u2046_/* $VF was: spr︼⁆ */(key, null, sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */());
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidParameterException(
            sprpnia.spr_u2156__u201C_/* $VF was: spr⅖“ */("^!c:**c9b,xid,o-yik%m&x ~!giz(x(g,~,x:*/e;* d ~ k%c3k=c&di\"*k'd&~ih,*'\u007f%f`$")
         );
      }
   }

   @Override
   public final void spr_u251A__u2046_/* $VF was: spr┚⁆ */(String s) {
   }

   public abstract int spr_u215F__u2046_/* $VF was: spr⅟⁆ */(int i);

   @Override
   public final int spr_u3004__u2046_/* $VF was: spr〄⁆ */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, BadPaddingException {
      if (abyte1.length < this.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(j)) {
         throw new ShortBufferException(sprqzfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00107+2*6\u007f *$9'-b+-0b,*00+l"));
      }

      byte[] abyte2;
      System.arraycopy(abyte2 = this.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, j), 0, abyte1, k, abyte2.length);
      return abyte2.length;
   }

   public final void spr_u2122__u2020_/* $VF was: spr™† */(Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.spr_uFE3C__u2046_/* $VF was: spr︼⁆ */(key, null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidParameterException(
            sprpnia.spr_u2156__u201C_/* $VF was: spr⅖“ */("^!c:**c9b,xid,o-yik%m&x ~!giz(x(g,~,x:*/e;* d ~ k%c3k=c&di\"*k'd&~ih,*'\u007f%f`$")
         );
      }
   }

   @Override
   public final byte[] spr_u252A_/* $VF was: spr┪ */() {
      return null;
   }

   public final void spr_u2555__u2046_/* $VF was: spr╕⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException {
      this.spr_uFE3C__u2046_/* $VF was: spr︼⁆ */(key, algorithmparameterspec, sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */());
   }

   @Override
   public final AlgorithmParameterSpec spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }

   @Override
   public final int spr_u2586__u2046_/* $VF was: spr▆⁆ */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException {
      if (abyte1.length < this.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(j)) {
         throw new ShortBufferException(sprqzfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("07+2*6"));
      }

      byte[] abyte2;
      System.arraycopy(abyte2 = this.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j), 0, abyte1, k, abyte2.length);
      return abyte2.length;
   }

   public final void spr_u21C6__u2046_/* $VF was: spr⇆⁆ */(Key key) throws InvalidKeyException {
      try {
         this.spr_u252C__u2046_/* $VF was: spr┬⁆ */(key, null);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidParameterException(
            sprpnia.spr_u2156__u201C_/* $VF was: spr⅖“ */("^!c:**c9b,xid,o-yik%m&x ~!giz(x(g,~,x:*/e;* d ~ k%c3k=c&di\"*k'd&~ih,*'\u007f%f`$")
         );
      }
   }
}
