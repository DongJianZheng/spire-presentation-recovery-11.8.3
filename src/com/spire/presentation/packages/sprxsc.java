package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;

public class sprxsc extends OutputStream {
   public final spruwc spr_u2031_;

   private Signature spr_u201D_;

   public sprxsc(spruwc spruwc, Signature signature) {
      this.spr_u2031_ = spruwc;
      this.spr_u201D_ = signature;
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      try {
         this.spr_u201D_.update(abyte, i, j);
      } catch (SignatureException signatureexception) {
         throw new sprlab(
            new StringBuilder()
               .insert(0, sprdxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bH\u000eU\u001dD\u0004_\u0003\u0010\u0004^MS\u0002^\u0019U\u0003DMC\u0004W\u0003U\u001f\nM"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   @Override
   public void write(byte[] abyte) throws IOException {
      try {
         this.spr_u201D_.update(abyte);
      } catch (SignatureException signatureexception) {
         throw new sprlab(
            new StringBuilder()
               .insert(
                  0,
                  sprsdn.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u000fL\u0012_\u0003F\u0018AWF\u0019\u000f\u0014@\u0019[\u0012A\u0003\u000f\u0004F\u0010A\u0012]M\u000f")
               )
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   @Override
   public void write(int i) throws IOException {
      try {
         this.spr_u201D_.update((byte)i);
      } catch (SignatureException signatureexception) {
         throw new sprlab(
            new StringBuilder()
               .insert(0, sprdxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bH\u000eU\u001dD\u0004_\u0003\u0010\u0004^MS\u0002^\u0019U\u0003DMC\u0004W\u0003U\u001f\nM"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   public boolean spr_u2519_/* $VF was: spr┙ */(byte[] abyte) throws SignatureException {
      return this.spr_u201D_.verify(abyte);
   }
}
