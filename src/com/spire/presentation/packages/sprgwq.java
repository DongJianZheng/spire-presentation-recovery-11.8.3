package com.spire.presentation.packages;

public enum sprgwq {
   spr_u2020_(sprksq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b>;4"), (byte)-1),
   spr_u201D_(sprksq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014=\"0,\""), (byte)0),
   spr_u203C_(sprksq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006=4;\u000e\u001b>!\u000e\u00142!8#4"), (byte)1),
   spr_u2026_(sprksq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f0'0#"), (byte)2);

   private byte spr_u201C_;
   private String spr_u2031_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201C_;
   }

   static {
      sprgwq[] asprgwq = new sprgwq[4];
      boolean flag = true;
      asprgwq[0] = spr_u2020_;
      asprgwq[1] = spr_u201D_;
      asprgwq[2] = spr_u203C_;
      asprgwq[3] = spr_u2026_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   public static sprgwq spr_u252F__u253A_/* $VF was: spr┯┺ */(long i) {
      sprgwq[] asprgwq = values();

      int a;
      for (int k = a = 0; k < asprgwq.length; k = ++a) {
         if (i == asprgwq[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprgwq[a];
         }
      }

      throw new sprdmia(sprclg.spr_u2156__u201C_/* $VF was: spr⅖“ */("8&V!\u0017?\u0013i\u0002!\u001f:V:\u0002;\u001f'\u0011\b\u001a \u0011'\u001b,\u0018="));
   }

   private sprgwq(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u201C_ = (byte)value;
   }
}
