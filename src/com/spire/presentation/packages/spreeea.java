package com.spire.presentation.packages;


import com.spire.presentation.packages.sprehea;
import com.spire.presentation.packages.sprvkja;
import com.spire.presentation.packages.sprzfea;
@Deprecated
public class spreeea extends sprzfea {
   private static final int spr_u2019_ = 127;
   private static final byte spr_u2020_ = 1;
   private final double spr_u2026_;
   private final double spr_u203C_ = 0.212655;
   private static final byte spr_u201D_ = 0;
   private final double spr_u2031_ = 0.715158;

   @Override
   public void spr_u21AE__u2121_(byte[] arg0) {
      java.awt.image.WritableRaster recoveredValue0 = ((com.spire.presentation.packages.spreeea)(this)).spr_u2327__u2120_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u2026_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u2018_;
      int[] recoveredValue5 = (int[])(null);
      int[] recoveredValue6 = ((java.awt.image.WritableRaster)(recoveredValue0)).getSamples((int)(recoveredValue1), (int)(recoveredValue2), (int)(recoveredValue3), (int)(recoveredValue4), (int)(0), (int[])(recoveredValue5));
      int[] recoveredValue7 = recoveredValue6;
      this.spr_u2517__u2121_((int[])(recoveredValue7), (byte[])(arg0), (boolean)(((0 & 1) != 0)));
      return;
   }

   public spreeea(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
      this.spr_u2026_ = 0.072187;
   }

   @Override
   public void spr_u257B__u2121_/* $VF was: spr╻℡ */(int[] aint, byte[] abyte) {
      this.spr_u2517__u2121_/* $VF was: spr┗℡ */(aint, abyte, true);
   }

   private /* synthetic */ void spr_u2517__u2121_(int[] arg0, byte[] arg1, boolean arg2) {
        int n;
        int n2 = 0;
        int n3 = 7;
        int n4 = n = 0;
        while (n4 < arg0.length) {
            int n5 = arg2 ? this.spr_u257D__u222B_(arg0[n]) : arg0[n];
            int n6 = n2++;
            byte by = (byte)(arg1[n6] | n5 << n3);
            --n3;
            arg1[n6] = by;
            if ((n + 1) % this.spr_u2026_ == 0) {
                n3 = 7;
                n2 += this.spr_u201C_ + 1;
            } else if (n3 == -1) {
                n3 = 7;
            }
            n4 = ++n;
        }
    }

   private int spr_u257D__u222B_(int arg0) {
      float recoveredValue0 = this.spr_u2022__u2120_((int)(arg0));
      int recoveredValue1 = (recoveredValue0 > 127.0F ? 1 : recoveredValue0 == 127.0F ? 0 : -1);
      if (recoveredValue1 <= 0) {
         return (int)(0);
      } else {
         return (int)(1);
      }
   }

   private float spr_u2022__u2120_(int arg0) {
      int recoveredValue0 = (arg0 >> 16);
      int recoveredValue1 = (recoveredValue0 & 255);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (arg0 >> 8);
      int recoveredValue4 = (recoveredValue3 & 255);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (arg0 & 255);
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (recoveredValue2 + recoveredValue5);
      int recoveredValue9 = (recoveredValue8 + recoveredValue7);
      float recoveredValue10 = (float)(recoveredValue9);
      float recoveredValue11 = (recoveredValue10 / 3.0F);
      return (float)(recoveredValue11);
   }
}
