package com.spire.presentation.packages;

import java.io.IOException;

public class sprauc extends sprgsc {
   public sprbbd spr_u2020_;
   public sprzuc spr_u2026_;
   public sprsc spr_u203C_;
   public sprhgb spr_u201D_;
   public sprkc spr_u2031_;

   @Override
   public byte[] spr_u2539__uFEFF__u2014_/* $VF was: spr┹﻿— */(byte[] abyte) throws IOException {
      try {
         return sprzsc.spr_u2553__u2023_/* $VF was: spr╓‣ */(this.spr_u203C_)
            ? this.spr_u2031_.spr_u00A7__uFEFF__u2014_/* $VF was: spr§﻿— */(this.spr_u2026_, this.spr_u201D_, abyte)
            : this.spr_u2031_.spr_u2476__uFEFF__u2014_/* $VF was: spr⑶﻿— */(this.spr_u201D_, abyte);
      } catch (sprvmd sprvmd) {
         throw new spryad((short)80);
      }
   }

   @Override
   public sprzuc spr_u250A__uFEFF__u2014_/* $VF was: spr┊﻿— */() {
      return this.spr_u2026_;
   }

   public sprauc(sprsc sprsc, sprbbd sprbbd, sprhgb sprhgb) {
      this(sprsc, sprbbd, sprhgb, null);
   }

   @Override
   public sprbbd spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */() {
      return this.spr_u2020_;
   }

   public sprauc(sprsc sprsc, sprbbd sprbbd, sprhgb sprhgb, sprzuc sprzuc) {
      if (sprbbd == null) {
         throw new IllegalArgumentException(
            sprqbz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "R\u0003\u0010\u0012\u0001\t\u0013\t\u0016\u0001\u0001\u0005R@\u0016\u0001\u001b\u000e\u001a\u0014U\u0002\u0010@\u001b\u0015\u0019\f"
            )
         );
      }

      if (sprbbd.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         throw new IllegalArgumentException(
            sprsmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("T(\u00169\u0007\"\u0015\"\u0010*\u0007.Tk\u0010*\u001d%\u001c?S)\u0016k\u0016&\u0003?\n")
         );
      }

      if (sprhgb == null) {
         throw new IllegalArgumentException(
            sprqbz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "G\u0005\u0012\u001c\u0016\u0014\u0014\u0010+\u0010\u0019R@\u0016\u0001\u001b\u000e\u001a\u0014U\u0002\u0010@\u001b\u0015\u0019\f"
            )
         );
      }

      if (!sprhgb.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(
            sprsmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u00039\u001a=\u0012?\u0016\u0000\u00162Tk\u001e>\u0000?S)\u0016k\u00039\u001a=\u0012?\u0016")
         );
      }

      if (sprzsc.spr_u2553__u2023_/* $VF was: spr╓‣ */(sprsc) && sprzuc == null) {
         throw new IllegalArgumentException(
            sprqbz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "R\u0013\u001c\u0007\u001b\u0001\u0001\u0015\u0007\u00054\u000e\u0011(\u0014\u0013\u001d!\u0019\u0007\u001a\u0012\u001c\u0014\u001d\rR@\u0016\u0001\u001b\u000e\u001a\u0014U\u0002\u0010@\u001b\u0015\u0019\fU\u0006\u001a\u0012UH1I!,&@DNGK"
            )
         );
      }

      sprauc sprauc;
      if (sprhgb instanceof sprmtc) {
         sprauc = this;
         this.spr_u2031_ = new sprayc();
      } else if (sprhgb instanceof sprlnd) {
         sprauc = this;
         this.spr_u2031_ = new sprlxc();
      } else {
         if (!(sprhgb instanceof spreed)) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprsmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("T;\u0001\"\u0005*\u0007.8.\nlS?\n;\u0016k\u001d$\u0007k\u0000>\u0003;\u001c9\u0007.\u0017qS"))
                  .append(sprhgb.getClass().getName())
                  .toString()
            );
         }

         sprauc = this;
         this.spr_u2031_ = new sprixc();
      }

      sprauc.spr_u2031_.spr_u252F_/* $VF was: spr┯ */(sprsc);
      this.spr_u203C_ = sprsc;
      this.spr_u2020_ = sprbbd;
      this.spr_u201D_ = sprhgb;
      this.spr_u2026_ = sprzuc;
   }
}
