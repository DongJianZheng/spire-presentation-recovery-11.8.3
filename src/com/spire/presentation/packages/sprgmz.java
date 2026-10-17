package com.spire.presentation.packages;

public enum sprgmz {
   spr_uFEFF__u2014_("Title", (byte)0),
   spr_u2019_("Outline", (byte)1),
   spr_u2026_(sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f^>_5_0N"), (byte)2),
   spr_u201D_("Text", (byte)3),
   spr_u2020_(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("nJHHAQJ"), (byte)4),
   spr_u203C_(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("wKRL[]"), (byte)5),
   spr_uFE3B_(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("jPHJ]"), (byte)6),
   spr_u00B6_("Table", (byte)7),
   spr_u00A7_(sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013Y;H4J._"), (byte)8),
   spr_u2031_(sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fJ;N"), (byte)9),
   spr_u2022_("Notes", (byte)10),
   spr_u203B_(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("aYG\\FM]"), (byte)11),
   spr_u2018_(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("pLYM]["), (byte)12),
   spr_u2046_(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("~FW]]["), (byte)13),
   spr_u00A9_(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("mY]]vl@UL"), (byte)14),
   spr_u00AC_(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("yYN]vv\\UK]["), (byte)15),
   spr_u2021_(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("lUYLP"), (byte)16);

   private String spr_u00AE_;
   private byte spr_u201C_;

   public static sprgmz spr_u2042__u2593_/* $VF was: spr⁂▓ */(long i) {
      sprgmz[] asprgmz = values();

      int a;
      for (int k = a = 0; k < asprgmz.length; k = ++a) {
         if (i == asprgmz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprgmz[a];
         }
      }

      throw new sprdmia(sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012D|C=]9\u000b(C5X|X(Y5E;j0B;E1N2_"));
   }

   static {
      sprgmz[] asprgmz = new sprgmz[17];
      boolean flag = true;
      asprgmz[0] = spr_uFEFF__u2014_;
      asprgmz[1] = spr_u2019_;
      asprgmz[2] = spr_u2026_;
      asprgmz[3] = spr_u201D_;
      asprgmz[4] = spr_u2020_;
      asprgmz[5] = spr_u203C_;
      asprgmz[6] = spr_uFE3B_;
      asprgmz[7] = spr_u00B6_;
      asprgmz[8] = spr_u00A7_;
      asprgmz[9] = spr_u2031_;
      asprgmz[10] = spr_u2022_;
      asprgmz[11] = spr_u203B_;
      asprgmz[12] = spr_u2018_;
      asprgmz[13] = spr_u2046_;
      asprgmz[14] = spr_u00A9_;
      asprgmz[15] = spr_u00AC_;
      asprgmz[16] = spr_u2021_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u00AE_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201C_;
   }

   private sprgmz(String name, byte value) {
      this.spr_u00AE_ = name;
      this.spr_u201C_ = (byte)value;
   }
}
