package com.spire.presentation.packages;

import java.lang.reflect.Type;

public final class spragq {
   public static boolean spr_u2013__u2531_/* $VF was: spr–┱ */(Type type) {
      return type == Integer.class
         || type == Float.class
         || type == Byte.class
         || type == Double.class
         || type == Long.class
         || type == Character.class
         || type == Boolean.class
         || type == Short.class
         || type == Void.class;
   }

   public static <T> Class<T> spr_u215A__u2533_/* $VF was: spr⅚┳ */(Class<T> oclass) {
      if (oclass == Integer.class) {
         return (Class<T>)int.class;
      } else if (oclass == Float.class) {
         return (Class<T>)float.class;
      } else if (oclass == Byte.class) {
         return (Class<T>)byte.class;
      } else if (oclass == Double.class) {
         return (Class<T>)double.class;
      } else if (oclass == Long.class) {
         return (Class<T>)long.class;
      } else if (oclass == Character.class) {
         return (Class<T>)char.class;
      } else if (oclass == Boolean.class) {
         return (Class<T>)boolean.class;
      } else if (oclass == Short.class) {
         return (Class<T>)short.class;
      } else {
         return (Class<T>)(oclass == Void.class ? void.class : oclass);
      }
   }

   public static <T> Class<T> spr_u2154__u2532_/* $VF was: spr⅔┲ */(Class<T> oclass) {
      if (oclass == int.class) {
         return (Class<T>)Integer.class;
      } else if (oclass == float.class) {
         return (Class<T>)Float.class;
      } else if (oclass == byte.class) {
         return (Class<T>)Byte.class;
      } else if (oclass == double.class) {
         return (Class<T>)Double.class;
      } else if (oclass == long.class) {
         return (Class<T>)Long.class;
      } else if (oclass == char.class) {
         return (Class<T>)Character.class;
      } else if (oclass == boolean.class) {
         return (Class<T>)Boolean.class;
      } else if (oclass == short.class) {
         return (Class<T>)Short.class;
      } else {
         return (Class<T>)(oclass == void.class ? Void.class : oclass);
      }
   }

   public static boolean spr_u2020__u2531_/* $VF was: spr†┱ */(Type type) {
      return type instanceof Class && ((Class)type).isPrimitive();
   }
}
