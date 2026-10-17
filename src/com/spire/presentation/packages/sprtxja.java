package com.spire.presentation.packages;

@sprrsa
public class sprtxja implements sprww, sproq {
   private sprglia spr_u2031_;

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   @Override
   public Object getSyncRoot() {
      return this.spr_u2031_;
   }

   public sprtxja(sprglia sprglia) {
      this.spr_u2031_ = sprglia;
   }

   public String spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u2031_.spr_u2527__u2242__uFEFF__u2014_/* $VF was: spr┧≂﻿— */(i);
   }

   @Override
   public sprtca iterator() {
      return new sprdbka(this.spr_u2031_);
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      sprwvn sprwvn = sprglia.spr_u25A0__u2242__uFEFF__u2014_/* $VF was: spr■≂﻿— */(this.spr_u2031_);
      if (null == sprvvja) {
         if (this.spr_u2031_ != null && this.spr_u2031_.size() > 0) {
            throw new sprkyja("array");
         }
      } else {
         if (i < 0) {
            throw new sprawja(sprrsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b>\u0018-\u0013\u0005\u0004(\u000f4"));
         }

         if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() > 0 && i >= sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */()) {
            throw new sprquha(sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("DqWb\\JKg@{\u0005jV#@rPbI#Ql\u0005lW#Bq@bQfW#QkDm\u0005bWqDz\u000bO@mBwM"));
         }

         if (i + sprwvn.size() > sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */()) {
            throw new sprquha(
               sprrsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0002\u00058J)\u0004#\u001f+\u0002l\u0018#\u0005!J*\u0018#\u0007l\u000b>\u0018-\u0013\u0005\u0004(\u000f4J8\u0005l\u000f\"\u000el\u0005*J-\u0018>\u000b5J*\u0005>J8\u0002%\u0019l!)\u0013?)#\u0006 \u000f/\u001e%\u0005\""
               )
            );
         }

         if (sprvvja != null && sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() > 1) {
            throw new sprquha(sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("DqWb\\#Lp\u0005nPoQjAjHfKpLlKbI"));
         }

         Object[] aobject = (Object[])sprvvja.spr_u3028__u2449__uFEFF__u2014_/* $VF was: spr〨⑉﻿— */(sprvvja);

         int j;
         for (int k = j = 0; k < sprwvn.size(); k = j) {
            String s = ((sprwdka)sprwvn.spr_u232C__u00A9_/* $VF was: spr⌬© */(j)).spr_u201D_;
            j++;
            aobject[i] = s;
            i++;
         }
      }
   }

   public String spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return this.spr_u2534_/* $VF was: spr┴ */(i);
   }
}
