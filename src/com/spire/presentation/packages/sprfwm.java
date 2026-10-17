package com.spire.presentation.packages;

import java.io.IOException;

public class sprfwm extends sproug {
   private final sproug[] spr_u203C_;
   private static final int spr_u201D_ = 1000;
   private final int spr_u2031_;

   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2031__u2503_/* $VF was: spr‱┃ */((boolean)i, 36);
      sproen.spr_u2502__u222B_/* $VF was: spr│∫ */(128);
      sproen sproenx;
      if (null != this.spr_u203C_) {
         sproenx = sproen;
         sproen.spr_u2503__u2502_/* $VF was: spr┃│ */(this.spr_u203C_);
      } else {
         int j;
         int l = j = 0;

         while (l < super.spr_u2031_.length) {
            int k = Math.min(super.spr_u2031_.length - j, this.spr_u2031_);
            sprfvg.spr_u2327__u232E_/* $VF was: spr⌧⌮ */(sproen, true, super.spr_u2031_, j, k);
            l = j += k;
         }

         sproenx = sproen;
      }

      sproenx.spr_u2502__u222B_/* $VF was: spr│∫ */(0);
      sproen.spr_u2502__u222B_/* $VF was: spr│∫ */(0);
   }

   private sprfwm(byte[] abyte, sproug[] asproug, int i) {
      super(abyte);
      this.spr_u203C_ = asproug;
      this.spr_u2031_ = i;
   }

   public sprfwm(byte[] abyte, int i) {
      this(abyte, null, i);
   }

   public sprfwm(sproug[] asproug, int i) {
      this(spr_u322F__u20E0__u2501_/* $VF was: spr㈯⃠━ */(asproug), asproug, i);
   }

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) throws IOException {
      int j = i ? 4 : 3;
      int k;
      if (null != this.spr_u203C_) {
         for (int i1 = k = 0; i1 < this.spr_u203C_.length; i1 = k) {
            sproug sproug = this.spr_u203C_[k];
            k++;
            j += sproug.spr_u2578__u222E_/* $VF was: spr╸∮ */(true);
         }
      } else {
         k = super.spr_u2031_.length / this.spr_u2031_;
         j += k * sprfvg.spr_u2326__u232E_/* $VF was: spr⌦⌮ */(true, this.spr_u2031_);
         int l;
         if ((l = super.spr_u2031_.length - k * this.spr_u2031_) > 0) {
            j += sprfvg.spr_u2326__u232E_/* $VF was: spr⌦⌮ */(true, l);
         }
      }

      return j;
   }

   public sprfwm(sproug[] asproug) {
      this(asproug, 1000);
   }

   public sprfwm(byte[] abyte) {
      this(abyte, 1000);
   }

   public static byte[] spr_u322F__u20E0__u2501_/* $VF was: spr㈯⃠━ */(sproug[] asproug) {
      int i;
      switch (i = asproug.length) {
         case 0:

            return sproug.spr_u201D_;
         case 1:
            return asproug[0].spr_u2031_;
         default:
            int j = 0;

            int k;
            for (int k1 = k = 0; k1 < i; k1 = k) {
               byte[] abyte3 = asproug[k].spr_u2031_;
               k++;
               j += abyte3.length;
            }

            byte[] abyte2 = new byte[j];
            boolean flag = true;
            byte[] abyte1 = abyte2;
            int l = 0;
            int i1 = 0;

            for (int j1 = l; j1 < i; j1 = l) {
               byte[] abyte = asproug[l].spr_u2031_;
               System.arraycopy(asproug[l].spr_u2031_, 0, abyte1, i1, abyte.length);
               l++;
               i1 += abyte.length;
            }

            return abyte1;
      }
   }

   @Override
   public boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return true;
   }
}
