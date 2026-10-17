package com.spire.presentation.packages;

import com.spire.presentation.VideoData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.Map.Entry;

public final class sprycq {
   private sprycq(String[] pairs) {
      this.spr_u2031_ = pairs;
   }

   private sprycq(sprciq properties) {
      List<String> values = sprciq.spr_u2584__u2534_/* $VF was: spr▄┴ */(properties);
      this.spr_u2031_ = values.toArray(new String[values.size()]);
   }

   public sprycq(sprciq properties, sprczp ignored) {
      this(properties);
   }
   private final String[] spr_u2031_;

   public String spr_u251A_/* $VF was: spr┚ */(String s) {
      return spr_u251E__u2533_/* $VF was: spr┞┳ */(this.spr_u2031_, s);
   }

   public static sprycq spr_u2529__u2534_/* $VF was: spr┩┴ */(Map<String, String> map) {
      if (map == null) {
         throw new IllegalArgumentException(sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("MHxUkDmT(]i@(GaD`\u0010`UiTmB(^i]mC(QfT(Fi\\}U{"));
      }

      String[] astring1 = new String[map.size() * 2];
      boolean flag = true;
      String[] astring = astring1;
      byte b0 = 0;
      Iterator iterator;
      Iterator iterator1 = iterator = map.entrySet().iterator();

      while (iterator1.hasNext()) {
         Entry entry;
         if ((entry = (Entry)iterator.next()).getKey() != null && entry.getValue() != null) {
            String s = ((String)entry.getKey()).trim();
            String s1 = ((String)entry.getValue()).trim();
            if (s.length() != 0 && s.indexOf(0) == -1 && s1.indexOf(0) == -1) {
               astring[b0] = s;
               int i = b0 + 1;
               b0 += 2;
               astring[i] = s1;
               iterator1 = iterator;
               continue;
            }

            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("]^mHxUkDmT(XmQlUz\n(")).append(s).append(": ").append(s1).toString()
            );
         }

         throw new IllegalArgumentException(VideoData.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\"K#O5YgI&D)E3\n%OgD2F+"));
      }

      return new sprycq(astring);
   }

   private static String spr_u251E__u2533_/* $VF was: spr┞┳ */(String[] pairs, String key) {
      for (int i = pairs.length - 2; i >= 0; i -= 2) {
         if (key.equalsIgnoreCase(pairs[i])) {
            return pairs[i + 1];
         }
      }
      return null;
   }

   public Date spr_u2120__u2534_/* $VF was: spr℠┴ */(String s) {
      String s1;
      return (s1 = this.spr_u251A_/* $VF was: spr┚ */(s)) != null ? sprdvp.spr_u251E__u2512_/* $VF was: spr┞┒ */(s1) : null;
   }

   public sprciq spr_u2444__u2533_/* $VF was: spr⑄┳ */() {
      sprciq sprciq = new sprciq();
      Collections.addAll(sprciq.spr_u2584__u2534_/* $VF was: spr▄┴ */(sprciq), this.spr_u2031_);
      return sprciq;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 2 ^ 5;
      int l1 = 4 << 3 ^ 3;
      int i2 = 5 << 3 ^ 2 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static sprycq spr_u2594__u2533_/* $VF was: spr▔┳ */(String... astring) {
      if (astring != null && astring.length % 2 == 0) {
         astring = (String[])astring.clone();

         int i;
         for (int j = i = 0; j < astring.length; j = i) {
            if (astring[i] == null) {
               throw new IllegalArgumentException(sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("xmQlUzC(Si^f_|\u0010jU(^}\\d"));
            }

            int k = i;
            String s2 = astring[i].trim();
            i++;
            astring[k] = s2;
         }

         for (int pairIndex = 0; pairIndex < astring.length; pairIndex += 2) {
            String key = astring[pairIndex];
            String value = astring[pairIndex + 1];
            if (key.length() == 0 || key.indexOf(0) != -1 || value.indexOf(0) != -1) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, VideoData.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012D\"R7O$^\"NgB\"K#O5\u0010g"))
                     .append(key)
                     .append(": ")
                     .append(value)
                     .toString()
               );
            }
         }

         return new sprycq(astring);
      } else {
         throw new IllegalArgumentException(VideoData.spr_u2156__u201C_/* $VF was: spr⅖“ */("o?Z\"I3O#\n&F3O5D&^.D \n/O&N\"XgD&G\"YgK)Ng\\&F2O4"));
      }
   }

   public String spr_u2525__u2533_/* $VF was: spr┥┳ */(int i) {
      int j;
      return (j = i * 2) >= 0 && j < this.spr_u2031_.length ? this.spr_u2031_[j] : null;
   }

   public String spr_u21C6__u2533_/* $VF was: spr⇆┳ */(int i) {
      int j;
      return (j = i * 2 + 1) >= 0 && j < this.spr_u2031_.length ? this.spr_u2031_[j] : null;
   }

   public List<String> spr_u252F__u2534_/* $VF was: spr┯┴ */(String s) {
      ArrayList arraylist = null;
      int i = 0;
      int j = this.spr_u2339_/* $VF was: spr⌹ */();

      for (int k = i; k < j; k = ++i) {
         if (s.equalsIgnoreCase(this.spr_u2525__u2533_/* $VF was: spr┥┳ */(i))) {
            if (arraylist == null) {
               arraylist = new ArrayList(2);
            }

            arraylist.add(this.spr_u21C6__u2533_/* $VF was: spr⇆┳ */(i));
         }
      }

      return arraylist != null ? Collections.unmodifiableList(arraylist) : Collections.emptyList();
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.length / 2;
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder();
      int i = 0;
      int j = this.spr_u2339_/* $VF was: spr⌹ */();

      for (int k = i; k < j; k = i) {
         StringBuilder stringbuilder1 = stringbuilder.append(this.spr_u2525__u2533_/* $VF was: spr┥┳ */(i)).append(": ");
         String s = this.spr_u21C6__u2533_/* $VF was: spr⇆┳ */(i);
         i++;
         stringbuilder1.append(s).append("\n");
      }

      return stringbuilder.toString();
   }

   public Set<String> spr_u2590__u2534_/* $VF was: spr▐┴ */() {
      TreeSet treeset = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
      int i = 0;
      int j = this.spr_u2339_/* $VF was: spr⌹ */();

      for (int k = i; k < j; k = i) {
         treeset.add(this.spr_u2525__u2533_/* $VF was: spr┥┳ */(i++));
      }

      return Collections.unmodifiableSet(treeset);
   }

   public Map<String, List<String>> spr_uFE3C__u2533_/* $VF was: spr︼┳ */() {
      LinkedHashMap linkedhashmap = new LinkedHashMap();
      int i = 0;
      int j = this.spr_u2339_/* $VF was: spr⌹ */();

      for (int k = i; k < j; k = i) {
         String s = this.spr_u2525__u2533_/* $VF was: spr┥┳ */(i);
         List list;
         if ((list = (List)linkedhashmap.get(s)) == null) {
            list = new ArrayList(2);
            linkedhashmap.put(s, list);
         }

         list.add(this.spr_u21C6__u2533_/* $VF was: spr⇆┳ */(i++));
      }

      return linkedhashmap;
   }
}
