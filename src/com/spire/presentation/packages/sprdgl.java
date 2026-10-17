package com.spire.presentation.packages;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.logging.Logger;

public abstract class sprdgl implements sprap {
   public static final Logger spr_u201D_ = Logger.getLogger(sprdgl.class.getName());
   private final Set<String> spr_u2031_;

   public boolean spr_u253E__u246B_/* $VF was: spr┾⑫ */(String s) {
      return this.spr_u2031_.isEmpty() ? false : this.spr_u2031_.contains(sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s));
   }

   public sprdgl(Set<String> set) {
      if (set.isEmpty()) {
         this.spr_u2031_ = Collections.EMPTY_SET;
      } else {
         this.spr_u2031_ = new HashSet<>(set.size());
         Iterator iterator;
         Iterator iterator1 = iterator = set.iterator();

         while (iterator1.hasNext()) {
            iterator1 = iterator;
            this.spr_u2031_.add(sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(iterator.next().toString()));
         }

         sprjll.spr_u251A__u246B_/* $VF was: spr┚⑫ */(this.spr_u2031_);
      }
   }
}
