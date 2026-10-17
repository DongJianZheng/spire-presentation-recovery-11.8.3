package com.spire.presentation.packages;

public enum sprfhz {
   spr_u2026_(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("P}}~ws|"), (byte)0),
   spr_u2020_(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Az}`f"), (byte)1),
   spr_u2018_(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("[|f"), (byte)2),
   spr_u00B6_(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("^}|u"), (byte)3),
   spr_u2031_(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("V}gp~w"), (byte)4),
   spr_u201D_(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Af`{|u"), (byte)5),
   spr_u201C_(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("VsfwMF{\u007fw"), (byte)6),
   spr_u2019_(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("PsawM$&MP{|s`k"), (byte)7);

   private byte spr_u00A9_;
   private String spr_u203C_;

   static {
      sprfhz[] asprfhz = new sprfhz[8];
      boolean flag = true;
      asprfhz[0] = spr_u2026_;
      asprfhz[1] = spr_u2020_;
      asprfhz[2] = spr_u2018_;
      asprfhz[3] = spr_u00B6_;
      asprfhz[4] = spr_u2031_;
      asprfhz[5] = spr_u201D_;
      asprfhz[6] = spr_u201C_;
      asprfhz[7] = spr_u2019_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u00A9_;
   }

   public static sprfhz spr_u258F__u2595_/* $VF was: spr▏▕ */(int i) {
      sprfhz[] asprfhz = values();

      int a;
      for (int k = a = 0; k < asprfhz.length; k = ++a) {
         if (i == asprfhz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprfhz[a];
         }
      }

      throw new sprdmia(sprbhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\"#%b;fmw%j>#>w?j#d\fo$d#n(m9"));
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   private sprfhz(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u00A9_ = (byte)value;
   }
}
