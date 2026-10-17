package com.spire.presentation.data.table;

import com.spire.presentation.packages.sprjgba;
import com.spire.presentation.packages.sprksf;
import com.spire.presentation.packages.sprrin;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;

public class DataRow {
   private int spr_u203C_ = -1;
   private DataTable spr_u201D_;
   private int spr_u2031_;

   public void setInt(int i, int j) throws DataException {
      this.setObject(i, new Integer(j));
   }

   public void setTime(int i, Time time) throws DataException {
      this.setObject(i, time);
   }

   public float getFloat(String s) throws DataException {
      return this.getFloat(this.spr_u215D__u2540_/* $VF was: spr⅝╀ */(s));
   }

   public long getLong(int i) throws DataException {
      Number a;
      return (a = this.spr_u2523__u2540_/* $VF was: spr┣╀ */(i)) != null ? a.longValue() : 0L;
   }

   public void setFloat(String s, float f) throws DataException {
      this.setObject(s, new Float(f));
   }

   public void setBoolean(String s, boolean i) throws DataException {
      this.setObject(s, new Boolean((boolean)i));
   }

   public void setBigDecimal(int i, BigDecimal bigdecimal) throws DataException {
      this.setObject(i, bigdecimal);
   }

   public void setLong(String s, long i) throws DataException {
      this.setObject(s, new Long(i));
   }

   public Date getDate(String s) throws DataException {
      return this.getDate(this.spr_u215D__u2540_/* $VF was: spr⅝╀ */(s));
   }

   public long getLong(String s) throws DataException {
      return this.getLong(this.spr_u215D__u2540_/* $VF was: spr⅝╀ */(s));
   }

   public void setBoolean(int i, boolean j) throws DataException {
      this.setObject(i, new Boolean((boolean)j));
   }

   public void setString(int i, String s) throws DataException {
      this.spr_u322C__u20DD__u2540_/* $VF was: spr㈬⃝╀ */(i).spr_u251E__u2541_/* $VF was: spr┞╁ */(this.spr_u203C_, s);
   }

   public Timestamp getTimestamp(String s) throws DataException {
      return this.getTimestamp(this.spr_u215D__u2540_/* $VF was: spr⅝╀ */(s));
   }

   public float getFloat(int i) throws DataException {
      Number a;
      return (a = this.spr_u2523__u2540_/* $VF was: spr┣╀ */(i)) != null ? a.floatValue() : 0.0F;
   }

   public byte getByte(int i) throws DataException {
      Object a;
      if ((a = this.getObject(i)) == null) {
         return 0;
      } else if (a instanceof Number) {
         return ((Number)a).byteValue();
      } else if (a instanceof String) {
         return ((String)a).getBytes()[0];
      } else if (a instanceof Byte[]) {
         return ((byte[])a)[0];
      } else {
         throw new DataException(sprjgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("靃泆皙轿捿刣\u007fjiv校弜"));
      }
   }

   public byte[] getBytes(int i) throws DataException {
      Object a;
      if ((a = this.getObject(i)) == null) {
         return (byte[])a;
      } else if (a instanceof byte[]) {
         return (byte[])a;
      } else if (a instanceof String) {
         return ((String)a).getBytes();
      } else if (a instanceof Number) {
         return ((Number)a).toString().getBytes();
      } else if (a instanceof BigDecimal) {
         return ((BigDecimal)a).toString().getBytes();
      } else {
         throw new DataException(sprksf.spr_u2156__u201C_/* $VF was: spr⅖“ */("霚沮盀輗挦剋&\u00020\u001e\u001f&桸彴e"));
      }
   }

   public void setDate(String s, Date date) throws DataException {
      this.setObject(s, date);
   }

   public void setByte(String s, byte[] abyte) throws DataException {
      this.setObject(s, abyte);
   }

   public void setTime(String s, Time time) throws DataException {
      this.setObject(s, time);
   }

   public synchronized Object getObject(int i) throws DataException {
      return this.spr_u322C__u20DD__u2540_/* $VF was: spr㈬⃝╀ */(i).spr_u2102__u222B_/* $VF was: sprℂ∫ */(this.spr_u203C_);
   }

   public boolean isNull(int i) {
      return this.spr_u322C__u20DD__u2540_/* $VF was: spr㈬⃝╀ */(i).spr_uFE3C__u2541_/* $VF was: spr︼╁ */(this.spr_u203C_);
   }

   public void setPdfImage(int i, sprrin sprrin) throws DataException {
      this.setObject(i, sprrin);
   }

