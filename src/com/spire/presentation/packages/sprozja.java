package com.spire.presentation.packages;

@sprrsa
public class sprozja implements sprww, sproq {
   private spralq spr_u2031_;

   public sprozja(spralq spralq) {
      this.spr_u2031_ = spralq;
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      if (sprvvja == null) {
         throw new sprkyja("array", sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t!:21s+2&=''h1-s&&$?"));
      }

      if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != 1) {
         throw new sprquha(sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001241#})44:68z930?3)453;1z<(/;$)};/?})(*-5/.8>}<2(}.5?}(8+(?..8>};>.453"));
      }

      if (i < 0) {
         throw new sprawja(sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */(")!:21\u001a&7-+"), sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001424p48=<.4,8z3/088(}(8+(3/?9"));
      }

      if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - i < this.spr_u2031_.size()) {
         throw new sprquha(
            sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f6;'!=)'!<&s)!:21s! h=''h?'=/s-='&/;h''s+<8*h2$?h' 6h:<6% h:&s<;-s+<$?-0<:'=fs\u000b;-0#s)!:21s!=,60s)=,s$6&4<;")
         );
      }

      this.spr_u2031_.spr_u2538__u252F_/* $VF was: spr┸┯ */(sprvvja, i);
   }

   @Override
   public sprtca iterator() {
      return new sprkfka(this.spr_u2031_, 1);
   }

   @Override
   public Object getSyncRoot() {
      return this.spr_u2031_.getSyncRoot();
   }

   @Override
   public boolean isSynchronized() {
      return this.spr_u2031_.isSynchronized();
   }
}
