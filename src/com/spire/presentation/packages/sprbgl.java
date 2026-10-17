package com.spire.presentation.packages;

import java.io.IOException;

public class sprbgl implements sprjs {
   private int spr_u2020_;
   private sprlem spr_u2026_;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private final sprgf spr_u2031_;

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprddl, IllegalArgumentException {
      if (abyte.length - j < i) {
         throw new sprwjl(sprnkb.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u001cp\u0019q\u001d$\u000bq\u000fb\fvIp\u0006kIw\u0004e\u0005h"));
      }

      long k = j;
      int l = this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      if (k > 8589934591L) {
         throw new IllegalArgumentException(sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("Rdiahe=}x\u007fzeu1i~r1qpovx"));
      }

      int i1 = (int)((k + l - 1L) / l);
      byte[] abyte3 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte3;
      int j1 = 1;

      int k1;
      for (int l1 = k1 = 0; l1 < i1; l1 = ++k1) {
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u203C_, 0, this.spr_u203C_.length);
         sprrvm sprrvmx = new sprrvm();
         sprrvm sprrvmx__local34_17 = new sprrvm();
         sprrvmx__local34_17.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2026_);
         sprrvmx__local34_17.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(sprpxe.spr_u2046__u2021_/* $VF was: spr⁆‡ */(j1)));
         sprrvmx__local34_17.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprcen(sprrvmx__local34_17));
         if (this.spr_u201D_ != null) {
            sprrvmx__local34_17.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 0, new sprfvg(this.spr_u201D_)));
         }

         sprrvmx__local34_17.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 2, new sprfvg(sprpxe.spr_u2046__u2021_/* $VF was: spr⁆‡ */(this.spr_u2020_))));

         try {
            byte[] abyte2 = new sprcen(sprrvmx__local34_17).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
            this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0, sprnkb.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u0007e\u000bh\f$\u001dkIa\u0007g\u0006`\f$\u0019e\u001be\u0004a\u001da\u001b$\u0000j\u000fkS$")
                  )
                  .append(ioexception.getMessage())
                  .toString()
            );
         }

         this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
         if (j > l) {
            System.arraycopy(abyte1, 0, abyte, i, l);
            i += l;
            j -= l;
         } else {
            System.arraycopy(abyte1, 0, abyte, i, j);
         }

         j1++;
      }

      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      return (int)k;
   }

   @Override
   public void spr_u2590__u2013_/* $VF was: spr▐– */(sprut sprut) {
      sprwhl sprwhlx;
      sprwhl sprwhlx__local77_14 = sprwhlx = (sprwhl)sprut;
      this.spr_u2026_ = sprwhlx__local77_14.spr_u250F_/* $VF was: spr┏ */();
      this.spr_u2020_ = sprwhlx__local77_14.spr_u251B__u2022_/* $VF was: spr┛• */();
      this.spr_u203C_ = sprwhlx__local77_14.spr_u253E__uFE3C_/* $VF was: spr┾︼ */();
      this.spr_u201D_ = sprwhlx__local77_14.spr_u25A1__u06E9_/* $VF was: spr□۩ */();
   }

   public sprbgl(sprgf sprgf) {
      this.spr_u2031_ = sprgf;
   }

   public sprgf spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u2031_;
   }
}