   public int getInt(int i) throws DataException {
      Number a;
      return (a = this.spr_u2523__u2540_/* $VF was: spr┣╀ */(i)) != null ? a.intValue() : 0;
   }

   public String getString(int i) throws DataException {
      return this.spr_u322C__u20DD__u2540_/* $VF was: spr㈬⃝╀ */(i).spr_u2542__u2440_/* $VF was: spr╂⑀ */(this.spr_u203C_);
   }

   public short getShort(int i) throws DataException {
      Number a;
      return (a = this.spr_u2523__u2540_/* $VF was: spr┣╀ */(i)) != null ? a.shortValue() : 0;
   }

   public Timestamp getTimestamp(int i) throws DataException {
      java.util.Date a;
      return (a = this.getDateTime(i)) != null ? new Timestamp(a.getTime()) : null;
   }

   public void setDouble(int i, double d0) throws DataException {
      this.setObject(i, new Double(d0));
   }

   public byte getByte(String s) throws DataException {
      return this.getByte(this.spr_u215D__u2540_/* $VF was: spr⅝╀ */(s));
   }

   public Time getTime(String s) throws DataException {
      return this.getTime(this.spr_u215D__u2540_/* $VF was: spr⅝╀ */(s));
   }

   public double getDouble(String s) throws DataException {
      return this.getDouble(this.spr_u215D__u2540_/* $VF was: spr⅝╀ */(s));
   }

   public void setString(String s, String s1) throws DataException {
      this.spr_u2326__u2541_/* $VF was: spr⌦╁ */(s).spr_u251E__u2541_/* $VF was: spr┞╁ */(this.spr_u203C_, s1);
   }

   public Object[] getArrayList() throws DataException {
      int a;
      Object[] aobject1 = new Object[a = this.spr_u201D_.getColumns().size()];
      boolean flag = true;
      Object[] aobject = aobject1;

      int ax;
      for (int k = ax = 0; k < a; k = ax) {
         int l = ax;
         flag = (boolean)this.getObject(ax);
         ax++;
         aobject[l] = flag;
      }

      return aobject;
   }

   public void setTimestamp(String s, Timestamp timestamp) throws DataException {
      this.setObject(s, timestamp);
   }

   public boolean getBoolean(int i) throws DataException {
      Object a;
      if ((a = this.getObject(i)) == null) {
         return false;
      } else if (a instanceof Boolean) {
         return (Boolean)a;
      } else if (a instanceof Number) {
         return ((Number)a).doubleValue() != 0.0;
      } else {
         throw new DataException(sprjgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("栯弒轿捿锊诲)丐胮轱捱戍qr|qv|}籦垘"));
      }
   }

   public void setLong(int i, long j) throws DataException {
      this.setObject(i, new Long(j));
   }

   public byte[] getBytes(String s) throws DataException {
      return this.getBytes(this.spr_u215D__u2540_/* $VF was: spr⅝╀ */(s));
   }

   public DataTable getTable() {
      return this.spr_u201D_;
   }

   public void spr_u3004__u2540_/* $VF was: spr〄╀ */(DataTable datatable) {
      this.spr_u201D_ = datatable;
   }

   public void setFloat(int i, float f) throws DataException {
      this.setObject(i, new Float(f));
   }

   public void setDateTime(int i, java.util.Date date) throws DataException {
      this.setObject(i, date);
   }

   public Time getTime(int i) throws DataException {
      java.util.Date a;
      return (a = this.getDateTime(i)) != null ? new Time(a.getTime()) : null;
   }

   public void setDate(int i, Date date) throws DataException {
      this.setObject(i, date);
   }

   public Date getDate(int i) throws DataException {
      java.util.Date a;
      return (a = this.getDateTime(i)) != null ? new Date(a.getTime()) : null;
   }

   public void setInt(String s, int i) throws DataException {
      this.setObject(s, new Integer(i));
   }

   public void setBigDecimal(String s, BigDecimal bigdecimal) throws DataException {
      this.setObject(s, bigdecimal);
   }

   public BigDecimal getBigDecimal(int i) throws DataException {
      Number a;
      if ((a = this.spr_u2523__u2540_/* $VF was: spr┣╀ */(i)) == null || a instanceof BigDecimal) {
         return (BigDecimal)a;
      } else {
         return a instanceof Number ? new BigDecimal(a.doubleValue()) : null;
      }
   }

   public void setTimestamp(int i, Timestamp timestamp) throws DataException {
      this.setObject(i, timestamp);
   }

   public boolean getBoolean(String s) throws DataException {
      return this.getBoolean(this.spr_u215D__u2540_/* $VF was: spr⅝╀ */(s));
   }

