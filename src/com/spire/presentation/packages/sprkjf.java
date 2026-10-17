package com.spire.presentation.packages;

import java.util.concurrent.atomic.AtomicBoolean;
import javax.security.auth.DestroyFailedException;

public class sprkjf implements sprki {
   private final byte[] spr_u203C_;
   private final AtomicBoolean spr_u201D_ = new AtomicBoolean(false);
   private final byte[] spr_u2031_;

   @Override
   public byte[] spr_u2519__u2013_/* $VF was: spr┙– */() {
      byte[] abyte = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
      this.spr_u253E__u222F_/* $VF was: spr┾∯ */();
      return abyte;
   }

   public void spr_u253E__u222F_/* $VF was: spr┾∯ */() {
      if (this.isDestroyed()) {
         throw new IllegalStateException(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("$c4c`j!q``%g.\"$g3v2m9g$"));
      }
   }

   @Override
   public boolean isDestroyed() {
      return this.spr_u201D_.get();
   }

   @Override
   public byte[] spr_u2525__u2013_/* $VF was: spr┥– */() {
      byte[] abyte = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
      this.spr_u253E__u222F_/* $VF was: spr┾∯ */();
      return abyte;
   }

   @Override
   public void destroy() throws DestroyFailedException {
      if (!this.spr_u201D_.getAndSet(true)) {
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u203C_);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u2031_);
      }
   }

   public sprkjf(byte[] abyte, byte[] abyte1) {
      this.spr_u203C_ = abyte;
      this.spr_u2031_ = abyte1;
   }
}
