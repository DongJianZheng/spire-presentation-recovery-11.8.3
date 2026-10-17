package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;

public class sprqxa extends OutputStream {
   public final sprncb spr_u201D_;

   private Signature spr_u2031_;

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      try {
         this.spr_u2031_.update(abyte, i, j);
      } catch (SignatureException signatureexception) {
         throw new sprlab(
            new StringBuilder()
               .insert(0, spragj.spr_u2156__u201C_/* $VF was: spr⅖“ */("A+G6T'M<JsM=\u00040K=P6J'\u0004 M4J6Vi\u0004"))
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
         throw new sprlab(
            new StringBuilder()
               .insert(0, sprmqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z>\\#O2V)QfV(\u001f%P(K#Q2\u001f5V!Q#M|\u001f"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   public boolean spr_u2519_/* $VF was: spr┙ */(byte[] abyte) throws SignatureException {
      return this.spr_u2031_.verify(abyte);
   }

   public sprqxa(sprncb sprncb, Signature signature) {
      this.spr_u201D_ = sprncb;
      this.spr_u2031_ = signature;
   }

   @Override
   public void write(int i) throws IOException {
      try {
         this.spr_u2031_.update((byte)i);
      } catch (SignatureException signatureexception) {
         throw new sprlab(
            new StringBuilder()
               .insert(0, spragj.spr_u2156__u201C_/* $VF was: spr⅖“ */("A+G6T'M<JsM=\u00040K=P6J'\u0004 M4J6Vi\u0004"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }
}