   public String getString(String s) throws DataException {
      return this.spr_u2326__u2541_/* $VF was: spr⌦╁ */(s).spr_u2542__u2440_/* $VF was: spr╂⑀ */(this.spr_u203C_);
   }

   public short getShort(String s) throws DataException {
      return this.getShort(this.spr_u215D__u2540_/* $VF was: spr⅝╀ */(s));
   }

   public void setDouble(String s, double d0) throws DataException {
      this.setObject(s, new Double(d0));
   }

   public void setObject(String s, Object object) throws DataException {
      this.spr_u2326__u2541_/* $VF was: spr⌦╁ */(s).spr_u2532__u2541_/* $VF was: spr┲╁ */(this.spr_u203C_, object);
   }

   public void setBytes(String s, byte[] abyte) throws DataException {
      this.setObject(s, abyte);
   }

   public java.util.Date getDateTime(int i) throws DataException {
      Object a;
      if ((a = this.getObject(i)) == null) {
         return (java.util.Date)a;
      }

      if (a instanceof Number) {
         return new java.util.Date(((Number)a).longValue());
      }

      if (a instanceof java.util.Date) {
         return (java.util.Date)a;
      }

      if (a instanceof String) {
         try {
            return new java.util.Date(a.toString());
         } catch (Exception exception) {
            return null;
         }
      } else {
         throw new DataException(
            sprksf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0017%\b78%\b0><\u0018!\u000b0\u0012+\u0015~輗挦剋.\u001a2\u001aj\u000e0\u0012(U \u001a0\u001e桸彴镝讔e")
         );
      }
   }

   public void setShort(String s, short i) throws DataException {
   }

   public int getInt(String s) throws DataException {
      return this.getInt(this.spr_u215D__u2540_/* $VF was: spr⅝╀ */(s));
   }

   public boolean isNull(String s) throws DataException {
      return this.spr_u2326__u2541_/* $VF was: spr⌦╁ */(s).spr_uFE3C__u2541_/* $VF was: spr︼╁ */(this.spr_u203C_);
   }

   public void setShort(int i, short j) throws Exception {
      this.setObject(i, new Short((short)j));
   }

   public void setObject(int i, Object object) throws DataException {
      this.spr_u322C__u20DD__u2540_/* $VF was: spr㈬⃝╀ */(i).spr_u2532__u2541_/* $VF was: spr┲╁ */(this.spr_u203C_, object);
   }

   public void setByte(int i, byte[] abyte) throws DataException {
      this.setObject(i, abyte);
   }

   public java.util.Date spr_u250C__u2541_/* $VF was: spr┌╁ */(String s) throws DataException {
      return this.getDate(this.spr_u215D__u2540_/* $VF was: spr⅝╀ */(s));
   }

   public DataRow(DataTable datatable, int i) {
      this.spr_u201D_ = datatable;
      this.spr_u203C_ = i;
   }

   public synchronized Object getObject(String s) throws DataException {
      return this.spr_u2326__u2541_/* $VF was: spr⌦╁ */(s).spr_u2102__u222B_/* $VF was: sprℂ∫ */(this.spr_u203C_);
   }

   public BigDecimal getBigDecimal(String s) throws DataException {
      return this.getBigDecimal(this.spr_u215D__u2540_/* $VF was: spr⅝╀ */(s));
   }

   public void setBytes(int i, byte[] abyte) throws DataException {
      this.setObject(i, abyte);
   }

   public double getDouble(int i) throws DataException {
      Number a;
      return (a = this.spr_u2523__u2540_/* $VF was: spr┣╀ */(i)) != null ? a.doubleValue() : 0.0;
   }

   public void setDateTime(String s, java.util.Date date) throws DataException {
      this.setObject(s, date);
   }

   private int spr_u215D__u2540_(String arg0) {
      return this.getTable().getColumns().getColumnIndex(arg0);
   }

   private synchronized Number spr_u2523__u2540_(int i) throws DataException {
      Object a;
      if ((a = this.getObject(i)) != null && !(a instanceof BigDecimal) && !(a instanceof Number)) {
         if (a instanceof Boolean) {
            return new Integer((Boolean)a ? 1 : 0);
         } else {
            return (Number)(a instanceof String ? new BigDecimal((String)a) : Double.valueOf(a.toString()));
         }
      } else {
         return (Number)a;
      }
   }

   private DataColumn spr_u322C__u20DD__u2540_(int arg0) {
      return this.getTable().getColumns().get(arg0);
   }

   private DataColumn spr_u2326__u2541_(String arg0) {
      return this.getTable().getColumns().get(arg0);
   }
}
