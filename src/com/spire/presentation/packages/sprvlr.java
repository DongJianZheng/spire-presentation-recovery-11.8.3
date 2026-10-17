package com.spire.presentation.packages;

import com.spire.presentation.data.table.DataException;
import com.spire.presentation.data.table.DataTypes;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Base64;

public class sprvlr {
   private Object[] spr_u2020_;
   private Object spr_u2026_;
   public static int spr_u203C_ = 30;
   private int spr_u201D_;
   private String spr_u2031_;

   public void spr_u2530__u2541_/* $VF was: spr┰╁ */(Object object) {
      this.spr_u2026_ = object;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public String spr_u2542__u2440_/* $VF was: spr╂⑀ */(int i) throws DataException {
      Object a;
      try {
         if ((a = this.spr_u2102__u222B_/* $VF was: sprℂ∫ */(i)) == null) {
            return null;
         }
      } catch (Exception exception4) {
         exception4.printStackTrace();
         throw new DataException(exception4.getMessage());
      }

      label65: {
         label64: {
            label63: {
               label62: {
                  Object object1;
                  try {
                     switch (this.spr_u201D_) {
                        case 8:
                           object1 = a;
                           break;
                        case 9:
                           break label63;
                        case 10:
                           break label64;
                        case 11:
                        default:
                           break label62;
                        case 12:
                           break label65;
                     }
                  } catch (Exception exception6) {
                     exception6.printStackTrace();
                     throw new DataException(exception6.getMessage());
                  }

                  while (true) {
                     try {
                        if (true) {
                           Date date = (Date)object1;
                           return new SimpleDateFormat("yyyy-MM-dd").format(date);
                        }
                     } catch (Exception exception5) {
                        exception5.printStackTrace();
                        throw new DataException(exception5.getMessage());
                     }
                  }
               }

               try {
                  return a.toString();
               } catch (Exception exception3) {
                  exception3.printStackTrace();
                  throw new DataException(exception3.getMessage());
               }
            }

            try {
               Time time = (Time)a;
               return new SimpleDateFormat(sprqufa.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u0017V2\u0001e\u001f,")).format(time);
            } catch (Exception exception2) {
               exception2.printStackTrace();
               throw new DataException(exception2.getMessage());
            }
         }

         try {
            Timestamp timestamp = (Timestamp)a;
            return new SimpleDateFormat(spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("5V5Vab\u0001\u0002(Klg\u0004\u0015!Bv\\?")).format(timestamp);
         } catch (Exception exception1) {
            exception1.printStackTrace();
            throw new DataException(exception1.getMessage());
         }
      }

      try {
         byte[] abyte = (byte[])a;
         return Base64.getEncoder().encodeToString(abyte);
      } catch (Exception exception) {
         exception.printStackTrace();
         throw new DataException(exception.getMessage());
      }
   }

   public boolean spr_uFE3C__u2541_/* $VF was: spr︼╁ */(int i) {
      return this.spr_u2020_[i] == null;
   }

   public void spr_u2502__u2540_/* $VF was: spr│╀ */(Class oclass) {
      int i = 0;
      byte b0;
      sprvlr sprvlr;
      if (oclass == Object.class) {
         b0 = 0;
         sprvlr = this;
      } else if (oclass == String.class) {
         b0 = 1;
         sprvlr = this;
      } else if (oclass == Boolean.class || oclass == boolean.class) {
         b0 = 2;
         sprvlr = this;
      } else if (oclass == Short.class) {
         b0 = 3;
         sprvlr = this;
      } else if (oclass == Integer.class || oclass == int.class) {
         b0 = 4;
         sprvlr = this;
      } else if (oclass == Long.class || oclass == sprxrja.class || oclass == long.class) {
         b0 = 5;
         sprvlr = this;
      } else if (oclass == BigDecimal.class) {
         b0 = 13;
         sprvlr = this;
      } else if (oclass == Float.class) {
         b0 = 6;
         sprvlr = this;
      } else if (oclass == Double.class) {
         b0 = 7;
         sprvlr = this;
      } else if (oclass == Date.class) {
         b0 = 8;
         sprvlr = this;
      } else if (oclass == Time.class) {
         b0 = 9;
         sprvlr = this;
      } else if (oclass == Timestamp.class) {
         b0 = 10;
         sprvlr = this;
      } else if (oclass == Byte.class) {
         b0 = 11;
         sprvlr = this;
      } else if (oclass == Byte[].class) {
         b0 = 12;
         sprvlr = this;
      } else {
         b0 = 0;
         sprvlr = this;
      }

      sprvlr.spr_u25A9__u2540_/* $VF was: spr▩╀ */(b0);
   }

   public void spr_u2520__u2541_/* $VF was: spr┠╁ */(String s) {
      this.spr_u2031_ = s;
   }

   public int spr_u2504__uFE34_/* $VF was: spr┄︴ */() {
      return this.spr_u201D_;
   }

   public void spr_u25A9__u2540_/* $VF was: spr▩╀ */(int i) {
      this.spr_u201D_ = i;
   }

   public sprvlr() {
      this(0);
   }

   public Object spr_u258F__u232E_/* $VF was: spr▏⌮ */() {
      return this.spr_u2026_;
   }

   public synchronized void spr_u2532__u2541_(int arg0, java.lang.Object arg1) throws com.spire.presentation.data.table.DataException {
      try {
         java.lang.Object recoveredValue0 = null;
         if (arg1 != null) {
            boolean recoveredValue1 = ((java.lang.Object)(arg1) instanceof java.lang.String);
            if (!((recoveredValue1 ? 1 : 0) == 0)) {
               java.lang.String recoveredValue2 = (java.lang.String)((java.lang.Object)(arg1));
               ((com.spire.presentation.packages.sprvlr)(this)).spr_u251E__u2541_((int)(arg0), (java.lang.String)(recoveredValue2));
               return;
            }
            int recoveredValue3 = ((com.spire.presentation.packages.sprvlr)(this)).spr_u201D_;
            switch (recoveredValue3) {
               case 0: {
               java.lang.Object recoveredValue4 = (java.lang.Object)((java.lang.Object)(recoveredValue0));
               java.lang.Object recoveredValue5 = (java.lang.Object)(arg1);
               looprecoveredValue6: while (true) {
                  if (0 != 0) {
                     java.lang.Object recoveredValue7 = (java.lang.Object)((java.lang.Object)(recoveredValue4));
                     java.lang.Object recoveredValue8 = (java.lang.Object)(recoveredValue5);
                     recoveredValue4 = recoveredValue7;
                     recoveredValue5 = recoveredValue8;
                     continue looprecoveredValue6;
                  } else {
                     java.lang.Object recoveredValue9 = recoveredValue5;
                     java.lang.Object[] recoveredValue10 = ((com.spire.presentation.packages.sprvlr)(this)).spr_u2020_;
                     ((java.lang.Object[])(recoveredValue10))[arg0] = recoveredValue9;
                     return;
                  }
               }
               }
               case 1: {
               java.lang.String recoveredValue11 = ((java.lang.Object)(arg1)).toString();
               java.lang.String recoveredValue12 = recoveredValue11;
               java.lang.Object[] recoveredValue13 = ((com.spire.presentation.packages.sprvlr)(this)).spr_u2020_;
               ((java.lang.Object[])(recoveredValue13))[arg0] = recoveredValue12;
               return;
               }
               case 2: {
               java.lang.Boolean recoveredValue14 = this.spr_u2528__u2540_((java.lang.Object)(arg1));
               java.lang.Boolean recoveredValue15 = recoveredValue14;
               java.lang.Object[] recoveredValue16 = ((com.spire.presentation.packages.sprvlr)(this)).spr_u2020_;
               ((java.lang.Object[])(recoveredValue16))[arg0] = recoveredValue15;
               return;
               }
               case 3: {
               java.lang.Number recoveredValue17 = this.spr_u254B__u2540_((java.lang.Object)(arg1));
               java.lang.Number recoveredValue18 = recoveredValue17;
               java.lang.Short recoveredValue21 = new java.lang.Short((short)((((java.lang.Number)(recoveredValue18)).shortValue())));
               java.lang.Short recoveredValue22 = recoveredValue21;
               java.lang.Object[] recoveredValue23 = ((com.spire.presentation.packages.sprvlr)(this)).spr_u2020_;
               ((java.lang.Object[])(recoveredValue23))[arg0] = recoveredValue22;
               return;
               }
               case 4: {
               java.lang.Number recoveredValue24 = this.spr_u254B__u2540_((java.lang.Object)(arg1));
               java.lang.Number recoveredValue25 = recoveredValue24;
               java.lang.Integer recoveredValue28 = new java.lang.Integer((int)((((java.lang.Number)(recoveredValue25)).intValue())));
               java.lang.Integer recoveredValue29 = recoveredValue28;
               java.lang.Object[] recoveredValue30 = ((com.spire.presentation.packages.sprvlr)(this)).spr_u2020_;
               ((java.lang.Object[])(recoveredValue30))[arg0] = recoveredValue29;
               return;
               }
               case 5: {
               java.lang.Number recoveredValue31 = this.spr_u254B__u2540_((java.lang.Object)(arg1));
               java.lang.Number recoveredValue32 = recoveredValue31;
               java.lang.Long recoveredValue35 = new java.lang.Long((long)((((java.lang.Number)(recoveredValue32)).longValue())));
               java.lang.Long recoveredValue36 = recoveredValue35;
               java.lang.Object[] recoveredValue37 = ((com.spire.presentation.packages.sprvlr)(this)).spr_u2020_;
               ((java.lang.Object[])(recoveredValue37))[arg0] = recoveredValue36;
               return;
               }
               case 6: {
               java.lang.Number recoveredValue38 = this.spr_u254B__u2540_((java.lang.Object)(arg1));
               java.lang.Number recoveredValue39 = recoveredValue38;
               java.lang.Float recoveredValue42 = new java.lang.Float((float)((((java.lang.Number)(recoveredValue39)).floatValue())));
               java.lang.Float recoveredValue43 = recoveredValue42;
               java.lang.Object[] recoveredValue44 = ((com.spire.presentation.packages.sprvlr)(this)).spr_u2020_;
               ((java.lang.Object[])(recoveredValue44))[arg0] = recoveredValue43;
               return;
               }
               case 7: {
               java.lang.Number recoveredValue45 = this.spr_u254B__u2540_((java.lang.Object)(arg1));
               java.lang.Number recoveredValue46 = recoveredValue45;
               java.lang.Float recoveredValue49 = new java.lang.Float((double)((((java.lang.Number)(recoveredValue46)).doubleValue())));
               java.lang.Float recoveredValue50 = recoveredValue49;
               java.lang.Object[] recoveredValue51 = ((com.spire.presentation.packages.sprvlr)(this)).spr_u2020_;
               ((java.lang.Object[])(recoveredValue51))[arg0] = recoveredValue50;
               return;
               }
               case 8: {
               java.util.Date recoveredValue52 = this.spr_u2030__u2541_((java.lang.Object)(arg1));
               java.util.Date recoveredValue53 = recoveredValue52;
               java.sql.Date recoveredValue56 = new java.sql.Date((long)((((java.util.Date)(recoveredValue53)).getTime())));
               java.sql.Date recoveredValue57 = recoveredValue56;
               java.lang.Object[] recoveredValue58 = ((com.spire.presentation.packages.sprvlr)(this)).spr_u2020_;
               ((java.lang.Object[])(recoveredValue58))[arg0] = recoveredValue57;
               return;
               }
               case 9: {
               java.util.Date recoveredValue59 = this.spr_u2030__u2541_((java.lang.Object)(arg1));
               java.util.Date recoveredValue60 = recoveredValue59;
               java.sql.Time recoveredValue63 = new java.sql.Time((long)((((java.util.Date)(recoveredValue60)).getTime())));
               java.sql.Time recoveredValue64 = recoveredValue63;
               java.lang.Object[] recoveredValue65 = ((com.spire.presentation.packages.sprvlr)(this)).spr_u2020_;
               ((java.lang.Object[])(recoveredValue65))[arg0] = recoveredValue64;
               return;
               }
               case 10: {
               java.util.Date recoveredValue66 = this.spr_u2030__u2541_((java.lang.Object)(arg1));
               java.util.Date recoveredValue67 = recoveredValue66;
               java.sql.Timestamp recoveredValue70 = new java.sql.Timestamp((long)((((java.util.Date)(recoveredValue67)).getTime())));
               java.sql.Timestamp recoveredValue71 = recoveredValue70;
               java.lang.Object[] recoveredValue72 = ((com.spire.presentation.packages.sprvlr)(this)).spr_u2020_;
               ((java.lang.Object[])(recoveredValue72))[arg0] = recoveredValue71;
               return;
               }
               case 11: {
               java.lang.Number recoveredValue73 = this.spr_u254B__u2540_((java.lang.Object)(arg1));
               java.lang.Number recoveredValue74 = recoveredValue73;
               java.lang.Byte recoveredValue77 = new java.lang.Byte((byte)((((java.lang.Number)(recoveredValue74)).byteValue())));
               java.lang.Byte recoveredValue78 = recoveredValue77;
               java.lang.Object[] recoveredValue79 = ((com.spire.presentation.packages.sprvlr)(this)).spr_u2020_;
               ((java.lang.Object[])(recoveredValue79))[arg0] = recoveredValue78;
               return;
               }
               case 12: {
               byte[] recoveredValue80 = this.spr_u25A7__u2540_((java.lang.Object)(arg1));
               byte[] recoveredValue81 = recoveredValue80;
               java.lang.Object[] recoveredValue82 = ((com.spire.presentation.packages.sprvlr)(this)).spr_u2020_;
               ((java.lang.Object[])(recoveredValue82))[arg0] = recoveredValue81;
               return;
               }
               case 13: {
               java.lang.Number recoveredValue83 = this.spr_u254B__u2540_((java.lang.Object)(arg1));
               java.lang.Number recoveredValue84 = recoveredValue83;
               java.math.BigDecimal recoveredValue87 = new java.math.BigDecimal((java.lang.String)((((java.lang.Object)(recoveredValue84)).toString())));
               java.math.BigDecimal recoveredValue88 = recoveredValue87;
               java.lang.Object[] recoveredValue89 = ((com.spire.presentation.packages.sprvlr)(this)).spr_u2020_;
               ((java.lang.Object[])(recoveredValue89))[arg0] = recoveredValue88;
               return;
               }
               default: {
               java.lang.Object recoveredValue90 = arg1;
               java.lang.Object[] recoveredValue91 = ((com.spire.presentation.packages.sprvlr)(this)).spr_u2020_;
               ((java.lang.Object[])(recoveredValue91))[arg0] = recoveredValue90;
               return;
               }
            }
         } else {
            java.lang.Object recoveredValue92 = null;
            java.lang.Object[] recoveredValue93 = ((com.spire.presentation.packages.sprvlr)(this)).spr_u2020_;
            ((java.lang.Object[])(recoveredValue93))[arg0] = recoveredValue92;
            return;
         }
      } catch (java.lang.Exception recoveredValue94) {
         ((java.lang.Exception)(recoveredValue94)).printStackTrace();
         com.spire.presentation.data.table.DataException recoveredValue97 = new com.spire.presentation.data.table.DataException((java.lang.String)((((java.lang.Exception)(recoveredValue94)).getMessage())));
         throw recoveredValue97;
      }
   }

   public String spr_u2590__u2540_/* $VF was: spr▐╀ */() {
      return this.spr_u2031_;
   }

   public synchronized Object spr_u2102__u222B_/* $VF was: sprℂ∫ */(int i) throws DataException {
      return this.spr_u2020_[i];
   }

   public sprvlr(int i) {
      if (!DataTypes.spr_u2530__u2540_/* $VF was: spr┰╀ */(i)) {
         i = 0;
      }

      Object[] aobject = new Object[spr_u203C_];
      boolean flag = true;
      this.spr_u2020_ = aobject;
      this.spr_u201D_ = i;
      this.spr_u2031_ = DataTypes.getDataTypeName(i);
   }

   public void spr_u250F__u2541_/* $VF was: spr┏╁ */() {
      this.spr_u2020_ = null;
      Object[] aobject = new Object[spr_u203C_];
      boolean flag = true;
      this.spr_u2020_ = aobject;
   }

   public void spr_u251E__u2541_/* $VF was: spr┞╁ */(int i, String s) throws DataException {
      try {
         Object a;
         sprvlr sprvlr;
         switch (this.spr_u201D_) {
            case 0:
            case 1:

               a = s;
               sprvlr = this;
               break;
            case 2:
               a = Boolean.valueOf(s);
               sprvlr = this;
               break;
            case 3:
               a = Short.valueOf(s);
               sprvlr = this;
               break;
            case 4:
               a = Integer.valueOf(s);
               sprvlr = this;
               break;
            case 5:
            case 13:
               a = Long.valueOf(s);
               sprvlr = this;
               break;
            case 6:
               a = Float.valueOf(s);
               sprvlr = this;
               break;
            case 7:
               a = Double.valueOf(s);
               sprvlr = this;
               break;
            case 8:
               a = Date.valueOf(s);
               sprvlr = this;
               break;
            case 9:
               a = Time.valueOf(s);
               sprvlr = this;
               break;
            case 10:
               a = Timestamp.valueOf(s);
               sprvlr = this;
               break;
            case 11:
               a = Byte.valueOf(s);
               sprvlr = this;
               break;
            case 12:
               a = Base64.getDecoder().decode(s);
               sprvlr = this;
               break;
            default:
               a = s;
               sprvlr = this;
         }

         sprvlr.spr_u2020_[i] = a;
      } catch (Exception exception) {
         exception.printStackTrace();
         throw new DataException(exception.getMessage());
      }
   }

   public void spr_u2501__u2540_/* $VF was: spr━╀ */(int i) {
      if (i >= this.spr_u2020_.length) {
         int j;
         Object[] aobject1 = new Object[j = i + spr_u203C_];
         boolean flag = true;
         Object[] aobject = aobject1;
         System.arraycopy(this.spr_u2020_, 0, aobject, 0, this.spr_u2020_.length);
         this.spr_u2020_ = null;
         this.spr_u2020_ = aobject;
      }
   }

   private Number spr_u254B__u2540_(Object obj) throws DataException {
      try {
         return (Number)(obj instanceof Number ? (Number)obj : new Double(obj.toString()));
      } catch (Exception a) {
         a.printStackTrace();
         throw new DataException((new StringBuilder()).insert(0, sprqufa.spr_u2156__u201C_("\u001c\u0000>\u001f,/>\u001f+)'\u000f:\u001c+\u00050\u0002e")).append(obj.toString()).toString());
      }
   }

   private java.util.Date spr_u2030__u2541_(Object obj) throws DataException {
      if (obj instanceof java.util.Date) {
         return (java.util.Date)obj;
      } else if (obj instanceof Number) {
         return new java.util.Date(((Number)obj).longValue());
      } else {
         throw new DataException((new StringBuilder()).insert(0, spruwf.spr_u2156__u201C_("\u000fC-\\?l-\\8j4L)_8F#Av")).append(obj.toString()).toString());
      }
   }

   private byte[] spr_u25A7__u2540_(java.lang.Object arg0) throws com.spire.presentation.data.table.DataException {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof byte[]);
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         byte[] recoveredValue1 = (byte[])((java.lang.Object)(arg0));
         byte[] recoveredValue2 = (byte[])((java.lang.Object)(recoveredValue1));
         return (byte[])(recoveredValue2);
      }
      com.spire.presentation.data.table.DataException recoveredValue12 = new com.spire.presentation.data.table.DataException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spruwf.spr_u2156__u201C_((java.lang.String)(("\u000fC-\\?l-\\8j4L)_8F#Av"))))))))).append((java.lang.String)((((java.lang.Object)(arg0)).toString())))))).toString())));
      throw recoveredValue12;
   }

   private java.lang.Boolean spr_u2528__u2540_(java.lang.Object arg0) throws com.spire.presentation.data.table.DataException {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof java.lang.Boolean);
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         java.lang.Boolean recoveredValue1 = (java.lang.Boolean)((java.lang.Object)(arg0));
         return (java.lang.Boolean)(recoveredValue1);
      }
      boolean recoveredValue2 = ((java.lang.Object)(arg0) instanceof java.lang.Number);
      if (!((recoveredValue2 ? 1 : 0) == 0)) {
         java.lang.Number recoveredValue4;
         double recoveredValue5;
         int recoveredValue6;
         int recoveredValue10;
         java.lang.Boolean recoveredValue11 = new java.lang.Boolean((switch (0) { default -> {
            recoveredValue4 = (java.lang.Number)((java.lang.Object)(arg0));
            recoveredValue5 = ((java.lang.Number)(recoveredValue4)).doubleValue();
            recoveredValue6 = (recoveredValue5 > 0.0D ? 1 : recoveredValue5 == 0.0D ? 0 : -1);
            joinrecoveredValue7: {
   if (recoveredValue6 == 0) {
            recoveredValue10 = (int)(0);
            break joinrecoveredValue7;
         } else {
            recoveredValue10 = (int)(1);
            break joinrecoveredValue7;
         }
         }
            yield (boolean)(((recoveredValue10 & 1) != 0));
         } }));
         return (java.lang.Boolean)(recoveredValue11);
      }
      com.spire.presentation.data.table.DataException recoveredValue21 = new com.spire.presentation.data.table.DataException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqufa.spr_u2156__u201C_((java.lang.String)(("\u001c\u0000>\u001f,/>\u001f+)'\u000f:\u001c+\u00050\u0002e"))))))))).append((java.lang.String)((((java.lang.Object)(arg0)).toString())))))).toString())));
      throw recoveredValue21;
   }
}
