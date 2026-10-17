package com.spire.presentation;

import com.spire.presentation.packages.sprryr;

public enum ShapeElementFillSource {
   NO_FILL(sprryr.spr_u2156__u201C_/* $VF was: spr⅖“ */("SaBHtbq"), (byte)0),
   SHAPE(sprryr.spr_u2156__u201C_/* $VF was: spr⅖“ */("Nf|~x"), (byte)1),
   LIGHTEN(sprryr.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qgzfiks"), (byte)2),
   LIGHTEN_LESS(sprryr.spr_u2156__u201C_/* $VF was: spr⅖“ */("Btiuzx`BBx}n"), (byte)3),
   DARKEN(sprryr.spr_u2156__u201C_/* $VF was: spr⅖“ */("J||vks"), (byte)4),
   DARKEN_LESS(sprryr.spr_u2156__u201C_/* $VF was: spr⅖“ */("Yooex`BBx}n"), (byte)5),
   OWN_FILL(sprryr.spr_u2156__u201C_/* $VF was: spr⅖“ */("Aj`BHtbq"), (byte)6);

   private String spr_u201D_;
   private byte spr_u2031_;

   public String getName() {
      return this.spr_u201D_;
   }

   static {
      ShapeElementFillSource[] ashapeelementfillsource = new ShapeElementFillSource[7];
      boolean flag = true;
      ashapeelementfillsource[0] = NO_FILL;
      ashapeelementfillsource[1] = SHAPE;
      ashapeelementfillsource[2] = LIGHTEN;
      ashapeelementfillsource[3] = LIGHTEN_LESS;
      ashapeelementfillsource[4] = DARKEN;
      ashapeelementfillsource[5] = DARKEN_LESS;
      ashapeelementfillsource[6] = OWN_FILL;
   }

   public byte getValue() {
      return this.spr_u2031_;
   }

   private ShapeElementFillSource(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2031_ = (byte)value;
   }
}
