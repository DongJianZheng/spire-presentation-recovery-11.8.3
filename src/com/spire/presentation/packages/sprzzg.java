package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class sprzzg extends sprdah {
   private sprcyg spr_u2031_ = new sprcyg(new sprrul());

   public sprzzg(char[] achar, int i) {
      super(achar, new sprwrg(), i);
   }

   public sprzzg(char[] achar, sprsm sprsm, int i) {
      super(achar, sprsm, i);
   }

   public sprzzg(char[] achar) {
      this(achar, new sprwrg());
   }

   public sprzzg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprcyg(new sprxil(s));
      return this;
   }

   public sprzzg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprcyg(new sprkhi(provider));
      return this;
   }

   public sprzzg(char[] achar, sprsm sprsm) {
      super(achar, sprsm);
   }

   @Override
   public byte[] spr_u2508__u232B_/* $VF was: spr┈⌫ */(int i, byte[] abyte, byte[] abyte1) throws sprtqg {
      try {
         String s = sprmxg.spr_u250A__u232B_/* $VF was: spr┊⌫ */(i);
         Cipher cipher = this.spr_u2031_
            .spr_u2121_/* $VF was: spr℡ */(new StringBuilder().insert(0, s).append(sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("03Y20>p ~\u0014{\u0019q\u0017")).toString());
         SecretKeySpec secretkeyspec = new SecretKeySpec(abyte, sprmxg.spr_u250A__u232B_/* $VF was: spr┊⌫ */(i));
         byte[] abyte2 = new byte[cipher.getBlockSize()];
         boolean flag = true;
         cipher.init(1, secretkeyspec, new IvParameterSpec(abyte2));
         return cipher.doFinal(abyte1, 0, abyte1.length);
      } catch (IllegalBlockSizeException illegalblocksizeexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprmqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("/S*Z!^*\u001f$S)\\-\u001f5V<Z|\u001f"))
               .append(illegalblocksizeexception.getMessage())
               .toString(),
            illegalblocksizeexception
         );
      } catch (BadPaddingException badpaddingexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012~\u0014?\u0000~\u0014{\u0019q\u0017%P"))
               .append(badpaddingexception.getMessage())
               .toString(),
            badpaddingexception
         );
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprmqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fifV(I'S/[|\u001f"))
               .append(invalidalgorithmparameterexception.getMessage())
               .toString(),
            invalidalgorithmparameterexception
         );
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bz\t?\u0019q\u0006~\u001cv\u0014%P"))
               .append(invalidkeyexception.getMessage())
               .toString(),
            invalidkeyexception
         );
      }
   }

   @Override
   public sprdah spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      super.spr_u2159__u2042_/* $VF was: spr⅙⁂ */(securerandom);
      return this;
   }
}
