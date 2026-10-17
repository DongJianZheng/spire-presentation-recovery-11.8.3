package com.spire.presentation.packages;

public enum sprmhz {
   spr_u201D_(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0006s\u0003n\u0004|\u0017x"), (byte)0),
   spr_u2020_(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("7r\u0015i\u0015|\u000ei"), (byte)1);

   private byte spr_u203C_;
   private String spr_u2031_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   public static sprmhz spr_u233E__u2593_/* $VF was: spr⌾▓ */(int i) {
      sprmhz[] asprmhz = values();

      int a;
      for (int k = a = 0; k < asprmhz.length; k = ++a) {
         if (i == asprmhz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprmhz[a];
         }
      }

      throw new sprdmia(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */(")rGu\u0006k\u0002=\u0013u\u000enGn\u0013o\u000es\u0000\\\u000bt\u0000s\nx\ti"));
   }

   static {
      sprmhz[] asprmhz = new sprmhz[2];
      boolean flag = true;
      asprmhz[0] = spr_u201D_;
      asprmhz[1] = spr_u2020_;
   }

   private sprmhz(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
