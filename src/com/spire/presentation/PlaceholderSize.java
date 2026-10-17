package com.spire.presentation;

import com.spire.presentation.packages.sprdlca;
import com.spire.presentation.packages.sprdmia;

public enum PlaceholderSize {
   FULL(sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("{kQr"), (byte)0),
   HALF(sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u007fQx"), (byte)1),
   QUARTER(sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("OH\u007fOjXl"), (byte)2),
   NONE(sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("sqS{"), (byte)3);

   private byte spr_u203C_;
   private String spr_u201D_;

   public String getName() {
      return this.spr_u201D_;
   }

   public static PlaceholderSize getPlaceholderSizeFromValue(long i) {
      PlaceholderSize[] aplaceholdersize = values();

      int a;
      for (int k = a = 0; k < aplaceholdersize.length; k = ++a) {
         if (i == aplaceholdersize[a].getValue()) {
            return aplaceholdersize[a];
         }
      }

      throw new sprdmia(sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("sq\u001dv\\hX>IvTm\u001dmDs_qQqZgigM{"));
   }

   public byte getValue() {
      return this.spr_u203C_;
   }

   static {
      PlaceholderSize[] aplaceholdersize = new PlaceholderSize[4];
      boolean flag = true;
      aplaceholdersize[0] = FULL;
      aplaceholdersize[1] = HALF;
      aplaceholdersize[2] = QUARTER;
      aplaceholdersize[3] = NONE;
   }

   private PlaceholderSize(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
