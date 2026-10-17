package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;

public class sprdxa extends OutputStream {
   public final sprlfb spr_u201D_;

   private Signature spr_u2031_;

   public byte[] spr_u2046_/* $VF was: spr⁆ */() throws SignatureException {
      return this.spr_u2031_.sign();
   }

   public sprdxa(sprlfb sprlfb, Signature signature) {
      this.spr_u201D_ = sprlfb;
      this.spr_u2031_ = signature;
   }

   @Override
   public void write(byte[] abyte) throws IOException {
      try {
         this.spr_u2031_.update(abyte);
      } catch (SignatureException signatureexception) {
         throw new sprlab(
            new StringBuilder()
               .insert(0, sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fOyRjCsXt\u0017sY:TuYnRtC:DsPtRh\r:"))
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
         throw new sprlab(
            new StringBuilder()
               .insert(0, sprign.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\\*A9P K'\u0004 JiG&J=A'PiW C'A;\u001ei"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      try {
         this.spr_u2031_.update(abyte, i, j);
      } catch (SignatureException signatureexception) {
         throw new sprlab(
            new StringBuilder()
               .insert(0, sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fOyRjCsXt\u0017sY:TuYnRtC:DsPtRh\r:"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }
}
