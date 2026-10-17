package com.spire.presentation.packages;

public enum sprpnz {
   spr_u201C_(sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u001a&<\u001b"), (byte)0),
   spr_u2031_(sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u0004&<\u001b"), (byte)1),
   spr_u2018_(sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\n&:\u0015"), (byte)2),
   spr_u00A9_(sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\n&$\u000b"), (byte)3),
   spr_u2020_(sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u000b"), (byte)4),
   spr_u2019_(sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u0015"), (byte)5),
   spr_u00B6_(sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u001b"), (byte)6),
   spr_u201D_(sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0018\u000f\u001c"), (byte)7);

   private String spr_u2026_;
   private byte spr_u203C_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   static {
      sprpnz[] asprpnz = new sprpnz[8];
      boolean flag = true;
      asprpnz[0] = spr_u201C_;
      asprpnz[1] = spr_u2031_;
      asprpnz[2] = spr_u2018_;
      asprpnz[3] = spr_u00A9_;
      asprpnz[4] = spr_u2020_;
      asprpnz[5] = spr_u2019_;
      asprpnz[6] = spr_u00B6_;
      asprpnz[7] = spr_u201D_;
   }

   private sprpnz(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
