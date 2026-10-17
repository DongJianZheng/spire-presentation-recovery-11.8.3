package com.spire.presentation.collections;

import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.sprmy;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprww;

public class OleObjectProperties implements sprww {
   public sprmy spr_u2031_ = new spralq();

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public int getCount() {
      return this.spr_u2031_.size();
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public void clear() {
      this.spr_u2031_.clear();
   }

   @Override
   public int size() {
      return this.getCount();
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   public void add(String s, String s1) {
      this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, s1);
   }

   public void remove(String s) {
      this.spr_u2031_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(s);
   }

   public String get(String s) {
      return (String)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s);
   }

   public void set(String s, String s1) {
      this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, s1);
   }
}
