package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;

public class spribi implements AlgorithmParameterSpec {
   private final byte[] spr_u203C_;
   private final boolean spr_u201D_;
   private final sprpek spr_u2031_;

   public spribi(int i, byte[] abyte, boolean j) {
      this(new sprpek(i), abyte, (boolean)j);
   }

   public boolean spr_u258E__u233E_/* $VF was: spr▎⌾ */() {
      return this.spr_u201D_;
   }

   public sprpek spr_u2556__u233E_/* $VF was: spr╖⌾ */() {
      return this.spr_u2031_;
   }

   public byte[] spr_u252C__uFE34_/* $VF was: spr┬︴ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public spribi(sprpek sprpek, byte[] abyte, boolean i) {
      this.spr_u2031_ = sprpek;
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u201D_ = (boolean)i;
   }

   public int spr_u00A7__u2013_/* $VF was: spr§– */() {
      return this.spr_u2031_.spr_u00A7__u2013_/* $VF was: spr§– */();
   }

   public spribi(int i, byte[] abyte) {
      this(i, abyte, false);
   }
}
