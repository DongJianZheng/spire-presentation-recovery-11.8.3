package com.spire.presentation.packages;

public class sprhada implements sprff {
   private final int spr_u2020_;
   private final byte[] spr_u2026_;
   private final sprff spr_u203C_;
   private final byte[] spr_u201D_;
   private final byte[] spr_u2031_;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = this.spr_u203C_.spr_u2589_/* $VF was: spr▉ */();
      astring[1] = spryxaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("jn\f~");
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   public sprff spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u203C_;
   }

   public boolean spr_u2159__u215A_/* $VF was: spr⅙⅚ */() {
      return true;
   }

   public sprhada(sprff sprff) {
      this.spr_u203C_ = sprff;
      this.spr_u2020_ = sprff.spr_u257C_/* $VF was: spr╼ */();
      byte[] abyte2 = new byte[this.spr_u2020_];
      boolean flag2 = true;
      this.spr_u2031_ = abyte2;
      byte[] abyte1 = new byte[this.spr_u2020_];
      boolean flag1 = true;
      this.spr_u2026_ = abyte1;
      byte[] abyte = new byte[this.spr_u2020_];
      boolean flag = true;
      this.spr_u201D_ = abyte;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), 0, this.spr_u2026_.length);
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2026_, 0, this.spr_u201D_, 0);
      int k = 0;

      for (int l = k; l < this.spr_u201D_.length; l = k) {
         int i1 = j + k;
         byte b0 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201D_[k], 6) ^ spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i + k], 6), 9);
         k++;
         abyte1[i1] = b0;
      }

      k = this.spr_u2026_.length;

      do {
         k--;
      } while (k >= 0 && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(++this.spr_u2026_[k], 6) == 0);

      return this.spr_u2026_.length;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprt, sprnjd.class)) {
         sprnjd sprnjd;
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */((sprnjd = (sprnjd)sprt).spr_u252A_/* $VF was: spr┪ */()),
            0,
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_),
            0,
            this.spr_u2031_.length
         );
         this.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(true, sprnjd.spr_u25D1_/* $VF was: spr◑ */());
      } else {
         throw new sprquha(sprtbq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014V\u0004?*p#zgm\"n2v5z4?\u0017~5~*z3z5l\u0010v3w\u000eI"), "parameters");
      }
   }
}
