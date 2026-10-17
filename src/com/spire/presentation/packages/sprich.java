package com.spire.presentation.packages;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class sprich {
   private static final Map spr_u2020_;
   private static final Map spr_u2026_;
   private static final byte[] spr_u203C_;
   private static final Map spr_u201D_;
   private static final Map spr_u2031_;

   public static String spr_u257F__u233A_/* $VF was: spr╿⌺ */(String s, List<String> list) {
      Iterator iterator = list.iterator();

      while (iterator.hasNext()) {
         String s1;
         if ((s1 = (String)iterator.next()).startsWith(s)) {
            return s1;
         }
      }

      return null;
   }

   public static InputStream spr_u222F__u233A_/* $VF was: spr∯⌺ */(InputStream inputstream) {
      return inputstream instanceof FileInputStream ? new BufferedInputStream(inputstream) : inputstream;
   }

   public static OutputStream spr_u00B6__u233A_/* $VF was: spr¶⌺ */(OutputStream outputstream) {
      return outputstream instanceof FileOutputStream ? new BufferedOutputStream(outputstream) : outputstream;
   }

   static {
      byte[] abyte = new byte[2];
      boolean flag = true;
      spr_u203C_ = abyte;
      spr_u203C_[0] = 13;
      spr_u203C_[1] = 10;
      HashMap hashmap;
      (hashmap = new HashMap()).put(sprpsl.spr_u06E9_, "md5");
      hashmap.put(sprpsl.spr_u2444_, sprvsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u000bBN\u0012"));
      hashmap.put(sprpsl.spr_u203C_, sprgig.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"#0fcye"));
      hashmap.put(sprpsl.spr_u2449_, sprvsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u000bBN\u0011V\u0015"));
      hashmap.put(sprpsl.spr_u21A1_, sprgig.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"#0fbse"));
      hashmap.put(sprpsl.spr_u201C_, sprvsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u000bBN\u0016R\u0011"));
      hashmap.put(sprpsl.spr_u2046_, sprgig.spr_u2156__u201C_/* $VF was: spr⅖“ */(",>8%9b\u007f`z|re"));
      hashmap.put(sprpsl.spr_u2242_, sprvsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004L\u0010W\u0011\u0010W\u0012R\u000eQ\u0013R\u0011N\u0011V\u0015"));
      hashmap.put(sprpsl.spr_uFE34_, sprgig.spr_u2156__u201C_/* $VF was: spr⅖“ */(",>8%9b\u007f`z|yazcfdzc"));
      spr_u2031_ = Collections.unmodifiableMap(hashmap);
      HashMap hashmap1;
      (hashmap1 = new HashMap()).put(sprpsl.spr_u06E9_, "md5");
      hashmap1.put(sprpsl.spr_u2444_, "sha1");
      hashmap1.put(sprpsl.spr_u203C_, sprvsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010K\u0002\u0011Q\u0017"));
      hashmap1.put(sprpsl.spr_u2449_, sprgig.spr_u2156__u201C_/* $VF was: spr⅖“ */("89*c~g"));
      hashmap1.put(sprpsl.spr_u21A1_, sprvsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010K\u0002\u0010[\u0017"));
      hashmap1.put(sprpsl.spr_u201C_, sprgig.spr_u2156__u201C_/* $VF was: spr⅖“ */("89*dzc"));
      hashmap1.put(sprpsl.spr_u2046_, sprvsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004L\u0010W\u0011\u0010W\u0012R\u000eZ\u0017"));
      hashmap1.put(sprpsl.spr_u2242_, sprgig.spr_u2156__u201C_/* $VF was: spr⅖“ */(",>8%9b\u007f`z|yazcfc~g"));
      hashmap1.put(sprpsl.spr_uFE34_, sprvsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004L\u0010W\u0011\u0010W\u0012R\u000eQ\u0013R\u0011N\u0016R\u0011"));
      spr_u201D_ = Collections.unmodifiableMap(hashmap1);
      spr_u2026_ = spr_u2031_;
      TreeMap treemap = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
      Iterator iterator = spr_u2026_.keySet().iterator();

      for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
         Object object = iterator.next();
         treemap.put(spr_u2026_.get(object).toString(), (sprlem)object);
      }

      for (Iterator iterator2 = iterator = spr_u201D_.keySet().iterator(); iterator2.hasNext(); iterator2 = iterator) {
         Object object1 = iterator.next();
         treemap.put(spr_u201D_.get(object1).toString(), (sprlem)object1);
      }

      spr_u2020_ = Collections.unmodifiableMap(treemap);
   }

   public static OutputStream spr_u2444__u233A_/* $VF was: spr⑄⌺ */(OutputStream outputstream) {
      return new sprmih(outputstream);
   }

   public static sprlem spr_u00A9__u2242_/* $VF was: spr©≂ */(String s) {
      sprlem sprlem;
      if ((sprlem = (sprlem)spr_u2020_.get(sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s))) == null) {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprgig.spr_u2156__u201C_/* $VF was: spr⅖“ */("$%:%><?k<\"2*=,q;08\".5qq")).append(s).toString());
      } else {
         return sprlem;
      }
   }

   public static String spr_u253F__u233A_/* $VF was: spr┿⌺ */(String s) {
      if (s == null || s.length() <= 1) {
         return s;
      } else {
         return s.charAt(0) == '"' && s.charAt(s.length() - 1) == '"' ? s.substring(1, s.length() - 1) : s;
      }
   }
}
