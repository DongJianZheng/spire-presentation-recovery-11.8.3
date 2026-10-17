package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class sprbyl implements sprse<sprctl> {
   private final Map spr_u201D_ = new HashMap();
   private final List spr_u2031_;

   @Override
   public Iterator<sprctl> iterator() {
      return this.spr_u222D__u21A0_/* $VF was: spr∭↠ */().iterator();
   }

   public sprbyl(Collection<sprctl> collection) {
      Iterator iterator;
      for (Iterator iterator1 = iterator = collection.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprctl sprctl;
         spryil spryil = (sprctl = (sprctl)iterator.next()).spr_u258F__u21A0_/* $VF was: spr▏↠ */();
         ArrayList arraylist;
         if ((arraylist = (ArrayList)this.spr_u201D_.get(spryil)) == null) {
            arraylist = new ArrayList(1);
            this.spr_u201D_.put(spryil, arraylist);
         }

         arraylist.add(sprctl);
      }

      this.spr_u2031_ = new ArrayList(collection);
   }

   public Collection<sprctl> spr_u222D__u21A0_/* $VF was: spr∭↠ */() {
      return new ArrayList<>(this.spr_u2031_);
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.size();
   }

   public sprbyl(sprctl sprctl) {
      this.spr_u2031_ = new ArrayList(1);
      this.spr_u2031_.add(sprctl);
      spryil spryil = sprctl.spr_u258F__u21A0_/* $VF was: spr▏↠ */();
      this.spr_u201D_.put(spryil, this.spr_u2031_);
   }

   public sprctl spr_u2102__u246B_/* $VF was: sprℂ⑫ */(spryil spryil) {
      Collection collection;
      return (collection = this.spr_u2551__u246B_/* $VF was: spr║⑫ */(spryil)).size() == 0 ? null : (sprctl)collection.iterator().next();
   }

   public Collection<sprctl> spr_u2551__u246B_/* $VF was: spr║⑫ */(spryil spryil) {
      if (spryil instanceof sprdjl) {
         sprdjl sprdjlx;
         sprdjl sprdjlx__local59_17 = sprdjlx = (sprdjl)spryil;
         sprnbm sprnbm = sprdjlx__local59_17.spr_u2022_/* $VF was: spr• */();
         byte[] abyte = sprdjlx__local59_17.spr_u2509__u21A0_/* $VF was: spr┉↠ */();
         if (sprnbm != null && abyte != null) {
            ArrayList arraylist = new ArrayList();
            Collection collection;
            if ((collection = this.spr_u2551__u246B_/* $VF was: spr║⑫ */(new sprdjl(sprnbm, sprdjlx__local59_17.spr_u00AC_/* $VF was: spr¬ */()))) != null) {
               arraylist.addAll(collection);
            }

            Collection collection1;
            if ((collection1 = this.spr_u2551__u246B_/* $VF was: spr║⑫ */(new sprdjl(abyte))) != null) {
               arraylist.addAll(collection1);
            }

            return arraylist;
         }
      }

      ArrayList arraylist1;
      return (arraylist1 = (ArrayList)this.spr_u201D_.get(spryil)) == null ? new ArrayList<>() : new ArrayList<>(arraylist1);
   }
}
