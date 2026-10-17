package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;

public class sprgkk extends OutputStream {
   private Signature spr_u2031_;

   public sprgkk(Signature signature) {
      this.spr_u2031_ = signature;
   }

   @Override
   public void write(byte[] abyte) throws IOException {
      try {
         this.spr_u2031_.update(abyte);
      } catch (SignatureException signatureexception) {
         throw new spreng(
            new StringBuilder()
               .insert(0, spryxha.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y2_/L>U%RjU$\u001c)S$H/R>\u001c9U-R/Np\u001c"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   @Override
   public void write(int i) throws IOException {
      try {
         this.spr_u2031_.update((byte)i);
      } catch (SignatureException signatureexception) {
         throw new spreng(
            new StringBuilder()
               .insert(0, sprhmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("]g[zHkQpV?Qq\u0018|WqLzVk\u0018lQxVzJ%\u0018"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   public byte[] spr_u2046_/* $VF was: spr⁆ */() throws SignatureException {
      return this.spr_u2031_.sign();
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      try {
         this.spr_u2031_.update(abyte, i, j);
      } catch (SignatureException signatureexception) {
         throw new spreng(
            new StringBuilder()
               .insert(0, spryxha.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y2_/L>U%RjU$\u001c)S$H/R>\u001c9U-R/Np\u001c"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }
}
