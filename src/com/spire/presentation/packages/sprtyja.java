package com.spire.presentation.packages;

import java.util.Iterator;

public class sprtyja implements sprww {
   public final sprxgka spr_u2031_;

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public Object getSyncRoot() {
      return sprxgka.spr_u25A9__u2447__uFEFF__u2014_/* $VF was: spr▩⑇﻿— */(this.spr_u2031_);
   }

   @Override
   public sprtca iterator() {
      return new sprgaka(sprxgka.spr_u25A9__u2447__uFEFF__u2014_/* $VF was: spr▩⑇﻿— */(this.spr_u2031_)).spr_u322E__u20DE__u2447__uFEFF__u2014_/* $VF was: spr㈮⃞⑇﻿— */();
   }

   @Override
   public int size() {
      return sprxgka.spr_u25A9__u2447__uFEFF__u2014_/* $VF was: spr▩⑇﻿— */(this.spr_u2031_).size();
   }

   public sprtyja(sprxgka sprxgka) {
      this.spr_u2031_ = sprxgka;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      if (this.size() != 0) {
         if (sprvvja == null) {
            throw new sprkyja();
         }

         if (i < 0 || sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() <= i) {
            throw new sprawja();
         }

         if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - i < this.size()) {
            throw new sprquha();
         }

         Iterator iterator;
         for (Iterator iterator1 = iterator = sprqbka.spr_u2595__u2446__uFEFF__u2014_/* $VF was: spr▕⑆﻿— */(sprxgka.spr_u25A9__u2447__uFEFF__u2014_/* $VF was: spr▩⑇﻿— */(this.spr_u2031_))
               .spr_u2511__u2444__uFEFF__u2014_/* $VF was: spr┑⑄﻿— */()
               .iterator();
            iterator1.hasNext();
            i++
         ) {
            sprmdka sprmdka = (sprmdka)iterator.next();
            iterator1 = iterator;
            sprvvja.spr_u2521__u2449__uFEFF__u2014_/* $VF was: spr┡⑉﻿— */(sprmdka.spr_u2031_, i);
         }
      }
   }
}
