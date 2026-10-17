package com.spire.presentation.packages;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;

public class sprwiq<T> {
   public final Class<? super T> spr_u203C_;
   public final Type spr_u201D_;
   public final int spr_u2031_;

   @Override
   public final String toString() {
      return spryiq.spr_u215F__u2533_/* $VF was: spr⅟┳ */(this.spr_u201D_);
   }

   @Override
   public final int hashCode() {
      return this.spr_u2031_;
   }

   @Override
   public final boolean equals(Object object) {
      return object instanceof sprwiq && spryiq.spr_u322C__u20DD__u2531_/* $VF was: spr㈬⃝┱ */(this.spr_u201D_, ((sprwiq)object).spr_u201D_);
   }

   @Deprecated
   public boolean spr_u251A__u2531_/* $VF was: spr┚┱ */(sprwiq<?> sprwiq) {
      return this.spr_u250E__u2530_/* $VF was: spr┎┰ */(sprwiq.spr_u2583_/* $VF was: spr▃ */());
   }

   public static sprwiq<?> spr_u2525__u2531_/* $VF was: spr┥┱ */(Type type, Type... atype) {
      return new sprwiq(spryiq.spr_u222C__u2532_/* $VF was: spr∬┲ */(null, type, atype));
   }

   public static sprwiq<?> spr_u2501__u2530_/* $VF was: spr━┰ */(Type type) {
      return new sprwiq(type);
   }

   public static sprwiq<?> spr_u233B__u2530_/* $VF was: spr⌻┰ */(Type type) {
      return new sprwiq(spryiq.spr_u2042__u2532_/* $VF was: spr⁂┲ */(type));
   }

   public static Type spr_u2509__u2531_/* $VF was: spr┉┱ */(Class<?> oclass) {
      Type type;
      if ((type = oclass.getGenericSuperclass()) instanceof Class) {
         throw new RuntimeException(sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("{)E3_.Q`B9F%\u00160W2W-S4S2\u0018"));
      } else {
         return spryiq.spr_u2523__u2532_/* $VF was: spr┣┲ */(((ParameterizedType)type).getActualTypeArguments()[0]);
      }
   }

