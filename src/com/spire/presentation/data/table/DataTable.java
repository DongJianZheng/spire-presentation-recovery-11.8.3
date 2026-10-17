package com.spire.presentation.data.table;

import com.spire.presentation.packages.sprblr;
import com.spire.presentation.packages.sprerr;
import com.spire.presentation.packages.sprilr;
import com.spire.presentation.packages.sprlyq;
import com.spire.presentation.packages.sprmor;
import com.spire.presentation.packages.spromr;
import java.util.Date;
import java.util.List;
import java.util.Vector;

public class DataTable {
   public static boolean spr_u203B_ = false;
   private sprilr spr_u00A7_;
   private DataColumnCollection spr_u2046_;
   private List spr_u2122_;
   private List spr_u2021_;
   public static Date spr_u2022_ = null;
   private String spr_u00AE_;
   private int spr_u00A9_;
   private boolean spr_u2019_;
   private sprerr spr_u00B6_;
   public sprlyq<sprerr> spr_u201C_;
   private DataRowCollection spr_u2018_;
   public static int spr_u2020_ = 0;
   public sprlyq<sprilr> spr_u2026_ = new sprmor(this);
   public static String spr_u203C_ = "";
   private sprerr spr_u201D_;
   public sprlyq<sprerr> spr_u2031_;

   public DataTable() {
      this.spr_u201C_ = new spromr(this);
      this.spr_u2031_ = new sprblr(this);
      this.spr_u2046_ = new DataColumnCollection(this);
      this.spr_u2018_ = new DataRowCollection(this);
      this.spr_u2019_ = false;
      this.spr_u2021_ = new Vector();
      this.spr_u00A9_ = -1;
      this.spr_u2019_ = spr_u203B_;
   }

   public int spr_u251A__u2540_/* $VF was: spr┚╀ */() {
      this.spr_u00A9_++;
      this.spr_u2046_.spr_u2501__u2540_/* $VF was: spr━╀ */(this.spr_u00A9_);
      return this.spr_u00A9_;
   }

   public void setTableName(String s) {
      this.spr_u00AE_ = s;
   }

   public void setReadOnly(boolean i) {
      this.spr_u2019_ = (boolean)i;
   }

   public boolean isReadOnly() {
      return this.spr_u2019_;
   }

   public List spr_u2022__u2541_/* $VF was: spr•╁ */() {
      return this.spr_u2021_;
   }

   public void setRows(DataRowCollection datarowcollection) {
      this.spr_u2018_ = datarowcollection;
   }

   public DataColumnCollection getColumns() {
      return this.spr_u2046_;
   }

   public void setColumns(DataColumnCollection datacolumncollection) {
      this.spr_u2046_ = datacolumncollection;
   }

   public DataRowCollection getRows() {
      return this.spr_u2018_;
   }

   public DataRow newRow() {
      return new DataRow(this, this.spr_u251A__u2540_/* $VF was: spr┚╀ */());
   }

   public void setEntityRows(List list) {
      this.spr_u2021_ = list;
   }

   public String getTableName() {
      return this.spr_u00AE_;
   }

   public static com.spire.presentation.packages.sprerr spr_u25A4__u2540_(com.spire.presentation.data.table.DataTable arg0, com.spire.presentation.packages.sprerr arg1) {
      arg0.spr_u00B6_ = arg1;
      return arg1;
   }

   public static com.spire.presentation.packages.sprilr spr_u258F__u2540_(com.spire.presentation.data.table.DataTable arg0, com.spire.presentation.packages.sprilr arg1) {
      arg0.spr_u00A7_ = arg1;
      return arg1;
   }

   public static com.spire.presentation.packages.sprerr spr_u253B__u2540_(com.spire.presentation.data.table.DataTable arg0, com.spire.presentation.packages.sprerr arg1) {
      arg0.spr_u201D_ = arg1;
      return arg1;
   }
}
