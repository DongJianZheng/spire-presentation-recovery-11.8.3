package com.spire.presentation.data.table;

import com.spire.presentation.packages.sprvlr;

public class DataColumn {
   private boolean spr_u2020_;
   private sprvlr spr_u2026_;
   private String spr_u203C_;
   private DataTable spr_u201D_;
   private String spr_u2031_;

   public DataColumn(String s) {
      this(s, 0);
   }

   public boolean spr_uFE3C__u2541_/* $VF was: spr︼╁ */(int i) {
      return this.spr_u2026_.spr_uFE3C__u2541_/* $VF was: spr︼╁ */(i);
   }

   public sprvlr spr_u257E__u2540_/* $VF was: spr╾╀ */() {
      return this.spr_u2026_;
   }

   public DataTable getTable() {
      return this.spr_u201D_;
   }

   public String getColumnName() {
      return this.spr_u203C_;
   }

   public void spr_u251E__u2541_/* $VF was: spr┞╁ */(int i, String s) throws DataException {
      this.spr_u2026_.spr_u251E__u2541_/* $VF was: spr┞╁ */(i, s);
   }

   public void spr_u2532__u2541_/* $VF was: spr┲╁ */(int i, Object object) throws DataException {
      this.spr_u2026_.spr_u2532__u2541_/* $VF was: spr┲╁ */(i, object);
   }

   public String spr_u2542__u2440_/* $VF was: spr╂⑀ */(int i) throws DataException {
      return this.spr_u2026_.spr_u2542__u2440_/* $VF was: spr╂⑀ */(i);
   }

   public DataColumn() {
      this(spr_u257F__u2540_/* $VF was: spr╿╀ */());
   }

   public void setColumnName(String s) {
      String a = this.spr_u203C_;
      this.spr_u203C_ = s;
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.getColumns().spr_u252E__u2541_/* $VF was: spr┮╁ */(a, s);
      }
   }

   public void setDataType(int i) {
      this.spr_u257E__u2540_/* $VF was: spr╾╀ */().spr_u25A9__u2540_/* $VF was: spr▩╀ */(i);
   }

   public int getDataType() {
      return this.spr_u257E__u2540_/* $VF was: spr╾╀ */().spr_u2504__uFE34_/* $VF was: spr┄︴ */();
   }

   public DataColumn(int i) {
      this(spr_u257F__u2540_/* $VF was: spr╿╀ */(), i);
   }

   public String getLabel() {
      return this.spr_u2031_ == null ? this.spr_u203C_ : this.spr_u2031_;
   }

   @Override
   public String toString() {
      return this.getColumnName();
   }

   public void setLabel(String s) {
      this.spr_u2031_ = s;
   }

   public void spr_u2501__u2540_/* $VF was: spr━╀ */(int i) {
      this.spr_u2026_.spr_u2501__u2540_/* $VF was: spr━╀ */(i);
   }

   public void setTable(DataTable datatable) {
      this.spr_u201D_ = datatable;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 1 << 1;
      int l1 = (2 ^ 5) << 4 ^ 4 << 1;
      int i2 = (2 ^ 5) << 4 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public boolean isReadOnly() {
      return this.spr_u2020_;
   }

   public Object getDefaultValue() {
      return this.spr_u2026_.spr_u258F__u232E_/* $VF was: spr▏⌮ */();
   }

   public String getDataTypeName() {
      return this.spr_u2026_.spr_u2590__u2540_/* $VF was: spr▐╀ */();
   }

   public Object spr_u2102__u222B_/* $VF was: sprℂ∫ */(int i) throws DataException {
      return this.spr_u2026_.spr_u2102__u222B_/* $VF was: sprℂ∫ */(i);
   }

   public void setDataType(Class oclass) {
      this.spr_u257E__u2540_/* $VF was: spr╾╀ */().spr_u2502__u2540_/* $VF was: spr│╀ */(oclass);
   }

   public void setReadOnly(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public DataColumn(String s, int i) {
      this.spr_u2026_ = new sprvlr(i);
      this.spr_u203C_ = s;
   }

   public void setDefaultValue(Object object) {
      this.spr_u2026_.spr_u2530__u2541_/* $VF was: spr┰╁ */(object);
   }

   public void spr_u250F__u2541_/* $VF was: spr┏╁ */() {
      this.spr_u250F__u2541_/* $VF was: spr┏╁ */();
   }

   public void setDataTypeName(String s) {
      this.spr_u257E__u2540_/* $VF was: spr╾╀ */().spr_u2520__u2541_/* $VF was: spr┠╁ */(s);
   }

   private static java.lang.String spr_u257F__u2540_() {
      double recoveredValue0 = com.spire.presentation.packages.sprrgga.spr_u222D__u2539_();
      double recoveredValue1 = (recoveredValue0 * 100000.0D);
      double recoveredValue2 = recoveredValue1;
      java.lang.StringBuilder recoveredValue4 = new java.lang.StringBuilder();
      java.lang.String recoveredValue5 = "+\u0014\u0004";
      java.lang.String recoveredValue6 = com.spire.presentation.packages.sprhbga.spr_u2156__u201C_((java.lang.String)(recoveredValue5));
      java.lang.StringBuilder recoveredValue7 = ((java.lang.StringBuilder)(recoveredValue4)).insert((int)(0), (java.lang.String)(recoveredValue6));
      int recoveredValue8 = (int)(recoveredValue2);
      java.lang.StringBuilder recoveredValue9 = ((java.lang.StringBuilder)(recoveredValue7)).append((int)(recoveredValue8));
      java.lang.String recoveredValue10 = ((java.lang.StringBuilder)(recoveredValue9)).toString();
      return (java.lang.String)(recoveredValue10);
   }
}
