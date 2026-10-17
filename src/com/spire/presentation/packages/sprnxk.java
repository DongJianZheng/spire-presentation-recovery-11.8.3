package com.spire.presentation.packages;

public class sprnxk {
   private final sprjzk spr_u203C_;
   private final int spr_u201D_;
   private static final String spr_u2031_ = "HPKE-v1";

   public byte[] spr_u257E__u2447_/* $VF was: spr╾⑇ */(byte[] abyte, byte[] abyte1, String s, byte[] abyte2) {
      if (abyte == null) {
         byte[] abyte4 = new byte[this.spr_u201D_];
         boolean flag = true;
         abyte = abyte4;
      }

      byte[] abyte3 = sproze.spr_u2510__u2021_/* $VF was: spr┐‡ */("HPKE-v1".getBytes(), abyte1, s.getBytes(), abyte2);
      return this.spr_u203C_.spr_u2579__u2447_/* $VF was: spr╹⑇ */(abyte, abyte3);
   }

   public byte[] spr_u322B__u20E1__u2446_/* $VF was: spr㈫⃡⑆ */(byte[] abyte, byte[] abyte1, String s, byte[] abyte2, int i) {
      if (i > 65536) {
         throw new IllegalArgumentException(sprkpy.spr_u2156__u201C_/* $VF was: spr⅖“ */("``UyK|\u0005t@vBlM8FyKvJl\u0005z@8IyW\u007f@j\u0005lMyK8\u0017F\u0014."));
      }

      byte[] abyte3 = sproze.spr_u2510__u2021_/* $VF was: spr┐‡ */(sprpxe.spr_u215A__u222C_/* $VF was: spr⅚∬ */((short)i), "HPKE-v1".getBytes(), abyte1, s.getBytes());
      this.spr_u203C_.spr_u2590__u2013_/* $VF was: spr▐– */(sprivk.spr_u252C__uFE3C_/* $VF was: spr┬︼ */(abyte, sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte3, abyte2)));
      byte[] abyte5 = new byte[i];
      boolean flag = true;
      byte[] abyte4 = abyte5;
      this.spr_u203C_.spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(abyte4, 0, abyte4.length);
      return abyte4;
   }

   public int spr_u2122__u2446_/* $VF was: spr™⑆ */() {
      return this.spr_u201D_;
   }

   public sprnxk(short i) {
      sprpl sprpl;
      sprnxk sprnxk;
      switch (i) {
         case 1:
            sprpl = new sprohl();
            sprnxk = this;
            break;
         case 2:
            sprpl = new sprmdl();
            sprnxk = this;
            break;
         case 3:
            sprpl = new sprocl();
            sprnxk = this;
            break;
         default:
            throw new IllegalArgumentException(sprpwp.spr_u2156__u201C_/* $VF was: spr⅖“ */("&_9P#X+\u0011$U)\u0011&U"));
      }

      this.spr_u203C_ = new sprjzk(sprpl);
      this.spr_u201D_ = sprpl.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }
}
