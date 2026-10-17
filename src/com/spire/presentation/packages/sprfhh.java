package com.spire.presentation.packages;


import com.spire.presentation.packages.sprfdf;
import com.spire.presentation.packages.sprkfh;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprmlh;
import com.spire.presentation.packages.sprse;
import com.spire.presentation.packages.sprzpj;
import java.util.LinkedHashMap;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class sprfhh implements sprse<String> {
   private final String spr_u201C_;
   private String spr_u2018_;
   private String spr_u2020_;
   private final Map<String, List> spr_u2026_ = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
   private boolean spr_u203C_;
   private Map<String, String> spr_u201D_;
   private final List<String> spr_u2031_;

   public boolean spr_u25A8__u2339_/* $VF was: spr▨⌹ */() {
      return this.spr_u203C_;
   }

   public sprfhh(String s, String s1) {
      String s2 = new StringBuilder().insert(0, sprfdf.spr_u2156__u201C_/* $VF was: spr⅖“ */("a<L'G=V~v*R6\u0018s")).append(s).toString();
      this.spr_u2031_ = new ArrayList<>();
      this.spr_u2031_.add(s2);
      this.spr_u2551__u233A_/* $VF was: spr║⌺ */("Content-Type", s);
      String s3 = this.spr_u21C7__u233B_/* $VF was: spr⇇⌻ */("Content-Type") == null
         ? sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\rB\u001c\u0015\u0018V\tS\u0006")
         : this.spr_u21C7__u233B_/* $VF was: spr⇇⌻ */("Content-Type")[0];
      int i;
      sprfhh sprfhh;
      if ((i = s3.indexOf(59)) < 0) {
         s = s3;
         sprfhh = this;
         this.spr_u201D_ = Collections.EMPTY_MAP;
      } else {
         s = s3.substring(0, i);
         sprfhh = this;
         this.spr_u201D_ = this.spr_u201C__u233B_/* $VF was: spr“⌻ */(s3.substring(i + 1).trim());
      }

      this.spr_u201C_ = this.spr_u21C7__u233B_/* $VF was: spr⇇⌻ */("Content-Transfer-Encoding") == null ? s1 : this.spr_u21C7__u233B_/* $VF was: spr⇇⌻ */("Content-Transfer-Encoding")[0];
      if (s.indexOf(sprfdf.spr_u2156__u201C_/* $VF was: spr⅖“ */(">W?V:R2P'")) >= 0) {
         this.spr_u203C_ = true;
         String s4;
         if ((s4 = this.spr_u201D_.get(sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u0007O\u0006^\tH\u0011"))).startsWith(sprfdf.spr_u2156__u201C_/* $VF was: spr⅖“ */("q"))
            && s4.endsWith(sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */("J"))) {
            this.spr_u2020_ = s4.substring(1, s4.length() - 1);
         } else {
            this.spr_u2020_ = s4;
         }
      } else {
         this.spr_u2020_ = null;
         this.spr_u203C_ = false;
      }
   }

   public String spr_u2586__u233A_/* $VF was: spr▆⌺ */() {
      return this.spr_u2020_;
   }

   @Override
   public Iterator<String> iterator() {
      return this.spr_u2026_.keySet().iterator();
   }

   public String spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u2018_;
   }

   public Map<String, String> spr_u25A2__u233A_/* $VF was: spr▢⌺ */() {
      return this.spr_u201D_;
   }

   public sprfhh(List<String> list, String s) {
      this.spr_u2031_ = list;
      String s1 = "";
      Iterator iterator = list.iterator();

      while (iterator.hasNext()) {
         String s2;
         if (!(s2 = (String)iterator.next()).startsWith(" ") && !s2.startsWith(sprfdf.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z"))) {
            if (s1.length() != 0) {
               this.spr_u2551__u233A_/* $VF was: spr║⌺ */(s1.substring(0, s1.indexOf(58)).trim(), s1.substring(s1.indexOf(58) + 1).trim());
            }

            s1 = s2;
         } else {
            s1 = new StringBuilder().insert(0, s1).append(s2.trim()).toString();
         }
      }

      if (s1.trim().length() != 0) {
         this.spr_u2551__u233A_/* $VF was: spr║⌺ */(s1.substring(0, s1.indexOf(58)).trim(), s1.substring(s1.indexOf(58) + 1).trim());
      }

      String s4 = this.spr_u21C7__u233B_/* $VF was: spr⇇⌻ */("Content-Type") == null
         ? sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\rB\u001c\u0015\u0018V\tS\u0006")
         : this.spr_u21C7__u233B_/* $VF was: spr⇇⌻ */("Content-Type")[0];
      int i;
      sprfhh sprfhh;
      if ((i = s4.indexOf(59)) < 0) {
         this.spr_u2018_ = s4;
         sprfhh = this;
         this.spr_u201D_ = Collections.EMPTY_MAP;
      } else {
         this.spr_u2018_ = s4.substring(0, i);
         sprfhh = this;
         this.spr_u201D_ = this.spr_u201C__u233B_/* $VF was: spr“⌻ */(s4.substring(i + 1).trim());
      }

      this.spr_u201C_ = this.spr_u21C7__u233B_/* $VF was: spr⇇⌻ */("Content-Transfer-Encoding") == null ? s : this.spr_u21C7__u233B_/* $VF was: spr⇇⌻ */("Content-Transfer-Encoding")[0];
      if (this.spr_u2018_.indexOf(sprfdf.spr_u2156__u201C_/* $VF was: spr⅖“ */(">W?V:R2P'")) >= 0) {
         this.spr_u203C_ = true;
         String s3 = this.spr_u201D_.get(sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u0007O\u0006^\tH\u0011"));
         this.spr_u2020_ = s3.substring(1, s3.length() - 1);
      } else {
         this.spr_u2020_ = null;
         this.spr_u203C_ = false;
      }
   }

   public boolean spr_u252E__u233A_/* $VF was: spr┮⌺ */(String s) {
      return this.spr_u2026_.containsKey(s);
   }

   public void spr_u253E__u233A_/* $VF was: spr┾⌺ */(OutputStream outputstream) throws IOException {
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2031_.iterator();

      while (iterator1.hasNext()) {
         iterator1 = iterator;
         outputstream.write(sprkoe.spr_u2026__u2021_/* $VF was: spr…‡ */(iterator.next().toString()));
         outputstream.write(13);
         outputstream.write(10);
      }
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      synchronized (this) {
         return this.spr_u2026_.isEmpty();
      }
   }

   public Iterator<String> spr_u2542__u2019_/* $VF was: spr╂’ */() {
      return this.spr_u2026_.keySet().iterator();
   }

   public sprfhh(InputStream inputstream, String s) throws IOException {
      this(spr_u2109__u233A_/* $VF was: spr℉⌺ */(inputstream), s);
   }

   public String[] spr_u21C7__u233B_/* $VF was: spr⇇⌻ */(String s) {
      synchronized (this) {
         List list;
         if ((list = this.spr_u2026_.get(s)) == null) {
            return null;
         }

         String[] astring1 = new String[list.size()];
         boolean flag = true;
         String[] astring = astring1;

         int i;
         for (int j = i = 0; j < list.size(); j = i) {
            int k = i;
            String s1 = ((sprmlh)list.get(i)).spr_u201D_;
            i++;
            astring[k] = s1;
         }

         return astring;
      }
   }

   public String spr_u251C__u233A_/* $VF was: spr├⌺ */() {
      return this.spr_u201C_;
   }

   private void spr_u2551__u233A_(java.lang.String arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprmlh recoveredValue19;
      java.util.List recoveredValue20;
      monitorExitrecoveredValue0: {
synchronized ((java.lang.Object)(this)) {
      com.spire.presentation.packages.sprmlh recoveredValue2 = new com.spire.presentation.packages.sprmlh((java.lang.String)(arg0), (java.lang.String)(arg1));
      com.spire.presentation.packages.sprmlh recoveredValue3 = recoveredValue2;
      java.util.Map recoveredValue4 = ((com.spire.presentation.packages.sprfhh)(this)).spr_u2026_;
      java.lang.Object recoveredValue5 = ((java.util.Map)(recoveredValue4)).get((java.lang.Object)(arg0));
      java.util.List recoveredValue6 = (java.util.List)((java.lang.Object)(recoveredValue5));
      java.util.List recoveredValue7 = recoveredValue6;
      java.util.List recoveredValue16;
      joinrecoveredValue8: {
if (recoveredValue6 != null) {
         recoveredValue16 = (java.util.List)(recoveredValue7);
         break joinrecoveredValue8;
      } else {
         java.util.ArrayList recoveredValue11 = new java.util.ArrayList();
         java.util.ArrayList recoveredValue12 = recoveredValue11;
         java.util.Map recoveredValue13 = ((com.spire.presentation.packages.sprfhh)(this)).spr_u2026_;
         java.lang.Object recoveredValue14 = ((java.util.Map)(recoveredValue13)).put((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue12));
         recoveredValue16 = (java.util.List)(recoveredValue12);
         break joinrecoveredValue8;
      }
      }
      boolean recoveredValue17 = ((java.util.List)(recoveredValue16)).add((java.lang.Object)(recoveredValue3));
      recoveredValue19 = (com.spire.presentation.packages.sprmlh)(recoveredValue3);
recoveredValue20 = (java.util.List)(recoveredValue16);
      break monitorExitrecoveredValue0;

      }
      }
      return;
   }

   private /* synthetic */ Map<String, String> spr_u201C__u233B_(String arg0) {
        int n;
        String[] stringArray = arg0.split(sprfdf.spr_u2156__u201C_((String)"h"));
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        int n2 = n = 0;
        while (n2 != stringArray.length) {
            String string = stringArray[n];
            int n3 = string.indexOf(61);
            if (n3 < 0) {
                throw new IllegalArgumentException(sprzpj.spr_u2156__u201C_((String)"\u0005[\u0004\\\u0007H\u0005_\f\u001a+U\u0006N\rT\u001c\u0017<C\u0018_HR\r[\f_\u001a"));
            }
            linkedHashMap.put(string.substring(0, n3).trim(), string.substring(n3 + 1).trim());
            n2 = ++n;
        }
        return Collections.unmodifiableMap(linkedHashMap);
    }


    private static  List<String> spr_u2109__u233A_(InputStream arg0) throws IOException {
        String string;
        sprkfh sprkfh2;
        ArrayList<String> arrayList = new ArrayList<String>();
        sprkfh sprkfh3 = sprkfh2 = new sprkfh(arg0);
        while ((string = sprkfh3.spr_u3004__u233A_()) != null) {
            if (string.length() == 0) {
                return arrayList;
            }
            arrayList.add(string);
            sprkfh3 = sprkfh2;
        }
        return arrayList;
    }
}
