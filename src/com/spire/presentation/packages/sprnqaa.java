package com.spire.presentation.packages;

import com.spire.presentation.drawing.GradientStopData;

public enum sprnqaa {
   spr_u203B_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("j"), (byte)0),
   spr_u201D_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0006c"), (byte)1),
   spr_u00AC_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0006i"), (byte)2),
   spr_u2013_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("t"), (byte)3),
   spr_u2023_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015j"), (byte)4),
   spr_u2031_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u0018c"), (byte)5),
   spr_u2019_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u0018i"), (byte)6),
   spr_u2022_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u0010`"), (byte)7),
   spr_u00A9_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011h"), (byte)8),
   spr_uFE3B_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011u"), (byte)9),
   spr_u2018_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011r"), (byte)10),
   spr_u201C_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015h"), (byte)11),
   spr_u2046_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017u"), (byte)12),
   spr_u2122_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u0007k"), (byte)13),
   spr_u2026_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016h"), (byte)14),
   spr_u00B6_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("d"), (byte)15),
   spr_u203C_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("u"), (byte)16),
   spr_u00A7_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003u"), (byte)17),
   spr_u2021_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bh"), (byte)18);

   private String spr_uFEFF__u2014_;
   private byte spr_u00AE_;

   static {
      sprnqaa[] asprnqaa = new sprnqaa[19];
      boolean flag = true;
      asprnqaa[0] = spr_u203B_;
      asprnqaa[1] = spr_u201D_;
      asprnqaa[2] = spr_u00AC_;
      asprnqaa[3] = spr_u2013_;
      asprnqaa[4] = spr_u2023_;
      asprnqaa[5] = spr_u2031_;
      asprnqaa[6] = spr_u2019_;
      asprnqaa[7] = spr_u2022_;
      asprnqaa[8] = spr_u00A9_;
      asprnqaa[9] = spr_uFE3B_;
      asprnqaa[10] = spr_u2018_;
      asprnqaa[11] = spr_u201C_;
      asprnqaa[12] = spr_u2046_;
      asprnqaa[13] = spr_u2122_;
      asprnqaa[14] = spr_u2026_;
      asprnqaa[15] = spr_u00B6_;
      asprnqaa[16] = spr_u203C_;
      asprnqaa[17] = spr_u00A7_;
      asprnqaa[18] = spr_u2021_;
   }

   public static sprnqaa spr_u2544__u25A5_/* $VF was: spr╄▥ */(long i) {
      sprnqaa[] asprnqaa = values();

      int a;
      for (int k = a = 0; k < asprnqaa.length; k = ++a) {
         if (i == asprnqaa[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprnqaa[a];
         }
      }

      throw new sprdmia(GradientStopData.spr_u2156__u201C_/* $VF was: spr⅖“ */("n2\u00005A+E}T5I.\u0000.T/I3G\u001cL4G3M8N)"));
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u00AE_;
   }

   private sprnqaa(String name, byte value) {
      this.spr_uFEFF__u2014_ = name;
      this.spr_u00AE_ = (byte)value;
   }
}
