package com.spire.presentation.packages;

public enum sprqjz {
   spr_u2026_(sprmbka.spr_u2156__u201C_/* $VF was: spr⅖“ */("-s<N\u0006l\u0006}\u0017"), (byte)0),
   spr_u203C_(sprmbka.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0006l\u0006}\u0017"), (byte)1),
   spr_u2018_(sprmbka.spr_u2156__u201C_/* $VF was: spr⅖“ */("0h\u0011y\u0017\u007f\u000b"), (byte)2);

   private byte spr_u2020_;
   private String spr_u201D_;

   public static sprqjz spr_u2551__u2594_/* $VF was: spr║▔ */(int i) {
      sprqjz[] asprqjz = values();

      int a;
      for (int k = a = 0; k < asprqjz.length; k = ++a) {
         if (i == asprqjz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprqjz[a];
         }
      }

      throw new sprdmia(sprmbka.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\f<\u000b}\u0015yCh\u000bu\u0010<\u0010h\u0011u\r{\"p\n{\rq\u0006r\u0017"));
   }

   static {
      sprqjz[] asprqjz = new sprqjz[3];
      boolean flag = true;
      asprqjz[0] = spr_u2026_;
      asprqjz[1] = spr_u203C_;
      asprqjz[2] = spr_u2018_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   private sprqjz(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2020_ = (byte)value;
   }
}
