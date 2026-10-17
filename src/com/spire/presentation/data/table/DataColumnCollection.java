package com.spire.presentation.data.table;

import java.util.HashMap;
import java.util.List;
import java.util.Vector;

public class DataColumnCollection {
   private DataTable spr_u203C_;
   private HashMap spr_u201D_ = new HashMap();
   private List spr_u2031_ = new Vector();

   public void add(String s, Class oclass) {
      DataColumn a;
      DataColumn datacolumn1 = a = new DataColumn(s);
      a.setDataType(oclass);
      boolean ax = this.spr_u2031_.add(a);
      datacolumn1.setTable(this.spr_u203C_);
      this.spr_u2519__u2540_/* $VF was: spr┙╀ */();
   }

   public int size() {
      return this.spr_u2031_.size();
   }

   public DataColumn remove(int i) {
      DataColumn a;
      if ((a = (DataColumn)this.spr_u2031_.remove(i)) != null) {
         a.setTable(null);
      }

      this.spr_u2519__u2540_/* $VF was: spr┙╀ */();
      return a;
   }

   public void clear() {
      this.spr_u2031_.clear();
      this.spr_u201D_.clear();
   }

   public boolean remove(DataColumn datacolumn) {
      boolean a;
      if (a = this.spr_u2031_.remove(datacolumn)) {
         datacolumn.setTable(null);
      }

      this.spr_u2519__u2540_/* $VF was: spr┙╀ */();
      return a;
   }

   public DataColumn get(int i) {
      return (DataColumn)this.spr_u2031_.get(i);
   }

   public DataColumn remove(String s) {
      int a;
      return (a = this.getColumnIndex(s)) > -1 ? this.remove(a) : null;
   }

   public int getColumnIndex(String s) {
      return this.spr_u201D_.containsKey(s.toLowerCase().trim()) ? Integer.parseInt(this.spr_u201D_.get(s.toLowerCase().trim()).toString()) : -1;
   }

   public void add(int i, DataColumn datacolumn) {
      DataColumn a;
      if ((a = this.get(datacolumn.getColumnName())) == null) {
         this.spr_u2031_.add(i, datacolumn);
         datacolumn.setTable(this.spr_u203C_);
         this.spr_u2519__u2540_/* $VF was: spr┙╀ */();
      } else {
         a.equals(datacolumn);
      }
   }

   public DataColumnCollection(DataTable datatable) {
      this.spr_u203C_ = datatable;
   }

   public boolean add(DataColumn datacolumn) {
      DataColumn a;
      if ((a = this.get(datacolumn.getColumnName())) == null) {
         boolean ax = this.spr_u2031_.add(datacolumn);
         datacolumn.setTable(this.spr_u203C_);
         this.spr_u2519__u2540_/* $VF was: spr┙╀ */();
         return ax;
      } else {
         return a.equals(datacolumn);
      }
   }

   public void spr_u2519__u2540_/* $VF was: spr┙╀ */() {
      this.spr_u201D_.clear();
      int i = this.spr_u2031_.size();

      int a;
      for (int k = a = 0; k < i; k = a) {
         DataColumn datacolumn = (DataColumn)this.spr_u2031_.get(a);
         this.spr_u201D_.put(datacolumn.getColumnName().toLowerCase().trim(), new Integer(a++));
      }
   }

   public DataColumn get(String s) {
      int a;
      return (a = this.getColumnIndex(s)) > -1 ? this.get(a) : null;
   }

   public void spr_u2501__u2540_/* $VF was: spr━╀ */(int i) {
      int j = this.spr_u2031_.size();

      int a;
      for (int l = a = 0; l < j; l = a) {
         this.get(a++).spr_u2501__u2540_/* $VF was: spr━╀ */(i);
      }
   }

   public void spr_u252E__u2541_/* $VF was: spr┮╁ */(String s, String s1) {
      String s2 = s.toLowerCase().trim();
      if (this.spr_u201D_.containsKey(s2)) {
         Integer integer = (Integer)this.spr_u201D_.get(s2);
         this.spr_u201D_.remove(s2);
         this.spr_u201D_.put(s1.toLowerCase().trim(), integer);
      }
   }
}
