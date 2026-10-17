package com.spire.presentation.packages;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public final class sprqdq extends sprhfq {
   private static final String spr_u203C_ = "DefaultDateTypeAdapter";
   private final Class<? extends Date> spr_u201D_;
   private final List<DateFormat> spr_u2031_ = new ArrayList<>();

   public sprqdq(Class<? extends Date> oclass, int i) {
      this.spr_u201D_ = spr_u2507__u2531_/* $VF was: spr┇┱ */(oclass);
      this.spr_u2031_.add(DateFormat.getDateInstance(i, Locale.US));
      if (!Locale.getDefault().equals(Locale.US)) {
         this.spr_u2031_.add(DateFormat.getDateInstance(i));
      }

      if (sprtdq.spr_u233B__u2531_/* $VF was: spr⌻┱ */()) {
         this.spr_u2031_.add(spreaq.spr_u2153__u2533_/* $VF was: spr⅓┳ */(i));
      }
   }

   public sprqdq(Class<? extends Date> oclass, String s) {
      this.spr_u201D_ = spr_u2507__u2531_/* $VF was: spr┇┱ */(oclass);
      this.spr_u2031_.add(new SimpleDateFormat(s, Locale.US));
      if (!Locale.getDefault().equals(Locale.US)) {
         this.spr_u2031_.add(new SimpleDateFormat(s));
      }
   }

   public sprqdq(Class<? extends Date> oclass, int i, int j) {
      this.spr_u201D_ = spr_u2507__u2531_/* $VF was: spr┇┱ */(oclass);
      this.spr_u2031_.add(DateFormat.getDateTimeInstance(i, j, Locale.US));
      if (!Locale.getDefault().equals(Locale.US)) {
         this.spr_u2031_.add(DateFormat.getDateTimeInstance(i, j));
      }

      if (sprtdq.spr_u233B__u2531_/* $VF was: spr⌻┱ */()) {
         this.spr_u2031_.add(spreaq.spr_u2551__u2532_/* $VF was: spr║┲ */(i, j));
      }
   }

   public sprqdq(Class<? extends Date> oclass) {
      this.spr_u201D_ = spr_u2507__u2531_/* $VF was: spr┇┱ */(oclass);
      this.spr_u2031_.add(DateFormat.getDateTimeInstance(2, 2, Locale.US));
      if (!Locale.getDefault().equals(Locale.US)) {
         this.spr_u2031_.add(DateFormat.getDateTimeInstance(2, 2));
      }

      if (sprtdq.spr_u233B__u2531_/* $VF was: spr⌻┱ */()) {
         this.spr_u2031_.add(spreaq.spr_u2551__u2532_/* $VF was: spr║┲ */(2, 2));
      }
   }

   @Override
   public String toString() {
      DateFormat dateformat;
      return (dateformat = this.spr_u2031_.get(0)) instanceof SimpleDateFormat
         ? new StringBuilder()
            .insert(0, sprbqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00026 23?2\u0017''#\u0007?##\u0012\"26'#!n"))
            .append(((SimpleDateFormat)dateformat).toPattern())
            .append(')')
            .toString()
         : new StringBuilder()
            .insert(0, sproah.spr_u2156__u201C_/* $VF was: spr⅖“ */("!9\u0003=\u00100\u0011\u0018\u0004(\u0000\b\u001c,\u0000\u001d\u0001=\u0015(\u0000.M"))
            .append(dateformat.getClass().getSimpleName())
            .append(')')
            .toString();
   }

   public Date spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      if (sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */() == sprijq.spr_u00AE_) {
         sprndq.spr_u258B__u2532_/* $VF was: spr▋┲ */();
         return null;
      } else {
         Date date = this.spr_u2594__u2532_/* $VF was: spr▔┲ */(sprndq.spr_u222E__u2532_/* $VF was: spr∮┲ */());
         if (this.spr_u201D_ == Date.class) {
            return date;
         } else if (this.spr_u201D_ == Timestamp.class) {
            return new Timestamp(date.getTime());
         } else if (this.spr_u201D_ == java.sql.Date.class) {
            return new java.sql.Date(date.getTime());
         } else {
            throw new AssertionError();
         }
      }
   }

   public sprqdq(int i, int j) {
      this(Date.class, i, j);
   }

   public void spr_u203B__u2531_/* $VF was: spr※┱ */(sprwzp sprwzp, Date date) throws IOException {
      if (date == null) {
         sprwzp.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      } else {
         synchronized (this.spr_u2031_) {
            String s = this.spr_u2031_.get(0).format(date);
            sprwzp.spr_u2019__u2531_/* $VF was: spr’┱ */(s);
         }
      }
   }

   private static Class<? extends Date> spr_u2507__u2531_(Class<? extends Date> arg0) {
      if (arg0 != Date.class && arg0 != java.sql.Date.class && arg0 != Timestamp.class) {
         throw new IllegalArgumentException((new StringBuilder()).insert(0, sprbqy.spr_u2156__u201C_("\u0002226f'?##s+&5'f1#s)=#s)5f")).append(Date.class).append(sproah.spr_u2156__u201C_("pE")).append(Timestamp.class).append(sprbqy.spr_u2156__u201C_("js)!f")).append(java.sql.Date.class).append(sproah.spr_u2156__u201C_("E>\u0010(E+\u0004/E")).append(arg0).toString());
      } else {
         return arg0;
      }
   }

   private java.util.Date spr_u2594__u2532_(java.lang.String arg0) {
      java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprqdq)(this)).spr_u2031_;
      java.util.List recoveredValue1 = recoveredValue0;
      java.util.Iterator recoveredValue30;
      java.text.DateFormat recoveredValue31;
      java.util.Date recoveredValue32;
      java.util.Iterator recoveredValue33;
      java.util.Date recoveredValue34;
      monitorExitrecoveredValue2: {
monitorExitrecoveredValue3: {
synchronized ((java.lang.Object)(recoveredValue0)) {
      java.util.List recoveredValue4 = ((com.spire.presentation.packages.sprqdq)(this)).spr_u2031_;
      java.util.Iterator recoveredValue5 = ((java.util.List)(recoveredValue4)).iterator();
      java.util.Iterator recoveredValue6 = recoveredValue5;
      java.util.Iterator recoveredValue7 = (java.util.Iterator)(recoveredValue5);
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = ((java.util.Iterator)(recoveredValue7)).hasNext();
         if (!((recoveredValue9 ? 1 : 0) == 0)) {
            java.lang.Object recoveredValue10 = ((java.util.Iterator)(recoveredValue6)).next();
            java.text.DateFormat recoveredValue11 = (java.text.DateFormat)((java.lang.Object)(recoveredValue10));
            java.text.DateFormat recoveredValue12 = recoveredValue11;
            java.util.Date recoveredValue18;
            tryExitrecoveredValue13: {
      try {
               java.util.Date recoveredValue14 = ((java.text.DateFormat)(recoveredValue12)).parse((java.lang.String)(arg0));
               recoveredValue18 = (java.util.Date)(recoveredValue14);
               break tryExitrecoveredValue13;
            } catch (java.text.ParseException recoveredValue16) {
               java.util.Iterator recoveredValue17 = (java.util.Iterator)(recoveredValue6);
               recoveredValue7 = recoveredValue17;
               continue looprecoveredValue8;
            }
            }
            recoveredValue30 = (java.util.Iterator)(recoveredValue6);
recoveredValue31 = (java.text.DateFormat)(recoveredValue12);
recoveredValue32 = (java.util.Date)(recoveredValue18);
            break monitorExitrecoveredValue2;
         }
         java.util.Date recoveredValue28;
         tryExitrecoveredValue20: {
   try {
            java.text.ParsePosition recoveredValue22 = new java.text.ParsePosition((int)(0));
            java.util.Date recoveredValue23 = com.spire.presentation.packages.sprgyp.spr_u232C__u2531_((java.lang.String)(arg0), (java.text.ParsePosition)(recoveredValue22));
            recoveredValue28 = (java.util.Date)(recoveredValue23);
            break tryExitrecoveredValue20;
         } catch (java.text.ParseException recoveredValue25) {
            com.spire.presentation.packages.spricq recoveredValue27 = new com.spire.presentation.packages.spricq((java.lang.String)(arg0), (java.lang.Throwable)(recoveredValue25));
            throw recoveredValue27;
         }
         }
         recoveredValue33 = (java.util.Iterator)(recoveredValue6);
recoveredValue34 = (java.util.Date)(recoveredValue28);
         break monitorExitrecoveredValue3;
      }

      }
      }
      return (java.util.Date)(recoveredValue34);

      }
      return (java.util.Date)(recoveredValue32);

   }

   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, java.lang.Object arg1) throws java.io.IOException {
      java.util.Date recoveredValue0 = (java.util.Date)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprqdq)(this)).spr_u203B__u2531_((com.spire.presentation.packages.sprwzp)(arg0), (java.util.Date)(recoveredValue0));
      return;
   }

}
