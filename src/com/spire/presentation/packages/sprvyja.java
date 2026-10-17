package com.spire.presentation.packages;

@sprrsa
public class sprvyja implements sprww, sproq {
   private spralq spr_u2031_;

   @Override
   public Object getSyncRoot() {
      return this.spr_u2031_.getSyncRoot();
   }

   @Override
   public boolean isSynchronized() {
      return this.spr_u2031_.isSynchronized();
   }

   @Override
   public sprtca iterator() {
      return new sprkfka(this.spr_u2031_, 2);
   }

   public sprvyja(spralq spralq) {
      this.spr_u2031_ = spralq;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      if (sprvvja == null) {
         throw new sprkyja("array", sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("37\u0000$\u000be\u0011$\u001c+\u001d1R'\u0017e\u001c0\u001e)"));
      }

      if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != 1) {
         throw new sprquha(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("AXbO.EgXiZk\u0016j_cS`EgY`Wb\u0016oD|WwE.W|S.E{F~Y|BkR.PaD.BfS.DkG{S}BkR.WmBgY`"));
      }

      if (i < 0) {
         throw new sprawja(
            sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00137\u0000$\u000b\f\u001c!\u0017="), sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("xaX#XkQoBg@k\u0016`CcTkD.DkG{_|Sj")
         );
      }

      if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - i < this.spr_u2031_.size()) {
         throw new sprquha(
            sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "6 \u00011\u001b+\u00131\u001b*\u001ce\u00137\u0000$\u000be\u001b6R+\u001d1R)\u001d+\u0015e\u0017+\u001d0\u0015-R1\u001de\u0011*\u0002<R$\u001e)R1\u001a R,\u0006 \u001f6R,\u001ce\u0006-\u0017e\u0011*\u001e)\u0017&\u0006,\u001d+\\e1-\u0017&\u0019e\u00137\u0000$\u000be\u001b+\u0016 \ne\u0013+\u0016e\u001e \u001c\"\u0006-"
            )
         );
      }

      this.spr_u2031_.spr_u2121__u252F_/* $VF was: spr℡┯ */(sprvvja, i);
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }
}
