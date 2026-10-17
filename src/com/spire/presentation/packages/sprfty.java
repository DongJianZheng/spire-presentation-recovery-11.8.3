package com.spire.presentation.packages;

public class sprfty extends sprppx {
   private long spr_u203C_;
   public static final int spr_u201D_ = 61448;
   private long spr_u2031_;

   public void spr_u3027__u258A_/* $VF was: spr〧▊ */(long i) {
      this.spr_u203C_ = i;
   }

   public int spr_u2122__u2589_/* $VF was: spr™▉ */() {
      return this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */();
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u250C__u00AE_/* $VF was: spr┌® */());
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u251D__u258A_/* $VF was: spr┝▊ */());
   }

   public long spr_u251D__u258A_/* $VF was: spr┝▊ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u222B__u258A_/* $VF was: spr∫▊ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u3027__u258A_/* $VF was: spr〧▊ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
   }

   public void spr_u222B__u258A_/* $VF was: spr∫▊ */(long i) {
      this.spr_u2031_ = i;
   }

   public long spr_u250C__u00AE_/* $VF was: spr┌® */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   public sprfty() {
      super(61448, (byte)0);
   }

   public void spr_u253A__u258A_/* $VF was: spr┺▊ */(int i) {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((i & 65535) <= 4094);
      if ((i & 65535) > 4079) {
         throw new IllegalArgumentException(sprsrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("z7@#IvA#_\"\f4Iv@3_%\f\"D7Bv\u001c.j\u0010ix!\\|7^7A3X3^vB7A3\u0016vZ7@#I"));
      }

      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)(i & 65535));
   }
}
