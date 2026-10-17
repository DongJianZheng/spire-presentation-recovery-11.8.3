package com.spire.presentation.packages;

public enum sprplz {
   spr_u2026_(sproci.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\r\u007f=C\u0007i\u0016"), (byte)0),
   spr_u203C_("Top", (byte)1),
   spr_u00AE_(sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("7y\u0013I1\u007f\u0004~\u0017"), (byte)2),
   spr_u201C_("Left", (byte)3),
   spr_u201D_(sproci.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0007a\u0016j\u0010"), (byte)4),
   spr_u2031_("Right", (byte)5),
   spr_u00A9_(sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("!y\u0017b\f{<Z\u0006p\u0017"), (byte)6),
   spr_u00B6_("Bottom", (byte)7),
   spr_u2018_(sproci.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\r{\u0016`\u000fP0f\u0005g\u0016"), (byte)8);

   private String spr_u2022_;
   private byte spr_u2019_;

   static {
      sprplz[] asprplz = new sprplz[9];
      boolean flag = true;
      asprplz[0] = spr_u2026_;
      asprplz[1] = spr_u203C_;
      asprplz[2] = spr_u00AE_;
      asprplz[3] = spr_u201C_;
      asprplz[4] = spr_u201D_;
      asprplz[5] = spr_u2031_;
      asprplz[6] = spr_u00A9_;
      asprplz[7] = spr_u00B6_;
      asprplz[8] = spr_u2018_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2019_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2022_;
   }

   public static sprplz spr_u252B__u2594_/* $VF was: spr┫▔ */(int i) {
      sprplz[] asprplz = values();

      int a;
      for (int k = a = 0; k < asprplz.length; k = ++a) {
         if (i == asprplz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprplz[a];
         }
      }

      throw new sprdmia(sprmvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\f6\u000bw\u0015sCb\u000b\u007f\u00106\u0010b\u0011\u007f\rq\"z\nq\r{\u0006x\u0017"));
   }

   private sprplz(String name, byte value) {
      this.spr_u2022_ = name;
      this.spr_u2019_ = (byte)value;
   }
}
