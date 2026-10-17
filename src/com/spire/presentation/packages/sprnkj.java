package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;

public class sprnkj {
   public static spryye spr_u222B__u2046_/* $VF was: spr∫⁆ */(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof sprrnj) {
         return ((sprrnj)privatekey).spr_u2158__u233C_/* $VF was: spr⅘⌼ */();
      }

      if (privatekey instanceof sprcjj) {
         return ((sprcjj)privatekey).spr_u2158__u233C_/* $VF was: spr⅘⌼ */();
      }

      try {
         byte[] abyte;
         if ((abyte = privatekey.getEncoded()) == null) {
            throw new InvalidKeyException(
               sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "?\u000eq\u0004?\u0002>\u00058\u000f6A7\u000e#A\u0014\u0005\u0014\"~9\u0015)q\u0011#\b'\u0000%\u0004q\n4\u0018"
               )
            );
         } else {
            return sprtkk.spr_u222D__uFE34_/* $VF was: spr∭︴ */(abyte);
         }
      } catch (Exception exception) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprtwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("|9q6p,?1{=q,v>fxZ<Z\u001b0\u0000[\u0010?(m1i9k=?3z!%x"))
               .append(exception.getMessage())
               .toString()
         );
      }
   }

   public static spryye spr_u215A__u2046_/* $VF was: spr⅚⁆ */(PublicKey publickey) throws InvalidKeyException {
      if (publickey instanceof sprwpj) {
         return ((sprwpj)publickey).spr_u2158__u233C_/* $VF was: spr⅘⌼ */();
      }

      if (publickey instanceof sprxkj) {
         return ((sprxkj)publickey).spr_u2158__u233C_/* $VF was: spr⅘⌼ */();
      }

      try {
         byte[] abyte;
         if ((abyte = publickey.getEncoded()) == null) {
            throw new InvalidKeyException(
               sprcmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f>A4\u000f2\u000e5\b?\u0006q\u0007>\u0013q$5$\u0012N\t%\u0019A!\u00143\r8\u0002q\n4\u0018")
            );
         } else {
            return sprqgk.spr_u222D__uFE34_/* $VF was: spr∭︴ */(abyte);
         }
      } catch (Exception exception) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprtwn.spr_u2156__u201C_/* $VF was: spr⅖“ */(";~6q7kxv<z6k1y!?\u001d{\u001d\\wG\u001cWxo-}4v;?3z!%x"))
               .append(exception.getMessage())
               .toString()
         );
      }
   }
}
