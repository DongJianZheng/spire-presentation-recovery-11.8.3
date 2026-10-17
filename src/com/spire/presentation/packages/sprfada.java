package com.spire.presentation.packages;

public class sprfada implements sprff {
   private boolean spr_u2018_;
   private final int spr_u2020_;
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private final sprff spr_u2031_;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = this.spr_u2031_.spr_u2589_/* $VF was: spr▉ */();
      astring[1] = sprxvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012.{/");
      astring[2] = sprmija.spr_u2243_/* $VF was: spr≃ */(this.spr_u2020_ * 8);
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      return this.spr_u2018_ ? this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j) : this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), 0, this.spr_u203C_.length);
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprff spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2031_;
   }

   public sprfada(sprff sprff, int i) {
      this.spr_u2031_ = sprff;
      this.spr_u2020_ = i / 8;
      byte[] abyte2 = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag2 = true;
      this.spr_u203C_ = abyte2;
      byte[] abyte1 = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u201D_ = abyte1;
      byte[] abyte = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u2026_ = abyte;
   }

   public int spr_u2103__uFE3C_/* $VF was: spr℃︼ */(byte[] abyte, int i, byte[] abyte1, int j) {
      if (i + this.spr_u2020_ > abyte.length) {
         throw new sprjkd(sprmmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("@lYw]\"KwOdLp\tvFm\tqAm[v"));
      }

      if (j + this.spr_u2020_ > abyte1.length) {
         throw new sprjkd(sprxvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002H\u0019M\u0018IM_\u0018[\u000bX\u001f\u001d\u0019R\u0002\u001d\u001eU\u0002O\u0019"));
      }

      this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u2026_, 0);
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), this.spr_u2020_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), 0, this.spr_u201D_.length - this.spr_u2020_
      );
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), this.spr_u201D_.length - this.spr_u2020_, this.spr_u2020_
      );

      int k;
      for (int l = k = 0; l < this.spr_u2020_; l = k) {
         int i1 = j + k;
         byte b0 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2026_[k], 6) ^ spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i + k], 6), 9);
         k++;
         abyte1[i1] = b0;
      }

      return this.spr_u2020_;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u2018_ = (boolean)i;
      if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprt, sprnjd.class)) {
         sprnjd sprnjd;
         byte[] abyte = (sprnjd = (sprnjd)sprt).spr_u252A_/* $VF was: spr┪ */();
         int j = this.spr_u203C_.length - abyte.length;
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), j, abyte.length);
         sprvvja.spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), 0, j);
         sprt = sprnjd.spr_u25D1_/* $VF was: spr◑ */();
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(true, sprt);
   }

   public boolean spr_u2159__u215A_/* $VF was: spr⅙⅚ */() {
      return true;
   }

   public int spr_u2501__uFE3C_/* $VF was: spr━︼ */(byte[] abyte, int i, byte[] abyte1, int j) {
      if (i + this.spr_u2020_ > abyte.length) {
         throw new sprjkd(sprmmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("@lYw]\"KwOdLp\tvFm\tqAm[v"));
      }

      if (j + this.spr_u2020_ > abyte1.length) {
         throw new sprjkd(sprxvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002H\u0019M\u0018IM_\u0018[\u000bX\u001f\u001d\u0019R\u0002\u001d\u001eU\u0002O\u0019"));
      }

      this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u2026_, 0);
      int k = 0;

      for (int l = k; l < this.spr_u2020_; l = k) {
         int i1 = j + k;
         byte b0 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2026_[k], 6) ^ spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i + k], 6), 9);
         k++;
         abyte1[i1] = b0;
      }

      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), this.spr_u2020_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), 0, this.spr_u201D_.length - this.spr_u2020_
      );
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), j, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), this.spr_u201D_.length - this.spr_u2020_, this.spr_u2020_
      );
      return this.spr_u2020_;
   }
}
