package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;

public class sprjvc extends OutputStream {
   public final sproyc spr_u2031_;

   private Signature spr_u201D_;

   @Override
   public void write(byte[] abyte) throws IOException {
      try {
         this.spr_u201D_.update(abyte);
      } catch (SignatureException signatureexception) {
         throw new sprlab(
            new StringBuilder()
               .insert(0, sprsbj.spr_u2156__u201C_/* $VF was: spr⅖“ */("zP|Mo\\vGq\bvF?KpFkMq\\?[vOqMm\u0012?"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      try {
         this.spr_u201D_.update(abyte, i, j);
      } catch (SignatureException signatureexception) {
         throw new sprlab(
            new StringBuilder()
               .insert(
                  0,
                  sprcff.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "W\u000fQ\u0012B\u0003[\u0018\\W[\u0019\u0012\u0014]\u0019F\u0012\\\u0003\u0012\u0004[\u0010\\\u0012@M\u0012"
                  )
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
               .insert(0, sprsbj.spr_u2156__u201C_/* $VF was: spr⅖“ */("zP|Mo\\vGq\bvF?KpFkMq\\?[vOqMm\u0012?"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   public sprjvc(sproyc sproyc, Signature signature) {
      this.spr_u2031_ = sproyc;
      this.spr_u201D_ = signature;
   }

   public byte[] spr_u2046_/* $VF was: spr⁆ */() throws SignatureException {
      return this.spr_u201D_.sign();
   }
}
