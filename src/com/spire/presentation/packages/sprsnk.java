package com.spire.presentation.packages;

public class sprsnk implements sprvm {
   private final sprgf spr_u203C_;
   private final sprwn spr_u201D_;
   private boolean spr_u2031_;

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
            sprciaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013H\u0007O\tO\u0007\u0001\u0012D\u0011T\tS\u0005R@Q\u0012H\u0016@\u0014D@J\u0005X")
         );
      }

      if (!i && spryye.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(
            sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b!\u001f-\u000b-\u000e%\u0019-\u0002*M6\b5\u0018-\u001f!\u001ed\u001d1\u000f(\u0004'M/\b=")
         );
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public byte[] spr_u2511_/* $VF was: spr┑ */() throws sprmml, sprddl {
      if (!this.spr_u2031_) {
         throw new IllegalStateException(
            sprciaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "f\u0005O\u0005S\tB3H\u0007O\u0005S@O\u000fU@H\u000eH\u0014H\u0001M\tR\u0005E@G\u000fS@R\tF\u000e@\u0014T\u0012D@F\u0005O\u0005S\u0001U\tN\u000e\u000f"
            )
         );
      }

      byte[] abyte1 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      return this.spr_u201D_.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length);
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      if (this.spr_u2031_) {
         throw new IllegalStateException(
            sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "*!\u0003!\u001f-\u000e\u0017\u0004#\u0003!\u001fd\u0003+\u0019d\u0004*\u00040\u0004%\u0001-\u001e!\td\u000b+\u001fd\u001b!\u001f-\u000b-\u000e%\u0019-\u0002*"
            )
         );
      }

      byte[] abyte5 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte1 = abyte5;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);

      try {
         byte[] abyte2;
         if ((abyte2 = this.spr_u201D_.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length)).length < abyte1.length) {
            byte[] abyte4 = new byte[abyte1.length];
            boolean flag = true;
            byte[] abyte3 = abyte4;
            System.arraycopy(abyte2, 0, abyte3, abyte3.length - abyte2.length, abyte2.length);
            abyte2 = abyte3;
         }

         return sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte2, abyte1);
      } catch (Exception exception) {
         return false;
      }
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public sprsnk(sprwn sprwn, sprgf sprgf) {
      this.spr_u201D_ = sprwn;
      this.spr_u203C_ = sprgf;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u203C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }
}
