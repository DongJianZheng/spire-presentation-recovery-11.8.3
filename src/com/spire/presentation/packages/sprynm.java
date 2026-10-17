package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Hashtable;

public class sprynm {
   public static final Hashtable spr_u201D_ = new Hashtable();
   public static final Hashtable spr_u2031_ = new Hashtable();

   static {
      spr_u2500__u2501_/* $VF was: spr─━ */(sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("S_$E "), sprhr.spr_u2018_);
      spr_u2500__u2501_/* $VF was: spr─━ */(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("P?&\"+"), sprhr.spr_u232E_);
      spr_u2500__u2501_/* $VF was: spr─━ */(sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("S_#J\""), sprhr.spr_u2122_);
      spr_u2500__u2501_/* $VF was: spr─━ */(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("P? !!"), sprhr.spr_u21AE_);
      spr_u2500__u2501_/* $VF was: spr─━ */(sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("S_ D\""), sprhr.spr_u00B6_);
      spr_u2500__u2501_/* $VF was: spr─━ */(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y?'%#"), sprhr.spr_u203C_);
      spr_u2500__u2501_/* $VF was: spr─━ */(sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z_%B("), sprhr.spr_u2042_);
      spr_u2500__u2501_/* $VF was: spr─━ */(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y? *!"), sprhr.spr_u232D_);
      spr_u2500__u2501_/* $VF was: spr─━ */(sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z_#A\""), sprhr.spr_u222E_);
      spr_u2500__u2501_/* $VF was: spr─━ */(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y?#$!"), sprhr.spr_u222C_);
      spr_u2500__u2501_/* $VF was: spr─━ */(sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("A_$@ "), sprhr.spr_u2326_);
      spr_u2500__u2501_/* $VF was: spr─━ */(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("B?!*&"), sprhr.spr_uFE34_);
      spr_u2500__u2501_/* $VF was: spr─━ */(sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("A_#G'"), sprhr.spr_u2026_);
      spr_u2500__u2501_/* $VF was: spr─━ */(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("B?  &"), sprhr.spr_u2243_);
      spr_u2500__u2501_/* $VF was: spr─━ */(sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("A_ K#"), sprhr.spr_uFE3C_);
   }

   public static void spr_u2500__u2501_/* $VF was: spr─━ */(String s, sprlem sprlem) {
      spr_u201D_.put(s, sprlem);
      spr_u2031_.put(sprlem, s);
   }

   public static Enumeration spr_u2542__u2019_/* $VF was: spr╂’ */() {
      return spr_u201D_.keys();
   }

   public static sprhfm spr_u2510__u2449_/* $VF was: spr┐⑉ */(sprlem sprlem) {
      return spr_u2031_.containsKey(sprlem) ? sprnam.spr_u2510__u2449_/* $VF was: spr┐⑉ */(sprlem) : null;
   }

   public static sprzkl spr_u2539__u244A_/* $VF was: spr┹⑊ */(sprlem sprlem) {
      return spr_u2031_.containsKey(sprlem) ? sprnam.spr_u2539__u244A_/* $VF was: spr┹⑊ */(sprlem) : null;
   }

   public static sprlem spr_u215B__u2031_/* $VF was: spr⅛‱ */(String s) {
      return (sprlem)spr_u201D_.get(sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(s));
   }

   public static sprhfm spr_u2507__u06E9_/* $VF was: spr┇۩ */(String s) {
      sprlem sprlem = spr_u215B__u2031_/* $VF was: spr⅛‱ */(s);
      return null != sprlem ? sprnam.spr_u2510__u2449_/* $VF was: spr┐⑉ */(sprlem) : null;
   }

   public static sprzkl spr_u2544__u2449_/* $VF was: spr╄⑉ */(String s) {
      sprlem sprlem = spr_u215B__u2031_/* $VF was: spr⅛‱ */(s);
      return null != sprlem ? sprnam.spr_u2539__u244A_/* $VF was: spr┹⑊ */(sprlem) : null;
   }

   public static String spr_u251E__u233C_/* $VF was: spr┞⌼ */(sprlem sprlem) {
      return (String)spr_u2031_.get(sprlem);
   }
}
