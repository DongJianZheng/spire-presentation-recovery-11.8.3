package com.spire.presentation.packages;

public enum sprwkz {
   spr_u2018_(sprhep.spr_u2156__u201C_/* $VF was: spr⅖“ */(":x\b~\u001d"), (byte)0),
   spr_u201D_(sprhep.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\fb\u001di\u001b"), (byte)1),
   spr_u2020_(sprhep.spr_u2156__u201C_/* $VF was: spr⅖“ */("#y\u001ax\u0000j\u0010"), (byte)2);

   private byte spr_u203C_;
   private String spr_u2031_;

   public static sprwkz spr_u2446__u2591_/* $VF was: spr⑆░ */(int i) {
      sprwkz[] asprwkz = values();

      int a;
      for (int k = a = 0; k < asprwkz.length; k = ++a) {
         if (i == asprwkz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprwkz[a];
         }
      }

      throw new sprdmia(sprhep.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0006,\u0001m\u001fiIx\u0001e\u001a,\u001ax\u001be\u0007k(`\u0000k\u0007a\fb\u001d"));
   }

   static {
      sprwkz[] asprwkz = new sprwkz[3];
      boolean flag = true;
      asprwkz[0] = spr_u2018_;
      asprwkz[1] = spr_u201D_;
      asprwkz[2] = spr_u2020_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   private sprwkz(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
