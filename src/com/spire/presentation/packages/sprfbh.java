package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;

public class sprfbh extends sprwqg {
   public final sprxtg spr_u2031_;

   public sprfbh(sprxtg sprxtg, char[] achar, sprth sprth) {
      super(achar, sprth);
      this.spr_u2031_ = sprxtg;
   }

   @Override
   public byte[] spr_u2476__u2326_/* $VF was: spr⑶⌦ */(int i, byte[] abyte, byte[] abyte1, byte[] abyte2, byte[] abyte3, int j, int k) throws sprtqg {
      try {
         Cipher cipher = sprxtg.spr_u258B__u2326_/* $VF was: spr▋⌦ */(this.spr_u2031_)
            .spr_u2121_/* $VF was: spr℡ */(
               new StringBuilder()
                  .insert(0, sprmxg.spr_u250A__u232B_/* $VF was: spr┊⌫ */(i))
                  .append(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("B3.>B2\u0002,\f\u0018\t\u0015\u0003\u001b"))
                  .toString()
            );
         cipher.init(2, sprkrg.spr_u257E__u2326_/* $VF was: spr╾⌦ */(i, abyte), new sprnji(abyte1, 128, abyte2));
         return cipher.doFinal(abyte3, j, k);
      } catch (IllegalBlockSizeException illegalblocksizeexception) {
         throw new sprtqg(
            new StringBuilder().insert(0, sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */(")>,7'3,r\">/1+r3;:7zr")).append(illegalblocksizeexception.getMessage()).toString(),
            illegalblocksizeexception
         );
      } catch (BadPaddingException badpaddingexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\f\u0018M\f\f\u0018\t\u0015\u0003\u001bW\\"))
               .append(badpaddingexception.getMessage())
               .toString(),
            badpaddingexception
         );
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */(";.$!>)6`\"! !?%&% zr"))
               .append(invalidalgorithmparameterexception.getMessage())
               .toString(),
            invalidalgorithmparameterexception
         );
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u0003\n\f\u0010\u0004\u0018M\u0017\b\u0005W\\"))
               .append(invalidkeyexception.getMessage())
               .toString(),
            invalidkeyexception
         );
      }
   }
}
