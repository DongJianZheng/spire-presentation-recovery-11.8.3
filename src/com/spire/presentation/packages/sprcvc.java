package com.spire.presentation.packages;

public class sprcvc {
   private final short spr_u203C_;
   private final int spr_u201D_;
   private final byte[] spr_u2031_;

   private sprcvc(int value, short tag, byte[] bytes) {
      this.spr_u201D_ = value;
      this.spr_u203C_ = tag;
      this.spr_u2031_ = bytes;
   }

   public sprcvc(int value, short tag, byte[] bytes, sprnyc ignored) {
      this(value, tag, bytes);
   }

   public short spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u224B__uFE3B_/* $VF was: spr≋︻ */() {
      return this.spr_u2031_;
   }

   public int spr_u252E__uFE3B_/* $VF was: spr┮︻ */() {
      return this.spr_u201D_;
   }
}
