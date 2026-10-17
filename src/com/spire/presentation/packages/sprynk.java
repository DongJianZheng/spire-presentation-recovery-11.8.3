package com.spire.presentation.packages;

import java.io.StringWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class sprynk {
   public static String[] spr_u2516__u222C_/* $VF was: spr┖∬ */(String[] astring, String s) {
      if (astring == null) {
         String[] astring2 = new String[1];
         boolean flag = true;
         astring2[0] = s;
         return astring2;
      } else {
         int i;
         String[] astring3 = new String[(i = astring.length) + 1];
         boolean flag1 = true;
         String[] astring1 = astring3;
         System.arraycopy(astring, 0, astring1, 0, i);
         astring1[i] = s;
         return astring1;
      }
   }

   public static String spr_u25A9__u2444_/* $VF was: spr▩⑄ */(String s, Map<String, String> map) {
      StringWriter stringwriter = new StringWriter();
      stringwriter.write(s);
      stringwriter.write(32);
      boolean flag = false;
      Iterator iterator;
      Iterator iterator1 = iterator = map.entrySet().iterator();

      while (iterator1.hasNext()) {
         Entry entry = (Entry)iterator.next();
         StringWriter stringwriter1;
         if (!flag) {
            flag = true;
            stringwriter1 = stringwriter;
         } else {
            stringwriter1 = stringwriter;
            stringwriter.write(44);
         }

         stringwriter1.write((String)entry.getKey());
         stringwriter.write(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("O#"));
         stringwriter.write((String)entry.getValue());
         iterator1 = iterator;
         stringwriter.write(34);
      }

      return stringwriter.toString();
   }

   public static Map<String, String> spr_u2542__u2446_/* $VF was: spr╂⑆ */(String s, String s1) {
      if ((s1 = s1.trim()).startsWith(s)) {
         s1 = s1.substring(s.length());
      }

      return new sprrek(s1).spr_u2449__u2446_/* $VF was: spr⑉⑆ */();
   }
}
