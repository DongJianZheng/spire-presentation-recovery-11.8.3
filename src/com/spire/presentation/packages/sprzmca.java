package com.spire.presentation.packages;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;

public class sprzmca implements sprcha {
   private boolean spr_u2031_ = false;

   @Override
   public java.lang.String spr_u203B__u2026_(java.lang.Class arg0) {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.StringBuilder recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = ((java.lang.Class)(arg0)).getName();
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprzmca)(this)).spr_u244A__u2159_((java.lang.String)(recoveredValue3));
      java.lang.StringBuilder recoveredValue5 = ((java.lang.StringBuilder)(recoveredValue1)).append((java.lang.String)(recoveredValue4));
      java.lang.reflect.TypeVariable[] recoveredValue6 = ((java.lang.Class)(arg0)).getTypeParameters();
      java.lang.String recoveredValue7 = this.spr_u233C__u2159_((java.lang.reflect.TypeVariable[])(recoveredValue6));
      java.lang.StringBuilder recoveredValue8 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue7));
      java.lang.String recoveredValue9 = ((java.lang.StringBuilder)(recoveredValue2)).toString();
      return (java.lang.String)(recoveredValue9);
   }

   @Override
   public String spr_u215E__u2026_/* $VF was: spr⅞… */(Type[] atype) {
      StringBuilder stringbuilder = new StringBuilder();
      ArrayList arraylist = new ArrayList();
      Type[] atype1 = atype;
      int i = atype.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         Type type = atype1[j];
         j++;
         arraylist.add(this.spr_u25D1__u2026_/* $VF was: spr◑… */(type));
      }

      String[] astring1 = new String[arraylist.size()];
      boolean flag = true;
      String[] astring = (java.lang.String[]) arraylist.toArray(astring1);
      stringbuilder.append(sprraia.spr_u25A1__u21C6__uFEFF__u2014_/* $VF was: spr□⇆﻿— */(this.spr_u25A4__u2158_/* $VF was: spr▤⅘ */(",") + " ", astring));
      return stringbuilder.toString();
   }

   @Override
   public String spr_u2019__u2026_/* $VF was: spr’… */(Field field) {
      StringBuilder stringbuilder = new StringBuilder();
      Type[] atype1 = new Type[1];
      boolean flag = true;
      atype1[0] = field.getGenericType();
      Type[] atype = atype1;
      stringbuilder.append(this.spr_u215E__u2026_/* $VF was: spr⅞… */(atype));
      stringbuilder.append(" ");
      stringbuilder.append(this.spr_u2159__u2158_/* $VF was: spr⅙⅘ */(field.getName(), spryica.spr_u2031_));
      return stringbuilder.toString();
   }

   public String spr_u2023__u2159_/* $VF was: spr‣⅙ */(String s) {
      return s;
   }

   public boolean spr_u2507__u2159_/* $VF was: spr┇⅙ */() {
      return this.spr_u2031_;
   }

   public String spr_u25A4__u2158_/* $VF was: spr▤⅘ */(String s) {
      return s;
   }

   public void spr_u2551__u2159_/* $VF was: spr║⅙ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public String spr_u2544__u2026_/* $VF was: spr╄… */(Constructor constructor) {
      StringBuilder stringbuilder;
      (stringbuilder = new StringBuilder()).append(this.spr_u2159__u2158_/* $VF was: spr⅙⅘ */(sprqte.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q=];"), spryica.spr_u2026_));
      stringbuilder.append(this.spr_u25A4__u2158_/* $VF was: spr▤⅘ */("("));
      stringbuilder.append(this.spr_u215E__u2026_/* $VF was: spr⅞… */(constructor.getGenericParameterTypes()));
      stringbuilder.append(this.spr_u25A4__u2158_/* $VF was: spr▤⅘ */(")"));
      return stringbuilder.toString();
   }

   @Override
   public String spr_u25D1__u2026_/* $VF was: spr◑… */(Type type) {
      if (!(type instanceof ParameterizedType)) {
         if (type instanceof TypeVariable) {
            return this.spr_u2023__u2159_/* $VF was: spr‣⅙ */(((TypeVariable)type).getName());
         } else if (type instanceof GenericArrayType) {
            return this.spr_u2023__u2159_/* $VF was: spr‣⅙ */(((GenericArrayType)type).toString());
         } else if (type instanceof WildcardType) {
            return this.spr_u2023__u2159_/* $VF was: spr‣⅙ */(((WildcardType)type).toString());
         } else if (type instanceof Class) {
            return this.spr_u2023__u2159_/* $VF was: spr‣⅙ */(((Class)type).getName());
         } else {
            throw new sprrdia();
         }
      } else {
         StringBuilder stringbuilder = new StringBuilder();
         ArrayList arraylist = new ArrayList();
         ParameterizedType parameterizedtype = (ParameterizedType)type;
         stringbuilder.append(this.spr_u2023__u2159_/* $VF was: spr‣⅙ */(this.spr_u25D1__u2026_/* $VF was: spr◑… */(parameterizedtype.getRawType())));
         Type[] atype = parameterizedtype.getActualTypeArguments();
         int i = atype.length;

         int j;
         for (int k = j = 0; k < i; k = j) {
            Type type1 = atype[j];
            j++;
            arraylist.add(this.spr_u25D1__u2026_/* $VF was: spr◑… */(type1));
         }

         stringbuilder.append("<");
         String[] astring1 = new String[arraylist.size()];
         boolean flag = true;
         String[] astring = (java.lang.String[]) arraylist.toArray(astring1);
         stringbuilder.append(sprraia.spr_u25A1__u21C6__uFEFF__u2014_/* $VF was: spr□⇆﻿— */(this.spr_u25A4__u2158_/* $VF was: spr▤⅘ */(",") + " ", astring));
         stringbuilder.append(">");
         return stringbuilder.toString();
      }
   }

   public String spr_u244A__u2159_/* $VF was: spr⑊⅙ */(String s) {
      return s;
   }

   public String spr_u2159__u2158_/* $VF was: spr⅙⅘ */(String s, spryica spryica) {
      return s;
   }

   @Override
   public String spr_u25CD__u2026_/* $VF was: spr◍… */(Method method) {
      StringBuilder stringbuilder = new StringBuilder();
      Type[] atype1 = new Type[1];
      boolean flag = true;
      atype1[0] = method.getGenericReturnType();
      Type[] atype = atype1;
      stringbuilder.append(this.spr_u215E__u2026_/* $VF was: spr⅞… */(atype));
      stringbuilder.append(" ");
      stringbuilder.append(this.spr_u2159__u2158_/* $VF was: spr⅙⅘ */(method.getName(), spryica.spr_u203C_));
      stringbuilder.append(this.spr_u25A4__u2158_/* $VF was: spr▤⅘ */("("));
      stringbuilder.append(this.spr_u215E__u2026_/* $VF was: spr⅞… */(method.getGenericParameterTypes()));
      stringbuilder.append(this.spr_u25A4__u2158_/* $VF was: spr▤⅘ */(")"));
      return stringbuilder.toString();
   }

   private java.lang.String spr_u233C__u2159_(java.lang.reflect.TypeVariable[] arg0) {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.StringBuilder recoveredValue2 = recoveredValue1;
      java.util.ArrayList recoveredValue4 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue5 = recoveredValue4;
      java.lang.reflect.TypeVariable[] recoveredValue6 = arg0;
      int recoveredValue7 = arg0.length;
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = 0;
      int recoveredValue10 = (int)(recoveredValue9);
      int recoveredValue11 = (int)(0);
      looprecoveredValue12: while (true) {
         if (recoveredValue11 >= recoveredValue8) {
            int recoveredValue13 = ((java.util.List)(recoveredValue5)).size();
            if (recoveredValue13 <= 0) {
               java.lang.String recoveredValue14 = ((java.lang.StringBuilder)(recoveredValue2)).toString();
               return (java.lang.String)(recoveredValue14);
            } else {
               java.lang.String recoveredValue15 = "<";
               java.lang.StringBuilder recoveredValue16 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue15));
               int recoveredValue17 = ((java.util.List)(recoveredValue5)).size();
               java.lang.String[] recoveredValue18 = new java.lang.String[recoveredValue17];
               java.lang.Object[] recoveredValue19 = ((java.util.List)(recoveredValue5)).toArray((java.lang.Object[])(recoveredValue18));
               java.lang.String[] recoveredValue20 = (java.lang.String[])((java.lang.Object)(recoveredValue19));
               java.lang.String[] recoveredValue21 = recoveredValue20;
               java.lang.StringBuilder recoveredValue23 = new java.lang.StringBuilder();
               java.lang.String recoveredValue24 = ",";
               java.lang.String recoveredValue25 = ((com.spire.presentation.packages.sprzmca)(this)).spr_u25A4__u2158_((java.lang.String)(recoveredValue24));
               java.lang.StringBuilder recoveredValue26 = ((java.lang.StringBuilder)(recoveredValue23)).append((java.lang.String)(recoveredValue25));
               java.lang.String recoveredValue27 = " ";
               java.lang.StringBuilder recoveredValue28 = ((java.lang.StringBuilder)(recoveredValue26)).append((java.lang.String)(recoveredValue27));
               java.lang.String recoveredValue29 = ((java.lang.StringBuilder)(recoveredValue28)).toString();
               java.lang.String recoveredValue30 = com.spire.presentation.packages.sprraia.spr_u25A1__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue29), (java.lang.String[])(recoveredValue21));
               java.lang.StringBuilder recoveredValue31 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue30));
               java.lang.String recoveredValue32 = ">";
               java.lang.StringBuilder recoveredValue33 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue32));
               java.lang.String recoveredValue34 = ((java.lang.StringBuilder)(recoveredValue2)).toString();
               return (java.lang.String)(recoveredValue34);
            }
         } else {
            java.lang.reflect.TypeVariable recoveredValue35 = recoveredValue6[recoveredValue10];
            java.lang.reflect.TypeVariable recoveredValue36 = recoveredValue35;
            int recoveredValue37 = recoveredValue10 + (1);
            java.lang.String recoveredValue38 = ((com.spire.presentation.packages.sprzmca)(this)).spr_u25D1__u2026_((java.lang.reflect.Type)(recoveredValue36));
            boolean recoveredValue39 = ((java.util.List)(recoveredValue5)).add((java.lang.Object)(recoveredValue38));
            int recoveredValue40 = (int)(recoveredValue37);
            int recoveredValue41 = (int)(recoveredValue37);
            recoveredValue10 = recoveredValue40;
            recoveredValue11 = recoveredValue41;
            continue looprecoveredValue12;
         }
      }
   }
}
