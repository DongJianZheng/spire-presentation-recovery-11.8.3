package com.spire.presentation.packages;

import java.util.Iterator;

public class sprmeka implements sprww {
   public final sprqbka spr_u2031_;

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      if (this.size() != 0) {
         if (sprvvja == null) {
            throw new sprkyja();
         }

         if (i < 0) {
            throw new sprawja();
         }

         if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() <= i) {
            throw new sprquha();
         }

         if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - i < this.size()) {
            throw new sprquha();
         }

         if (!(sprvvja.spr_u3028__u2449__uFEFF__u2014_/* $VF was: spr〨⑉﻿— */(sprvvja) instanceof sprueka[])) {
            throw new sprquha();
         }

         Iterator iterator;
         for (Iterator iterator1 = iterator = sprqbka.spr_u2595__u2446__uFEFF__u2014_/* $VF was: spr▕⑆﻿— */(this.spr_u2031_).spr_u2511__u2444__uFEFF__u2014_/* $VF was: spr┑⑄﻿— */().iterator();
            iterator1.hasNext();
            i++
         ) {
            sprmdka sprmdka = (sprmdka)iterator.next();
            iterator1 = iterator;
            sprvvja.spr_u2521__u2449__uFEFF__u2014_/* $VF was: spr┡⑉﻿— */(sprmdka.spr_u2581__u2446__uFEFF__u2014_/* $VF was: spr▁⑆﻿— */().spr_u215C__u2530_/* $VF was: spr⅜┰ */(), i);
         }
      }
   }

   @Override
   public int size() {
      return this.spr_u2031_.spr_u2524__u2447__uFEFF__u2014_/* $VF was: spr┤⑇﻿— */();
   }

   public sprmeka(sprqbka sprqbka) {
      this.spr_u2031_ = sprqbka;
   }

   @Override
   public sprtca iterator() {
      return new sprwcka(this.spr_u2031_.spr_u21A0__u222F_/* $VF was: spr↠∯ */()).spr_u322E__u20DE__u2447__uFEFF__u2014_/* $VF was: spr㈮⃞⑇﻿— */();
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public Object getSyncRoot() {
      return this.spr_u2031_.spr_u21A0__u222F_/* $VF was: spr↠∯ */();
   }
}
