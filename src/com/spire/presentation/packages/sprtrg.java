package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;

public class sprtrg extends sprgwg {
   public final sprqrg spr_u2031_;

   @Override
   public byte[] spr_u2120__u2326_/* $VF was: spr℠⌦ */(int i, byte[] abyte, byte[] abyte1, byte[] abyte2, int j, int k) throws sprtqg {
      try {
         Cipher cipher = sprqrg.spr_u2506__u2326_/* $VF was: spr┆⌦ */(this.spr_u2031_)
            .spr_u2121_/* $VF was: spr℡ */(
               new StringBuilder()
                  .insert(0, sprmxg.spr_u250A__u232B_/* $VF was: spr┊⌫ */(i))
                  .append(sprqxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\f\f\re\u0001%\u001f++.&$("))
                  .toString()
            );
         cipher.init(2, sprkrg.spr_u257E__u2326_/* $VF was: spr╾⌦ */(i, abyte), new IvParameterSpec(abyte1));
         return cipher.doFinal(abyte2, j, k);
      } catch (IllegalBlockSizeException illegalblocksizeexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprugk.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u0006(\u000f#\u000b(J&\u0006+\t/J7\u0003>\u000f~J"))
               .append(illegalblocksizeexception.getMessage())
               .toString(),
            illegalblocksizeexception
         );
      } catch (BadPaddingException badpaddingexception) {
         throw new sprtqg(
            new StringBuilder().insert(0, sprqxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("-++j?++.&$(po")).append(badpaddingexception.getMessage()).toString(),
            badpaddingexception
         );
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprugk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003*\u001c%\u0006-\u000ed\u001a%\u0018%\u0007!\u001e!\u0018~J"))
               .append(invalidalgorithmparameterexception.getMessage())
               .toString(),
            invalidalgorithmparameterexception
         );
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprtqg(
            new StringBuilder().insert(0, sprqxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("&$9+##+j$/6po")).append(invalidkeyexception.getMessage()).toString(),
            invalidkeyexception
         );
      }
   }

   public sprtrg(sprqrg sprqrg, char[] achar, sprth sprth) {
      super(achar, sprth);
      this.spr_u2031_ = sprqrg;
   }
}
