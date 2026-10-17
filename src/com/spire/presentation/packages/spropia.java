package com.spire.presentation.packages;

import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public class spropia extends sprzxia {
   private static List<sprslja> spr_u203C_ = null;
   private final int spr_u201D_;
   private Object[] spr_u2031_;

   public spropia(int i, String s) {
      super(s);
      this.spr_u201D_ = i;
   }

   public void spr_u222B__u224B__uFEFF__u2014_/* $VF was: spr∫≋﻿— */(Object... aobject) {
      this.spr_u2031_ = aobject;
   }

   @Override
   public String getMessage() {
      return this.spr_u2514__u2243__uFEFF__u2014_/* $VF was: spr└≃﻿— */(sprrxca.spr_u322B__u20E1__u215A_/* $VF was: spr㈫⃡⅚ */(this.spr_u201D_));
   }

   public Object[] spr_u322D__u20DF__u2243__uFEFF__u2014_/* $VF was: spr㈭⃟≃﻿— */() {
      if (this.spr_u2031_ == null) {
         Object[] aobject = new Object[0];
         boolean flag = true;
         this.spr_u2031_ = aobject;
      }

      return this.spr_u2031_;
   }

   public String spr_u2514__u2243__uFEFF__u2014_/* $VF was: spr└≃﻿— */(String s) {
      String s1 = this.spr_u25A8__u2243__uFEFF__u2014_/* $VF was: spr▨≃﻿— */(s);
      StringBuilder stringbuilder = new StringBuilder();
      Formatter formatter = new Formatter(stringbuilder);
      formatter.format(Locale.getDefault(), s1, this.spr_u322D__u20DF__u2243__uFEFF__u2014_/* $VF was: spr㈭⃟≃﻿— */());
      formatter.close();
      System.out.println(new StringBuilder().insert(0, sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("+}*m5lyk-j0v>8d8")).append(stringbuilder.toString()).toString());
      return stringbuilder.toString();
   }

   public int spr_u2590__u224B__uFEFF__u2014_/* $VF was: spr▐≋﻿— */() {
      return this.spr_u201D_;
   }

   public spropia(String s, Throwable throwable) {
      super(s, throwable);
      this.spr_u201D_ = sprtlia.spr_u25CD__u222F__uFEFF__u2014_/* $VF was: spr◍∯﻿— */();
   }

   public spropia(String s) {
      this(sprtlia.spr_u25CD__u222F__uFEFF__u2014_/* $VF was: spr◍∯﻿— */(), s);
   }

   public spropia(int i) {
      this.spr_u201D_ = i;
   }

   static {
      String[] astring = new String[16];
      boolean flag = true;
      astring[0] = sprlida.spr_u2156__u201C_/* $VF was: spr⅖“ */("9!4!uV8U0\u000e0\u00010\u0015b\\8");
      astring[1] = sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("<hD}k");
      astring[2] = sprlida.spr_u2156__u201C_/* $VF was: spr⅖“ */("9!4!uV8U0\u0011i\\8");
      astring[3] = sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("<hD}`");
      astring[4] = sprlida.spr_u2156__u201C_/* $VF was: spr⅖“ */("9!4!uV8U0\u00190\u00010\u0011u\\8");
      astring[5] = sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("<hD}|");
      astring[6] = sprlida.spr_u2156__u201C_/* $VF was: spr⅖“ */("9!4!uV8UL\u0001MT8");
      astring[7] = sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("<hD}k}*");
      astring[8] = sprlida.spr_u2156__u201C_/* $VF was: spr⅖“ */("UMXM\u0019:T9!b\u0001=\u0001MS8");
      astring[9] = sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("<hD}k}*");
      astring[10] = sprlida.spr_u2156__u201C_/* $VF was: spr⅖“ */("UMX8Uf'8");
      astring[11] = sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("<hk");
      astring[12] = sprlida.spr_u2156__u201C_/* $VF was: spr⅖“ */("9MiT9!4!uV8U0T9!uV8U}\u00050\u0001i\\8");
      astring[13] = sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("<h<kD}<m@");
      astring[14] = sprlida.spr_u2156__u201C_/* $VF was: spr⅖“ */("UMXM\u0019:TJ#u#b#i#L#MTM\nL");
      astring[15] = sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("<hD}k");
      spr_u203C_ = sprslja.spr_u251B__u2444__uFEFF__u2014_/* $VF was: spr┛⑄﻿— */(astring);
   }

   public String spr_u25A8__u2243__uFEFF__u2014_/* $VF was: spr▨≃﻿— */(String s) {
      String s1 = s;

      Iterator iterator;
      for (Iterator iterator1 = iterator = spr_u203C_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprslja sprslja = (sprslja)iterator.next();
         String s2 = sprslja.spr_u2447_/* $VF was: spr⑇ */();
         String s3 = sprslja.spr_u2540_/* $VF was: spr╀ */();
         s1 = s1.replaceAll(s2, s3);
      }

      return s1;
   }

   public spropia() {
      this(sprtlia.spr_u25CD__u222F__uFEFF__u2014_/* $VF was: spr◍∯﻿— */());
   }
}
