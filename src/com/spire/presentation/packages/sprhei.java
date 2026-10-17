package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.security.auth.Destroyable;

public class sprhei implements AlgorithmParameterSpec, Destroyable {
   private volatile byte[] spr_u203C_;
   private volatile AlgorithmParameterSpec spr_u201D_;
   private final AtomicBoolean spr_u2031_ = new AtomicBoolean(false);

   public byte[] spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      byte[] abyte = this.spr_u203C_;
      this.spr_u253E__u222F_/* $VF was: spr┾∯ */();
      return abyte;
   }

   @Override
   public void destroy() {
      if (!this.spr_u2031_.getAndSet(true)) {
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u203C_);
         this.spr_u203C_ = null;
         this.spr_u201D_ = null;
      }
   }

   public sprhei(byte[] abyte, AlgorithmParameterSpec algorithmparameterspec) {
      this.spr_u203C_ = abyte;
      this.spr_u201D_ = algorithmparameterspec;
   }

   @Override
   public boolean isDestroyed() {
      return this.spr_u2031_.get();
   }

   public AlgorithmParameterSpec spr_u25A9__u233C_/* $VF was: spr▩⌼ */() {
      AlgorithmParameterSpec algorithmparameterspec = this.spr_u201D_;
      this.spr_u253E__u222F_/* $VF was: spr┾∯ */();
      return algorithmparameterspec;
   }

   private void spr_u253E__u222F_() {
      if (this.isDestroyed()) {
         throw new IllegalStateException(sprwlp.spr_u2156__u201C_("|\u0004j\u0017/\u001cn\u0007/\u0016j\u0011aTk\u0011|\u0000}\u001bv\u0011k"));
      }
   }
}
