package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.SecureRandom;

public class sprjtg implements sprce {
   private final byte[] spr_u2020_;
   private final boolean spr_u2026_;
   private final sprzu spr_u201D_;
   private final byte[] spr_u2031_;
   public final com.spire.presentation.packages.sprtah spr_u203C_;

   public sprjtg(sprtah sprtah, byte[] abyte) throws sprtqg {
      this.spr_u203C_ = sprtah;
      this.spr_u2026_ = abyte.length == sprycm.spr_u232D__u2476_/* $VF was: spr⌭⑶ */(sprtah.spr_u215B__u2326_/* $VF was: spr⅛⌦ */(sprtah));
      sprjtg sprjtg;
      if (this.spr_u2026_) {
         this.spr_u2031_ = abyte;
         byte[] abyte3 = new byte[sprsgm.spr_u2591__u2476_/* $VF was: spr░⑶ */((byte)sprtah.spr_u2522__u232B_/* $VF was: spr┢⌫ */(sprtah))];
         boolean flag = true;
         this.spr_u2020_ = abyte3;
         SecureRandom securerandom = sprtah.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
         sprjtg = this;
         securerandom.nextBytes(this.spr_u2020_);
      } else {
         byte[][] abyte1;
         byte[][] abyte2 = abyte1 = sprsgm.spr_u224B__u2500_/* $VF was: spr≋─ */(abyte, sprtah.spr_u215B__u2326_/* $VF was: spr⅛⌦ */(sprtah), sprtah.spr_u2522__u232B_/* $VF was: spr┢⌫ */(sprtah));
         sprjtg = this;
         this.spr_u2031_ = abyte1[0];
         this.spr_u2020_ = abyte2[1];
      }

      this.spr_u201D_ = sprlxg.spr_u2529__u2326_/* $VF was: spr┩⌦ */(sprtah.spr_u215B__u2326_/* $VF was: spr⅛⌦ */(sprtah), sprtah.spr_u2522__u232B_/* $VF was: spr┢⌫ */(sprtah));
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u201D_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public OutputStream spr_u2440_/* $VF was: spr⑀ */(OutputStream outputstream) {
      try {
         return new spruyg(
            this.spr_u2026_,
            outputstream,
            this.spr_u201D_,
            new sprtpk(this.spr_u2031_),
            this.spr_u2020_,
            sprtah.spr_u215B__u2326_/* $VF was: spr⅛⌦ */(this.spr_u203C_),
            sprtah.spr_u2522__u232B_/* $VF was: spr┢⌫ */(this.spr_u203C_),
            sprtah.spr_u3028__u2326_/* $VF was: spr〨⌦ */(this.spr_u203C_)
         );
      } catch (Exception exception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z)N%C\"\u000f3@g_5@$J4\\g\\3]\"N*\u0015g"))
               .append(exception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public int spr_u21AE__u00AC_/* $VF was: spr↮¬ */() {
      return sprtah.spr_u2522__u232B_/* $VF was: spr┢⌫ */(this.spr_u203C_);
   }

   @Override
   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2020_);
   }

   @Override
   public int spr_u233E__u00AC_/* $VF was: spr⌾¬ */() {
      return sprtah.spr_u3028__u2326_/* $VF was: spr〨⌦ */(this.spr_u203C_);
   }

   @Override
   public sprsm spr_u2153__uFEFF__u2014_/* $VF was: spr⅓﻿— */() {
      return null;
   }
}
