package com.spire.presentation.packages;

import java.io.IOException;

public class sprjmd implements sprib {
   private byte[] spr_u2020_;
   private sprtzd spr_u2026_;
   private int spr_u203C_;
   private byte[] spr_u201D_;
   private final sprlc spr_u2031_;

   public sprlc spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u2031_;
   }

   public sprjmd(sprlc sprlc) {
      this.spr_u2031_ = sprlc;
   }

   @Override
   public void spr_u222D__uFEFF__u2014_/* $VF was: spr∭﻿— */(sprel sprel) {
      sprrmd sprrmdx;
      sprrmd sprrmdx__local23_14 = sprrmdx = (sprrmd)sprel;
      this.spr_u2026_ = sprrmdx__local23_14.spr_u250F_/* $VF was: spr┏ */();
      this.spr_u203C_ = sprrmdx__local23_14.spr_u251B__u2022_/* $VF was: spr┛• */();
      this.spr_u2020_ = sprrmdx__local23_14.spr_u253E__uFE3C_/* $VF was: spr┾︼ */();
      this.spr_u201D_ = sprrmdx__local23_14.spr_u25A1__u06E9_/* $VF was: spr□۩ */();
   }

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprjkd, IllegalArgumentException {
      if (abyte.length - j < i) {
         throw new sprjkd(sprnzha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bp\u0000u\u0001qTg\u0001c\u0012`\u0006%\u0000j\u001b%\u0007h\u0015i\u0018"));
      }

      long k = j;
      int l = this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      if (k > 8589934591L) {
         throw new IllegalArgumentException(spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005.>+?/j7/5-/\"{>4%{&:8</"));
      }

      int i1 = (int)((k + l - 1L) / l);
      byte[] abyte3 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte3;
      int j1 = 1;

      int k1;
      for (int l1 = k1 = 0; l1 < i1; l1 = ++k1) {
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2020_, 0, this.spr_u2020_.length);
         sprlre sprlrex = new sprlre();
         sprlre sprlrex__local52_17 = new sprlre();
         sprlrex__local52_17.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2026_);
         sprlrex__local52_17.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(sprtsa.spr_u2046__u2021_/* $VF was: spr⁆‡ */(j1)));
         sprlrex__local52_17.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprpse(sprlrex__local52_17));
         if (this.spr_u201D_ != null) {
            sprlrex__local52_17.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 0, new sprlqe(this.spr_u201D_)));
         }

         sprlrex__local52_17.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 2, new sprlqe(sprtsa.spr_u2046__u2021_/* $VF was: spr⁆‡ */(this.spr_u203C_))));

         try {
            byte[] abyte2 = new sprpse(sprlrex__local52_17).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
            this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0, sprnzha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001k\u0015g\u0018`Tq\u001b%\u0011k\u0017j\u0010`Tu\u0015w\u0015h\u0011q\u0011wTl\u001ac\u001b?T")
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
}
