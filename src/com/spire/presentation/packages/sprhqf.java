package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;

public abstract class sprhqf extends sprxkf {
   public int spr_u2020_;
   public int spr_u2026_;
   public AlgorithmParameterSpec spr_u201D_;
   public ByteArrayOutputStream spr_u2031_ = new ByteArrayOutputStream();

   @Override
   public final int spr_u2584__uFEFF__u2014_(int arg0) {
      java.io.ByteArrayOutputStream recoveredValue0 = ((com.spire.presentation.packages.sprhqf)(this)).spr_u2031_;
      int recoveredValue1 = ((java.io.ByteArrayOutputStream)(recoveredValue0)).size();
      int recoveredValue2 = (arg0 + recoveredValue1);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((com.spire.presentation.packages.sprhqf)(this)).spr_u257C_();
      int recoveredValue5 = recoveredValue4;
      if (recoveredValue3 <= recoveredValue5) {
         int recoveredValue6 = ((com.spire.presentation.packages.sprxkf)(this)).spr_u201D_;
         if (recoveredValue6 != 1) {
            int recoveredValue7 = ((com.spire.presentation.packages.sprhqf)(this)).spr_u2026_;
            return (int)(recoveredValue7);
         } else {
            int recoveredValue8 = ((com.spire.presentation.packages.sprhqf)(this)).spr_u2020_;
            return (int)(recoveredValue8);
         }
      } else {
         return (int)(0);
      }
   }

   public abstract byte[] spr_u250B_/* $VF was: spr┋ */(byte[] abyte) throws IllegalBlockSizeException, BadPaddingException;

