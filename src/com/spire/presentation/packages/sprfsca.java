package com.spire.presentation.packages;

public enum sprfsca {
   spr_u2046_(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("j.K/N+K\"x\u001fN-N?B"), (byte)0),
   spr_u00B6_(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aC?x\bR9S)F8S"), (byte)1),
   spr_u2031_(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aC?x\u001fN-N?B"), (byte)2),
   spr_u203C_(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("n=x\u001eK(B"), (byte)3),
   spr_u2020_(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aE(H7R/B"), (byte)4),
   spr_u2019_(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("f)D\u0004s:I"), (byte)5),
   spr_u201C_(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018H(N5B\u0004f)D\u0004s:I"), (byte)6),
   spr_u00A9_(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018H(N5B"), (byte)7),
   spr_u00A7_(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("j:_2J.J\u0004q:K.B"), (byte)8),
   spr_uFEFF__u2014_(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("j2I2J.J\u0004q:K.B"), (byte)9),
   spr_u201D_(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016H?R7H"), (byte)10),
   spr_u2026_(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bN5x\u000fH"), (byte)11),
   spr_u2122_(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bN5B\u0004f)D\u0004s:I"), (byte)12),
   spr_u2018_(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bN5B"), (byte)13),
   spr_u2022_(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("t*R:U>x\tH4S"), (byte)14),
   spr_u203B_(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("s:I<B5S"), (byte)15),
   spr_u00AE_("Value", (byte)16);

   private byte spr_uFE3B_;
   private String spr_u2021_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2021_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_uFE3B_;
   }

   public static sprfsca spr_u2440__u2158_/* $VF was: spr⑀⅘ */(int i) {
      sprfsca[] asprfsca = values();

      int a;
      for (int k = a = 0; k < asprfsca.length; k = ++a) {
         if (i == asprfsca[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprfsca[a];
         }
      }

      throw new sprdmia(sprehga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015H{O:Q>\u0007/O2T{T/U2I<f7N<I6B5S"));
   }

   static {
      sprfsca[] asprfsca = new sprfsca[17];
      boolean flag = true;
      asprfsca[0] = spr_u2046_;
      asprfsca[1] = spr_u00B6_;
      asprfsca[2] = spr_u2031_;
      asprfsca[3] = spr_u203C_;
      asprfsca[4] = spr_u2020_;
      asprfsca[5] = spr_u2019_;
      asprfsca[6] = spr_u201C_;
      asprfsca[7] = spr_u00A9_;
      asprfsca[8] = spr_u00A7_;
      asprfsca[9] = spr_uFEFF__u2014_;
      asprfsca[10] = spr_u201D_;
      asprfsca[11] = spr_u2026_;
      asprfsca[12] = spr_u2122_;
      asprfsca[13] = spr_u2018_;
      asprfsca[14] = spr_u2022_;
      asprfsca[15] = spr_u203B_;
      asprfsca[16] = spr_u00AE_;
   }

   private sprfsca(String name, byte value) {
      this.spr_u2021_ = name;
      this.spr_uFE3B_ = (byte)value;
   }
}
