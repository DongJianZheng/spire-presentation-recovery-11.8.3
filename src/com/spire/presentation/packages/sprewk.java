package com.spire.presentation.packages;

public abstract class sprewk {
   public boolean spr_u203C_;
   public spraxk spr_u201D_;
   public final sprmr spr_u2031_;

   public static byte[] spr_u251B__u244A_/* $VF was: spr┛⑊ */(short[] ashort) {
      byte[] abyte1 = new byte[ashort.length * 2];
      boolean flag = true;
      byte[] abyte = abyte1;

      int i;
      for (int j = i = 0; j != ashort.length; j = i) {
         sprpxe.spr_u2030__u222D_/* $VF was: spr‰∭ */(ashort[i], abyte, i++ * 2);
      }

      return abyte;
   }

   public static short[] spr_u322F__u20E0__u2449_/* $VF was: spr㈯⃠⑉ */(byte[] abyte) {
      if ((abyte.length & 1) != 0) {
         throw new IllegalArgumentException(
            sprpnja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "&\u00036\u0003b\u000f7\u00116B \u0007b\u0003,B'\u0014'\fb\f7\u000f \u00070B-\u0004b\u0000;\u0016'\u0011b\u0004-\u0010b\u0003b\u0015+\u0006'B0\u0003&\u000b:"
            )
         );
      }

      short[] ashort1 = new short[abyte.length / 2];
      short short1 = 1;
      short[] ashort = ashort1;

      int i;
      for (int j = i = 0; j != ashort.length; j = i) {
         int k = i;
         short1 = sprpxe.spr_u222E__u222D_/* $VF was: spr∮∭ */(abyte, i * 2);
         i++;
         ashort[k] = short1;
      }

      return ashort;
   }

   public abstract int spr_u2547__u2449_/* $VF was: spr╇⑉ */(byte[] abyte, int i, int j, byte[] abyte1, int k);

   public abstract void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean flag, sprbj sprbj);

   public abstract String spr_u2589_/* $VF was: spr▉ */();

   public int spr_u2530__u2449_/* $VF was: spr┰⑉ */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      if (this.spr_u201D_ == null) {
         throw new IllegalStateException(
            sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\"kRK\u001cI\u001b@\u0017\u000e\u001cA\u0006\u000e\u001b@\u001bZ\u001bO\u001eG\bK\u0016")
         );
      }

      if (j < 0) {
         throw new IllegalArgumentException(sprpnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\f2\u00176B.\u0007,\u00056\nb\u0001#\f,\r6B \u0007b\f'\u0005#\u0016+\u0014'"));
      }

      if (abyte != null && abyte1 != null) {
         if (abyte.length < i + j) {
            throw new sprddl(sprpnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b,\u00127\u0016b\u00007\u0004$\u00070B6\r-B1\n-\u00106"));
         } else if (abyte1.length < k + j) {
            throw new sprwjl(sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d[\u0006^\u0007ZRL\u0007H\u0014K\u0000\u000e\u0006A\u001d\u000e\u0001F\u001d\\\u0006"));
         } else {
            return this.spr_u203C_ ? this.spr_u252B__u244A_/* $VF was: spr┫⑊ */(abyte, i, j, abyte1, k) : this.spr_u2547__u2449_/* $VF was: spr╇⑉ */(abyte, i, j, abyte1, k);
         }
      } else {
         throw new NullPointerException(sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0007H\u0014K\u0000\u000e\u0004O\u001e[\u0017\u000e\u001b]R@\u0007B\u001e"));
      }
   }

   public sprewk(sprmr sprmr) {
      this.spr_u2031_ = sprmr;
   }

   public abstract int spr_u252B__u244A_/* $VF was: spr┫⑊ */(byte[] abyte, int i, int j, byte[] abyte1, int k);
}
