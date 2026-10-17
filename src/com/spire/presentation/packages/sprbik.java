package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;

public class sprbik extends OutputStream {
   private Signature spr_u2031_;

   @Override
   public void write(int i) throws IOException {
      try {
         this.spr_u2031_.update((byte)i);
      } catch (SignatureException signatureexception) {
         throw new spreng(
            new StringBuilder()
               .insert(0, sprusc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nu\fh\u001fy\u0006b\u0001-\u0006cOn\u0000c\u001bh\u0001yO~\u0006j\u0001h\u001d7O"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   public boolean spr_u2519_/* $VF was: spr┙ */(byte[] abyte) throws SignatureException {
      return this.spr_u2031_.verify(abyte);
   }

   public sprbik(Signature signature) {
      this.spr_u2031_ = signature;
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      try {
         this.spr_u2031_.update(abyte, i, j);
      } catch (SignatureException signatureexception) {
         throw new spreng(
            new StringBuilder()
               .insert(0, sprvqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012)\u00144\u0007%\u001e>\u0019q\u001e?W2\u0018?\u00034\u0019%W\"\u001e6\u00194\u0005kW"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   @Override
   public void write(byte[] abyte) throws IOException {
      try {
         this.spr_u2031_.update(abyte);
      } catch (SignatureException signatureexception) {
         throw new spreng(
            new StringBuilder()
               .insert(0, sprusc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nu\fh\u001fy\u0006b\u0001-\u0006cOn\u0000c\u001bh\u0001yO~\u0006j\u0001h\u001d7O"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }
}
