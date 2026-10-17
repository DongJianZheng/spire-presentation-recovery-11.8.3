package com.spire.presentation.packages;

public enum sprhmz {
   spr_u203C_(sprckz.spr_u2156__u201C_/* $VF was: spr⅖“ */("!U\u0018Y\u001e"), (byte)0),
   spr_u2031_(sprckz.spr_u2156__u201C_/* $VF was: spr⅖“ */(">S\u0019R\b"), (byte)1),
   spr_u201D_(sprckz.spr_u2156__u201C_/* $VF was: spr⅖“ */(".Y\u001aY\u0000"), (byte)2),
   spr_u2020_(sprckz.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u0005X\bP\t"), (byte)3),
   spr_u2019_(sprckz.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0003R\t"), (byte)4),
   spr_u00B6_(sprckz.spr_u2156__u201C_/* $VF was: spr⅖“ */("%R\u0004Y\u001eU\u0018"), (byte)5);

   private String spr_u2018_;
   private byte spr_u2026_;

   static {
      sprhmz[] asprhmz = new sprhmz[6];
      boolean flag = true;
      asprhmz[0] = spr_u203C_;
      asprhmz[1] = spr_u2031_;
      asprhmz[2] = spr_u201D_;
      asprhmz[3] = spr_u2020_;
      asprhmz[4] = spr_u2019_;
      asprhmz[5] = spr_u00B6_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2018_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   private sprhmz(String name, byte value) {
      this.spr_u2018_ = name;
      this.spr_u2026_ = (byte)value;
   }
}
