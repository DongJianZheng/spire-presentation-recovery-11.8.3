package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.HashSet;

public final class spresca {
   private static final HashSet<Class<?>> spr_u201D_ = new HashSet<>();
   private static final HashMap<Class, sprbca> spr_u2031_ = new HashMap<>();

   public static float spr_u25A9__u2157_/* $VF was: spr▩⅗ */(Object object, int i) {
      switch (i) {
         case 1:
         case 2:
         case 3:
         default:
            throw new sprkfja();
         case 4:

            return ((Character)object).charValue();
         case 5:
            return ((Byte)object).floatValue();
         case 6:
            return (Byte)object & 0xFF;
         case 7:
            return ((Short)object).floatValue();
         case 8:
            return (Integer)object & 65535;
         case 9:
            return ((Integer)object).floatValue();
         case 10:
            return (float)((Long)object & 4294967295L);
         case 11:
            return ((Long)object).floatValue();
         case 12:
            return new sprvfha((Long)object).floatValue();
         case 13:
            return (Float)object;
         case 14:
            return ((Double)object).floatValue();
         case 15:
            return sprxrja.spr_u215C__u233E__uFEFF__u2014_/* $VF was: spr⅜⌾﻿— */(((sprxrja)object).spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      }
   }

   public static <T> T spr_u2513__u2158_/* $VF was: spr┓⅘ */(T object, sprlha<T> sprlha) {
      return (T)(object != null ? object : sprlha.spr_u322F__u20E0__u00AE_/* $VF was: spr㈯⃠® */());
   }

   public static sprvfia spr_u258F__u2157_/* $VF was: spr▏⅗ */(Class<?> oclass) {
      return sprzkia.spr_u258F__u2157_/* $VF was: spr▏⅗ */(oclass);
   }

   public static short spr_u2158__u2157_/* $VF was: spr⅘⅗ */(Object object, int i) {
      switch (i) {
         case 1:
         case 2:
         case 3:
         default:
            throw new sprkfja();
         case 4:

            return (short)((Character)object).charValue();
         case 5:
            return ((Byte)object).shortValue();
         case 6:
            return (short)((Byte)object & 0xFF);
         case 7:
            return (Short)object;
         case 8:
            return (short)((Integer)object & 65535);
         case 9:
            return ((Integer)object).shortValue();
         case 10:
            return (short)((Long)object & 65535L);
         case 11:
            return ((Long)object).shortValue();
         case 12:
            return ((Long)object).shortValue();
         case 13:
            float f;
            if (!sprpaia.spr_u215F__u21C6__uFEFF__u2014_/* $VF was: spr⅟⇆﻿— */(f = (Float)object) && !sprpaia.spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f)) {
               if (f > 2.1474836E9F) {
                  return 0;
               }

               return (short)((long)f & 65535L);
            }

            return 0;
         case 14:
            double d0;
            if (!sprssja.spr_u2122__u233C__uFEFF__u2014_/* $VF was: spr™⌼﻿— */(d0 = (Double)object) && !sprssja.spr_u2544__u233C__uFEFF__u2014_/* $VF was: spr╄⌼﻿— */(d0)) {
               if (d0 > 2.147483647E9) {
                  return 0;
               }

               return (short)d0;
            }

            return 0;
         case 15:
            return sprxrja.spr_u2502__u2440__uFEFF__u2014_/* $VF was: spr│⑀﻿— */(((sprxrja)object).spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      }
   }

   public static <T> T spr_u2517__u2158_/* $VF was: spr┗⅘ */(Object object, Class<T> oclass) {
      if (object == null) {
         throw new sprdmia();
      }

      try {
         return (T)object;
      } catch (ClassCastException classcastexception) {
         throw new sprkfja(classcastexception.getMessage());
      }
   }

   public static <T> boolean spr_u2533__u2157_/* $VF was: spr┳⅗ */(Object object, Class<T> oclass) {
      if (object == null) {
         return false;
      }

      if (oclass == null) {
         throw new IllegalStateException(sprsnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("UWQK\u0001M@@\u0006Z\u0001LD\u000eO[MB"));
      }

      if (oclass == sprvvja.class) {
         return spr_u3004__u2157_/* $VF was: spr〄⅗ */(object);
      }

      if (oclass.isArray()) {
         return spr_u251A__u2157_/* $VF was: spr┚⅗ */(object, oclass);
      }

      Class oclass1 = oclass.isPrimitive() ? sprwgga.spr_u252E__u2042__uFEFF__u2014_/* $VF was: spr┮⁂﻿— */(oclass) : oclass;
      return oclass1.isInstance(object);
   }

   private static boolean spr_u3004__u2157_(Object value) {
      return sprvvja.class.isInstance(value) || value.getClass().isArray();
   }

   private static boolean spr_u251A__u2157_(Object value, Class<?> arrayType) {
      if (sprvvja.class.isInstance(value)) value = sprvvja.spr_u3028__u2449__uFEFF__u2014_((sprvvja)value);
      return value.getClass().isArray() && arrayType.isInstance(value);
   }

   private static sprvvja spr_u2540__u2157_(Object value) {
      if (sprvvja.class.isInstance(value)) return (sprvvja)value;
      return value.getClass().isArray() ? sprvvja.spr_u2243__u2158_(value) : null;
   }

   private static Object spr_u2506__u2157_(Object value, Class<?> arrayType) {
      if (sprvvja.class.isInstance(value)) value = sprvvja.spr_u3028__u2449__uFEFF__u2014_((sprvvja)value);
      return value.getClass().isArray() && arrayType.isInstance(value) ? value : null;
   }

   private static sprbca spr_u215B__u2157_(Class<?> type) {
      synchronized (spr_u2031_) { return spr_u2031_.get(type); }
   }

   public static byte spr_uFEFF__u2014__u2158_/* $VF was: spr﻿—⅘ */(Object object, int i) {
      switch (i) {
         case 1:
         case 2:
         case 3:
         default:
            throw new sprkfja();
         case 4:

            return (byte)((Character)object).charValue();
         case 5:
         case 6:
            return (Byte)object;
         case 7:
            return ((Short)object).byteValue();
         case 8:
            return (byte)((Integer)object & 65535);
         case 9:
            return ((Integer)object).byteValue();
         case 10:
            return (byte)((Long)object & 4294967295L);
         case 11:
            return ((Long)object).byteValue();
         case 12:
            return ((Long)object).byteValue();
         case 13:
            float f;
            if (!sprpaia.spr_u215F__u21C6__uFEFF__u2014_/* $VF was: spr⅟⇆﻿— */(f = (Float)object) && !sprpaia.spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f)) {
               if (f > 2.1474836E9F) {
                  return 0;
               }

               return (byte)((long)f & 255L);
            }

            return 0;
         case 14:
            double d0;
            if (!sprssja.spr_u2122__u233C__uFEFF__u2014_/* $VF was: spr™⌼﻿— */(d0 = (Double)object) && !sprssja.spr_u2544__u233C__uFEFF__u2014_/* $VF was: spr╄⌼﻿— */(d0)) {
               if (d0 > 2.147483647E9) {
                  return 0;
               }

               return (byte)d0;
            }

            return 0;
         case 15:
            return sprxrja.spr_u2158__u233E__uFEFF__u2014_/* $VF was: spr⅘⌾﻿— */(((sprxrja)object).spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      }
   }

   public static sprxrja spr_u232C__u2158_/* $VF was: spr⌬⅘ */(Object object, int i) {
      switch (i) {
         case 1:
         case 2:
         case 3:
         default:
            throw new sprkfja();
         case 4:

            return sprxrja.spr_u2532__u2440__uFEFF__u2014_/* $VF was: spr┲⑀﻿— */((Character)object);
         case 5:
            return sprxrja.spr_u2031__u2440__uFEFF__u2014_/* $VF was: spr‱⑀﻿— */((Byte)object);
         case 6:
            return sprxrja.spr_u2158__u2440__uFEFF__u2014_/* $VF was: spr⅘⑀﻿— */((Byte)object);
         case 7:
            return sprxrja.spr_u2587__u2440__uFEFF__u2014_/* $VF was: spr▇⑀﻿— */((Short)object);
         case 8:
            return sprxrja.spr_uFE3C__u2440__uFEFF__u2014_/* $VF was: spr︼⑀﻿— */((Integer)object);
         case 9:
            return sprxrja.spr_u253A__u2440__uFEFF__u2014_/* $VF was: spr┺⑀﻿— */((Integer)object);
         case 10:
            return sprxrja.spr_u232C__u2440__uFEFF__u2014_/* $VF was: spr⌬⑀﻿— */((Long)object);
         case 11:
            return sprxrja.spr_u257E__u2440__uFEFF__u2014_/* $VF was: spr╾⑀﻿— */((Long)object);
         case 12:
            return sprxrja.spr_u25A1__u2440__uFEFF__u2014_/* $VF was: spr□⑀﻿— */((Long)object);
         case 13:
            return sprxrja.spr_u258F__u233E__uFEFF__u2014_/* $VF was: spr▏⌾﻿— */((Float)object);
         case 14:
            return sprxrja.spr_u25A9__u233E__uFEFF__u2014_/* $VF was: spr▩⌾﻿— */((Double)object);
         case 15:
            return ((sprxrja)object).spr_u215C__u2530_/* $VF was: spr⅜┰ */();
      }
   }

   public static char spr_u2023__u2158_/* $VF was: spr‣⅘ */(Object object, int i) {
      switch (i) {
         case 1:
         case 2:
         case 3:
         default:
            throw new sprkfja();
         case 4:

            return (Character)object;
         case 5:
            return (char)((Byte)object).intValue();
         case 6:
            return (char)((Byte)object & 0xFF);
         case 7:
            return (char)((Short)object & 65535);
         case 8:
            return (char)((Integer)object).intValue();
         case 9:
            return (char)((Integer)object).intValue();
         case 10:
            return (char)((Long)object).intValue();
         case 11:
            return (char)((Long)object).intValue();
         case 12:
            return (char)((Long)object).intValue();
         case 13:
            float f;
            if (!sprpaia.spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f = (Float)object) && !sprpaia.spr_u215F__u21C6__uFEFF__u2014_/* $VF was: spr⅟⇆﻿— */(f)) {
               if (f > 4.2949673E9F) {
                  return '\u0000';
               }

               return (char)(Float.valueOf(f).longValue() & 65535L);
            }

            return '\u0000';
         case 14:
            double d0;
            if (!sprssja.spr_u2122__u233C__uFEFF__u2014_/* $VF was: spr™⌼﻿— */(d0 = (Double)object) && !sprssja.spr_u2544__u233C__uFEFF__u2014_/* $VF was: spr╄⌼﻿— */(d0)) {
               if (d0 >= 9.223372E18F) {
                  return '\u0000';
               }

               return (char)(Double.valueOf(d0).longValue() & 65535L);
            }

            return '\u0000';
         case 15:
            return sprxrja.spr_u25D1__u2440__uFEFF__u2014_/* $VF was: spr◑⑀﻿— */(((sprxrja)object).spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      }
   }

   public static Object spr_u2243__u2158_/* $VF was: spr≃⅘ */(Object object) {
      return object instanceof sprdyp ? ((sprdyp)object).spr_u215C__u2530_/* $VF was: spr⅜┰ */() : object;
   }

   public static long spr_u203B__u2158_/* $VF was: spr※⅘ */(Object object, int i) {
      switch (i) {
         case 1:
         case 2:
         case 3:
         default:
            throw new sprkfja();
         case 4:

            return ((Character)object).charValue();
         case 5:
            return ((Byte)object).longValue();
         case 6:
            return (Byte)object & 0xFF;
         case 7:
            return ((Short)object).longValue();
         case 8:
            return (Integer)object & 65535;
         case 9:
            return ((Integer)object).longValue();
         case 10:
            return (Long)object & 4294967295L;
         case 11:
            return (Long)object;
         case 12:
            return (Long)object;
         case 13:
            float f;
            if (!sprpaia.spr_u215F__u21C6__uFEFF__u2014_/* $VF was: spr⅟⇆﻿— */(f = (Float)object) && !sprpaia.spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f)) {
               double d2 = f > 0.0F ? Math.floor(f) : Math.ceil(f);
               if (d2 >= -9.223372E18 && d2 < 9.223372E18) return (long)d2;

               return Long.MIN_VALUE;
            }

            return Long.MIN_VALUE;
         case 14:
            double d0;
            if (!sprssja.spr_u2544__u233C__uFEFF__u2014_/* $VF was: spr╄⌼﻿— */(d0 = (Double)object) && !sprssja.spr_u2122__u233C__uFEFF__u2014_/* $VF was: spr™⌼﻿— */(d0)) {
               double d1 = d0 > 0.0 ? Math.floor(d0) : Math.ceil(d0);
               if (d1 >= -9.223372E18 && d1 < 9.223372E18) return (long)d1;

               return Long.MIN_VALUE;
            }

            return Long.MIN_VALUE;
         case 15:
            return sprxrja.spr_u2554__u2440__uFEFF__u2014_/* $VF was: spr╔⑀﻿— */(((sprxrja)object).spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      }
   }

   public static long spr_u250C__u2158_/* $VF was: spr┌⅘ */(Object object, int i) {
      switch (i) {
         case 1:
         case 2:
         case 3:
         default:
            throw new sprkfja();
         case 4:

            return ((Character)object).charValue();
         case 5:
            return ((Byte)object).longValue() & 4294967295L;
         case 6:
            return (Byte)object & 0xFF;
         case 7:
            return ((Short)object).longValue() & 4294967295L;
         case 8:
            return ((Integer)object).longValue() & 4294967295L;
         case 9:
            return ((Integer)object).longValue() & 4294967295L;
         case 10:
            return (Long)object & 4294967295L;
         case 11:
            return (Long)object & 4294967295L;
         case 12:
            return (Long)object & 4294967295L;
         case 13:
            float f;
            if (!sprpaia.spr_u215F__u21C6__uFEFF__u2014_/* $VF was: spr⅟⇆﻿— */(f = (Float)object) && !sprpaia.spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f)) {
               double d1 = f > 0.0F ? Math.floor(f) : Math.ceil(f);
               if (d1 >= -4.294967295E9 && d1 <= 4.294967295E9) return (long)d1 & 4294967295L;

               return 0L;
            }

            return 0L;
         case 14:
            double d0;
            if (!sprssja.spr_u2122__u233C__uFEFF__u2014_/* $VF was: spr™⌼﻿— */(d0 = (Double)object) && !sprssja.spr_u2544__u233C__uFEFF__u2014_/* $VF was: spr╄⌼﻿— */(d0)) {
               if (d0 >= 9.223372E18F) {
                  return 0L;
               }

               return (long)d0 & 4294967295L;
            }

            return 0L;
         case 15:
            return sprxrja.spr_u3181__u2440__uFEFF__u2014_/* $VF was: sprㆁ⑀﻿— */(((sprxrja)object).spr_u215C__u2530_/* $VF was: spr⅜┰ */()) & 4294967295L;
      }
   }

