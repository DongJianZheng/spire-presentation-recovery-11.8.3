package com.spire.presentation.packages;

public enum sprler {
   spr_u201D_(sprwmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("|j\\`"), (byte)-1),
   spr_u2026_(sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("kjT`Oj"), (byte)0),
   spr_u2018_(sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f}\\jCj"), (byte)1),
   spr_u2031_(sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("q`Uk"), (byte)2),
   spr_u203C_(sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("m}XaJfMfVa"), (byte)3);

   private String spr_u00B6_;
   private byte spr_u2020_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u00B6_;
   }

   static {
      sprler[] asprler = new sprler[5];
      boolean flag = true;
      asprler[0] = spr_u201D_;
      asprler[1] = spr_u2026_;
      asprler[2] = spr_u2018_;
      asprler[3] = spr_u2031_;
      asprler[4] = spr_u203C_;
   }

   public static sprler spr_u251D__u2539_/* $VF was: spr┝┹ */(long i) {
      sprler[] asprler = values();

      int a;
      for (int k = a = 0; k < asprler.length; k = ++a) {
         if (i == asprler[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprler[a];
         }
      }

      throw new sprdmia(sprwmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("|j\u0012mSsW%Fm[v\u0012vFw[kUD^lUk_`\\q"));
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   private sprler(String name, byte value) {
      this.spr_u00B6_ = name;
      this.spr_u2020_ = (byte)value;
   }
}
