package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;

public class sprnrg extends sprgwg {
   public final sprxtg spr_u2031_;

   @Override
   public byte[] spr_u2120__u2326_/* $VF was: spr℠⌦ */(int i, byte[] abyte, byte[] abyte1, byte[] abyte2, int j, int k) throws sprtqg {
      try {
         Cipher cipher = sprxtg.spr_u258B__u2326_/* $VF was: spr▋⌦ */(this.spr_u2031_)
            .spr_u2121_/* $VF was: spr℡ */(
               new StringBuilder()
                  .insert(0, sprmxg.spr_u250A__u232B_/* $VF was: spr┊⌫ */(i))
                  .append(sprlny.spr_u2156__u201C_/* $VF was: spr⅖“ */("o,\u0002,o!/?!\u000b$\u0006.\b"))
                  .toString()
            );
         cipher.init(2, sprkrg.spr_u257E__u2326_/* $VF was: spr╾⌦ */(i, abyte), new IvParameterSpec(abyte1));
         return cipher.doFinal(abyte2, j, k);
      } catch (IllegalBlockSizeException illegalblocksizeexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, spriad.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u00182\u00119\u00152T<\u00181\u00175T-\u001d$\u0011dT"))
               .append(illegalblocksizeexception.getMessage())
               .toString(),
            illegalblocksizeexception
         );
      } catch (BadPaddingException badpaddingexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprlny.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r!\u000b`\u001f!\u000b$\u0006.\bzO"))
               .append(badpaddingexception.getMessage())
               .toString(),
            badpaddingexception
         );
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, spriad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d0\u0002?\u00187\u0010~\u0004?\u0006?\u0019;\u0000;\u0006dT"))
               .append(invalidalgorithmparameterexception.getMessage())
               .toString(),
            invalidalgorithmparameterexception
         );
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprlny.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006.\u0019!\u0003)\u000b`\u0004%\u0016zO"))
               .append(invalidkeyexception.getMessage())
               .toString(),
            invalidkeyexception
         );
      }
   }

   public sprnrg(sprxtg sprxtg, char[] achar, sprth sprth) {
      super(achar, sprth);
      this.spr_u2031_ = sprxtg;
   }
}
