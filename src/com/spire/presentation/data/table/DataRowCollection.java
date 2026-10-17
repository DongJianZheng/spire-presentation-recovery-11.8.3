package com.spire.presentation.data.table;

import com.spire.presentation.packages.sprhtc;
import com.spire.presentation.packages.sprsjfa;

public class DataRowCollection {
   private DataTable spr_u2031_;

   public int size() {
      return this.spr_u2031_.spr_u2022__u2541_/* $VF was: spr•╁ */().size();
   }

   public void clear() {
      this.spr_u2031_.spr_u2022__u2541_/* $VF was: spr•╁ */().clear();
   }

   public void add(DataRow datarow) throws Exception {
      if (datarow.getTable().equals(this.spr_u2031_)) {
         this.spr_u2031_.spr_u2022__u2541_/* $VF was: spr•╁ */().add(datarow);
      } else {
         throw new Exception(sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("让\u0016#3乁晫畽0-& !畓扔盈e"));
      }
   }

   public DataRow get(int i) {
      return (DataRow)this.spr_u2031_.spr_u2022__u2541_/* $VF was: spr•╁ */().get(i);
   }

   public void add(int i, DataRow datarow) throws Exception {
      if (datarow.getTable().equals(this.spr_u2031_)) {
         this.spr_u2031_.spr_u2022__u2541_/* $VF was: spr•╁ */().add(i, datarow);
      } else {
         throw new Exception(sprhtc.spr_u2156__u201C_/* $VF was: spr⅖“ */("讥G/b乍昺畱a!w,p畟戅盄4"));
      }
   }

   public DataRow addNew() throws Exception {
      DataRow a;
      this.add(a = this.spr_u2031_.newRow());
      return a;
   }

   public void remove(int i) {
      this.spr_u2031_.spr_u2022__u2541_/* $VF was: spr•╁ */().remove(i);
   }

   public void remove(DataRow datarow) {
      this.spr_u2031_.spr_u2022__u2541_/* $VF was: spr•╁ */().remove(datarow);
   }

   public DataRowCollection(DataTable datatable) {
      this.spr_u2031_ = datatable;
   }
}
