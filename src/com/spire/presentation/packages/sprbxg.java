package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.MessageDigest;

public class sprbxg implements sprsm {
   public final java.security.MessageDigest spr_u2026_;
   public final int spr_u203C_;
   public final sproyg spr_u201D_;
   public final sprlyg spr_u2031_;

   public sprbxg(sprlyg sprlyg, int i, sproyg sproyg, MessageDigest messagedigest) {
      this.spr_u2031_ = sprlyg;
      this.spr_u203C_ = i;
      this.spr_u201D_ = sproyg;
      this.spr_u2026_ = messagedigest;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2026_.reset();
   }

   @Override
   public int spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u203C_;
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u201D_;
   }

   @Override
   public byte[] spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u201D_.spr_u2525_/* $VF was: spr┥ */();
   }
}