   public static int spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(Object object, int i) {
      switch (i) {
         case 1:
         case 2:
         case 3:
         default:
            throw new sprkfja();
         case 4:

            return (Character)object;
         case 5:
            return ((Byte)object).intValue() & 65535;
         case 6:
            return (Byte)object & 0xFF;
         case 7:
            return (Short)object & 65535;
         case 8:
            return (Integer)object & 65535;
         case 9:
            return (Integer)object & 65535;
         case 10:
            return ((Long)object).intValue() & 65535;
         case 11:
            return ((Long)object).intValue() & 65535;
         case 12:
            return ((Long)object).intValue() & 65535;
         case 13:
            float f;
            if (!sprpaia.spr_u215F__u21C6__uFEFF__u2014_/* $VF was: spr⅟⇆﻿— */(f = (Float)object) && !sprpaia.spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f)) {
               if (f > 2.1474836E9F) {
                  return 0;
               }

               return (int)((long)f & 65535L);
            }

            return 0;
         case 14:
            double d0;
            if (!sprssja.spr_u2122__u233C__uFEFF__u2014_/* $VF was: spr™⌼﻿— */(d0 = (Double)object) && !sprssja.spr_u2544__u233C__uFEFF__u2014_/* $VF was: spr╄⌼﻿— */(d0)) {
               if (d0 >= 9.223372E18F) {
                  return 0;
               }

               return (int)((long)d0 & 65535L);
            }

            return 0;
         case 15:
            return sprxrja.spr_u2588__u2440__uFEFF__u2014_/* $VF was: spr█⑀﻿— */(((sprxrja)object).spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      }
   }

