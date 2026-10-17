package com.spire.presentation.packages;

import java.util.Iterator;

public class sprdyja implements sprww {
   public final sprwbka spr_u2031_;

   public sprdyja(sprwbka sprwbka) {
      this.spr_u2031_ = sprwbka;
   }

   @Override
   public Object getSyncRoot() {
      return this.spr_u2031_.spr_u2504__u2447__uFEFF__u2014_/* $VF was: spr┄⑇﻿— */();
   }

   @Override
   public sprtca iterator() {
      return new sproaka(sprwbka.spr_u2585__u2447__uFEFF__u2014_/* $VF was: spr▅⑇﻿— */(this.spr_u2031_)).spr_u322E__u20DE__u2447__uFEFF__u2014_/* $VF was: spr㈮⃞⑇﻿— */();
   }

   @Override
   public boolean isSynchronized() {
      return false;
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
         for (Iterator iterator1 = iterator = sprqbka.spr_u2595__u2446__uFEFF__u2014_/* $VF was: spr▕⑆﻿— */(sprwbka.spr_u2585__u2447__uFEFF__u2014_/* $VF was: spr▅⑇﻿— */(this.spr_u2031_))
               .spr_u2511__u2444__uFEFF__u2014_/* $VF was: spr┑⑄﻿— */()
               .iterator();
            iterator1.hasNext();
            i++
         ) {
            sprmdka sprmdka = (sprmdka)iterator.next();
            iterator1 = iterator;
            sprvvja.spr_u2521__u2449__uFEFF__u2014_/* $VF was: spr┡⑉﻿— */(sprmdka.spr_u201D_, i);
         }
      }
   }

   @Override
   public int size() {
      return sprwbka.spr_u2585__u2447__uFEFF__u2014_/* $VF was: spr▅⑇﻿— */(this.spr_u2031_).size();
   }
}
