package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class spryxd {
   private final List spr_u201D_;
   private final Map spr_u2031_ = new HashMap();

   public sprurd spr_u215F__u21A1_/* $VF was: spr⅟↡ */(sprjxd sprjxd) {
      Collection collection;
      return (collection = this.spr_u2589__u21A0_/* $VF was: spr▉↠ */(sprjxd)).size() == 0 ? null : (sprurd)collection.iterator().next();
   }

   public Collection spr_u2589__u21A0_/* $VF was: spr▉↠ */(sprjxd sprjxd) {
      if (sprjxd instanceof sprzud) {
         sprzud sprzudx;
         sprzud sprzudx__local22_17 = sprzudx = (sprzud)sprjxd;
         spruhe spruhe = sprzudx__local22_17.spr_u2022_/* $VF was: spr• */();
         byte[] abyte = sprzudx__local22_17.spr_u2509__u21A0_/* $VF was: spr┉↠ */();
         if (spruhe != null && abyte != null) {
            ArrayList arraylist = new ArrayList();
            Collection collection;
            if ((collection = this.spr_u2589__u21A0_/* $VF was: spr▉↠ */(new sprzud(spruhe, sprzudx__local22_17.spr_u00AC_/* $VF was: spr¬ */()))) != null) {
               arraylist.addAll(collection);
            }

            Collection collection1;
            if ((collection1 = this.spr_u2589__u21A0_/* $VF was: spr▉↠ */(new sprzud(abyte))) != null) {
               arraylist.addAll(collection1);
            }

            return arraylist;
         }
      }

      ArrayList arraylist1;
      return (arraylist1 = (ArrayList)this.spr_u2031_.get(sprjxd)) == null ? new ArrayList() : new ArrayList(arraylist1);
   }

   public spryxd(Collection collection) {
      Iterator iterator;
      for (Iterator iterator1 = iterator = collection.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprurd sprurd;
         sprjxd sprjxd = (sprurd = (sprurd)iterator.next()).spr_u258F__u21A0_/* $VF was: spr▏↠ */();
         ArrayList arraylist;
         if ((arraylist = (ArrayList)this.spr_u2031_.get(sprjxd)) == null) {
            arraylist = new ArrayList(1);
            this.spr_u2031_.put(sprjxd, arraylist);
         }

         arraylist.add(sprurd);
      }

      this.spr_u201D_ = new ArrayList(collection);
   }

   public Collection spr_u222D__u21A0_/* $VF was: spr∭↠ */() {
      return new ArrayList(this.spr_u201D_);
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u201D_.size();
   }
}
