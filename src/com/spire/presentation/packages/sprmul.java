package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class sprmul implements sprse<sprrpl> {
   private List spr_u201D_ = new ArrayList();
   private Map spr_u2031_ = new HashMap();

   public sprrpl spr_u2013__u2013_/* $VF was: spr–– */(sprkol sprkol) {
      Collection collection;
      return (collection = this.spr_u2109__u244A_/* $VF was: spr℉⑊ */(sprkol)).size() == 0 ? null : (sprrpl)collection.iterator().next();
   }

   @Override
   public Iterator<sprrpl> iterator() {
      return this.spr_u2591__u21A0_/* $VF was: spr░↠ */().iterator();
   }

   public Collection<sprrpl> spr_u2591__u21A0_/* $VF was: spr░↠ */() {
      return new ArrayList<>(this.spr_u201D_);
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u201D_.size();
   }

   public sprmul(Collection<sprrpl> collection) {
      Iterator iterator;
      for (Iterator iterator1 = iterator = collection.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprrpl sprrpl;
         sprkol sprkol = (sprrpl = (sprrpl)iterator.next()).spr_u2546__u201D_/* $VF was: spr╆” */();
         ArrayList arraylist;
         if ((arraylist = (ArrayList)this.spr_u2031_.get(sprkol)) == null) {
            arraylist = new ArrayList(1);
            this.spr_u2031_.put(sprkol, arraylist);
         }

         arraylist.add(sprrpl);
      }

      this.spr_u201D_ = new ArrayList(collection);
   }

   public sprmul(sprrpl sprrpl) {
      this.spr_u201D_ = new ArrayList(1);
      this.spr_u201D_.add(sprrpl);
      sprkol sprkol = sprrpl.spr_u2546__u201D_/* $VF was: spr╆” */();
      this.spr_u2031_.put(sprkol, this.spr_u201D_);
   }

   public Collection<sprrpl> spr_u2109__u244A_/* $VF was: spr℉⑊ */(sprkol sprkol) {
      if (sprkol.spr_u2022_/* $VF was: spr• */() != null && sprkol.spr_u2509__u21A0_/* $VF was: spr┉↠ */() != null) {
         ArrayList arraylist1 = new ArrayList();
         Collection collection;
         if ((collection = this.spr_u2109__u244A_/* $VF was: spr℉⑊ */(new sprkol(sprkol.spr_u2022_/* $VF was: spr• */(), sprkol.spr_u00AC_/* $VF was: spr¬ */()))) != null) {
            arraylist1.addAll(collection);
         }

         Collection collection1;
         if ((collection1 = this.spr_u2109__u244A_/* $VF was: spr℉⑊ */(new sprkol(sprkol.spr_u2509__u21A0_/* $VF was: spr┉↠ */()))) != null) {
            arraylist1.addAll(collection1);
         }

         return arraylist1;
      } else {
         ArrayList arraylist;
         return (arraylist = (ArrayList)this.spr_u2031_.get(sprkol)) == null ? new ArrayList<>() : new ArrayList<>(arraylist);
      }
   }
}