   public final Type spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u201D_;
   }

   public sprwiq(Type type) {
      this.spr_u201D_ = spryiq.spr_u2523__u2532_/* $VF was: spr┣┲ */(sprthq.spr_u2527__u2531_/* $VF was: spr┧┱ */(type));
      this.spr_u203C_ = (Class<? super T>)spryiq.spr_u2507__u2532_/* $VF was: spr┇┲ */(this.spr_u201D_);
      this.spr_u2031_ = this.spr_u201D_.hashCode();
   }

   @Deprecated
   public boolean spr_u250E__u2530_/* $VF was: spr┎┰ */(Type type) {
      if (type == null) {
         return false;
      }

      if (this.spr_u201D_.equals(type)) {
         return true;
      }

      if (this.spr_u201D_ instanceof Class) {
         return this.spr_u203C_.isAssignableFrom(spryiq.spr_u2507__u2532_/* $VF was: spr┇┲ */(type));
      }

      if (this.spr_u201D_ instanceof ParameterizedType) {
         return spr_u2592__u2531_/* $VF was: spr▒┱ */(type, (ParameterizedType)this.spr_u201D_, new HashMap<>());
      }

      if (this.spr_u201D_ instanceof GenericArrayType) {
         return this.spr_u203C_.isAssignableFrom(spryiq.spr_u2507__u2532_/* $VF was: spr┇┲ */(type)) && spr_u2547__u2530_/* $VF was: spr╇┰ */(type, (GenericArrayType)this.spr_u201D_);
      }

      Type type1 = this.spr_u201D_;
      Class[] aclass = new Class[3];
      boolean flag = true;
      aclass[0] = Class.class;
      aclass[1] = ParameterizedType.class;
      aclass[2] = GenericArrayType.class;
      throw spr_uFE3B__u2530_/* $VF was: spr︻┰ */(type1, aclass);
   }

   @Deprecated
   public boolean spr_u201D__u2530_/* $VF was: spr”┰ */(Class<?> oclass) {
      return this.spr_u250E__u2530_/* $VF was: spr┎┰ */(oclass);
   }

   public sprwiq() {
      this.spr_u201D_ = spr_u2509__u2531_/* $VF was: spr┉┱ */(this.getClass());
      this.spr_u203C_ = (Class<? super T>)spryiq.spr_u2507__u2532_/* $VF was: spr┇┲ */(this.spr_u201D_);
      this.spr_u2031_ = this.spr_u201D_.hashCode();
   }

   public final Class<? super T> spr_u253B__u2530_/* $VF was: spr┻┰ */() {
      return this.spr_u203C_;
   }

   public static <T> sprwiq<T> spr_u2506__u2530_/* $VF was: spr┆┰ */(Class<T> oclass) {
      return new sprwiq<>(oclass);
   }

   private static boolean spr_u2547__u2530_(java.lang.reflect.Type arg0, java.lang.reflect.GenericArrayType arg1) {
      java.lang.reflect.Type recoveredValue0 = ((java.lang.reflect.GenericArrayType)(arg1)).getGenericComponentType();
      java.lang.reflect.Type recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = (recoveredValue0 instanceof java.lang.reflect.ParameterizedType);
      if ((recoveredValue2 ? 1 : 0) == 0) {
         return ((1 & 1) != 0);
      } else {
         java.lang.reflect.Type recoveredValue3 = arg0;
         boolean recoveredValue4 = (arg0 instanceof java.lang.reflect.GenericArrayType);
         if ((recoveredValue4 ? 1 : 0) == 0) {
            boolean recoveredValue5 = (arg0 instanceof java.lang.Class);
            if ((recoveredValue5 ? 1 : 0) == 0) {
               java.lang.reflect.ParameterizedType recoveredValue6 = (java.lang.reflect.ParameterizedType)(recoveredValue1);
               java.util.HashMap recoveredValue8 = new java.util.HashMap();
               boolean recoveredValue9 = com.spire.presentation.packages.sprwiq.spr_u2592__u2531_((java.lang.reflect.Type)(recoveredValue3), (java.lang.reflect.ParameterizedType)(recoveredValue6), (java.util.Map)(recoveredValue8));
               return recoveredValue9;
            } else {
               java.lang.Class recoveredValue10 = (java.lang.Class)(arg0);
               java.lang.Class recoveredValue11 = recoveredValue10;
               java.lang.Class recoveredValue12 = (java.lang.Class)(recoveredValue11);
               java.lang.Class recoveredValue13 = (java.lang.Class)(recoveredValue10);
               looprecoveredValue14: while (true) {
                  boolean recoveredValue15 = ((java.lang.Class)(recoveredValue13)).isArray();
                  if ((recoveredValue15 ? 1 : 0) == 0) {
                     java.lang.Class recoveredValue16 = recoveredValue12;
                     java.lang.reflect.ParameterizedType recoveredValue17 = (java.lang.reflect.ParameterizedType)(recoveredValue1);
                     java.util.HashMap recoveredValue19 = new java.util.HashMap();
                     boolean recoveredValue20 = com.spire.presentation.packages.sprwiq.spr_u2592__u2531_((java.lang.reflect.Type)(recoveredValue16), (java.lang.reflect.ParameterizedType)(recoveredValue17), (java.util.Map)(recoveredValue19));
                     return recoveredValue20;
                  } else {
                     java.lang.Class recoveredValue21 = ((java.lang.Class)(recoveredValue12)).getComponentType();
                     java.lang.Class recoveredValue22 = recoveredValue21;
                     java.lang.Class recoveredValue23 = (java.lang.Class)(recoveredValue22);
                     java.lang.Class recoveredValue24 = (java.lang.Class)(recoveredValue21);
                     recoveredValue12 = recoveredValue23;
                     recoveredValue13 = recoveredValue24;
                     continue looprecoveredValue14;
                  }
               }
            }
         } else {
            java.lang.reflect.GenericArrayType recoveredValue25 = (java.lang.reflect.GenericArrayType)(arg0);
            java.lang.reflect.Type recoveredValue26 = ((java.lang.reflect.GenericArrayType)(recoveredValue25)).getGenericComponentType();
            java.lang.reflect.Type recoveredValue27 = recoveredValue26;
            java.lang.reflect.ParameterizedType recoveredValue28 = (java.lang.reflect.ParameterizedType)(recoveredValue1);
            java.util.HashMap recoveredValue30 = new java.util.HashMap();
            boolean recoveredValue31 = com.spire.presentation.packages.sprwiq.spr_u2592__u2531_((java.lang.reflect.Type)(recoveredValue26), (java.lang.reflect.ParameterizedType)(recoveredValue28), (java.util.Map)(recoveredValue30));
            return recoveredValue31;
         }
      }
   }

   private static java.lang.AssertionError spr_uFE3B__u2530_(java.lang.reflect.Type arg0, java.lang.Class<?>... arg1) {
      java.lang.StringBuilder recoveredValue3 = new java.lang.StringBuilder((java.lang.String)((com.spire.presentation.packages.sprupq.spr_u2156__u201C_((java.lang.String)(("Pg`qulf}`m%}|y`'%L}y`jqla)jg`)jo?)"))))));
      java.lang.StringBuilder recoveredValue4 = recoveredValue3;
      java.lang.Class[] recoveredValue5 = arg1;
      int recoveredValue6 = arg1.length;
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = 0;
      int recoveredValue9 = (int)(recoveredValue8);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= recoveredValue7) {
            java.lang.String recoveredValue12 = "kp}%nj}?)";
            java.lang.String recoveredValue13 = com.spire.presentation.packages.sprupq.spr_u2156__u201C_((java.lang.String)(recoveredValue12));
            java.lang.StringBuilder recoveredValue14 = ((java.lang.StringBuilder)(recoveredValue4)).append((java.lang.String)(recoveredValue13));
            java.lang.Class recoveredValue15 = ((java.lang.Object)(arg0)).getClass();
            java.lang.String recoveredValue16 = ((java.lang.Class)(recoveredValue15)).getName();
            java.lang.StringBuilder recoveredValue17 = ((java.lang.StringBuilder)(recoveredValue14)).append((java.lang.String)(recoveredValue16));
            java.lang.String recoveredValue18 = "l\u0016&Y2\u00164O0S`B/]%Xz\u0016";
            java.lang.String recoveredValue19 = com.spire.presentation.packages.sprwob.spr_u2156__u201C_((java.lang.String)(recoveredValue18));
            java.lang.StringBuilder recoveredValue20 = ((java.lang.StringBuilder)(recoveredValue17)).append((java.lang.String)(recoveredValue19));
            java.lang.String recoveredValue21 = ((java.lang.Object)(arg0)).toString();
            java.lang.StringBuilder recoveredValue22 = ((java.lang.StringBuilder)(recoveredValue20)).append((java.lang.String)(recoveredValue21));
            java.lang.StringBuilder recoveredValue23 = ((java.lang.StringBuilder)(recoveredValue22)).append((char)((char)(46)));
            java.lang.AssertionError recoveredValue26 = new java.lang.AssertionError((java.lang.Object)((((java.lang.StringBuilder)(recoveredValue4)).toString())));
            return (java.lang.AssertionError)(recoveredValue26);
         } else {
            java.lang.Class recoveredValue27 = recoveredValue5[recoveredValue9];
            java.lang.Class recoveredValue28 = recoveredValue27;
            java.lang.String recoveredValue29 = ((java.lang.Class)(recoveredValue28)).getName();
            java.lang.StringBuilder recoveredValue30 = ((java.lang.StringBuilder)(recoveredValue4)).append((java.lang.String)(recoveredValue29));
            int recoveredValue31 = recoveredValue9 + (1);
            java.lang.String recoveredValue32 = "l\u0016";
            java.lang.String recoveredValue33 = com.spire.presentation.packages.sprwob.spr_u2156__u201C_((java.lang.String)(recoveredValue32));
            java.lang.StringBuilder recoveredValue34 = ((java.lang.StringBuilder)(recoveredValue30)).append((java.lang.String)(recoveredValue33));
            int recoveredValue35 = (int)(recoveredValue31);
            int recoveredValue36 = (int)(recoveredValue31);
            recoveredValue9 = recoveredValue35;
            recoveredValue10 = recoveredValue36;
            continue looprecoveredValue11;
         }
      }
   }

   private static boolean spr_u2592__u2531_(java.lang.reflect.Type arg0, java.lang.reflect.ParameterizedType arg1, java.util.Map<java.lang.String, java.lang.reflect.Type> arg2) {
      if (arg0 != null) {
         boolean recoveredValue0 = ((java.lang.Object)(arg1)).equals((java.lang.Object)(arg0));
         if ((recoveredValue0 ? 1 : 0) == 0) {
            java.lang.Class recoveredValue1 = com.spire.presentation.packages.spryiq.spr_u2507__u2532_((java.lang.reflect.Type)(arg0));
            java.lang.Class recoveredValue2 = recoveredValue1;
            java.lang.Object recoveredValue3 = null;
            boolean recoveredValue4 = (arg0 instanceof java.lang.reflect.ParameterizedType);
            if ((recoveredValue4 ? 1 : 0) == 0) {
               if (recoveredValue3 == null) {
                  java.lang.reflect.Type[] recoveredValue5 = ((java.lang.Class)(recoveredValue2)).getGenericInterfaces();
                  java.lang.reflect.Type[] recoveredValue6 = recoveredValue5;
                  int recoveredValue7 = recoveredValue5.length;
                  int recoveredValue8 = recoveredValue7;
                  int recoveredValue9 = 0;
                  int recoveredValue10 = (int)(recoveredValue9);
                  int recoveredValue11 = (int)(0);
                  looprecoveredValue12: while (true) {
                     if (recoveredValue11 >= recoveredValue8) {
                        java.lang.reflect.Type recoveredValue13 = ((java.lang.Class)(recoveredValue2)).getGenericSuperclass();
                        java.lang.reflect.Type recoveredValue14 = recoveredValue13;
                        java.util.HashMap recoveredValue16 = new java.util.HashMap((java.util.Map)(arg2));
                        boolean recoveredValue17 = com.spire.presentation.packages.sprwiq.spr_u2592__u2531_((java.lang.reflect.Type)(recoveredValue13), (java.lang.reflect.ParameterizedType)(arg1), (java.util.Map)(recoveredValue16));
                        return recoveredValue17;
                     } else {
                        java.lang.reflect.Type recoveredValue18 = recoveredValue6[recoveredValue10];
                        java.lang.reflect.Type recoveredValue19 = recoveredValue18;
                        java.util.HashMap recoveredValue21 = new java.util.HashMap((java.util.Map)(arg2));
                        boolean recoveredValue22 = com.spire.presentation.packages.sprwiq.spr_u2592__u2531_((java.lang.reflect.Type)(recoveredValue18), (java.lang.reflect.ParameterizedType)(arg1), (java.util.Map)(recoveredValue21));
                        if ((recoveredValue22 ? 1 : 0) == 0) {
                           int recoveredValue23 = recoveredValue10 + (1);
                           int recoveredValue24 = (int)(recoveredValue23);
                           int recoveredValue25 = (int)(recoveredValue23);
                           recoveredValue10 = recoveredValue24;
                           recoveredValue11 = recoveredValue25;
                           continue looprecoveredValue12;
                        } else {
                           return ((1 & 1) != 0);
                        }
                     }
                  }
               } else {
                  java.lang.reflect.Type[] recoveredValue26 = ((java.lang.reflect.ParameterizedType)(recoveredValue3)).getActualTypeArguments();
                  java.lang.reflect.Type[] recoveredValue27 = recoveredValue26;
                  java.lang.reflect.TypeVariable[] recoveredValue28 = ((java.lang.Class)(recoveredValue2)).getTypeParameters();
                  java.lang.reflect.TypeVariable[] recoveredValue29 = recoveredValue28;
                  int recoveredValue30 = 0;
                  int recoveredValue31 = (int)(recoveredValue30);
                  int recoveredValue32 = (int)(0);
                  looprecoveredValue33: while (true) {
                     int recoveredValue34 = recoveredValue27.length;
                     if (recoveredValue32 >= recoveredValue34) {
                        boolean recoveredValue35 = com.spire.presentation.packages.sprwiq.spr_u250D__u2531_((java.lang.reflect.ParameterizedType)((java.lang.reflect.ParameterizedType)(recoveredValue3)), (java.lang.reflect.ParameterizedType)(arg1), (java.util.Map)(arg2));
                        if ((recoveredValue35 ? 1 : 0) == 0) {
                           java.lang.reflect.Type[] recoveredValue36 = ((java.lang.Class)(recoveredValue2)).getGenericInterfaces();
                           java.lang.reflect.Type[] recoveredValue37 = recoveredValue36;
                           int recoveredValue38 = recoveredValue36.length;
                           int recoveredValue39 = recoveredValue38;
                           int recoveredValue40 = 0;
                           int recoveredValue41 = (int)(recoveredValue40);
                           int recoveredValue42 = (int)(0);
                           looprecoveredValue43: while (true) {
                              if (recoveredValue42 >= recoveredValue39) {
                                 java.lang.reflect.Type recoveredValue44 = ((java.lang.Class)(recoveredValue2)).getGenericSuperclass();
                                 java.lang.reflect.Type recoveredValue45 = recoveredValue44;
                                 java.util.HashMap recoveredValue47 = new java.util.HashMap((java.util.Map)(arg2));
                                 boolean recoveredValue48 = com.spire.presentation.packages.sprwiq.spr_u2592__u2531_((java.lang.reflect.Type)(recoveredValue44), (java.lang.reflect.ParameterizedType)(arg1), (java.util.Map)(recoveredValue47));
                                 return recoveredValue48;
                              } else {
                                 java.lang.reflect.Type recoveredValue49 = recoveredValue37[recoveredValue41];
                                 java.lang.reflect.Type recoveredValue50 = recoveredValue49;
                                 java.util.HashMap recoveredValue52 = new java.util.HashMap((java.util.Map)(arg2));
                                 boolean recoveredValue53 = com.spire.presentation.packages.sprwiq.spr_u2592__u2531_((java.lang.reflect.Type)(recoveredValue49), (java.lang.reflect.ParameterizedType)(arg1), (java.util.Map)(recoveredValue52));
                                 if ((recoveredValue53 ? 1 : 0) == 0) {
                                    int recoveredValue54 = recoveredValue41 + (1);
                                    int recoveredValue55 = (int)(recoveredValue54);
                                    int recoveredValue56 = (int)(recoveredValue54);
                                    recoveredValue41 = recoveredValue55;
                                    recoveredValue42 = recoveredValue56;
                                    continue looprecoveredValue43;
                                 } else {
                                    return ((1 & 1) != 0);
                                 }
                              }
                           }
                        } else {
                           return ((1 & 1) != 0);
                        }
                     } else {
                        java.lang.reflect.Type recoveredValue57 = recoveredValue27[recoveredValue31];
                        java.lang.reflect.Type recoveredValue58 = recoveredValue57;
                        java.lang.reflect.TypeVariable recoveredValue59 = recoveredValue29[recoveredValue31];
                        java.lang.reflect.TypeVariable recoveredValue60 = recoveredValue59;
                        java.lang.reflect.Type recoveredValue61 = (java.lang.reflect.Type)(recoveredValue58);
                        java.lang.reflect.Type recoveredValue62 = (java.lang.reflect.Type)(recoveredValue58);
                        looprecoveredValue63: while (true) {
                           boolean recoveredValue64 = (recoveredValue62 instanceof java.lang.reflect.TypeVariable);
                           if ((recoveredValue64 ? 1 : 0) == 0) {
                              int recoveredValue65 = recoveredValue31 + (1);
                              java.lang.String recoveredValue66 = ((java.lang.reflect.TypeVariable)(recoveredValue60)).getName();
                              java.lang.Object recoveredValue67 = ((java.util.Map)(arg2)).put((java.lang.Object)(recoveredValue66), (java.lang.Object)(recoveredValue61));
                              int recoveredValue68 = (int)(recoveredValue65);
                              int recoveredValue69 = (int)(recoveredValue65);
                              recoveredValue31 = recoveredValue68;
                              recoveredValue32 = recoveredValue69;
                              continue looprecoveredValue33;
                           } else {
                              java.lang.reflect.TypeVariable recoveredValue70 = (java.lang.reflect.TypeVariable)(recoveredValue61);
                              java.lang.reflect.TypeVariable recoveredValue71 = recoveredValue70;
                              java.lang.String recoveredValue72 = ((java.lang.reflect.TypeVariable)(recoveredValue71)).getName();
                              java.lang.Object recoveredValue73 = ((java.util.Map)(arg2)).get((java.lang.Object)(recoveredValue72));
                              java.lang.reflect.Type recoveredValue74 = (java.lang.reflect.Type)(recoveredValue73);
                              java.lang.reflect.Type recoveredValue75 = recoveredValue74;
                              java.lang.reflect.Type recoveredValue76 = (java.lang.reflect.Type)(recoveredValue75);
                              java.lang.reflect.Type recoveredValue77 = (java.lang.reflect.Type)(recoveredValue74);
                              recoveredValue61 = recoveredValue76;
                              recoveredValue62 = recoveredValue77;
                              continue looprecoveredValue63;
                           }
                        }
                     }
                  }
               }
            } else {
               java.lang.reflect.ParameterizedType recoveredValue78 = (java.lang.reflect.ParameterizedType)(arg0);
               java.lang.reflect.ParameterizedType recoveredValue79 = recoveredValue78;
               if (recoveredValue79 == null) {
                  java.lang.reflect.Type[] recoveredValue80 = ((java.lang.Class)(recoveredValue2)).getGenericInterfaces();
                  java.lang.reflect.Type[] recoveredValue81 = recoveredValue80;
                  int recoveredValue82 = recoveredValue80.length;
                  int recoveredValue83 = recoveredValue82;
                  int recoveredValue84 = 0;
                  int recoveredValue85 = (int)(recoveredValue84);
                  int recoveredValue86 = (int)(0);
                  looprecoveredValue87: while (true) {
                     if (recoveredValue86 >= recoveredValue83) {
                        java.lang.reflect.Type recoveredValue88 = ((java.lang.Class)(recoveredValue2)).getGenericSuperclass();
                        java.lang.reflect.Type recoveredValue89 = recoveredValue88;
                        java.util.HashMap recoveredValue91 = new java.util.HashMap((java.util.Map)(arg2));
                        boolean recoveredValue92 = com.spire.presentation.packages.sprwiq.spr_u2592__u2531_((java.lang.reflect.Type)(recoveredValue88), (java.lang.reflect.ParameterizedType)(arg1), (java.util.Map)(recoveredValue91));
                        return recoveredValue92;
                     } else {
                        java.lang.reflect.Type recoveredValue93 = recoveredValue81[recoveredValue85];
                        java.lang.reflect.Type recoveredValue94 = recoveredValue93;
                        java.util.HashMap recoveredValue96 = new java.util.HashMap((java.util.Map)(arg2));
                        boolean recoveredValue97 = com.spire.presentation.packages.sprwiq.spr_u2592__u2531_((java.lang.reflect.Type)(recoveredValue93), (java.lang.reflect.ParameterizedType)(arg1), (java.util.Map)(recoveredValue96));
                        if ((recoveredValue97 ? 1 : 0) == 0) {
                           int recoveredValue98 = recoveredValue85 + (1);
                           int recoveredValue99 = (int)(recoveredValue98);
                           int recoveredValue100 = (int)(recoveredValue98);
                           recoveredValue85 = recoveredValue99;
                           recoveredValue86 = recoveredValue100;
                           continue looprecoveredValue87;
                        } else {
                           return ((1 & 1) != 0);
                        }
                     }
                  }
               } else {
                  java.lang.reflect.Type[] recoveredValue101 = ((java.lang.reflect.ParameterizedType)(recoveredValue79)).getActualTypeArguments();
                  java.lang.reflect.Type[] recoveredValue102 = recoveredValue101;
                  java.lang.reflect.TypeVariable[] recoveredValue103 = ((java.lang.Class)(recoveredValue2)).getTypeParameters();
                  java.lang.reflect.TypeVariable[] recoveredValue104 = recoveredValue103;
                  int recoveredValue105 = 0;
                  int recoveredValue106 = (int)(recoveredValue105);
                  int recoveredValue107 = (int)(0);
                  looprecoveredValue108: while (true) {
                     int recoveredValue109 = recoveredValue102.length;
                     if (recoveredValue107 >= recoveredValue109) {
                        boolean recoveredValue110 = com.spire.presentation.packages.sprwiq.spr_u250D__u2531_((java.lang.reflect.ParameterizedType)(recoveredValue79), (java.lang.reflect.ParameterizedType)(arg1), (java.util.Map)(arg2));
                        if ((recoveredValue110 ? 1 : 0) == 0) {
                           java.lang.reflect.Type[] recoveredValue111 = ((java.lang.Class)(recoveredValue2)).getGenericInterfaces();
                           java.lang.reflect.Type[] recoveredValue112 = recoveredValue111;
                           int recoveredValue113 = recoveredValue111.length;
                           int recoveredValue114 = recoveredValue113;
                           int recoveredValue115 = 0;
                           int recoveredValue116 = (int)(recoveredValue115);
                           int recoveredValue117 = (int)(0);
                           looprecoveredValue118: while (true) {
                              if (recoveredValue117 >= recoveredValue114) {
                                 java.lang.reflect.Type recoveredValue119 = ((java.lang.Class)(recoveredValue2)).getGenericSuperclass();
                                 java.lang.reflect.Type recoveredValue120 = recoveredValue119;
                                 java.util.HashMap recoveredValue122 = new java.util.HashMap((java.util.Map)(arg2));
                                 boolean recoveredValue123 = com.spire.presentation.packages.sprwiq.spr_u2592__u2531_((java.lang.reflect.Type)(recoveredValue119), (java.lang.reflect.ParameterizedType)(arg1), (java.util.Map)(recoveredValue122));
                                 return recoveredValue123;
                              } else {
                                 java.lang.reflect.Type recoveredValue124 = recoveredValue112[recoveredValue116];
                                 java.lang.reflect.Type recoveredValue125 = recoveredValue124;
                                 java.util.HashMap recoveredValue127 = new java.util.HashMap((java.util.Map)(arg2));
                                 boolean recoveredValue128 = com.spire.presentation.packages.sprwiq.spr_u2592__u2531_((java.lang.reflect.Type)(recoveredValue124), (java.lang.reflect.ParameterizedType)(arg1), (java.util.Map)(recoveredValue127));
                                 if ((recoveredValue128 ? 1 : 0) == 0) {
                                    int recoveredValue129 = recoveredValue116 + (1);
                                    int recoveredValue130 = (int)(recoveredValue129);
                                    int recoveredValue131 = (int)(recoveredValue129);
                                    recoveredValue116 = recoveredValue130;
                                    recoveredValue117 = recoveredValue131;
                                    continue looprecoveredValue118;
                                 } else {
                                    return ((1 & 1) != 0);
                                 }
                              }
                           }
                        } else {
                           return ((1 & 1) != 0);
                        }
                     } else {
                        java.lang.reflect.Type recoveredValue132 = recoveredValue102[recoveredValue106];
                        java.lang.reflect.Type recoveredValue133 = recoveredValue132;
                        java.lang.reflect.TypeVariable recoveredValue134 = recoveredValue104[recoveredValue106];
                        java.lang.reflect.TypeVariable recoveredValue135 = recoveredValue134;
                        java.lang.reflect.Type recoveredValue136 = (java.lang.reflect.Type)(recoveredValue133);
                        java.lang.reflect.Type recoveredValue137 = (java.lang.reflect.Type)(recoveredValue133);
                        looprecoveredValue138: while (true) {
                           boolean recoveredValue139 = (recoveredValue137 instanceof java.lang.reflect.TypeVariable);
                           if ((recoveredValue139 ? 1 : 0) == 0) {
                              int recoveredValue140 = recoveredValue106 + (1);
                              java.lang.String recoveredValue141 = ((java.lang.reflect.TypeVariable)(recoveredValue135)).getName();
                              java.lang.Object recoveredValue142 = ((java.util.Map)(arg2)).put((java.lang.Object)(recoveredValue141), (java.lang.Object)(recoveredValue136));
                              int recoveredValue143 = (int)(recoveredValue140);
                              int recoveredValue144 = (int)(recoveredValue140);
                              recoveredValue106 = recoveredValue143;
                              recoveredValue107 = recoveredValue144;
                              continue looprecoveredValue108;
                           } else {
                              java.lang.reflect.TypeVariable recoveredValue145 = (java.lang.reflect.TypeVariable)(recoveredValue136);
                              java.lang.reflect.TypeVariable recoveredValue146 = recoveredValue145;
                              java.lang.String recoveredValue147 = ((java.lang.reflect.TypeVariable)(recoveredValue146)).getName();
                              java.lang.Object recoveredValue148 = ((java.util.Map)(arg2)).get((java.lang.Object)(recoveredValue147));
                              java.lang.reflect.Type recoveredValue149 = (java.lang.reflect.Type)(recoveredValue148);
                              java.lang.reflect.Type recoveredValue150 = recoveredValue149;
                              java.lang.reflect.Type recoveredValue151 = (java.lang.reflect.Type)(recoveredValue150);
                              java.lang.reflect.Type recoveredValue152 = (java.lang.reflect.Type)(recoveredValue149);
                              recoveredValue136 = recoveredValue151;
                              recoveredValue137 = recoveredValue152;
                              continue looprecoveredValue138;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            return ((1 & 1) != 0);
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private static boolean spr_u250D__u2531_(java.lang.reflect.ParameterizedType arg0, java.lang.reflect.ParameterizedType arg1, java.util.Map<java.lang.String, java.lang.reflect.Type> arg2) {
      java.lang.reflect.Type recoveredValue0 = ((java.lang.reflect.ParameterizedType)(arg0)).getRawType();
      java.lang.reflect.Type recoveredValue1 = ((java.lang.reflect.ParameterizedType)(arg1)).getRawType();
      boolean recoveredValue2 = ((java.lang.Object)(recoveredValue0)).equals((java.lang.Object)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         java.lang.reflect.Type[] recoveredValue3 = ((java.lang.reflect.ParameterizedType)(arg0)).getActualTypeArguments();
         java.lang.reflect.Type[] recoveredValue4 = recoveredValue3;
         java.lang.reflect.Type[] recoveredValue5 = ((java.lang.reflect.ParameterizedType)(arg1)).getActualTypeArguments();
         java.lang.reflect.Type[] recoveredValue6 = recoveredValue5;
         int recoveredValue7 = 0;
         int recoveredValue8 = (int)(recoveredValue7);
         int recoveredValue9 = (int)(0);
         looprecoveredValue10: while (true) {
            int recoveredValue11 = recoveredValue4.length;
            if (recoveredValue9 >= recoveredValue11) {
               return ((1 & 1) != 0);
            } else {
               java.lang.reflect.Type recoveredValue12 = recoveredValue4[recoveredValue8];
               java.lang.reflect.Type recoveredValue13 = recoveredValue6[recoveredValue8];
               boolean recoveredValue14 = com.spire.presentation.packages.sprwiq.spr_u250F__u2531_((java.lang.reflect.Type)(recoveredValue12), (java.lang.reflect.Type)(recoveredValue13), (java.util.Map)(arg2));
               if ((recoveredValue14 ? 1 : 0) != 0) {
                  int recoveredValue15 = recoveredValue8 + (1);
                  int recoveredValue16 = (int)(recoveredValue15);
                  int recoveredValue17 = (int)(recoveredValue15);
                  recoveredValue8 = recoveredValue16;
                  recoveredValue9 = recoveredValue17;
                  continue looprecoveredValue10;
               } else {
                  return ((0 & 1) != 0);
               }
            }
         }
      }
   }

   private static boolean spr_u250F__u2531_(java.lang.reflect.Type arg0, java.lang.reflect.Type arg1, java.util.Map<java.lang.String, java.lang.reflect.Type> arg2) {
      boolean recoveredValue0 = ((java.lang.Object)(arg1)).equals((java.lang.Object)(arg0));
      if ((recoveredValue0 ? 1 : 0) != 0) {
         return ((1 & 1) != 0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof java.lang.reflect.TypeVariable);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            java.lang.reflect.TypeVariable recoveredValue2 = (java.lang.reflect.TypeVariable)((java.lang.Object)(arg0));
            java.lang.String recoveredValue3 = ((java.lang.reflect.TypeVariable)(recoveredValue2)).getName();
            java.lang.Object recoveredValue4 = ((java.util.Map)(arg2)).get((java.lang.Object)(recoveredValue3));
            boolean recoveredValue5 = ((java.lang.Object)(arg1)).equals((java.lang.Object)(recoveredValue4));
            if ((recoveredValue5 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      }
   }
}
