package com.spire.presentation.packages;

public class sprvhg implements sprvm {
   private final sprgf spr_u203C_;
   private final sprgm spr_u201D_;
   private boolean spr_u2031_;

   public sprvhg(sprgm sprgm, sprgf sprgf) {
      this.spr_u201D_ = sprgm;
      this.spr_u203C_ = sprgf;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u203C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011;27&&<<2\u001f0!&327\u0006;2<0 u<:&u;;;!;4><!06u4: u$0 <4<14&<=;"));
      }

      byte[] abyte2 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
      return this.spr_u201D_.spr_u2506_/* $VF was: spr┆ */(abyte1, abyte);
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      this.spr_u2031_ = (boolean)i;
      spryye spryye;
      boolean flag;
      if (sprbj instanceof sprbgk) {
         spryye = (spryye)((sprbgk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
         flag = (boolean)i;
      } else {
         spryye = (spryye)sprbj;
         flag = (boolean)i;
      }

      if (flag && !spryye.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(
            sprlvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0007&\u0000(\u0000&N\u0013\u000b0\u001b(\u001c$\u001da>3\u00077\u000f5\u000ba%$\u0017o")
         );
      }

      if (!i && spryye.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00037';3;63!;:<u\u00000# ;'7&r\u0005'7><1u\u00190+{"));
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public byte[] spr_u2511_/* $VF was: spr┑ */() {
      if (!this.spr_u2031_) {
         throw new IllegalStateException(
            sprlvd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "*(\t$\u001d5\u0007/\t\f\u000b2\u001d \t$=(\t/\u000b3N/\u00015N(\u0000(\u001a(\u000f-\u00072\u000b%N'\u00013N2\u0007&\u0000 \u001a4\u001c$N&\u000b/\u000b3\u000f5\u0007.\u0000o"
            )
         );
      }

      byte[] abyte1 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      return this.spr_u201D_.spr_u2476_/* $VF was: spr⑶ */(abyte);
   }
}
