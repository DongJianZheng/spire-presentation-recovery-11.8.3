package com.spire.presentation.packages;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public final class spryiq {
   public static final Type[] spr_u2031_;

   public static boolean spr_u322C__u20DD__u2531_/* $VF was: spr㈬⃝┱ */(Type type, Type type1) {
      if (type == type1) {
         return true;
      }

      if (type instanceof Class) {
         return type.equals(type1);
      }

      if (type instanceof ParameterizedType) {
         if (!(type1 instanceof ParameterizedType)) {
            return false;
         }

         ParameterizedType parameterizedtype = (ParameterizedType)type;
         ParameterizedType parameterizedtype1 = (ParameterizedType)type1;
         return spr_u2524__u2534_/* $VF was: spr┤┴ */(parameterizedtype.getOwnerType(), parameterizedtype1.getOwnerType())
            && parameterizedtype.getRawType().equals(parameterizedtype1.getRawType())
            && Arrays.equals(parameterizedtype.getActualTypeArguments(), parameterizedtype1.getActualTypeArguments());
      } else if (type instanceof GenericArrayType) {
         if (!(type1 instanceof GenericArrayType)) {
            return false;
         }

         GenericArrayType genericarraytype = (GenericArrayType)type;
         GenericArrayType genericarraytype1 = (GenericArrayType)type1;
         return spr_u322C__u20DD__u2531_/* $VF was: spr㈬⃝┱ */(genericarraytype.getGenericComponentType(), genericarraytype1.getGenericComponentType());
      } else if (type instanceof WildcardType) {
         if (!(type1 instanceof WildcardType)) {
            return false;
         }

         WildcardType wildcardtype = (WildcardType)type;
         WildcardType wildcardtype1 = (WildcardType)type1;
         return Arrays.equals(wildcardtype.getUpperBounds(), wildcardtype1.getUpperBounds())
            && Arrays.equals(wildcardtype.getLowerBounds(), wildcardtype1.getLowerBounds());
      } else if (type instanceof TypeVariable) {
         if (!(type1 instanceof TypeVariable)) {
            return false;
         }

         TypeVariable typevariable = (TypeVariable)type;
         TypeVariable typevariable1 = (TypeVariable)type1;
         return typevariable.getGenericDeclaration() == typevariable1.getGenericDeclaration() && typevariable.getName().equals(typevariable1.getName());
      } else {
         return false;
      }
   }

   public static void spr_u257C__u2531_/* $VF was: spr╼┱ */(Type type) {
      sprthq.spr_u232B__u2530_/* $VF was: spr⌫┰ */(!(type instanceof Class) || !((Class)type).isPrimitive());
   }

   public static java.lang.reflect.Type spr_u250C__u2532_(java.lang.reflect.Type arg0, java.lang.Class<?> arg1, java.lang.reflect.TypeVariable<?> arg2) {
      java.lang.Class recoveredValue0 = com.spire.presentation.packages.spryiq.spr_u215B__u2533_((java.lang.reflect.TypeVariable)(arg2));
      java.lang.Class recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         java.lang.reflect.Type recoveredValue2 = com.spire.presentation.packages.spryiq.spr_u215E__u2533_((java.lang.reflect.Type)(arg0), (java.lang.Class)(arg1), (java.lang.Class)(recoveredValue1));
         java.lang.reflect.Type recoveredValue3 = recoveredValue2;
         boolean recoveredValue4 = (recoveredValue2 instanceof java.lang.reflect.ParameterizedType);
         if ((recoveredValue4 ? 1 : 0) == 0) {
            return (java.lang.reflect.Type)(arg2);
         } else {
            java.lang.reflect.TypeVariable[] recoveredValue5 = ((java.lang.Class)(recoveredValue1)).getTypeParameters();
            int recoveredValue6 = com.spire.presentation.packages.spryiq.spr_u2440__u2531_((java.lang.Object[])(recoveredValue5), (java.lang.Object)(arg2));
            int recoveredValue7 = recoveredValue6;
            java.lang.reflect.ParameterizedType recoveredValue8 = (java.lang.reflect.ParameterizedType)(recoveredValue3);
            java.lang.reflect.Type[] recoveredValue9 = ((java.lang.reflect.ParameterizedType)(recoveredValue8)).getActualTypeArguments();
            java.lang.reflect.Type recoveredValue10 = recoveredValue9[recoveredValue7];
            return (java.lang.reflect.Type)(recoveredValue10);
         }
      } else {
         return (java.lang.reflect.Type)(arg2);
      }
   }

   public static boolean spr_u2524__u2534_/* $VF was: spr┤┴ */(Object object, Object object1) {
      return object == object1 || object != null && object.equals(object1);
   }

   public static int spr_u2158__u2532_/* $VF was: spr⅘┲ */(Object object) {
      return object != null ? object.hashCode() : 0;
   }

   public static Type spr_u2026__u2532_/* $VF was: spr…┲ */(Type type, Class<?> oclass, Class<?> oclass1) {
      if (type instanceof WildcardType) {
         type = ((WildcardType)type).getUpperBounds()[0];
      }

      sprthq.spr_u232B__u2530_/* $VF was: spr⌫┰ */(oclass1.isAssignableFrom(oclass));
      return spr_u2528__u2532_/* $VF was: spr┨┲ */(type, oclass, spr_u215E__u2533_/* $VF was: spr⅞┳ */(type, oclass, oclass1));
   }

   public static WildcardType spr_u2512__u2532_/* $VF was: spr┒┲ */(Type type) {
      Type[] atype;
      if (type instanceof WildcardType) {
         atype = ((WildcardType)type).getUpperBounds();
      } else {
         Type[] atype1 = new Type[1];
         boolean flag = true;
         atype1[0] = type;
         atype = atype1;
      }

      return new spraaq(atype, spr_u2031_);
   }

   static {
      Type[] atype = new Type[0];
      boolean flag = true;
      spr_u2031_ = atype;
   }

   public static Type spr_u215E__u2533_/* $VF was: spr⅞┳ */(Type type, Class<?> oclass, Class<?> oclass1) {
      if (oclass1 == oclass) {
         return type;
      }

      if (oclass1.isInterface()) {
         Class[] aclass = oclass.getInterfaces();
         int i = 0;
         int j = aclass.length;

         for (int k = i; k < j; k = ++i) {
            if (aclass[i] == oclass1) {
               return oclass.getGenericInterfaces()[i];
            }

            if (oclass1.isAssignableFrom(aclass[i])) {
               return spr_u215E__u2533_/* $VF was: spr⅞┳ */(oclass.getGenericInterfaces()[i], aclass[i], oclass1);
            }
         }
      }

      if (!oclass.isInterface()) {
         Class oclass3 = oclass;

         while (oclass3 != Object.class) {
            Class oclass2;
            if ((oclass2 = oclass.getSuperclass()) == oclass1) {
               return oclass.getGenericSuperclass();
            }

            if (oclass1.isAssignableFrom(oclass2)) {
               return spr_u215E__u2533_/* $VF was: spr⅞┳ */(oclass.getGenericSuperclass(), oclass2, oclass1);
            }

            oclass3 = oclass = oclass2;
         }
      }

      return oclass1;
   }

   public static Type spr_u2523__u2532_/* $VF was: spr┣┲ */(Type type) {
      if (type instanceof Class) {
         Class oclass;
         return (oclass = (Class)type).isArray() ? new sprldq(spr_u2523__u2532_/* $VF was: spr┣┲ */(oclass.getComponentType())) : oclass;
      } else if (type instanceof ParameterizedType) {
         ParameterizedType parameterizedtype = (ParameterizedType)type;
         return new sprliq(parameterizedtype.getOwnerType(), parameterizedtype.getRawType(), parameterizedtype.getActualTypeArguments());
      } else if (type instanceof GenericArrayType) {
         GenericArrayType genericarraytype = (GenericArrayType)type;
         return new sprldq(genericarraytype.getGenericComponentType());
      } else if (type instanceof WildcardType) {
         WildcardType wildcardtype = (WildcardType)type;
         return new spraaq(wildcardtype.getUpperBounds(), wildcardtype.getLowerBounds());
      } else {
         return type;
      }
   }

   public static java.lang.reflect.Type spr_u2528__u2532_(java.lang.reflect.Type arg0, java.lang.Class<?> arg1, java.lang.reflect.Type arg2) {
      java.util.HashMap recoveredValue1 = new java.util.HashMap();
      java.lang.reflect.Type recoveredValue2 = com.spire.presentation.packages.spryiq.spr_u2531__u2531_((java.lang.reflect.Type)(arg0), (java.lang.Class)(arg1), (java.lang.reflect.Type)(arg2), (java.util.Map)(recoveredValue1));
      return (java.lang.reflect.Type)(recoveredValue2);
   }

   public static Type spr_u322D__u20DF__u2533_/* $VF was: spr㈭⃟┳ */(Type type) {
      return type instanceof GenericArrayType ? ((GenericArrayType)type).getGenericComponentType() : ((Class)type).getComponentType();
   }

   public static Type spr_u203C__u2532_/* $VF was: spr‼┲ */(Type type, Class<?> oclass) {
      Type type1;
      if ((type1 = spr_u2026__u2532_/* $VF was: spr…┲ */(type, oclass, Collection.class)) instanceof WildcardType) {
         type1 = ((WildcardType)type1).getUpperBounds()[0];
      }

      return type1 instanceof ParameterizedType ? ((ParameterizedType)type1).getActualTypeArguments()[0] : Object.class;
   }

   public static ParameterizedType spr_u222C__u2532_/* $VF was: spr∬┲ */(Type type, Type type1, Type... atype) {
      return new sprliq(type, type1, atype);
   }

   public static String spr_u215F__u2533_/* $VF was: spr⅟┳ */(Type type) {
      return type instanceof Class ? ((Class)type).getName() : type.toString();
   }

   public static WildcardType spr_uFEFF__u2014__u2531_/* $VF was: spr﻿—┱ */(Type type) {
      Type[] atype;
      if (type instanceof WildcardType) {
         atype = ((WildcardType)type).getLowerBounds();
      } else {
         Type[] atype2 = new Type[1];
         boolean flag = true;
         atype2[0] = type;
         atype = atype2;
      }

      Type[] atype1 = new Type[1];
      boolean flag1 = true;
      atype1[0] = Object.class;
      return new spraaq(atype1, atype);
   }

   public static Class<?> spr_u2507__u2532_/* $VF was: spr┇┲ */(Type type) {
      if (type instanceof Class) {
         return (Class<?>)type;
      }

      if (type instanceof ParameterizedType) {
         Type type1;
         ParameterizedType parameterizedtype;
         sprthq.spr_u232B__u2530_/* $VF was: spr⌫┰ */((type1 = (parameterizedtype = (ParameterizedType)type).getRawType()) instanceof Class);
         return (Class<?>)type1;
      }

      if (type instanceof GenericArrayType) {
         return Array.newInstance(spr_u2507__u2532_/* $VF was: spr┇┲ */(((GenericArrayType)type).getGenericComponentType()), 0).getClass();
      }

      if (type instanceof TypeVariable) {
         return Object.class;
      }

      if (type instanceof WildcardType) {
         return spr_u2507__u2532_/* $VF was: spr┇┲ */(((WildcardType)type).getUpperBounds()[0]);
      }

      String s = type == null ? "null" : type.getClass().getName();
      throw new IllegalArgumentException(
         new StringBuilder()
            .insert(
               0,
               sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "%\u001c\u0010\u0001\u0003\u0010\u0005\u0000@\u0005@'\f\u0005\u0013\u0017LD0\u0005\u0012\u0005\r\u0001\u0014\u0001\u0012\r\u001a\u0001\u00040\u0019\u0014\u0005H@\u000b\u0012D'\u0001\u000e\u0001\u0012\r\u0003%\u0012\u0016\u0001\u001d4\u001d\u0010\u0001LD\u0002\u0011\u0014D\\"
               )
            )
            .append(type)
            .append(sprqtp.spr_u2156__u201C_/* $VF was: spr⅖“ */("gN0\u001dy\u0001?N-\u0017)\u000by"))
            .append(s)
            .toString()
      );
   }

   public static GenericArrayType spr_u2042__u2532_/* $VF was: spr⁂┲ */(Type type) {
      return new sprldq(type);
   }

   public static Type[] spr_u322D__u20DF__u2532_/* $VF was: spr㈭⃟┲ */(Type type, Class<?> oclass) {
      if (type == Properties.class) {
         Type[] atype = new Type[2];
         boolean flag = true;
         atype[0] = String.class;
         atype[1] = String.class;
         return atype;
      }

      Type type1;
      if ((type1 = spr_u2026__u2532_/* $VF was: spr…┲ */(type, oclass, Map.class)) instanceof ParameterizedType) {
         return ((ParameterizedType)type1).getActualTypeArguments();
      }

      Type[] atype1 = new Type[2];
      boolean flag1 = true;
      atype1[0] = Object.class;
      atype1[1] = Object.class;
      return atype1;
   }

   private static java.lang.Class<?> spr_u215B__u2533_(java.lang.reflect.TypeVariable<?> arg0) {
      java.lang.reflect.GenericDeclaration recoveredValue0 = ((java.lang.reflect.TypeVariable)(arg0)).getGenericDeclaration();
      java.lang.reflect.GenericDeclaration recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = (recoveredValue0 instanceof java.lang.Class);
      if ((recoveredValue2 ? 1 : 0) == 0) {
         return (java.lang.Class<?>)((java.lang.Class)(null));
      } else {
         java.lang.Class recoveredValue3 = (java.lang.Class)(recoveredValue1);
         return (java.lang.Class<?>)((java.lang.Class)(recoveredValue3));
      }
   }

   private static int spr_u2440__u2531_(java.lang.Object[] arg0, java.lang.Object arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = arg0.length;
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (int)(recoveredValue0);
      int recoveredValue4 = (int)(recoveredValue0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= recoveredValue2) {
            java.util.NoSuchElementException recoveredValue7 = new java.util.NoSuchElementException();
            throw recoveredValue7;
         } else {
            java.lang.Object recoveredValue8 = arg0[recoveredValue3];
            boolean recoveredValue9 = ((java.lang.Object)(arg1)).equals((java.lang.Object)(recoveredValue8));
            if ((recoveredValue9 ? 1 : 0) == 0) {
               int recoveredValue10 = recoveredValue3 + (1);
               int recoveredValue11 = (int)(recoveredValue10);
               int recoveredValue12 = (int)(recoveredValue10);
               recoveredValue3 = recoveredValue11;
               recoveredValue4 = recoveredValue12;
               continue looprecoveredValue5;
            } else {
               return (int)(recoveredValue3);
            }
         }
      }
   }

   private static java.lang.reflect.Type spr_u2531__u2531_(java.lang.reflect.Type arg0, java.lang.Class<?> arg1, java.lang.reflect.Type arg2, java.util.Map<java.lang.reflect.TypeVariable<?>, java.lang.reflect.Type> arg3) {
      java.lang.Object recoveredValue0 = null;
      java.lang.reflect.Type recoveredValue1 = (java.lang.reflect.Type)(arg2);
      java.lang.reflect.TypeVariable recoveredValue2 = (java.lang.reflect.TypeVariable)((java.lang.reflect.TypeVariable)(recoveredValue0));
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = ((java.lang.Object)(recoveredValue1) instanceof java.lang.reflect.TypeVariable);
         if ((recoveredValue4 ? 1 : 0) == 0) {
            boolean recoveredValue5 = ((java.lang.Object)(recoveredValue1) instanceof java.lang.Class);
            if ((recoveredValue5 ? 1 : 0) == 0) {
               boolean recoveredValue6 = ((java.lang.Object)(recoveredValue1) instanceof java.lang.reflect.GenericArrayType);
               if ((recoveredValue6 ? 1 : 0) == 0) {
                  boolean recoveredValue7 = ((java.lang.Object)(recoveredValue1) instanceof java.lang.reflect.ParameterizedType);
                  if ((recoveredValue7 ? 1 : 0) == 0) {
                     boolean recoveredValue8 = ((java.lang.Object)(recoveredValue1) instanceof java.lang.reflect.WildcardType);
                     java.lang.Object recoveredValue39;
                     joinrecoveredValue9: {
               if ((recoveredValue8 ? 1 : 0) == 0) {
                        recoveredValue39 = (java.lang.Object)(recoveredValue1);
                        break joinrecoveredValue9;
                     } else {
                        java.lang.reflect.WildcardType recoveredValue11 = (java.lang.reflect.WildcardType)((java.lang.Object)(recoveredValue1));
                        java.lang.reflect.WildcardType recoveredValue12 = recoveredValue11;
                        java.lang.reflect.Type[] recoveredValue13 = ((java.lang.reflect.WildcardType)(recoveredValue11)).getLowerBounds();
                        java.lang.reflect.Type[] recoveredValue14 = recoveredValue13;
                        java.lang.reflect.Type[] recoveredValue15 = ((java.lang.reflect.WildcardType)(recoveredValue11)).getUpperBounds();
                        java.lang.reflect.Type[] recoveredValue16 = recoveredValue15;
                        int recoveredValue17 = recoveredValue14.length;
                        if (recoveredValue17 != 1) {
                           int recoveredValue18 = recoveredValue16.length;
                           if (recoveredValue18 != 1) {
                              java.lang.reflect.WildcardType recoveredValue19 = recoveredValue12;
                              recoveredValue39 = (java.lang.Object)(recoveredValue19);
                              break joinrecoveredValue9;
                           } else {
                              java.lang.reflect.Type recoveredValue21 = recoveredValue16[0];
                              java.lang.reflect.Type recoveredValue22 = com.spire.presentation.packages.spryiq.spr_u2531__u2531_((java.lang.reflect.Type)(arg0), (java.lang.Class)(arg1), (java.lang.reflect.Type)(recoveredValue21), (java.util.Map)(arg3));
                              java.lang.reflect.Type recoveredValue23 = recoveredValue22;
                              java.lang.reflect.Type recoveredValue24 = recoveredValue16[0];
                              if (((java.lang.Object)(recoveredValue22)) == ((java.lang.Object)(recoveredValue24))) {
                                 java.lang.reflect.WildcardType recoveredValue25 = recoveredValue12;
                                 recoveredValue39 = (java.lang.Object)(recoveredValue25);
                                 break joinrecoveredValue9;
                              } else {
                                 java.lang.reflect.WildcardType recoveredValue27 = com.spire.presentation.packages.spryiq.spr_u2512__u2532_((java.lang.reflect.Type)(recoveredValue23));
                                 java.lang.reflect.WildcardType recoveredValue28 = recoveredValue27;
                                 recoveredValue39 = (java.lang.Object)(recoveredValue28);
                                 break joinrecoveredValue9;
                              }
                           }
                        } else {
                           java.lang.reflect.Type recoveredValue30 = recoveredValue14[0];
                           java.lang.reflect.Type recoveredValue31 = com.spire.presentation.packages.spryiq.spr_u2531__u2531_((java.lang.reflect.Type)(arg0), (java.lang.Class)(arg1), (java.lang.reflect.Type)(recoveredValue30), (java.util.Map)(arg3));
                           java.lang.reflect.Type recoveredValue32 = recoveredValue31;
                           java.lang.reflect.Type recoveredValue33 = recoveredValue14[0];
                           if (((java.lang.Object)(recoveredValue31)) == ((java.lang.Object)(recoveredValue33))) {
                              java.lang.reflect.WildcardType recoveredValue34 = recoveredValue12;
                              recoveredValue39 = (java.lang.Object)(recoveredValue34);
                              break joinrecoveredValue9;
                           } else {
                              java.lang.reflect.WildcardType recoveredValue36 = com.spire.presentation.packages.spryiq.spr_uFEFF__u2014__u2531_((java.lang.reflect.Type)(recoveredValue32));
                              java.lang.reflect.WildcardType recoveredValue37 = recoveredValue36;
                              recoveredValue39 = (java.lang.Object)(recoveredValue37);
                              break joinrecoveredValue9;
                           }
                        }
                     }
                     }
                     joinrecoveredValue40: {
               if (recoveredValue2 == null) {
                        
                        break joinrecoveredValue40;
                     } else {
                        java.lang.Object recoveredValue42 = ((java.util.Map)(arg3)).put((java.lang.Object)(recoveredValue2), (java.lang.Object)(recoveredValue39));
                        
                        break joinrecoveredValue40;
                     }
                     }
                     return (java.lang.reflect.Type)(recoveredValue39);
                  } else {
                     java.lang.reflect.ParameterizedType recoveredValue44 = (java.lang.reflect.ParameterizedType)((java.lang.Object)(recoveredValue1));
                     java.lang.reflect.ParameterizedType recoveredValue45 = recoveredValue44;
                     java.lang.reflect.Type recoveredValue46 = ((java.lang.reflect.ParameterizedType)(recoveredValue44)).getOwnerType();
                     java.lang.reflect.Type recoveredValue47 = recoveredValue46;
                     java.lang.reflect.Type recoveredValue48 = com.spire.presentation.packages.spryiq.spr_u2531__u2531_((java.lang.reflect.Type)(arg0), (java.lang.Class)(arg1), (java.lang.reflect.Type)(recoveredValue47), (java.util.Map)(arg3));
                     java.lang.reflect.Type recoveredValue49 = recoveredValue48;
                     boolean recoveredValue50 = com.spire.presentation.packages.spryiq.spr_u2524__u2534_((java.lang.Object)(recoveredValue48), (java.lang.Object)(recoveredValue47));
                     int recoveredValue54;
                     joinrecoveredValue51: {
               if ((recoveredValue50 ? 1 : 0) != 0) {
                        recoveredValue54 = (int)(0);
                        break joinrecoveredValue51;
                     } else {
                        recoveredValue54 = (int)(1);
                        break joinrecoveredValue51;
                     }
                     }
                     int recoveredValue55 = recoveredValue54;
                     java.lang.reflect.Type[] recoveredValue56 = ((java.lang.reflect.ParameterizedType)(recoveredValue45)).getActualTypeArguments();
                     java.lang.reflect.Type[] recoveredValue57 = recoveredValue56;
                     int recoveredValue58 = 0;
                     int recoveredValue59 = recoveredValue57.length;
                     int recoveredValue60 = recoveredValue59;
                     int recoveredValue61 = (int)(recoveredValue55);
                     java.lang.reflect.Type[] recoveredValue62 = (java.lang.reflect.Type[])(recoveredValue57);
                     int recoveredValue63 = (int)(recoveredValue58);
                     int recoveredValue64 = (int)(recoveredValue58);
                     looprecoveredValue65: while (true) {
                        if (recoveredValue64 >= recoveredValue60) {
                           java.lang.reflect.ParameterizedType recoveredValue71;
                           joinrecoveredValue66: {
                     if (recoveredValue61 == 0) {
                              recoveredValue71 = (java.lang.reflect.ParameterizedType)(recoveredValue45);
                              break joinrecoveredValue66;
                           } else {
                              java.lang.reflect.Type recoveredValue68 = ((java.lang.reflect.ParameterizedType)(recoveredValue45)).getRawType();
                              java.lang.reflect.ParameterizedType recoveredValue69 = com.spire.presentation.packages.spryiq.spr_u222C__u2532_((java.lang.reflect.Type)(recoveredValue49), (java.lang.reflect.Type)(recoveredValue68), (java.lang.reflect.Type[])(recoveredValue62));
                              recoveredValue71 = (java.lang.reflect.ParameterizedType)(recoveredValue69);
                              break joinrecoveredValue66;
                           }
                           }
                           java.lang.reflect.ParameterizedType recoveredValue72 = recoveredValue71;
                           joinrecoveredValue73: {
                     if (recoveredValue2 == null) {
                              
                              break joinrecoveredValue73;
                           } else {
                              java.lang.Object recoveredValue75 = ((java.util.Map)(arg3)).put((java.lang.Object)(recoveredValue2), (java.lang.Object)(recoveredValue72));
                              
                              break joinrecoveredValue73;
                           }
                           }
                           return (java.lang.reflect.Type)(recoveredValue72);
                        } else {
                           java.lang.reflect.Type recoveredValue77 = recoveredValue62[recoveredValue63];
                           java.lang.reflect.Type recoveredValue78 = com.spire.presentation.packages.spryiq.spr_u2531__u2531_((java.lang.reflect.Type)(arg0), (java.lang.Class)(arg1), (java.lang.reflect.Type)(recoveredValue77), (java.util.Map)(arg3));
                           java.lang.reflect.Type recoveredValue79 = recoveredValue78;
                           java.lang.reflect.Type recoveredValue80 = recoveredValue62[recoveredValue63];
                           boolean recoveredValue81 = com.spire.presentation.packages.spryiq.spr_u2524__u2534_((java.lang.Object)(recoveredValue78), (java.lang.Object)(recoveredValue80));
                           int recoveredValue94;
                           java.lang.reflect.Type[] recoveredValue95;
                           joinrecoveredValue82: {
                     if ((recoveredValue81 ? 1 : 0) != 0) {
                              recoveredValue94 = (int)(recoveredValue61);
                     recoveredValue95 = (java.lang.reflect.Type[])(recoveredValue62);
                              break joinrecoveredValue82;
                           } else {
                              int recoveredValue91;
                              java.lang.reflect.Type[] recoveredValue92;
                              joinrecoveredValue84: {
                        if (recoveredValue61 != 0) {
                                 recoveredValue91 = (int)(recoveredValue61);
                        recoveredValue92 = (java.lang.reflect.Type[])(recoveredValue62);
                                 break joinrecoveredValue84;
                              } else {
                                 java.lang.Object recoveredValue86 = ((java.lang.reflect.Type[])(recoveredValue62)).clone();
                                 java.lang.reflect.Type[] recoveredValue87 = (java.lang.reflect.Type[])((java.lang.Object)(recoveredValue86));
                                 java.lang.reflect.Type[] recoveredValue88 = recoveredValue87;
                                 int recoveredValue89 = 1;
                                 recoveredValue91 = (int)(recoveredValue89);
                        recoveredValue92 = (java.lang.reflect.Type[])(recoveredValue88);
                                 break joinrecoveredValue84;
                              }
                              }
                              ((java.lang.Object[])(recoveredValue92))[recoveredValue63] = recoveredValue79;
                              recoveredValue94 = (int)(recoveredValue91);
                     recoveredValue95 = (java.lang.reflect.Type[])(recoveredValue92);
                              break joinrecoveredValue82;
                           }
                           }
                           int recoveredValue96 = recoveredValue63 + (1);
                           int recoveredValue97 = (int)(recoveredValue94);
                           java.lang.reflect.Type[] recoveredValue98 = (java.lang.reflect.Type[])(recoveredValue95);
                           int recoveredValue99 = (int)(recoveredValue96);
                           int recoveredValue100 = (int)(recoveredValue96);
                           recoveredValue61 = recoveredValue97;
                           recoveredValue62 = recoveredValue98;
                           recoveredValue63 = recoveredValue99;
                           recoveredValue64 = recoveredValue100;
                           continue looprecoveredValue65;
                        }
                     }
                  }
               } else {
                  java.lang.reflect.GenericArrayType recoveredValue101 = (java.lang.reflect.GenericArrayType)((java.lang.Object)(recoveredValue1));
                  java.lang.reflect.GenericArrayType recoveredValue102 = recoveredValue101;
                  java.lang.reflect.Type recoveredValue103 = ((java.lang.reflect.GenericArrayType)(recoveredValue101)).getGenericComponentType();
                  java.lang.reflect.Type recoveredValue104 = recoveredValue103;
                  java.lang.reflect.Type recoveredValue105 = com.spire.presentation.packages.spryiq.spr_u2531__u2531_((java.lang.reflect.Type)(arg0), (java.lang.Class)(arg1), (java.lang.reflect.Type)(recoveredValue104), (java.util.Map)(arg3));
                  java.lang.reflect.Type recoveredValue106 = recoveredValue105;
                  boolean recoveredValue107 = com.spire.presentation.packages.spryiq.spr_u2524__u2534_((java.lang.Object)(recoveredValue104), (java.lang.Object)(recoveredValue106));
                  java.lang.reflect.GenericArrayType recoveredValue112;
                  joinrecoveredValue108: {
            if ((recoveredValue107 ? 1 : 0) == 0) {
                     java.lang.reflect.GenericArrayType recoveredValue109 = com.spire.presentation.packages.spryiq.spr_u2042__u2532_((java.lang.reflect.Type)(recoveredValue106));
                     recoveredValue112 = (java.lang.reflect.GenericArrayType)(recoveredValue109);
                     break joinrecoveredValue108;
                  } else {
                     recoveredValue112 = (java.lang.reflect.GenericArrayType)(recoveredValue102);
                     break joinrecoveredValue108;
                  }
                  }
                  java.lang.reflect.GenericArrayType recoveredValue113 = recoveredValue112;
                  joinrecoveredValue114: {
            if (recoveredValue2 == null) {
                     
                     break joinrecoveredValue114;
                  } else {
                     java.lang.Object recoveredValue116 = ((java.util.Map)(arg3)).put((java.lang.Object)(recoveredValue2), (java.lang.Object)(recoveredValue113));
                     
                     break joinrecoveredValue114;
                  }
                  }
                  return (java.lang.reflect.Type)(recoveredValue113);
               }
            } else {
               java.lang.Class recoveredValue118 = (java.lang.Class)((java.lang.Object)(recoveredValue1));
               boolean recoveredValue119 = ((java.lang.Class)(recoveredValue118)).isArray();
               if ((recoveredValue119 ? 1 : 0) == 0) {
                  boolean recoveredValue120 = ((java.lang.Object)(recoveredValue1) instanceof java.lang.reflect.GenericArrayType);
                  if ((recoveredValue120 ? 1 : 0) == 0) {
                     boolean recoveredValue121 = ((java.lang.Object)(recoveredValue1) instanceof java.lang.reflect.ParameterizedType);
                     if ((recoveredValue121 ? 1 : 0) == 0) {
                        boolean recoveredValue122 = ((java.lang.Object)(recoveredValue1) instanceof java.lang.reflect.WildcardType);
                        java.lang.Object recoveredValue153;
                        joinrecoveredValue123: {
                  if ((recoveredValue122 ? 1 : 0) == 0) {
                           recoveredValue153 = (java.lang.Object)(recoveredValue1);
                           break joinrecoveredValue123;
                        } else {
                           java.lang.reflect.WildcardType recoveredValue125 = (java.lang.reflect.WildcardType)((java.lang.Object)(recoveredValue1));
                           java.lang.reflect.WildcardType recoveredValue126 = recoveredValue125;
                           java.lang.reflect.Type[] recoveredValue127 = ((java.lang.reflect.WildcardType)(recoveredValue125)).getLowerBounds();
                           java.lang.reflect.Type[] recoveredValue128 = recoveredValue127;
                           java.lang.reflect.Type[] recoveredValue129 = ((java.lang.reflect.WildcardType)(recoveredValue125)).getUpperBounds();
                           java.lang.reflect.Type[] recoveredValue130 = recoveredValue129;
                           int recoveredValue131 = recoveredValue128.length;
                           if (recoveredValue131 != 1) {
                              int recoveredValue132 = recoveredValue130.length;
                              if (recoveredValue132 != 1) {
                                 java.lang.reflect.WildcardType recoveredValue133 = recoveredValue126;
                                 recoveredValue153 = (java.lang.Object)(recoveredValue133);
                                 break joinrecoveredValue123;
                              } else {
                                 java.lang.reflect.Type recoveredValue135 = recoveredValue130[0];
                                 java.lang.reflect.Type recoveredValue136 = com.spire.presentation.packages.spryiq.spr_u2531__u2531_((java.lang.reflect.Type)(arg0), (java.lang.Class)(arg1), (java.lang.reflect.Type)(recoveredValue135), (java.util.Map)(arg3));
                                 java.lang.reflect.Type recoveredValue137 = recoveredValue136;
                                 java.lang.reflect.Type recoveredValue138 = recoveredValue130[0];
                                 if (((java.lang.Object)(recoveredValue136)) == ((java.lang.Object)(recoveredValue138))) {
                                    java.lang.reflect.WildcardType recoveredValue139 = recoveredValue126;
                                    recoveredValue153 = (java.lang.Object)(recoveredValue139);
                                    break joinrecoveredValue123;
                                 } else {
                                    java.lang.reflect.WildcardType recoveredValue141 = com.spire.presentation.packages.spryiq.spr_u2512__u2532_((java.lang.reflect.Type)(recoveredValue137));
                                    java.lang.reflect.WildcardType recoveredValue142 = recoveredValue141;
                                    recoveredValue153 = (java.lang.Object)(recoveredValue142);
                                    break joinrecoveredValue123;
                                 }
                              }
                           } else {
                              java.lang.reflect.Type recoveredValue144 = recoveredValue128[0];
                              java.lang.reflect.Type recoveredValue145 = com.spire.presentation.packages.spryiq.spr_u2531__u2531_((java.lang.reflect.Type)(arg0), (java.lang.Class)(arg1), (java.lang.reflect.Type)(recoveredValue144), (java.util.Map)(arg3));
                              java.lang.reflect.Type recoveredValue146 = recoveredValue145;
                              java.lang.reflect.Type recoveredValue147 = recoveredValue128[0];
                              if (((java.lang.Object)(recoveredValue145)) == ((java.lang.Object)(recoveredValue147))) {
                                 java.lang.reflect.WildcardType recoveredValue148 = recoveredValue126;
                                 recoveredValue153 = (java.lang.Object)(recoveredValue148);
                                 break joinrecoveredValue123;
                              } else {
                                 java.lang.reflect.WildcardType recoveredValue150 = com.spire.presentation.packages.spryiq.spr_uFEFF__u2014__u2531_((java.lang.reflect.Type)(recoveredValue146));
                                 java.lang.reflect.WildcardType recoveredValue151 = recoveredValue150;
                                 recoveredValue153 = (java.lang.Object)(recoveredValue151);
                                 break joinrecoveredValue123;
                              }
                           }
                        }
                        }
                        joinrecoveredValue154: {
                  if (recoveredValue2 == null) {
                           
                           break joinrecoveredValue154;
                        } else {
                           java.lang.Object recoveredValue156 = ((java.util.Map)(arg3)).put((java.lang.Object)(recoveredValue2), (java.lang.Object)(recoveredValue153));
                           
                           break joinrecoveredValue154;
                        }
                        }
                        return (java.lang.reflect.Type)(recoveredValue153);
                     } else {
                        java.lang.reflect.ParameterizedType recoveredValue158 = (java.lang.reflect.ParameterizedType)((java.lang.Object)(recoveredValue1));
                        java.lang.reflect.ParameterizedType recoveredValue159 = recoveredValue158;
                        java.lang.reflect.Type recoveredValue160 = ((java.lang.reflect.ParameterizedType)(recoveredValue158)).getOwnerType();
                        java.lang.reflect.Type recoveredValue161 = recoveredValue160;
                        java.lang.reflect.Type recoveredValue162 = com.spire.presentation.packages.spryiq.spr_u2531__u2531_((java.lang.reflect.Type)(arg0), (java.lang.Class)(arg1), (java.lang.reflect.Type)(recoveredValue161), (java.util.Map)(arg3));
                        java.lang.reflect.Type recoveredValue163 = recoveredValue162;
                        boolean recoveredValue164 = com.spire.presentation.packages.spryiq.spr_u2524__u2534_((java.lang.Object)(recoveredValue162), (java.lang.Object)(recoveredValue161));
                        int recoveredValue168;
                        joinrecoveredValue165: {
                  if ((recoveredValue164 ? 1 : 0) != 0) {
                           recoveredValue168 = (int)(0);
                           break joinrecoveredValue165;
                        } else {
                           recoveredValue168 = (int)(1);
                           break joinrecoveredValue165;
                        }
                        }
                        int recoveredValue169 = recoveredValue168;
                        java.lang.reflect.Type[] recoveredValue170 = ((java.lang.reflect.ParameterizedType)(recoveredValue159)).getActualTypeArguments();
                        java.lang.reflect.Type[] recoveredValue171 = recoveredValue170;
                        int recoveredValue172 = 0;
                        int recoveredValue173 = recoveredValue171.length;
                        int recoveredValue174 = recoveredValue173;
                        int recoveredValue175 = (int)(recoveredValue169);
                        java.lang.reflect.Type[] recoveredValue176 = (java.lang.reflect.Type[])(recoveredValue171);
                        int recoveredValue177 = (int)(recoveredValue172);
                        int recoveredValue178 = (int)(recoveredValue172);
                        looprecoveredValue179: while (true) {
                           if (recoveredValue178 >= recoveredValue174) {
                              java.lang.reflect.ParameterizedType recoveredValue185;
                              joinrecoveredValue180: {
                        if (recoveredValue175 == 0) {
                                 recoveredValue185 = (java.lang.reflect.ParameterizedType)(recoveredValue159);
                                 break joinrecoveredValue180;
                              } else {
                                 java.lang.reflect.Type recoveredValue182 = ((java.lang.reflect.ParameterizedType)(recoveredValue159)).getRawType();
                                 java.lang.reflect.ParameterizedType recoveredValue183 = com.spire.presentation.packages.spryiq.spr_u222C__u2532_((java.lang.reflect.Type)(recoveredValue163), (java.lang.reflect.Type)(recoveredValue182), (java.lang.reflect.Type[])(recoveredValue176));
                                 recoveredValue185 = (java.lang.reflect.ParameterizedType)(recoveredValue183);
                                 break joinrecoveredValue180;
                              }
                              }
                              java.lang.reflect.ParameterizedType recoveredValue186 = recoveredValue185;
                              joinrecoveredValue187: {
                        if (recoveredValue2 == null) {
                                 
                                 break joinrecoveredValue187;
                              } else {
                                 java.lang.Object recoveredValue189 = ((java.util.Map)(arg3)).put((java.lang.Object)(recoveredValue2), (java.lang.Object)(recoveredValue186));
                                 
                                 break joinrecoveredValue187;
                              }
                              }
                              return (java.lang.reflect.Type)(recoveredValue186);
                           } else {
                              java.lang.reflect.Type recoveredValue191 = recoveredValue176[recoveredValue177];
                              java.lang.reflect.Type recoveredValue192 = com.spire.presentation.packages.spryiq.spr_u2531__u2531_((java.lang.reflect.Type)(arg0), (java.lang.Class)(arg1), (java.lang.reflect.Type)(recoveredValue191), (java.util.Map)(arg3));
                              java.lang.reflect.Type recoveredValue193 = recoveredValue192;
                              java.lang.reflect.Type recoveredValue194 = recoveredValue176[recoveredValue177];
                              boolean recoveredValue195 = com.spire.presentation.packages.spryiq.spr_u2524__u2534_((java.lang.Object)(recoveredValue192), (java.lang.Object)(recoveredValue194));
                              int recoveredValue208;
                              java.lang.reflect.Type[] recoveredValue209;
                              joinrecoveredValue196: {
                        if ((recoveredValue195 ? 1 : 0) != 0) {
                                 recoveredValue208 = (int)(recoveredValue175);
                        recoveredValue209 = (java.lang.reflect.Type[])(recoveredValue176);
                                 break joinrecoveredValue196;
                              } else {
                                 int recoveredValue205;
                                 java.lang.reflect.Type[] recoveredValue206;
                                 joinrecoveredValue198: {
                           if (recoveredValue175 != 0) {
                                    recoveredValue205 = (int)(recoveredValue175);
                           recoveredValue206 = (java.lang.reflect.Type[])(recoveredValue176);
                                    break joinrecoveredValue198;
                                 } else {
                                    java.lang.Object recoveredValue200 = ((java.lang.reflect.Type[])(recoveredValue176)).clone();
                                    java.lang.reflect.Type[] recoveredValue201 = (java.lang.reflect.Type[])((java.lang.Object)(recoveredValue200));
                                    java.lang.reflect.Type[] recoveredValue202 = recoveredValue201;
                                    int recoveredValue203 = 1;
                                    recoveredValue205 = (int)(recoveredValue203);
                           recoveredValue206 = (java.lang.reflect.Type[])(recoveredValue202);
                                    break joinrecoveredValue198;
                                 }
                                 }
                                 ((java.lang.Object[])(recoveredValue206))[recoveredValue177] = recoveredValue193;
                                 recoveredValue208 = (int)(recoveredValue205);
                        recoveredValue209 = (java.lang.reflect.Type[])(recoveredValue206);
                                 break joinrecoveredValue196;
                              }
                              }
                              int recoveredValue210 = recoveredValue177 + (1);
                              int recoveredValue211 = (int)(recoveredValue208);
                              java.lang.reflect.Type[] recoveredValue212 = (java.lang.reflect.Type[])(recoveredValue209);
                              int recoveredValue213 = (int)(recoveredValue210);
                              int recoveredValue214 = (int)(recoveredValue210);
                              recoveredValue175 = recoveredValue211;
                              recoveredValue176 = recoveredValue212;
                              recoveredValue177 = recoveredValue213;
                              recoveredValue178 = recoveredValue214;
                              continue looprecoveredValue179;
                           }
                        }
                     }
                  } else {
                     java.lang.reflect.GenericArrayType recoveredValue215 = (java.lang.reflect.GenericArrayType)((java.lang.Object)(recoveredValue1));
                     java.lang.reflect.GenericArrayType recoveredValue216 = recoveredValue215;
                     java.lang.reflect.Type recoveredValue217 = ((java.lang.reflect.GenericArrayType)(recoveredValue215)).getGenericComponentType();
                     java.lang.reflect.Type recoveredValue218 = recoveredValue217;
                     java.lang.reflect.Type recoveredValue219 = com.spire.presentation.packages.spryiq.spr_u2531__u2531_((java.lang.reflect.Type)(arg0), (java.lang.Class)(arg1), (java.lang.reflect.Type)(recoveredValue218), (java.util.Map)(arg3));
                     java.lang.reflect.Type recoveredValue220 = recoveredValue219;
                     boolean recoveredValue221 = com.spire.presentation.packages.spryiq.spr_u2524__u2534_((java.lang.Object)(recoveredValue218), (java.lang.Object)(recoveredValue220));
                     java.lang.reflect.GenericArrayType recoveredValue226;
                     joinrecoveredValue222: {
               if ((recoveredValue221 ? 1 : 0) == 0) {
                        java.lang.reflect.GenericArrayType recoveredValue223 = com.spire.presentation.packages.spryiq.spr_u2042__u2532_((java.lang.reflect.Type)(recoveredValue220));
                        recoveredValue226 = (java.lang.reflect.GenericArrayType)(recoveredValue223);
                        break joinrecoveredValue222;
                     } else {
                        recoveredValue226 = (java.lang.reflect.GenericArrayType)(recoveredValue216);
                        break joinrecoveredValue222;
                     }
                     }
                     java.lang.reflect.GenericArrayType recoveredValue227 = recoveredValue226;
                     joinrecoveredValue228: {
               if (recoveredValue2 == null) {
                        
                        break joinrecoveredValue228;
                     } else {
                        java.lang.Object recoveredValue230 = ((java.util.Map)(arg3)).put((java.lang.Object)(recoveredValue2), (java.lang.Object)(recoveredValue227));
                        
                        break joinrecoveredValue228;
                     }
                     }
                     return (java.lang.reflect.Type)(recoveredValue227);
                  }
               } else {
                  java.lang.Class recoveredValue232 = (java.lang.Class)((java.lang.Object)(recoveredValue1));
                  java.lang.Class recoveredValue233 = recoveredValue232;
                  java.lang.Class recoveredValue234 = ((java.lang.Class)(recoveredValue232)).getComponentType();
                  java.lang.Class recoveredValue235 = recoveredValue234;
                  java.lang.reflect.Type recoveredValue236 = com.spire.presentation.packages.spryiq.spr_u2531__u2531_((java.lang.reflect.Type)(arg0), (java.lang.Class)(arg1), (java.lang.reflect.Type)(recoveredValue235), (java.util.Map)(arg3));
                  java.lang.reflect.Type recoveredValue237 = recoveredValue236;
                  boolean recoveredValue238 = com.spire.presentation.packages.spryiq.spr_u2524__u2534_((java.lang.Object)(recoveredValue235), (java.lang.Object)(recoveredValue237));
                  java.lang.Object recoveredValue243;
                  joinrecoveredValue239: {
            if ((recoveredValue238 ? 1 : 0) == 0) {
                     java.lang.reflect.GenericArrayType recoveredValue240 = com.spire.presentation.packages.spryiq.spr_u2042__u2532_((java.lang.reflect.Type)(recoveredValue237));
                     recoveredValue243 = (java.lang.Object)(recoveredValue240);
                     break joinrecoveredValue239;
                  } else {
                     recoveredValue243 = (java.lang.Object)(recoveredValue233);
                     break joinrecoveredValue239;
                  }
                  }
                  java.lang.Object recoveredValue244 = recoveredValue243;
                  joinrecoveredValue245: {
            if (recoveredValue2 == null) {
                     
                     break joinrecoveredValue245;
                  } else {
                     java.lang.Object recoveredValue247 = ((java.util.Map)(arg3)).put((java.lang.Object)(recoveredValue2), (java.lang.Object)(recoveredValue244));
                     
                     break joinrecoveredValue245;
                  }
                  }
                  return (java.lang.reflect.Type)(recoveredValue244);
               }
            }
         } else {
            java.lang.reflect.TypeVariable recoveredValue249 = (java.lang.reflect.TypeVariable)((java.lang.Object)(recoveredValue1));
            java.lang.reflect.TypeVariable recoveredValue250 = recoveredValue249;
            java.lang.Object recoveredValue251 = ((java.util.Map)(arg3)).get((java.lang.Object)(recoveredValue250));
            java.lang.reflect.Type recoveredValue252 = (java.lang.reflect.Type)((java.lang.Object)(recoveredValue251));
            java.lang.reflect.Type recoveredValue253 = recoveredValue252;
            if (!(recoveredValue252 == null)) {
               java.lang.Class recoveredValue254 = java.lang.Void.TYPE;
               if (!(((java.lang.Object)(recoveredValue253)) != ((java.lang.Object)(recoveredValue254)))) {
                  return (java.lang.reflect.Type)(recoveredValue1);
               }
               return (java.lang.reflect.Type)(recoveredValue253);
            }
            java.lang.Class recoveredValue255 = java.lang.Void.TYPE;
            java.lang.Object recoveredValue256 = ((java.util.Map)(arg3)).put((java.lang.Object)(recoveredValue250), (java.lang.Object)(recoveredValue255));
            java.lang.reflect.TypeVariable recoveredValue261;
            joinrecoveredValue257: {
      if (recoveredValue2 != null) {
               recoveredValue261 = (java.lang.reflect.TypeVariable)(recoveredValue2);
               break joinrecoveredValue257;
            } else {
               java.lang.reflect.TypeVariable recoveredValue259 = recoveredValue250;
               recoveredValue261 = (java.lang.reflect.TypeVariable)(recoveredValue259);
               break joinrecoveredValue257;
            }
            }
            java.lang.reflect.Type recoveredValue262 = com.spire.presentation.packages.spryiq.spr_u250C__u2532_((java.lang.reflect.Type)(arg0), (java.lang.Class)(arg1), (java.lang.reflect.TypeVariable)(recoveredValue250));
            java.lang.reflect.Type recoveredValue263 = recoveredValue262;
            if (((java.lang.Object)(recoveredValue262)) != ((java.lang.Object)(recoveredValue250))) {
               java.lang.reflect.Type recoveredValue264 = (java.lang.reflect.Type)(recoveredValue263);
               java.lang.reflect.TypeVariable recoveredValue265 = (java.lang.reflect.TypeVariable)(recoveredValue261);
               recoveredValue1 = recoveredValue264;
               recoveredValue2 = recoveredValue265;
               continue looprecoveredValue3;
            } else {
               joinrecoveredValue266: {
         if (recoveredValue261 == null) {
                  
                  break joinrecoveredValue266;
               } else {
                  java.lang.Object recoveredValue268 = ((java.util.Map)(arg3)).put((java.lang.Object)(recoveredValue261), (java.lang.Object)(recoveredValue263));
                  
                  break joinrecoveredValue266;
               }
               }
               return (java.lang.reflect.Type)(recoveredValue263);
            }
         }
      }
   }

   private spryiq() {
      super();
      java.lang.UnsupportedOperationException recoveredValue1 = new java.lang.UnsupportedOperationException();
      throw recoveredValue1;
   }

}
