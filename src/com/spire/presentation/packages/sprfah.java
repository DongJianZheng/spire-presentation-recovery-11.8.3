package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;

public class sprfah extends sprysg {
   public final sprdzg spr_u203C_;

   private byte[] spr_u201D_;
   private Cipher spr_u2031_;

   public sprfah(sprdzg sprdzg, int i, sprsm sprsm, int j, SecureRandom securerandom, char[] achar) {
      super(i, sprsm, j, securerandom, achar);
      this.spr_u203C_ = sprdzg;
   }

   @Override
   public byte[] spr_u2580__u2326_/* $VF was: spr▀⌦ */(byte[] abyte, byte[] abyte1, byte[] abyte2, int i, int j) throws sprtqg {
      try {
         this.spr_u2031_ = sprdzg.spr_u222C__u232B_/* $VF was: spr∬⌫ */(this.spr_u203C_)
            .spr_u2121_/* $VF was: spr℡ */(
               new StringBuilder()
                  .insert(0, sprmxg.spr_u250A__u232B_/* $VF was: spr┊⌫ */(this.spr_u2026_))
                  .append(sprtkfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("]G4F]J\u001dT\u0013`\u0016m\u001cc"))
                  .toString()
            );
         this.spr_u2031_.init(1, sprkrg.spr_u257E__u2326_/* $VF was: spr╾⌦ */(this.spr_u2026_, abyte), new IvParameterSpec(abyte1));
         this.spr_u201D_ = abyte1;
         return this.spr_u2031_.doFinal(abyte2, i, j);
      } catch (IllegalBlockSizeException illegalblocksizeexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprkiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("q#t*\u007f.toz#w,sok&b*\"o"))
               .append(illegalblocksizeexception.getMessage())
               .toString(),
            illegalblocksizeexception
         );
      } catch (BadPaddingException badpaddingexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprtkfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0013`Rt\u0013`\u0016m\u001ccH$"))
               .append(badpaddingexception.getMessage())
               .toString(),
            badpaddingexception
         );
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprtqg(
            new StringBuilder().insert(0, sprkiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("&v9y#q+8$}6\"o")).append(invalidkeyexception.getMessage()).toString(),
            invalidkeyexception
         );
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprtkfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bj\u0004e\u001em\u0016$\u001brH$"))
               .append(invalidalgorithmparameterexception.getMessage())
               .toString(),
            invalidalgorithmparameterexception
         );
      }
   }

   @Override
   public byte[] spr_u232E__u2326_(byte[] arg0, byte[] arg1, int arg2, int arg3) throws com.spire.presentation.packages.sprtqg {
      try {
         com.spire.presentation.packages.sprdzg recoveredValue0 = ((com.spire.presentation.packages.sprfah)(this)).spr_u203C_;
         com.spire.presentation.packages.sprcyg recoveredValue1 = com.spire.presentation.packages.sprdzg.spr_u222C__u232B_((com.spire.presentation.packages.sprdzg)(recoveredValue0));
         java.lang.StringBuilder recoveredValue3 = new java.lang.StringBuilder();
         int recoveredValue4 = ((com.spire.presentation.packages.sprysg)(this)).spr_u2026_;
         java.lang.String recoveredValue5 = com.spire.presentation.packages.sprmxg.spr_u250A__u232B_((int)(recoveredValue4));
         java.lang.StringBuilder recoveredValue6 = ((java.lang.StringBuilder)(recoveredValue3)).insert((int)(0), (java.lang.String)(recoveredValue5));
         java.lang.String recoveredValue7 = "7\f^\r7\u0001w\u001fy+|&v(";
         java.lang.String recoveredValue8 = com.spire.presentation.packages.sprkiaa.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
         java.lang.StringBuilder recoveredValue9 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue8));
         java.lang.String recoveredValue10 = ((java.lang.StringBuilder)(recoveredValue9)).toString();
         javax.crypto.Cipher recoveredValue11 = ((com.spire.presentation.packages.sprcyg)(recoveredValue1)).spr_u2121_((java.lang.String)(recoveredValue10));
         ((com.spire.presentation.packages.sprfah)(this)).spr_u2031_ = recoveredValue11;
         javax.crypto.Cipher recoveredValue12 = ((com.spire.presentation.packages.sprfah)(this)).spr_u2031_;
         int recoveredValue13 = ((com.spire.presentation.packages.sprysg)(this)).spr_u2026_;
         javax.crypto.SecretKey recoveredValue14 = com.spire.presentation.packages.sprkrg.spr_u257E__u2326_((int)(recoveredValue13), (byte[])(arg0));
         java.security.SecureRandom recoveredValue15 = ((com.spire.presentation.packages.sprysg)(this)).spr_u203C_;
         ((javax.crypto.Cipher)(recoveredValue12)).init((int)(1), (java.security.Key)(recoveredValue14), (java.security.SecureRandom)(recoveredValue15));
         javax.crypto.Cipher recoveredValue16 = ((com.spire.presentation.packages.sprfah)(this)).spr_u2031_;
         byte[] recoveredValue17 = ((javax.crypto.Cipher)(recoveredValue16)).getIV();
         ((com.spire.presentation.packages.sprfah)(this)).spr_u201D_ = recoveredValue17;
         javax.crypto.Cipher recoveredValue18 = ((com.spire.presentation.packages.sprfah)(this)).spr_u2031_;
         byte[] recoveredValue19 = ((javax.crypto.Cipher)(recoveredValue18)).doFinal((byte[])(arg1), (int)(arg2), (int)(arg3));
         return (byte[])(recoveredValue19);
      } catch (javax.crypto.IllegalBlockSizeException recoveredValue20) {
         com.spire.presentation.packages.sprtqg recoveredValue30 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprtkfa.spr_u2156__u201C_((java.lang.String)(("\u001bh\u001ea\u0015e\u001e$\u0010h\u001dg\u0019$\u0001m\baH$"))))))))).append((java.lang.String)((((javax.crypto.IllegalBlockSizeException)(recoveredValue20)).getMessage())))))).toString())), (java.lang.Exception)(recoveredValue20));
         throw recoveredValue30;
      } catch (javax.crypto.BadPaddingException recoveredValue31) {
         com.spire.presentation.packages.sprtqg recoveredValue41 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprkiaa.spr_u2156__u201C_((java.lang.String)(("-y+8?y+|&v(\"o"))))))))).append((java.lang.String)((((javax.crypto.BadPaddingException)(recoveredValue31)).getMessage())))))).toString())), (java.lang.Exception)(recoveredValue31));
         throw recoveredValue41;
      } catch (java.security.InvalidKeyException recoveredValue42) {
         com.spire.presentation.packages.sprtqg recoveredValue52 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprtkfa.spr_u2156__u201C_((java.lang.String)(("m\u001cr\u0013h\u001b`Ro\u0017}H$"))))))))).append((java.lang.String)((((java.security.InvalidKeyException)(recoveredValue42)).getMessage())))))).toString())), (java.lang.Exception)(recoveredValue42));
         throw recoveredValue52;
      }
   }

   @Override
   public byte[] spr_u2508__u2326_/* $VF was: spr┈⌦ */() {
      return this.spr_u201D_;
   }
}
