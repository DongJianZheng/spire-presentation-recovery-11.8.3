package com.spire.presentation.packages;

public enum sprcgr {
   spr_u00B6_(sprxmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\u007f|iJApjpcq"), (byte)0),
   spr_u201C_(sprxmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("^p\u007f|hf"), (byte)1),
   spr_u203C_("Category", (byte)2),
   spr_u2018_(sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("q;H:U\u000bh:~\u0007D&H1R"), (byte)3),
   spr_u201D_(sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("q;H:U\u000bh:~\u0017@ D3N&X"), (byte)4),
   spr_u2026_(sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015M8~\u0004N=O R"), (byte)5);

   private String spr_u2019_;
   private byte spr_u2031_;

   public static sprcgr spr_u2326__u253A_/* $VF was: spr⌦┺ */(long i) {
      sprcgr[] asprcgr = values();

      int a;
      for (int k = a = 0; k < asprcgr.length; k = ++a) {
         if (i == asprcgr[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprcgr[a];
         }
      }

      throw new sprdmia(sprxmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("Cz-}lch5y}df-ftxozazjlYl}p"));
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2019_;
   }

   static {
      sprcgr[] asprcgr = new sprcgr[6];
      boolean flag = true;
      asprcgr[0] = spr_u00B6_;
      asprcgr[1] = spr_u201C_;
      asprcgr[2] = spr_u203C_;
      asprcgr[3] = spr_u2018_;
      asprcgr[4] = spr_u201D_;
      asprcgr[5] = spr_u2026_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   private sprcgr(String name, byte value) {
      this.spr_u2019_ = name;
      this.spr_u2031_ = (byte)value;
   }
}
