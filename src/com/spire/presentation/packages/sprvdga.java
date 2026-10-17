package com.spire.presentation.packages;

import java.util.Collection;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class sprvdga extends spralq {
   private int spr_u201D_;
   private Map spr_u2031_;

   @Override
   public void clear() {
      this.spr_u2031_.clear();
      this.spr_u201D_++;
   }

   @Override
   public void spr_u257A__u00AC_/* $VF was: spr╺¬ */(Object object, Object object1) {
      this.spr_u2031_.put(object, object1);
      this.spr_u201D_++;
   }

   @Override
   public sprhwa spr_u3004__u252F_/* $VF was: spr〄┯ */() {
      return null;
   }

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return false;
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      if (sprvvja == null) {
         throw new sprkyja("array", sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */("~\u000bM\u0018FY\\\u0018Q\u0017P\r\u001f\u001bZYQ\fS\u0015"));
      }

      if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != 1) {
         throw new sprquha(
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "4i\u0017~[t\u0012i\u001ck\u001e'\u001fn\u0016b\u0015t\u0012h\u0015f\u0017'\u001au\tf\u0002t[f\tb[t\u000ew\u000bh\ts\u001ec[a\u0014u[s\u0013b[u\u001ev\u000eb\bs\u001ec[f\u0018s\u0012h\u0015"
            )
         );
      }

      if (i < 0) {
         throw new sprawja(
            sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u000bM\u0018F0Q\u001dZ\u0001"),
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0014iVi\u001e`\u001as\u0012q\u001e'\u0015r\u0016e\u001eu[u\u001ev\u000en\tb\u001f")
         );
      }

      if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - i < this.size()) {
         throw new sprquha(
            sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "{\u001cL\rV\u0017^\rV\u0016QY^\u000bM\u0018FYV\n\u001f\u0017P\r\u001f\u0015P\u0017XYZ\u0017P\fX\u0011\u001f\rPY\\\u0016O\u0000\u001f\u0018S\u0015\u001f\rW\u001c\u001f\u0010K\u001cR\n\u001f\u0010QYK\u0011ZY\\\u0016S\u0015Z\u001aK\u0010P\u0017\u0011Y|\u0011Z\u001aTY^\u000bM\u0018FYV\u0017[\u001cGY^\u0017[YS\u001cQ\u001eK\u0011"
            )
         );
      }

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u2031_.keySet().iterator(); iterator1.hasNext(); i++) {
         iterator1 = iterator;
         Object object = iterator.next();
         sprnyja sprnyja = new sprnyja(object, this.spr_u2031_.get(object));
         sprvvja.spr_u2521__u2449__uFEFF__u2014_/* $VF was: spr┡⑉﻿— */(sprnyja.clone(), i);
      }
   }

   @Override
   public Set entrySet() {
      return this.spr_u2031_.entrySet();
   }

   @Override
   public void spr_u2527__u00AC_/* $VF was: spr┧¬ */(Object object) {
      this.spr_u2031_.remove(object);
   }

   @Override
   public boolean spr_u2593__u252F_/* $VF was: spr▓┯ */(Object object, Object object1) {
      return object != null && object.equals(object1);
   }

   @Override
   public int spr_u2580__u2530_/* $VF was: spr▀┰ */(Object object) {
      return this.spr_u2031_.hashCode();
   }

   @Override
   public Object get(Object object) {
      return this.spr_u2031_.get(object);
   }

   @Override
   public sprww spr_u257C__u00AC_/* $VF was: spr╼¬ */() {
      return new sprozfa(this);
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public void putAll(Map map) {
      this.spr_u2031_.putAll(map);
      this.spr_u201D_++;
   }

   public sprvdga(Map map) {
      this.spr_u2031_ = map;
      if (map instanceof spralq) {
         this.spr_u201D_ = ((spralq)map).spr_u201D_/* $VF was: spr” */();
      }
   }

   @Override
   public void spr_u257E__u00A9_/* $VF was: spr╾© */(Object object) {
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   @Override
   public void spr_u252F__u00AE_/* $VF was: spr┯® */(sprsgia sprsgia, sprpjia sprpjia) {
   }

   @Override
   public Object put(Object object, Object object1) {
      this.spr_u201D_++;
      return this.spr_u2031_.put(object, object1);
   }

   @Override
   public boolean containsValue(Object object) {
      return this.spr_u2031_.containsValue(object);
   }

   @Override
   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_ instanceof spralq ? ((spralq)this.spr_u2031_).spr_u201D_/* $VF was: spr” */() : this.spr_u201D_;
   }

   @Override
   public boolean isEmpty() {
      return this.spr_u2031_.size() == 0;
   }

   @Override
   public spryra spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new sprfhga(this);
   }

   @Override
   public Set keySet() {
      return this.spr_u2031_.keySet();
   }

   @Override
   public Object remove(Object object) {
      this.spr_u201D_++;
      return this.spr_u2031_.remove(object);
   }

   @Override
   public boolean containsKey(Object object) {
      return this.spr_u2031_.containsKey(object);
   }

   @Override
   public boolean spr_u233E__u00A9_/* $VF was: spr⌾© */() {
      return false;
   }

   @Override
   public boolean spr_u2444__u00A9_/* $VF was: spr⑄© */(Object object) {
      return this.spr_u2031_.containsKey(object);
   }

   @Override
   public sprww spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new sprcega(this);
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      Hashtable hashtable = new Hashtable(this.spr_u2031_.size());
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2031_.keySet().iterator();

      while (iterator1.hasNext()) {
         iterator1 = iterator;
         Object object = iterator.next();
         hashtable.put(object, this.spr_u2031_.get(object));
      }

      return hashtable;
   }

   @Override
   public Collection values() {
      return this.spr_u2031_.values();
   }

   @Override
   public void spr_u2545__u00AC_/* $VF was: spr╅¬ */(Object object, Object object1) {
      this.spr_u2031_.put(object, object1);
      this.spr_u201D_++;
   }

   @Override
   public Object spr_u2447__u00A9_/* $VF was: spr⑇© */(Object object) {
      return this.spr_u2031_.get(object);
   }

   public static Map spr_u224B__u2042__uFEFF__u2014_(sprvdga arg0) {
      return arg0.spr_u2031_;
   }

   public java.util.Iterator recoveryBridge$c05f04ef118d() {
      com.spire.presentation.packages.spryra recoveredValue0 = ((com.spire.presentation.packages.sprvdga)(this)).spr_u222D__u00AC_();
      return (java.util.Iterator)(recoveredValue0);
   }

   public com.spire.presentation.packages.sprtca recoveryBridge$0c5be8d1fb2b() {
      com.spire.presentation.packages.spryra recoveredValue0 = ((com.spire.presentation.packages.sprvdga)(this)).spr_u222D__u00AC_();
      return (com.spire.presentation.packages.sprtca)(recoveredValue0);
   }

   public com.spire.presentation.packages.sprtca iterator() { return (com.spire.presentation.packages.sprtca) recoveryBridge$0c5be8d1fb2b(); }

}
