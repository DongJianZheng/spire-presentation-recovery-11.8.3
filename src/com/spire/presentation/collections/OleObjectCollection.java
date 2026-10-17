package com.spire.presentation.collections;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.OleObject;
import com.spire.presentation.packages.sprdpz;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprtyba;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprww;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;

public class OleObjectCollection implements sprww {
   private static final String spr_u203C_ = "controls";
   private sprwvn spr_u201D_ = new sprwvn();
   public ActiveSlide spr_u2031_;

   public void removeAt(int i) {
      this.spr_u201D_.remove(i);
   }

   @Override
   public int size() {
      return this.getCount();
   }

   public void spr_u25CF__u2109_/* $VF was: spr●℉ */(sprhfr sprhfr, sprtyba sprtyba) {
      sprhfr sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("controls", "http://schemas.openxmlformats.org/presentationml/2006/main");
      this.spr_u2590__u3004_/* $VF was: spr▐〄 */(sprhfrx, sprtyba);
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   public int spr_u258D__u2109_/* $VF was: spr▍℉ */(OleObject oleobject) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, oleobject);
   }

   public void spr_u2590__u3004_/* $VF was: spr▐〄 */(sprhfr sprhfr, sprtyba sprtyba) {
      if (sprhfr != null) {
         Iterator iterator = sprhfr.spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();

         while (iterator.hasNext()) {
            sprkgr a;
            if ((a = (sprkgr)iterator.next()) instanceof sprhfr) {
               try {
                  this.spr_u258D__u2109_/* $VF was: spr▍℉ */(new OleObject(this, (sprhfr)a, sprtyba));
               } catch (IllegalAccessException illegalaccessexception) {
                  illegalaccessexception.printStackTrace();
               } catch (InstantiationException instantiationexception) {
                  instantiationexception.printStackTrace();
               } catch (InvocationTargetException invocationtargetexception) {
                  invocationtargetexception.printStackTrace();
               }
            }
         }
      }
   }

   public void copyTo(Object[] aobject, int i) {
      sprovja.spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u201D_), aobject, i);
   }

   public int getCount() {
      return this.spr_u201D_.size();
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public void remove(OleObject oleobject) {
      this.spr_u201D_.remove(oleobject);
   }

   public void spr_u2103__u2506_/* $VF was: spr℃┆ */(int i, Object object) {
      this.spr_u201D_.add(i, object);
   }

   public void spr_u00AC__u3004_/* $VF was: spr¬〄 */(sprhfr sprhfr, sprdpz sprdpz) throws Exception {
      if (this.getCount() > 0) {
         sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("controls", "http://schemas.openxmlformats.org/presentationml/2006/main");

         int a;
         for (int j = a = 0; j < this.getCount(); j = a) {
            OleObject oleobject = (OleObject)this.spr_u201D_.get(a);
            a++;
            oleobject.spr_u00AC__u3004_/* $VF was: spr¬〄 */(sprhfrx, sprdpz);
         }
      }
   }

   @Override
   public sprtca iterator() {
      return this.spr_u201D_.iterator();
   }

   public OleObjectCollection(ActiveSlide activeslide) {
      this.spr_u2031_ = activeslide;
   }

   public OleObject get(int i) {
      return (OleObject)this.spr_u201D_.get(i);
   }

   public void clear() {
      this.spr_u201D_.clear();
   }
}
