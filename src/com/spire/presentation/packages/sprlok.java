package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprlok implements sprvm {
   private final sprys spr_u2026_;
   private boolean spr_u203C_;
   private final sprmw spr_u201D_;
   private final sprgf spr_u2031_;

   public sprlok(sprjp sprjp, sprgf sprgf, sprys sprys) {
      this.spr_u201D_ = sprjp;
      this.spr_u2031_ = sprgf;
      this.spr_u2026_ = sprys;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      this.spr_u203C_ = (boolean)i;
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
            sprrsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0003+\u0004%\u0004+J\u001e\u000f=\u001f%\u0018)\u0019l:>\u0003:\u000b8\u000fl!)\u0013b")
         );
      }

      if (!i && spryye.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(sprwkh.spr_u2156__u201C_/* $VF was: spr⅖“ */("x=\\1H1M9Z1A6\u000e\nK)[1\\=]x~-L4G;\u000e\u0013K!\u0000"));
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public byte[] spr_u2511_/* $VF was: spr┑ */() {
      if (!this.spr_u203C_) {
         throw new IllegalStateException(
            sprrsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\b\u0019-.%\r)\u001989%\r\"\u000f>J\"\u00058J%\u0004%\u001e%\u000b \u0003?\u000f(J*\u0005>J?\u0003+\u0004-\u001e9\u0018)J+\u000f\"\u000f>\u000b8\u0003#\u0004b"
            )
         );
      }

      byte[] abyte1 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      BigInteger[] abiginteger = this.spr_u201D_.spr_u2476_/* $VF was: spr⑶ */(abyte);

      try {
         return this.spr_u2026_.spr_u2158__u2013_/* $VF was: spr⅘– */(this.spr_u252D__u2013_/* $VF was: spr┭– */(), abiginteger[0], abiginteger[1]);
      } catch (Exception exception) {
         throw new IllegalStateException(sprwkh.spr_u2156__u201C_/* $VF was: spr⅖“ */("-@9L4KxZ7\u000e=@;A<Kx]1I6O,[*K"));
      }
   }

   public sprlok(sprmw sprmw, sprgf sprgf) {
      this.spr_u201D_ = sprmw;
      this.spr_u2031_ = sprgf;
      this.spr_u2026_ = sprkmk.spr_u2031_;
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      if (this.spr_u203C_) {
         throw new IllegalStateException(
            sprrsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ".?\u000b\b\u0003+\u000f?\u001e\u001f\u0003+\u0004)\u0018l\u0004#\u001el\u0003\"\u00038\u0003-\u0006%\u0019)\u000el\f#\u0018l\u001c)\u0018%\f%\t-\u001e%\u0005\""
            )
         );
      }

      byte[] abyte2 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);

      try {
         BigInteger[] abiginteger = this.spr_u2026_.spr_u2517__u2013_/* $VF was: spr┗– */(this.spr_u252D__u2013_/* $VF was: spr┭– */(), abyte);
         return this.spr_u201D_.spr_u252E_/* $VF was: spr┮ */(abyte1, abiginteger[0], abiginteger[1]);
      } catch (Exception exception) {
         return false;
      }
   }

   public BigInteger spr_u252D__u2013_/* $VF was: spr┭– */() {
      return this.spr_u201D_ instanceof sprjp ? ((sprjp)this.spr_u201D_).spr_u252D__u2013_/* $VF was: spr┭– */() : null;
   }
}
