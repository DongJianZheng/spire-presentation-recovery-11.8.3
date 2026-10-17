package com.spire.presentation.packages;

import java.math.BigInteger;

import java.util.Enumeration;
import java.util.Hashtable;

public class spruan {
   public static final Hashtable spr_u2026_ = new Hashtable();
   public static final Hashtable spr_u203C_ = new Hashtable();
   public static final Hashtable spr_u201D_ = new Hashtable();
   public static sprzkl spr_u2031_ = new sprczm();

   public static sprzkl spr_u2539__u244A_/* $VF was: spr┹⑊ */(sprlem sprlem) {
      return (sprzkl)spr_u2026_.get(sprlem);
   }

   static {
      spr_u2103__u2500_/* $VF was: spr℃─ */(sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u001d~}\u001byX~"), sprmt.spr_u2031_, spr_u2031_);
   }

   public static sprhfm spr_u2507__u06E9_/* $VF was: spr┇۩ */(String s) {
      sprlem sprlem;
      return (sprlem = spr_u215B__u2031_/* $VF was: spr⅛‱ */(s)) == null ? null : spr_u2510__u2449_/* $VF was: spr┐⑉ */(sprlem);
   }

   public static sprzkl spr_u2544__u2449_/* $VF was: spr╄⑉ */(String s) {
      sprlem sprlem;
      return (sprlem = spr_u215B__u2031_/* $VF was: spr⅛‱ */(s)) == null ? null : spr_u2539__u244A_/* $VF was: spr┹⑊ */(sprlem);
   }

   public static String spr_u251E__u233C_/* $VF was: spr┞⌼ */(sprlem sprlem) {
      return (String)spr_u201D_.get(sprlem);
   }

   public static sprhfm spr_u2510__u2449_/* $VF was: spr┐⑉ */(sprlem sprlem) {
      sprzkl sprzkl;
      return (sprzkl = spr_u2539__u244A_/* $VF was: spr┹⑊ */(sprlem)) == null ? null : sprzkl.spr_u25D1_/* $VF was: spr◑ */();
   }

   public static void spr_u2103__u2500_/* $VF was: spr℃─ */(String s, sprlem sprlem, sprzkl sprzkl) {
      spr_u203C_.put(sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s), sprlem);
      spr_u201D_.put(sprlem, s);
      spr_u2026_.put(sprlem, sprzkl);
   }

   public static Enumeration spr_u2542__u2019_/* $VF was: spr╂’ */() {
      return spr_u201D_.elements();
   }

   public static sprlem spr_u215B__u2031_/* $VF was: spr⅛‱ */(String s) {
      return (sprlem)spr_u203C_.get(sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s));
   }


   public static BigInteger spr_u2339__u2022_/* $VF was: spr⌹• */(String value) {
      return spr_u2503__u21C6_/* $VF was: spr┃⇆ */(value);
   }

   private static BigInteger spr_u2503__u21C6_/* $VF was: spr┃⇆ */(String value) {
      return new BigInteger(1, sprfqe.spr_uFE3B__u222D_(value));
   }

   
       private static sprgxh spr_u250D__u2449_/* $VF was: spr┍⑉ */(sprgxh value) {
      return value;
   }

   public static sprgxh spr_u2588__u2501_/* $VF was: spr█━ */(sprgxh value) {
      return spr_u250D__u2449_/* $VF was: spr┍⑉ */(value);
   }

   
       public static /* synthetic */ sprfim spr_u2517__u2501_(sprgxh arg0, String arg1) {
           return spruan.spr_u21A1__u244A_(arg0, arg1);
       }

   
       private static /* synthetic */ sprfim spr_u21A1__u244A_(sprgxh arg0, String arg1) {
           sprfim sprfim2 = new sprfim(arg0, sprfqe.spr_uFE3B__u222D_((String)arg1));
           sprdvh.spr_u246B__u233C_((spreuh)sprfim2.spr_u25A8__u21A0_());
           return sprfim2;
       }
}
