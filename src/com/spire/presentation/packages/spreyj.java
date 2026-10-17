package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;

public class spreyj extends OutputStream {
   private Signature spr_u2031_;

   public spreyj(Signature signature) {
      this.spr_u2031_ = signature;
   }

   @Override
   public void write(int i) throws IOException {
      try {
         this.spr_u2031_.update((byte)i);
      } catch (SignatureException signatureexception) {
         throw sprvhf.spr_u25A4__u222C_/* $VF was: spr▤∬ */(signatureexception.getMessage(), signatureexception);
      }
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      try {
         this.spr_u2031_.update(abyte, i, j);
      } catch (SignatureException signatureexception) {
         throw sprvhf.spr_u25A4__u222C_/* $VF was: spr▤∬ */(signatureexception.getMessage(), signatureexception);
      }
   }

   @Override
   public void write(byte[] abyte) throws IOException {
      try {
         this.spr_u2031_.update(abyte);
      } catch (SignatureException signatureexception) {
         throw sprvhf.spr_u25A4__u222C_/* $VF was: spr▤∬ */(signatureexception.getMessage(), signatureexception);
      }
   }
}
