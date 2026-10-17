package com.spire.presentation.packages;

import java.util.concurrent.atomic.AtomicBoolean;
import javax.security.auth.DestroyFailedException;

public class sprbtk implements sprki {
   private final byte[] spr_u203C_;
   private final byte[] spr_u201D_;
   private final AtomicBoolean spr_u2031_ = new AtomicBoolean(false);

   public void spr_u253E__u222F_/* $VF was: spr┾∯ */() {
      if (this.isDestroyed()) {
         throw new IllegalStateException(sprbad.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0011(\u0011|\u0018=\u0003|\u00129\u00152P8\u0015/\u0004.\u001f%\u00158"));
      }
   }

   @Override
   public byte[] spr_u2519__u2013_/* $VF was: spr┙– */() {
      byte[] abyte = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
      this.spr_u253E__u222F_/* $VF was: spr┾∯ */();
      return abyte;
   }

   public sprbtk(byte[] abyte, byte[] abyte1) {
      this.spr_u201D_ = abyte;
      this.spr_u203C_ = abyte1;
   }

   @Override
   public void destroy() throws DestroyFailedException {
      if (!this.spr_u2031_.getAndSet(true)) {
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u201D_);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u203C_);
      }
   }

   @Override
   public boolean isDestroyed() {
      return this.spr_u2031_.get();
   }

   @Override
   public byte[] spr_u2525__u2013_/* $VF was: spr┥– */() {
      byte[] abyte = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
      this.spr_u253E__u222F_/* $VF was: spr┾∯ */();
      return abyte;
   }
}
