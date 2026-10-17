package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class sprppz extends sprjdn {
   public final List<sprppz> spr_u2031_ = new ArrayList<>();

   public boolean spr_u25CF__u2591_/* $VF was: spr●░ */() {
      return this.spr_u2031_.size() > 0;
   }

   public final sprmja spr_u3028__u2591_/* $VF was: spr〨░ */(Object object, sprceha sprceha, sprljda sprljda, Object object1) {
      return sprszda.spr_u251A__u215F_/* $VF was: spr┚⅟ */(new sprmeha(this, this, sprljda, object1, object, sprceha));
   }

   public final void spr_u2247__u2591_/* $VF was: spr≇░ */(sprppz sprppz) {
      this.spr_u2031_.add(sprppz);
   }

   public final void spr_u25A0__u2502_/* $VF was: spr■│ */(sprmja sprmja) {
      sprszda.spr_u25A6__u215E_/* $VF was: spr▦⅞ */(this, sprmja);
   }

   public void spr_u233A__u2591_/* $VF was: spr⌺░ */(Object object, sprceha sprceha) {
      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         ((sprppz)iterator.next()).spr_u233A__u2591_/* $VF was: spr⌺░ */(object, sprceha);
      }
   }

   public final void spr_u2530__u2591_/* $VF was: spr┰░ */(sprppz sprppz) {
      this.spr_u2031_.remove(sprppz);
   }
}
