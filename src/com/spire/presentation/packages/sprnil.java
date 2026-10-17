package com.spire.presentation.packages;

public class sprnil extends spryhl implements sprud {
   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      return this.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */());
   }

   public sprnil() {
      this(128);
   }

   public sprnil(spriil spriil) {
      this(128, spriil);
   }

   public sprnil(sprnil sprnil) {
      super(sprnil);
   }

   public sprnil(int i, spriil spriil) {
      super(spr_u2520__u2449_/* $VF was: spr┠⑉ */(i), spriil);
   }

   public sprnil(int i) {
      super(spr_u2520__u2449_/* $VF was: spr┠⑉ */(i), spriil.spr_u2020_);
   }

   @Override
   public sprxq spr_u2013__u244A_/* $VF was: spr–⑊ */() {
      return sprhel.spr_u06E9__u244A_/* $VF was: spr۩⑊ */(this, this.spr_u201C_);
   }

   public int spr_u322D__u20DF__u244A_/* $VF was: spr㈭⃟⑊ */(byte[] abyte, int i, int j, byte k, int l) {
      if (l >= 0 && l <= 7) {
         int i1 = k & (1 << l) - 1 | 15 << l;
         int j1;
         if ((j1 = l + 4) >= 8) {
            j1 -= 8;
            this.spr_u2524__u2449_/* $VF was: spr┤⑉ */((byte)i1);
            i1 >>>= 8;
         }

         if (j1 > 0) {
            this.spr_u250C__u244A_/* $VF was: spr┌⑊ */(i1, j1);
         }

         this.spr_u2328__u06E9_/* $VF was: spr⌨۩ */(abyte, i, j * 8L);
         this.spr_u2504_/* $VF was: spr┄ */();
         return j;
      } else {
         throw new IllegalArgumentException(
            sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014CRAGZR_qZG@\u0014\u0013^F@G\u0013QV\u0013Z]\u0013G[V\u0013AR]TV\u0013h\u0003\u001f\u0004n")
         );
      }
   }

   @Override
   public int spr_u2503__u244A_/* $VF was: spr┃⑊ */(byte[] abyte, int i, byte j, int k) {
      return this.spr_u322D__u20DF__u244A_/* $VF was: spr㈭⃟⑊ */(abyte, i, this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */(), (byte)j, k);
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u2026_ / 4;
   }

   @Override
   public int spr_u2543__u2013_/* $VF was: spr╃– */(byte[] abyte, int i, int j) {
      int k = this.spr_u2511__u2013_/* $VF was: spr┑– */(abyte, i, j);
      this.spr_u2504_/* $VF was: spr┄ */();
      return k;
   }

   @Override
   public int spr_u2511__u2013_/* $VF was: spr┑– */(byte[] abyte, int i, int j) {
      if (!this.spr_u2031_) {
         this.spr_u250C__u244A_/* $VF was: spr┌⑊ */(15, 4);
      }

      this.spr_u2328__u06E9_/* $VF was: spr⌨۩ */(abyte, i, j * 8L);
      return j;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, sprznj.spr_u2156__u201C_/* $VF was: spr⅖“ */("^PLSH")).append(this.spr_u2026_).toString();
   }

   private static int spr_u2520__u2449_(int arg0) {
      switch (arg0) {
         case 128:
         case 256:

            return arg0;
         default:
            throw new IllegalArgumentException((new StringBuilder()).insert(0, sprdfp.spr_u2156__u201C_("\u0014QZG`GAV]TG[\u0014\u0013")).append(arg0).append(sprznj.spr_u2156__u201C_("8cwy8~m}hbjy}i8kw\u007f8^PLSH")).toString());
      }
   }
}
