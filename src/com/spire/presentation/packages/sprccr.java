package com.spire.presentation.packages;

public enum sprccr {
   spr_u2018_(sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\bm\u0002"), (byte)-1),
   spr_u2020_("Normal", (byte)0),
   spr_u201D_(sprsva.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u000f\u0015\u000b\u00188/\u0013\u0005\u000b\u0019"), (byte)1);

   private byte spr_u2026_;
   private String spr_u203C_;

   public static sprccr spr_u2528__u2539_/* $VF was: spr┨┹ */(int i) {
      sprccr[] asprccr = values();

      int a;
      for (int k = a = 0; k < asprccr.length; k = ++a) {
         if (i == asprccr[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprccr[a];
         }
      }

      throw new sprdmia(sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\b#\u000fb\u0011fGw\u000fj\u0014#\u0014z\na\bo\bd\u001eW\u001es\u0002"));
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   static {
      sprccr[] asprccr = new sprccr[3];
      boolean flag = true;
      asprccr[0] = spr_u2018_;
      asprccr[1] = spr_u2020_;
      asprccr[2] = spr_u201D_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   private sprccr(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u2026_ = (byte)value;
   }
}
