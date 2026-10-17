package com.spire.presentation.packages;

public class sprmik implements sprbj {
   private int spr_u201D_;
   private byte[] spr_u2031_;

   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u2031_;
   }

   public int spr_u2021__uFE3B_/* $VF was: spr‡︻ */() {
      return this.spr_u201D_;
   }

   public sprmik(byte[] abyte, int i) {
      if (abyte.length > 255) {
         throw new IllegalArgumentException(sprbva.spr_u2156__u201C_/* $VF was: spr⅖“ */("Aa&\u0002xGj\u0002\u007fG}EgJ3ArL3@v\u0002}M3EaGrVvP3V{C}\u0002!\u0017&"));
      }

      byte[] abyte1 = new byte[abyte.length];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      this.spr_u201D_ = i;
      System.arraycopy(abyte, 0, this.spr_u2031_, 0, abyte.length);
   }
}