   @Override
   public final int spr_u2586__u2046_/* $VF was: spr▆⁆ */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      this.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
      return 0;
   }

   public final void spr_u2555__u2046_/* $VF was: spr╕⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException {
      this.spr_uFE3C__u2046_/* $VF was: spr︼⁆ */(key, algorithmparameterspec, sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */());
   }

   @Override
   public final void spr_uFE3C__u2046_(java.security.Key arg0, java.security.spec.AlgorithmParameterSpec arg1, java.security.SecureRandom arg2) throws java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
      ((com.spire.presentation.packages.sprxkf)(this)).spr_u201D_ = 1;
      ((com.spire.presentation.packages.sprhqf)(this)).spr_u2328__u2046_((java.security.Key)(arg0), (java.security.spec.AlgorithmParameterSpec)(arg1), (java.security.SecureRandom)(arg2));
      return;
   }

   @Override
   public final byte[] spr_u2543__u2013_(byte[] arg0, int arg1, int arg2) throws javax.crypto.IllegalBlockSizeException, javax.crypto.BadPaddingException {
      ((com.spire.presentation.packages.sprhqf)(this)).spr_u222F__u2042_((int)(arg2));
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprhqf)(this)).spr_u2449_((byte[])(arg0), (int)(arg1), (int)(arg2));
      java.io.ByteArrayOutputStream recoveredValue1 = ((com.spire.presentation.packages.sprhqf)(this)).spr_u2031_;
      byte[] recoveredValue2 = ((java.io.ByteArrayOutputStream)(recoveredValue1)).toByteArray();
      byte[] recoveredValue3 = recoveredValue2;
      java.io.ByteArrayOutputStream recoveredValue4 = ((com.spire.presentation.packages.sprhqf)(this)).spr_u2031_;
      ((java.io.ByteArrayOutputStream)(recoveredValue4)).reset();
      int recoveredValue5 = ((com.spire.presentation.packages.sprxkf)(this)).spr_u201D_;
      switch (recoveredValue5) {
         case 1: {
         com.spire.presentation.packages.sprhqf recoveredValue6 = (com.spire.presentation.packages.sprhqf)(this);
         looprecoveredValue7: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprhqf recoveredValue8 = (com.spire.presentation.packages.sprhqf)(recoveredValue6);
               recoveredValue6 = recoveredValue8;
               continue looprecoveredValue7;
            } else {
               byte[] recoveredValue9 = ((com.spire.presentation.packages.sprhqf)(recoveredValue6)).spr_u250B_((byte[])(recoveredValue3));
               return (byte[])(recoveredValue9);
            }
         }
         }
         case 2: {
         byte[] recoveredValue10 = ((com.spire.presentation.packages.sprhqf)(this)).spr_u2509_((byte[])(recoveredValue3));
         return (byte[])(recoveredValue10);
         }
         default: {
         return (byte[])(null);
         }
      }
   }

   public abstract void spr_u2328__u2046_/* $VF was: spr⌨⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException;

   public void spr_u222F__u2042_(int arg0) throws javax.crypto.IllegalBlockSizeException {
      java.io.ByteArrayOutputStream recoveredValue0 = ((com.spire.presentation.packages.sprhqf)(this)).spr_u2031_;
      int recoveredValue1 = ((java.io.ByteArrayOutputStream)(recoveredValue0)).size();
      int recoveredValue2 = (arg0 + recoveredValue1);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((com.spire.presentation.packages.sprxkf)(this)).spr_u201D_;
      if (recoveredValue4 != 1) {
         int recoveredValue5 = ((com.spire.presentation.packages.sprxkf)(this)).spr_u201D_;
         if (recoveredValue5 != 2) {
            return;
         } else {
            int recoveredValue6 = ((com.spire.presentation.packages.sprhqf)(this)).spr_u2020_;
            if (!(recoveredValue3 == recoveredValue6)) {
               javax.crypto.IllegalBlockSizeException recoveredValue23 = new javax.crypto.IllegalBlockSizeException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spruqd.spr_u2156__u201C_((java.lang.String)(("%1\u00008\u000b<\u0000}\u000f4\u001c5\t/\u00188\u0014)L1\t3\u000b)\u0004}D8\u0014-\t>\u00188\b}"))))))))).append((int)((((com.spire.presentation.packages.sprhqf)(this)).spr_u2020_)))))).append((java.lang.String)((com.spire.presentation.packages.sprrzp.spr_u2156__u201C_((java.lang.String)(("\u0005V\\@@G\t\u0014RUV\u0014"))))))))).append((int)(recoveredValue3))))).append((java.lang.String)((com.spire.presentation.packages.spruqd.spr_u2156__u201C_((java.lang.String)(("L?\u0015)\t.Es"))))))))).toString())));
               throw recoveredValue23;
            }
            return;
         }
      } else {
         int recoveredValue24 = ((com.spire.presentation.packages.sprhqf)(this)).spr_u2026_;
         if (!(recoveredValue3 <= recoveredValue24)) {
            javax.crypto.IllegalBlockSizeException recoveredValue44 = new javax.crypto.IllegalBlockSizeException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spruqd.spr_u2156__u201C_((java.lang.String)(("\t\u00048L1\t3\u000b)\u0004}\u0003;L)\u00048L-\u0000<\u00053\u00188\u0014)Lu"))))))))).append((int)(recoveredValue3))))).append((java.lang.String)((com.spire.presentation.packages.sprrzp.spr_u2156__u201C_((java.lang.String)(("\u0005V\\@@G\f\u0014LG\u0005ZJ@\u0005GPDU[W@@P\u0005V\\\u0014"))))))))).append((java.lang.String)((com.spire.presentation.packages.spruqd.spr_u2156__u201C_((java.lang.String)((")\u00048L>\u0005-\u00048\u001e}D0\r%B}"))))))))).append((int)((((com.spire.presentation.packages.sprhqf)(this)).spr_u2026_)))))).append((java.lang.String)((com.spire.presentation.packages.sprrzp.spr_u2156__u201C_((java.lang.String)(("\u0005V\\@@G\f\u001a"))))))))).toString())));
            throw recoveredValue44;
         }
         return;
      }
   }

   public abstract void spr_u3004__u2020_/* $VF was: spr〄† */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException;

   public abstract byte[] spr_u2509_/* $VF was: spr┉ */(byte[] abyte) throws IllegalBlockSizeException, BadPaddingException;

   @Override
   public final int spr_u3004__u2046_/* $VF was: spr〄⁆ */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
      if (abyte1.length < this.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(j)) {
         throw new ShortBufferException(sprrzp.spr_u2156__u201C_/* $VF was: spr⅖“ */("jAQDP@\u0005VPRCQW\u0014Q[J\u0014V\\JFQ\u001a"));
      }

      byte[] abyte2;
      System.arraycopy(abyte2 = this.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, j), 0, abyte1, k, abyte2.length);
      return abyte2.length;
   }

   @Override
   public final void spr_u252C__u2046_(java.security.Key arg0, java.security.spec.AlgorithmParameterSpec arg1) throws java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
      ((com.spire.presentation.packages.sprxkf)(this)).spr_u201D_ = 2;
      ((com.spire.presentation.packages.sprhqf)(this)).spr_u3004__u2020_((java.security.Key)(arg0), (java.security.spec.AlgorithmParameterSpec)(arg1));
      return;
   }

   public final void spr_u21C6__u2046_/* $VF was: spr⇆⁆ */(Key key) throws InvalidKeyException {
      try {
         this.spr_u252C__u2046_/* $VF was: spr┬⁆ */(key, null);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidParameterException(
            spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\t\u00044\u001f}\u000f4\u001c5\t/L3\t8\b.L<\u0000:\u0003/\u0005)\u00040L-\r/\r0\t)\t/\u001f}\n2\u001e}\u00053\u0005)\u0005<\u00004\u0016<\u00184\u00033Lu\u000f<\u00023\u0003)L?\t}\u0002(\u00001Es"
            )
         );
      }
   }

   @Override
   public final AlgorithmParameterSpec spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u201D_;
   }

   @Override
   public final void spr_u3181__u2046_/* $VF was: sprㆁ⁆ */(String s) {
   }

   @Override
   public final int spr_u257C_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprxkf)(this)).spr_u201D_;
      if (recoveredValue0 != 1) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprhqf)(this)).spr_u2020_;
         return (int)(recoveredValue1);
      } else {
         int recoveredValue2 = ((com.spire.presentation.packages.sprhqf)(this)).spr_u2026_;
         return (int)(recoveredValue2);
      }
   }

   @Override
   public final byte[] spr_u252A_/* $VF was: spr┪ */() {
      return null;
   }

   @Override
   public final void spr_u251A__u2046_/* $VF was: spr┚⁆ */(String s) {
   }

   @Override
   public final byte[] spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (j != 0) {
         this.spr_u2031_.write(abyte, i, j);
      }

      byte[] abyte1 = new byte[0];
      boolean flag = true;
      return abyte1;
   }

   public final void spr_u222F__u2046_/* $VF was: spr∯⁆ */(Key key) throws InvalidKeyException {
      try {
         this.spr_uFE3C__u2046_/* $VF was: spr︼⁆ */(key, null, sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */());
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidParameterException(
            sprrzp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "`M]V\u0014F]U\\@F\u0005Z@QAG\u0005UISJFL@MY\u0005DDFDY@@@FV\u0014C[W\u0014LZL@LUI]_UQ]JZ\u0005\u001cFUKZJ@\u0005V@\u0014KAIX\f\u001a"
            )
         );
      }
   }

   public final void spr_u2122__u2020_/* $VF was: spr™† */(Key key, SecureRandom securerandom) throws InvalidKeyException {
      try {
         this.spr_uFE3C__u2046_/* $VF was: spr︼⁆ */(key, null, securerandom);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new InvalidParameterException(
            spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\t\u00044\u001f}\u000f4\u001c5\t/L3\t8\b.L<\u0000:\u0003/\u0005)\u00040L-\r/\r0\t)\t/\u001f}\n2\u001e}\u00053\u0005)\u0005<\u00004\u0016<\u00184\u00033Lu\u000f<\u00023\u0003)L?\t}\u0002(\u00001Es"
            )
         );
      }
   }
}
