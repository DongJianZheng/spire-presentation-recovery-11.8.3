package com.spire.presentation.packages;

import java.security.SecureRandom;

public abstract class sprcrc implements sprsc {
   private sprtj spr_u00B6_;
   private SecureRandom spr_u201C_;
   private Object spr_u2018_;
   private sprpxc spr_u2020_ = null;
   private sprzc spr_u2026_;
   private static long spr_u203C_ = sprsva.spr_u21A0__u2021_/* $VF was: spr↠‡ */();
   private sprgbd spr_u201D_;
   private sprpxc spr_u2031_ = null;

   public void spr_u2536__u2023_/* $VF was: spr┶‣ */(sprpxc sprpxc) {
      this.spr_u2020_ = sprpxc;
   }

   public void spr_u2520__u2023_/* $VF was: spr┠‣ */(sprpxc sprpxc) {
      this.spr_u2031_ = sprpxc;
   }

   @Override
   public sprgbd spr_u21C7__uFEFF__u2014_/* $VF was: spr⇇﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2544__uFEFF__u2014_/* $VF was: spr╄﻿— */(Object object) {
      this.spr_u2018_ = object;
   }

   @Override
   public sprpxc spr_u252D_/* $VF was: spr┭ */() {
      return this.spr_u2031_;
   }

   public sprcrc(SecureRandom securerandom, sprgbd sprgbd) {
      this.spr_u2026_ = null;
      this.spr_u2018_ = null;
      securerandom.setSeed(spr_u2547__u2023_/* $VF was: spr╇‣ */());
      securerandom.setSeed(sprsva.spr_u21A0__u2021_/* $VF was: spr↠‡ */());
      this.spr_u00B6_ = new sprbwc(sprzsc.spr_u2506__u2023_/* $VF was: spr┆‣ */((short)4));
      this.spr_u00B6_.spr_u251B__uFEFF__u2014_/* $VF was: spr┛﻿— */(securerandom.generateSeed(32));
      this.spr_u201C_ = securerandom;
      this.spr_u201D_ = sprgbd;
   }

   @Override
   public sprzc spr_u252A__uFEFF__u2014_/* $VF was: spr┪﻿— */() {
      return this.spr_u2026_;
   }

   public void spr_u2021__u2023_/* $VF was: spr‡‣ */(sprzc sprzc) {
      this.spr_u2026_ = sprzc;
   }

   @Override
   public sprpxc spr_u2593_/* $VF was: spr▓ */() {
      return this.spr_u2020_;
   }

   @Override
   public byte[] spr_u258F_/* $VF was: spr▏ */(String s, byte[] abyte, int i) {
      if (abyte != null && !sprzsc.spr_u244A__u2023_/* $VF was: spr⑊‣ */(abyte.length)) {
         throw new IllegalArgumentException(sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n`BmYfUwruLoXf\n#@v^w\rkLuH#AfCdYk\roHp^#YkLm\r1s2\u001b#\u0005l_#Of\rmXoA*"));
      }

      sprgbd sprgbdx;
      sprgbd sprgbdx__local70_14 = sprgbdx = this.spr_u21C7__uFEFF__u2014_/* $VF was: spr⇇﻿— */();
      byte[] abyte1 = sprgbdx__local70_14.spr_u257A__uFE34_/* $VF was: spr╺︴ */();
      byte[] abyte2 = sprgbdx__local70_14.spr_u2544__uFE34_/* $VF was: spr╄︴ */();
      int j = abyte1.length + abyte2.length;
      if (abyte != null) {
         j += 2 + abyte.length;
      }

      byte[] abyte4 = new byte[j];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      int k = 0;
      System.arraycopy(abyte1, 0, abyte3, k, abyte1.length);
      k += abyte1.length;
      System.arraycopy(abyte2, 0, abyte3, k, abyte2.length);
      k += abyte2.length;
      if (abyte != null) {
         sprzsc.spr_u2545__u2023_/* $VF was: spr╅‣ */(abyte.length, abyte3, k);
         k += 2;
         System.arraycopy(abyte, 0, abyte3, k, abyte.length);
         k += abyte.length;
      }

      if (k != j) {
         throw new IllegalStateException(
            spruofa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "t\u0019c\u0004cKx\u00051\bp\u0007r\u001e}\ne\u0002~\u00051\u0004wKb\u000et\u000f1\r~\u00191\u000ei\u001b~\u0019e"
            )
         );
      } else {
         return sprzsc.spr_u2528__u2023_/* $VF was: spr┨‣ */(this, sprgbdx__local70_14.spr_u215E__uFE34_/* $VF was: spr⅞︴ */(), s, abyte3, i);
      }
   }

   @Override
   public SecureRandom spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */() {
      return this.spr_u201C_;
   }

   @Override
   public Object spr_u2547_/* $VF was: spr╇ */() {
      return this.spr_u2018_;
   }

   @Override
   public sprtj spr_u2580_/* $VF was: spr▀ */() {
      return this.spr_u00B6_;
   }

   private static synchronized long spr_u2547__u2023_() {
      long recoveredValue0 = com.spire.presentation.packages.sprcrc.spr_u203C_;
      long recoveredValue1 = (recoveredValue0 + 1L);
      com.spire.presentation.packages.sprcrc.spr_u203C_ = recoveredValue1;
      return (long)(recoveredValue1);
   }
}
