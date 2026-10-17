package com.spire.presentation.packages;

import java.io.IOException;

public class sprwwm extends sprgbf {
   private final sprgbf[] spr_u203C_;
   private final int spr_u201D_;
   private static final int spr_u2031_ = 1000;

   public sprwwm(sprgbf[] asprgbf) {
      this(asprgbf, 1000);
   }

   public static byte[] spr_u253A__u2502_/* $VF was: spr┺│ */(sprgbf[] asprgbf) {
      int i;
      switch (i = asprgbf.length) {
         case 0:

            byte[] abyte5 = new byte[1];
            boolean flag = true;
            abyte5[0] = 0;
            return abyte5;
         case 1:
            return asprgbf[0].spr_u201D_;
         default:
            int j = i - 1;
            int k = 0;

            int l;
            for (int j2 = l = 0; j2 < j; j2 = l) {
               byte[] abyte = asprgbf[l].spr_u201D_;
               if (asprgbf[l].spr_u201D_[0] != 0) {
                  throw new IllegalArgumentException(
                     sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0018>\u001b)W$\u001f5W<\u0016#\u0003p\u00195\u0004$\u00124W2\u001e$\u0004$\u00059\u00197W3\u0016>W8\u0016&\u0012p\u00071\u00134\u001e>\u0010"
                     )
                  );
               }

               int k2 = abyte.length;
               l++;
               k += k2 - 1;
            }

            byte[] abyte3 = asprgbf[j].spr_u201D_;
            byte b0 = asprgbf[j].spr_u201D_[0];
            int l1;
            byte[] abyte4 = new byte[l1 = k + abyte3.length];
            boolean flag1 = true;
            byte[] abyte1 = abyte4;
            abyte1[0] = b0;
            int i1 = 1;

            int j1;
            for (int i2 = j1 = 0; i2 < i; i2 = j1) {
               byte[] abyte2 = asprgbf[j1].spr_u201D_;
               int k1 = asprgbf[j1].spr_u201D_.length - 1;
               System.arraycopy(abyte2, 1, abyte1, i1, k1);
               j1++;
               i1 += k1;
            }

            return abyte1;
      }
   }

   public sprwwm(byte[] abyte, int i) {
      this(abyte, i, 1000);
   }

   public sprwwm(byte i, int j) {
      super((byte)i, j);
      this.spr_u203C_ = null;
      this.spr_u201D_ = 1000;
   }

   public sprwwm(sprgbf[] asprgbf, int i) {
      super(spr_u253A__u2502_/* $VF was: spr┺│ */(asprgbf), false);
      this.spr_u203C_ = asprgbf;
      this.spr_u201D_ = i;
   }

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) throws IOException {
      if (!this.spr_u25CD__u222D_/* $VF was: spr◍∭ */()) {
         return sprbfn.spr_u2326__u232E_/* $VF was: spr⌦⌮ */((boolean)i, super.spr_u201D_.length);
      }

      int j = i ? 4 : 3;
      int k;
      if (null != this.spr_u203C_) {
         for (int i1 = k = 0; i1 < this.spr_u203C_.length; i1 = k) {
            sprgbf sprgbf = this.spr_u203C_[k];
            k++;
            j += sprgbf.spr_u2578__u222E_/* $VF was: spr╸∮ */(true);
         }
      } else {
         if (super.spr_u201D_.length < 2) {
            return j;
         }

         k = (super.spr_u201D_.length - 2) / (this.spr_u201D_ - 1);
         j += k * sprbfn.spr_u2326__u232E_/* $VF was: spr⌦⌮ */(true, this.spr_u201D_);
         int l = super.spr_u201D_.length - k * (this.spr_u201D_ - 1);
         j += sprbfn.spr_u2326__u232E_/* $VF was: spr⌦⌮ */(true, l);
      }

      return j;
   }

   public sprwwm(byte[] abyte, boolean i) {
      super(abyte, (boolean)i);
      this.spr_u203C_ = null;
      this.spr_u201D_ = 1000;
   }

   public sprwwm(sprco sprco) throws IOException {
      this(sprco.spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"), 0);
   }

   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      if (!this.spr_u25CD__u222D_/* $VF was: spr◍∭ */()) {
         sprbfn.spr_u2327__u232E_/* $VF was: spr⌧⌮ */(sproen, (boolean)i, super.spr_u201D_, 0, super.spr_u201D_.length);
      } else {
         sproen.spr_u2031__u2503_/* $VF was: spr‱┃ */((boolean)i, 35);
         sproen.spr_u2502__u222B_/* $VF was: spr│∫ */(128);
         sproen sproenx;
         if (null != this.spr_u203C_) {
            sproenx = sproen;
            sproen.spr_u2503__u2502_/* $VF was: spr┃│ */(this.spr_u203C_);
         } else if (super.spr_u201D_.length < 2) {
            sproenx = sproen;
         } else {
            byte b0 = super.spr_u201D_[0];
            int j;
            int k = (j = super.spr_u201D_.length) - 1;
            int l = this.spr_u201D_ - 1;

            for (int i1 = k; i1 > l; i1 = k -= l) {
               sprbfn.spr_u2326__u2502_/* $VF was: spr⌦│ */(sproen, true, (byte)0, super.spr_u201D_, j - k, l);
            }

            sproenx = sproen;
            sprbfn.spr_u2326__u2502_/* $VF was: spr⌦│ */(sproen, true, b0, super.spr_u201D_, j - k, k);
         }

         sproenx.spr_u2502__u222B_/* $VF was: spr│∫ */(0);
         sproen.spr_u2502__u222B_/* $VF was: spr│∫ */(0);
      }
   }

   @Override
   public boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return null != this.spr_u203C_ || super.spr_u201D_.length > this.spr_u201D_;
   }

   public sprwwm(byte[] abyte, int i, int j) {
      super(abyte, i);
      this.spr_u203C_ = null;
      this.spr_u201D_ = j;
   }

   public sprwwm(byte[] abyte) {
      this(abyte, 0);
   }
}
