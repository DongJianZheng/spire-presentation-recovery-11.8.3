package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class sprijk extends HashMap<String, String[]> {
   private static final String spr_u2031_ = "";

   public void spr_u2533__u2444_/* $VF was: spr┳⑄ */(String s, String s1) {
      this.put(s, sprynk.spr_u2516__u222C_/* $VF was: spr┖∬ */(this.get(s), s1));
   }

   @Override
   public Object clone() {
      sprijk sprijk = new sprijk();

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.entrySet().iterator(); iterator1.hasNext(); iterator1 = iterator) {
         Entry entry = (Entry)iterator.next();
         sprijk.put((String)entry.getKey(), this.spr_u2540__u2444_/* $VF was: spr╀⑄ */((String[])entry.getValue()));
      }

      return sprijk;
   }

   public String spr_u2519__u2444_/* $VF was: spr┙⑄ */(String s) {
      String[] astring;
      return (astring = this.spr_u21C7__u233B_/* $VF was: spr⇇⌻ */(s)) != null && astring.length > 0 ? astring[0] : "";
   }

   public String spr_u322C__u20DD__u2444_/* $VF was: spr㈬⃝⑄ */(String s) {
      String[] astring;
      return (astring = this.spr_u21C7__u233B_/* $VF was: spr⇇⌻ */(s)) != null && astring.length > 0 ? astring[0] : null;
   }

   public void spr_u2530__u2444_/* $VF was: spr┰⑄ */(String s, String s1) {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = s1;
      this.put(s, astring);
   }

   public java.lang.String[] spr_u21C7__u233B_(java.lang.String arg0) {
      java.lang.String recoveredValue0 = this.spr_u322D__u20DF__u2444_((java.lang.String)(arg0));
      java.lang.String recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         java.lang.Object recoveredValue2 = ((com.spire.presentation.packages.sprijk)(this)).get((java.lang.Object)(recoveredValue1));
         java.lang.String[] recoveredValue3 = (java.lang.String[])(recoveredValue2);
         return (java.lang.String[])(recoveredValue3);
      } else {
         return (java.lang.String[])(null);
      }
   }

   public void spr_u2042__u2446_/* $VF was: spr⁂⑆ */(String s, String s1) {
      if (!this.containsKey(s)) {
         this.spr_u2530__u2444_/* $VF was: spr┰⑄ */(s, s1);
      }
   }

   private java.lang.String[] spr_u2540__u2444_(java.lang.String[] arg0) {
      int recoveredValue0 = arg0.length;
      java.lang.String[] recoveredValue1 = new java.lang.String[recoveredValue0];
      java.lang.String[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = recoveredValue2.length;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue2), (int)(0), (int)(recoveredValue3));
      return (java.lang.String[])(recoveredValue2);
   }

   private java.lang.String spr_u322D__u20DF__u2444_(java.lang.String arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprijk)(this)).containsKey((java.lang.Object)(arg0));
      if ((recoveredValue0 ? 1 : 0) == 0) {
         java.util.Set recoveredValue1 = ((com.spire.presentation.packages.sprijk)(this)).keySet();
         java.util.Iterator recoveredValue2 = ((java.util.Set)(recoveredValue1)).iterator();
         java.util.Iterator recoveredValue3 = recoveredValue2;
         looprecoveredValue4: while (true) {
            boolean recoveredValue5 = ((java.util.Iterator)(recoveredValue3)).hasNext();
            if ((recoveredValue5 ? 1 : 0) == 0) {
               return (java.lang.String)(null);
            } else {
               java.lang.Object recoveredValue6 = ((java.util.Iterator)(recoveredValue3)).next();
               java.lang.String recoveredValue7 = (java.lang.String)(recoveredValue6);
               java.lang.String recoveredValue8 = recoveredValue7;
               boolean recoveredValue9 = ((java.lang.String)(arg0)).equalsIgnoreCase((java.lang.String)(recoveredValue8));
               if ((recoveredValue9 ? 1 : 0) == 0) {
                  continue looprecoveredValue4;
               } else {
                  return (java.lang.String)(recoveredValue8);
               }
            }
         }
      } else {
         return (java.lang.String)(arg0);
      }
   }
}