   public static long spr_u2019__u2158_/* $VF was: spr’⅘ */(Object object, int i) {
      switch (i) {
         case 1:
         case 2:
         case 3:
         default:
            throw new sprkfja();
         case 4:

            return ((Character)object).charValue();
         case 5:
            return ((Byte)object).longValue();
         case 6:
            return (Byte)object & 0xFF;
         case 7:
            return ((Short)object).longValue();
         case 8:
            return ((Integer)object).longValue();
         case 9:
            return ((Integer)object).longValue();
         case 10:
            return (Long)object;
         case 11:
            return (Long)object;
         case 12:
            return (Long)object;
         case 13: {
            float f = (Float)object;
            if (sprpaia.spr_u2517__u222B__uFEFF__u2014_(f)) return 0L;
            if (sprpaia.spr_u253A__u21C6__uFEFF__u2014_(f) || sprpaia.spr_u25CF__u21C6__uFEFF__u2014_(f)) return Long.MIN_VALUE;
            double rounded = f > 0.0F ? Math.floor(f) : Math.ceil(f);
            if (rounded <= -9.223372E18) return Long.MIN_VALUE;
            if (rounded == 9.223372E18) return Long.MIN_VALUE;
            if (rounded > 9.223372E18) return 0L;
            return (long)rounded;
         }
         case 14: {
            double d = (Double)object;
            if (sprssja.spr_u2159__u233C__uFEFF__u2014_(d)) return 0L;
            if (sprssja.spr_u2122__u233C__uFEFF__u2014_(d) || sprssja.spr_u2512__u233C__uFEFF__u2014_(d)) return Long.MIN_VALUE;
            double rounded = d > 0.0 ? Math.floor(d) : Math.ceil(d);
            if (rounded <= -9.223372E18) return Long.MIN_VALUE;
            if (rounded == 9.223372E18) return Long.MIN_VALUE;
            if (rounded > 9.223372E18) return 0L;
            return (long)rounded;
         }
         case 15:
            return sprxrja.spr_u222F__u2440__uFEFF__u2014_/* $VF was: spr∯⑀﻿— */(((sprxrja)object).spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      }
   }

   public static double spr_u224B__u2157_/* $VF was: spr≋⅗ */(Object object, int i) {
      switch (i) {
         case 1:
         case 2:
         case 3:
         default:
            throw new sprkfja();
         case 4:

            return ((Character)object).charValue();
         case 5:
            return ((Byte)object).doubleValue();
         case 6:
            return (Byte)object & 0xFF;
         case 7:
            return ((Short)object).doubleValue();
         case 8:
            return (Integer)object & 65535;
         case 9:
            return ((Integer)object).doubleValue();
         case 10:
            return (Long)object & 4294967295L;
         case 11:
            return ((Long)object).doubleValue();
         case 12:
            return new sprvfha((Long)object).doubleValue();
         case 13:
            return ((Float)object).doubleValue();
         case 14:
            return (Double)object;
         case 15:
            return sprxrja.spr_u2021__u2440__uFEFF__u2014_/* $VF was: spr‡⑀﻿— */(((sprxrja)object).spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static Object spr_u00A9__u2158_/* $VF was: spr©⅘ */(Class<?> oclass) {
      if (oclass.equals(byte.class) || oclass.equals(Byte.class)) {
         return (byte)0;
      }

      if (oclass.equals(short.class) || oclass.equals(Short.class)) {
         return (short)0;
      }

      if (oclass.equals(int.class) || oclass.equals(Integer.class)) {
         return 0;
      }

      if (oclass.equals(long.class) || oclass.equals(Long.class)) {
         return 0L;
      }

      if (oclass.equals(char.class) || oclass.equals(Character.class)) {
         return '\u0000';
      }

      if (oclass.equals(boolean.class) || oclass.equals(Boolean.class)) {
         return false;
      }

      if (oclass.equals(float.class) || oclass.equals(Float.class)) {
         return 0.0F;
      }

      if (oclass.equals(double.class) || oclass.equals(Double.class)) {
         return 0.0;
      }

      if (oclass.equals(sprxrja.class)) {
         return sprxrja.spr_u00A7_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
      }

      if (sprdyp.class.isAssignableFrom(oclass)) {
         boolean flag = false;
         synchronized (spr_u201D_) {
            flag = spr_u201D_.contains(oclass);
         }

         Class oclass1;
         if (!flag) {
            try {
               Class.forName(oclass.getName());
            } catch (Exception exception2) {
            }

            synchronized (spr_u201D_) {
               spr_u201D_.add(oclass);
            }

            oclass1 = oclass;
         } else {
            try {
               oclass1 = oclass;
            } catch (Exception exception1) {
               throw new RuntimeException(exception1);
            }
         }

         try {
            sprbca sprbca;
            if ((sprbca = spr_u215B__u2157_/* $VF was: spr⅛⅗ */(oclass1)) != null) {
               return sprbca.spr_uFE3C__u2018_/* $VF was: spr︼‘ */();
            }
         } catch (Exception exception3) {
            throw new RuntimeException(exception3);
         }

         try {
            return oclass.newInstance();
         } catch (Exception exception) {
            throw new RuntimeException(exception);
         }
      } else {
         return null;
      }
   }

   public static int spr_u232E__u2158_/* $VF was: spr⌮⅘ */(Object object, int i) {
      switch (i) {
         case 1:
         case 2:
         case 3:
         default:
            throw new sprkfja();
         case 4:

            return (Character)object;
         case 5:
            return ((Byte)object).intValue();
         case 6:
            return (Byte)object & 0xFF;
         case 7:
            return ((Short)object).intValue();
         case 8:
            return (Integer)object & 65535;
         case 9:
            return (Integer)object;
         case 10:
            return (int)((Long)object & 4294967295L);
         case 11:
            return ((Long)object).intValue();
         case 12:
            return ((Long)object).intValue();
         case 13:
            float f;
            if (!sprpaia.spr_u215F__u21C6__uFEFF__u2014_/* $VF was: spr⅟⇆﻿— */(f = (Float)object) && !sprpaia.spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f)) {
               double d2 = f > 0.0F ? Math.floor(f) : Math.ceil(f);
               if (d2 >= -2.147483648E9 && d2 <= 2.147483647E9) return (int)d2;

               return Integer.MIN_VALUE;
            }

            return Integer.MIN_VALUE;
         case 14:
            double d0;
            if (!sprssja.spr_u2544__u233C__uFEFF__u2014_/* $VF was: spr╄⌼﻿— */(d0 = (Double)object) && !sprssja.spr_u2122__u233C__uFEFF__u2014_/* $VF was: spr™⌼﻿— */(d0)) {
               double d1 = d0 > 0.0 ? Math.floor(d0) : Math.ceil(d0);
               if (d1 >= -2.147483648E9 && d1 <= 2.147483647E9) return (int)d1;

               return Integer.MIN_VALUE;
            }

            return Integer.MIN_VALUE;
         case 15:
            return sprxrja.spr_u258B__u233E__uFEFF__u2014_/* $VF was: spr▋⌾﻿— */(((sprxrja)object).spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      }
   }

   public static byte spr_u2507__u2158_/* $VF was: spr┇⅘ */(Object object, int i) {
      switch (i) {
         case 1:
         case 2:
         case 3:
         default:
            throw new sprkfja();
         case 4:

            return (byte)((Character)object).charValue();
         case 5:
         case 6:
            return (Byte)object;
         case 7:
            return ((Short)object).byteValue();
         case 8:
            return (byte)((Integer)object & 0xFF);
         case 9:
            return ((Integer)object).byteValue();
         case 10:
            return (byte)((Long)object & 255L);
         case 11:
            return ((Long)object).byteValue();
         case 12:
            return ((Long)object).byteValue();
         case 13:
            float f;
            if (!sprpaia.spr_u215F__u21C6__uFEFF__u2014_/* $VF was: spr⅟⇆﻿— */(f = (Float)object) && !sprpaia.spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(f)) {
               if (f > 2.1474836E9F) {
                  return 0;
               }

               return (byte)((long)f & 255L);
            }

            return 0;
         case 14:
            double d0;
            if (!sprssja.spr_u2122__u233C__uFEFF__u2014_/* $VF was: spr™⌼﻿— */(d0 = (Double)object) && !sprssja.spr_u2544__u233C__uFEFF__u2014_/* $VF was: spr╄⌼﻿— */(d0)) {
               if (d0 >= 9.223372E18F) {
                  return 0;
               }

               return (byte)(Double.valueOf(d0).longValue() & 255L);
            }

            return 0;
         case 15:
            return sprxrja.spr_u253C__u2440__uFEFF__u2014_/* $VF was: spr┼⑀﻿— */(((sprxrja)object).spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      }
   }

   public static <T> T spr_u2527__u2158_/* $VF was: spr┧⅘ */(Object object, Class<T> oclass) {
      if (object == null) {
         return null;
      } else if (oclass == null) {
         throw new IllegalStateException(sprqcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("?S;OkI*Dl^kH.\n%_'F"));
      } else if (oclass == sprvvja.class) {
         return (T)spr_u2540__u2157_/* $VF was: spr╀⅗ */(object);
      } else if (oclass.isArray()) {
         return (T)spr_u2506__u2157_/* $VF was: spr┆⅗ */(object, oclass);
      } else if (oclass.isPrimitive() || sprwgga.spr_u2157__u2042__uFEFF__u2014_/* $VF was: spr⅗⁂﻿— */(oclass) != null) {
         throw new IllegalStateException(sprsnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("SKGKSKOMD\u000eUWQK\u0001AS\u000eO[MB@LMK\u0001ZX^D\u000eSKP[H\\DJ"));
      } else {
         return (T)(oclass.isInstance(object) ? object : null);
      }
   }

   public static <T> void spr_u250E__u2158_/* $VF was: spr┎⅘ */(Class oclass, sprbca<T> sprbca) {
      synchronized (spr_u2031_) {
         spr_u2031_.put(oclass, sprbca);
      }
   }

   public static <T> T spr_u2502__u2158_/* $VF was: spr│⅘ */(Object object, Class<T> oclass) {
      if (object == null) {
         if (spr_u258F__u2157_/* $VF was: spr▏⅗ */(oclass).spr_u233E__u21A1__uFEFF__u2014_/* $VF was: spr⌾↡﻿— */()) {
            throw new IllegalStateException(sprqcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("|*F>Ok^2Z.\n$H!O(^kI*Dl^kH.\n%_'F"));
         } else {
            return null;
         }
      } else if (oclass == null) {
         throw new IllegalStateException(sprsnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("UWQK\u0001M@@\u0006Z\u0001LD\u000eO[MB"));
      } else if (oclass.equals(sprvvja.class) && object.getClass().isArray()) {
         return (T)sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(object);
      } else {
         return (T)(oclass.isArray() && object instanceof sprvvja ? sprvvja.spr_u3028__u2449__uFEFF__u2014_/* $VF was: spr〨⑉﻿— */((sprvvja)object) : object);
      }
   }

   public static <T> T spr_u2156__u2157_/* $VF was: spr⅖⅗ */(T object, T object1) {
      return (T)(object != null ? object : object1);
   }
}
