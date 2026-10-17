package com.spire.presentation.packages;

import java.io.IOException;

public class sprbtl {
   public static final int spr_u00A9_ = 0;
   public static final int spr_u2019_ = 2;
   private final String spr_u00B6_;
   public static final int spr_u201C_ = 3;
   private final byte[] spr_u2018_;
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = 0;
   private final sprtpl spr_u203C_;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 1;

   public static boolean spr_u2594__u2476_/* $VF was: spr▔⑶ */(byte[] abyte) {
      return (abyte[0] >= 0 || abyte[0] <= 3) && abyte[1] == 0 && abyte[2] == 0;
   }

   public sprbtl(String s, byte[] abyte, sprtpl sprtpl) {
      this.spr_u2018_ = abyte;
      this.spr_u00B6_ = s;
      this.spr_u203C_ = sprtpl;
   }

   public String spr_u2019__u2500_/* $VF was: spr’─ */() {
      return this.spr_u00B6_;
   }

   public sprbtl(String s, byte[] abyte) throws IOException {
      this(s, sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, 3), new sprtpl(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 3, abyte.length)));
   }

   public byte[] spr_u2528__u21C7_/* $VF was: spr┨⇇ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2018_);
   }

   public sprtpl spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u2500__u2500_/* $VF was: spr── */() throws IOException {
      byte[] abyte = this.spr_u203C_.spr_u2018_/* $VF was: spr‘ */();
      byte[] abyte2 = new byte[this.spr_u2018_.length + abyte.length];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(this.spr_u2018_, 0, abyte1, 0, this.spr_u2018_.length);
      System.arraycopy(abyte, 0, abyte1, this.spr_u2018_.length, abyte.length);
      return abyte1;
   }
}
