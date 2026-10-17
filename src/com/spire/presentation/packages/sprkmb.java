package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbfe;
import com.spire.presentation.packages.sprbne;
import com.spire.presentation.packages.sprcae;
import com.spire.presentation.packages.sprhcb;
import com.spire.presentation.packages.spriwa;
import com.spire.presentation.packages.sprmee;
import com.spire.presentation.packages.sprrsq;
import com.spire.presentation.packages.sprxue;
import com.spire.presentation.packages.sprywa;
import com.spire.presentation.packages.sprzra;
import com.spire.presentation.packages.sprzrb;
import java.util.Collections;
import java.util.Map;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.Map.Entry;
import java.util.Collection;

public class sprkmb {
   private Set spr_u00A9_;
   private Set spr_u2019_;
   private Set spr_u00B6_;
   private Set spr_u201C_;
   private Set spr_u2018_;
   private Set spr_u2020_;
   private Set spr_u2026_ = new HashSet();
   private Set spr_u203C_ = new HashSet();
   private Set spr_u201D_;
   private Set spr_u2031_;

   @Override
   public int hashCode() {
      return this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u2026_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u203C_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u201C_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u00A9_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u00B6_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u2031_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u2018_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u201D_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u2019_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u2020_);
   }

   public void spr_u222D__u2030_/* $VF was: spr∭‰ */(sprbfe[] asprbfe) {
      HashMap hashmap = new HashMap();

      int i;
      for (int j = i = 0; j != asprbfe.length; j = i) {
         sprbfe sprbfe;
         Integer integer = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */((sprbfe = asprbfe[i]).spr_u00A9__u21AE_/* $VF was: spr©↮ */().spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */());
         if (hashmap.get(integer) == null) {
            hashmap.put(integer, new HashSet());
         }

         Object object = hashmap.get(integer);
         i++;
         ((Set)object).add(sprbfe);
      }

      Iterator iterator = hashmap.entrySet().iterator();

      while (iterator.hasNext()) {
         Entry entry;
         switch ((Integer)(entry = (Entry)iterator.next()).getKey()) {
            case 1:

               this.spr_u201D_ = this.spr_u201C__u2031_/* $VF was: spr“‱ */(this.spr_u201D_, (Set)entry.getValue());
               break;
            case 2:
               this.spr_u2018_ = this.spr_u2019__u2030_/* $VF was: spr’‰ */(this.spr_u2018_, (Set)entry.getValue());
            case 3:
            case 5:
            default:
               break;
            case 4:
               this.spr_u2031_ = this.spr_u2154__u2030_/* $VF was: spr⅔‰ */(this.spr_u2031_, (Set)entry.getValue());
               break;
            case 6:
               this.spr_u2020_ = this.spr_u2449__u2031_/* $VF was: spr⑉‱ */(this.spr_u2020_, (Set)entry.getValue());
               break;
            case 7:
               this.spr_u2019_ = this.spr_u2444__u2030_/* $VF was: spr⑄‰ */(this.spr_u2019_, (Set)entry.getValue());
         }
      }
   }

   public void spr_u222B__u2013_/* $VF was: spr∫– */(int i) {
      switch (i) {
         case 1:

            this.spr_u201D_ = new HashSet();
            return;
         case 2:
            this.spr_u2018_ = new HashSet();
            return;
         case 4:
            this.spr_u2031_ = new HashSet();
            return;
         case 6:
            this.spr_u2020_ = new HashSet();
            return;
         case 7:
            this.spr_u2019_ = new HashSet();
         case 3:
         case 5:
      }
   }

   public void spr_u2542__u2030_/* $VF was: spr╂‰ */(sprbne sprbne) throws sprzrb {
      this.spr_u2023__u2031_/* $VF was: spr‣‱ */(this.spr_u2026_, sprbne);
   }

   public sprkmb() {
      this.spr_u201C_ = new HashSet();
      this.spr_u00B6_ = new HashSet();
      this.spr_u00A9_ = new HashSet();
   }

   public void spr_u2523__u2030_/* $VF was: spr┣‰ */(sprbfe sprbfe) {
      sprbfe[] asprbfe = new sprbfe[1];
      boolean flag = true;
      asprbfe[0] = sprbfe;
      this.spr_u222D__u2030_/* $VF was: spr∭‰ */(asprbfe);
   }

   public void spr_u2031__u2031_/* $VF was: spr‱‱ */(sprmee sprmee) throws sprzrb {
      switch (sprmee.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
         case 1:

            this.spr_u203C__u2031_/* $VF was: spr‼‱ */(this.spr_u201C_, this.spr_u2532__u2030_/* $VF was: spr┲‰ */(sprmee));
            return;
         case 2:
            this.spr_u2592__u2030_/* $VF was: spr▒‰ */(this.spr_u203C_, sprcae.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmee.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u2327_/* $VF was: spr⌧ */());
            return;
         case 4:
            this.spr_u2542__u2030_/* $VF was: spr╂‰ */(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmee.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().spr_u201C_/* $VF was: spr“ */()));
            return;
         case 6:
            this.spr_u2518__u2031_/* $VF was: spr┘‱ */(this.spr_u00B6_, sprcae.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmee.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u2327_/* $VF was: spr⌧ */());
            return;
         case 7:
            byte[] abyte = sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmee.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
            this.spr_u2519__u2030_/* $VF was: spr┙‰ */(this.spr_u00A9_, abyte);
         case 3:
         case 5:
      }
   }

   public void spr_u2153__u2030_/* $VF was: spr⅓‰ */(sprbne sprbne) throws sprzrb {
      this.spr_u2540__u2030_/* $VF was: spr╀‰ */(this.spr_u2031_, sprbne);
   }

   @Override
   public String toString() {
      String s = "";
      s = new StringBuilder().insert(0, s).append(sprrsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("'q%y>`#q3.]")).toString();
      if (this.spr_u2031_ != null) {
         s = new StringBuilder().insert(0, s).append(sprhcb.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0019)]")).toString();
         s = new StringBuilder().insert(0, s).append(this.spr_u2031_.toString()).append("\n").toString();
      }

      if (this.spr_u2018_ != null) {
         s = new StringBuilder().insert(0, s).append(sprrsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013Z\u0004.]")).toString();
         s = new StringBuilder().insert(0, s).append(this.spr_u2018_.toString()).append("\n").toString();
      }

      if (this.spr_u201D_ != null) {
         s = new StringBuilder().insert(0, s).append(sprhcb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012~6z;)]")).toString();
         s = new StringBuilder().insert(0, s).append(this.spr_u201D_.toString()).append("\n").toString();
      }

      if (this.spr_u2020_ != null) {
         s = new StringBuilder().insert(0, s).append(sprrsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002F\u001e.]")).toString();
         s = new StringBuilder().insert(0, s).append(this.spr_u2020_.toString()).append("\n").toString();
      }

      if (this.spr_u2019_ != null) {
         s = new StringBuilder().insert(0, s).append(sprhcb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0007)]")).toString();
         s = new StringBuilder().insert(0, s).append(this.spr_u252B__u2030_/* $VF was: spr┫‰ */(this.spr_u2019_)).append("\n").toString();
      }

      s = new StringBuilder().insert(0, s).append(sprrsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("q/w;a3q3.]")).toString();
      if (!this.spr_u2026_.isEmpty()) {
         s = new StringBuilder().insert(0, s).append(sprhcb.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0019)]")).toString();
         s = new StringBuilder().insert(0, s).append(this.spr_u2026_.toString()).append("\n").toString();
      }

      if (!this.spr_u203C_.isEmpty()) {
         s = new StringBuilder().insert(0, s).append(sprrsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013Z\u0004.]")).toString();
         s = new StringBuilder().insert(0, s).append(this.spr_u203C_.toString()).append("\n").toString();
      }

      if (!this.spr_u201C_.isEmpty()) {
         s = new StringBuilder().insert(0, s).append(sprhcb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012~6z;)]")).toString();
         s = new StringBuilder().insert(0, s).append(this.spr_u201C_.toString()).append("\n").toString();
      }

      if (!this.spr_u00B6_.isEmpty()) {
         s = new StringBuilder().insert(0, s).append(sprrsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002F\u001e.]")).toString();
         s = new StringBuilder().insert(0, s).append(this.spr_u00B6_.toString()).append("\n").toString();
      }

      if (!this.spr_u00A9_.isEmpty()) {
         s = new StringBuilder().insert(0, s).append(sprhcb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0007)]")).toString();
         s = new StringBuilder().insert(0, s).append(this.spr_u252B__u2030_/* $VF was: spr┫‰ */(this.spr_u00A9_)).append("\n").toString();
      }

      return s;
   }

   public Set spr_u2500__u2031_/* $VF was: spr─‱ */(Set set, String s) {
      if (set.isEmpty()) {
         if (s == null) {
            return set;
         }

         set.add(s);
         return set;
      } else {
         HashSet hashset = new HashSet();

         for (Object __recoveredObject228 : set) { String s1 = (String)__recoveredObject228;
            if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(s1, s)) {
               hashset.add(s);
            } else if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(s, s1)) {
               hashset.add(s1);
            } else {
               hashset.add(s1);
               hashset.add(s);
            }
         }

         return hashset;
      }
   }

   @Override
   public boolean equals(Object object) {
      sprkmb sprkmb;
      return !(object instanceof sprkmb)
         ? false
         : this.spr_u2580__u2030_/* $VF was: spr▀‰ */((sprkmb = (sprkmb)object).spr_u2026_, this.spr_u2026_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprkmb.spr_u203C_, this.spr_u203C_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprkmb.spr_u201C_, this.spr_u201C_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprkmb.spr_u00A9_, this.spr_u00A9_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprkmb.spr_u00B6_, this.spr_u00B6_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprkmb.spr_u2031_, this.spr_u2031_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprkmb.spr_u2018_, this.spr_u2018_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprkmb.spr_u201D_, this.spr_u201D_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprkmb.spr_u2019_, this.spr_u2019_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprkmb.spr_u2020_, this.spr_u2020_);
   }

   public void spr_u3027__u2030_/* $VF was: spr〧‰ */(sprbfe sprbfe) {
      sprmee sprmee;
      switch ((sprmee = sprbfe.spr_u00A9__u21AE_/* $VF was: spr©↮ */()).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
         case 1:

            this.spr_u201C_ = this.spr_u251D__u2030_/* $VF was: spr┝‰ */(this.spr_u201C_, this.spr_u2532__u2030_/* $VF was: spr┲‰ */(sprmee));
            return;
         case 2:
            this.spr_u203C_ = this.spr_u2500__u2031_/* $VF was: spr─‱ */(this.spr_u203C_, this.spr_u2532__u2030_/* $VF was: spr┲‰ */(sprmee));
            return;
         case 4:
            this.spr_u2026_ = this.spr_u246B__u2031_/* $VF was: spr⑫‱ */(this.spr_u2026_, (sprbne)sprmee.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().spr_u201C_/* $VF was: spr“ */());
            return;
         case 6:
            this.spr_u00B6_ = this.spr_u215C__u2030_/* $VF was: spr⅜‰ */(this.spr_u00B6_, this.spr_u2532__u2030_/* $VF was: spr┲‰ */(sprmee));
            return;
         case 7:
            this.spr_u00A9_ = this.spr_u252C__u2030_/* $VF was: spr┬‰ */(
               this.spr_u00A9_, sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmee.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
            );
         case 3:
         case 5:
      }
   }

   public void spr_u2513__u2031_/* $VF was: spr┓‱ */(sprmee sprmee) throws sprzrb {
      switch (sprmee.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
         case 1:

            this.spr_u2030__u2030_/* $VF was: spr‰‰ */(this.spr_u201D_, this.spr_u2532__u2030_/* $VF was: spr┲‰ */(sprmee));
            return;
         case 2:
            this.spr_u250E__u2031_/* $VF was: spr┎‱ */(this.spr_u2018_, sprcae.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmee.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u2327_/* $VF was: spr⌧ */());
            return;
         case 4:
            this.spr_u2153__u2030_/* $VF was: spr⅓‰ */(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmee.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().spr_u201C_/* $VF was: spr“ */()));
            return;
         case 6:
            this.spr_u2583__u2030_/* $VF was: spr▃‰ */(this.spr_u2020_, sprcae.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmee.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u2327_/* $VF was: spr⌧ */());
            return;
         case 7:
            byte[] abyte = sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmee.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
            this.spr_u25D0__u2030_/* $VF was: spr◐‰ */(this.spr_u2019_, abyte);
         case 3:
         case 5:
      }
   }

   private int spr_u2533__u2030_(Collection arg0) {
      if (arg0 == null) {
         return 0;
      } else {
         int var2 = 0;
         Iterator var3 = arg0.iterator();

         while(var3.hasNext()) {
            Object var4;
            if ((var4 = var3.next()) instanceof byte[]) {
               var2 += sprzra.spr_u06E9__u2021_((byte[])var4);
            } else {
               var2 += var4.hashCode();
            }
         }

         return var2;
      }
   }

   private boolean spr_u2580__u2030_(Collection arg0, Collection arg1) {
      if (arg0 == arg1) {
         return true;
      } else if (arg0 != null && arg1 != null) {
         if (arg0.size() != arg1.size()) {
            return false;
         } else {
            for(Object var4 : arg0) {
               Iterator var5 = arg1.iterator();
               boolean var6 = false;

               boolean var10000;
               while(true) {
                  if (!var5.hasNext()) {
                     var10000 = var6;
                     break;
                  }

                  Object var7 = var5.next();
                  if (this.spr_u2533__u2019_(var4, var7)) {
                     var10000 = var6 = true;
                     break;
                  }
               }

               if (!var10000) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private String spr_u2532__u2030_(sprmee arg0) {
      return sprcae.spr_u2531__u201C_(arg0.spr_u232D__uFEFF__u2014_()).spr_u2327_();
   }

   private /* synthetic */ String spr_u252B__u2030_(Set arg0) {
        Iterator iterator;
        String string = "";
        string = new StringBuilder().insert(0, string).append("[").toString();
        Iterator iterator2 = iterator = arg0.iterator();
        while (iterator2.hasNext()) {
            string = new StringBuilder().insert(0, string).append(this.spr_u2026__u2031_((byte[])iterator.next())).append(",").toString();
            iterator2 = iterator;
        }
        if (string.length() > 1) {
            String string2 = string;
            string = string2.substring(0, string2.length() - 1);
        }
        string = new StringBuilder().insert(0, string).append("]").toString();
        return string;
    }

   private /* synthetic */ boolean spr_u222C__u2031_(String arg0, String arg1) {
        int n;
        String string = arg1;
        if (string.startsWith(".")) {
            string = string.substring(1);
        }
        String[] stringArray = sprywa.spr_u224C__u201D_((String)string, (char)'.');
        String[] stringArray2 = sprywa.spr_u224C__u201D_((String)arg0, (char)'.');
        if (stringArray2.length <= stringArray.length) {
            return false;
        }
        int n2 = stringArray2.length - stringArray.length;
        int n3 = n = -1;
        while (n3 < stringArray.length) {
            if (n == -1 ? stringArray2[n + n2].equals("") : !stringArray[n].equalsIgnoreCase(stringArray2[n + n2])) {
                return false;
            }
            n3 = ++n;
        }
        return true;
    }



    private /* synthetic */ Set spr_u2019__u2030_(Set arg0, Set arg1) {
        HashSet<String> hashSet = new HashSet<String>();
        Iterator iterator = arg1.iterator();
        while (iterator.hasNext()) {
            String string = this.spr_u2532__u2030_(((sprbfe)iterator.next()).spr_u00A9__u21AE_());
            if (arg0 == null) {
                if (string == null) continue;
                hashSet.add(string);
                continue;
            }
            for (String string2 : (Set<String>)arg0) {
                if (this.spr_u222C__u2031_(string2, string)) {
                    hashSet.add(string2);
                    continue;
                }
                if (!this.spr_u222C__u2031_(string, string2)) continue;
                hashSet.add(string);
            }
        }
        return hashSet;
    }


    private java.util.Set spr_u201C__u2031_(java.util.Set arg0, java.util.Set arg1) {
      java.util.HashSet recoveredValue1 = new java.util.HashSet();
      java.util.HashSet recoveredValue2 = recoveredValue1;
      java.util.Iterator recoveredValue3 = ((java.util.Set)(arg1)).iterator();
      java.util.Iterator recoveredValue4 = recoveredValue3;
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue4)).hasNext();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            return (java.util.Set)(recoveredValue2);
         } else {
            java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue4)).next();
            com.spire.presentation.packages.sprbfe recoveredValue8 = (com.spire.presentation.packages.sprbfe)((java.lang.Object)(recoveredValue7));
            com.spire.presentation.packages.sprmee recoveredValue9 = ((com.spire.presentation.packages.sprbfe)(recoveredValue8)).spr_u00A9__u21AE_();
            java.lang.String recoveredValue10 = this.spr_u2532__u2030_((com.spire.presentation.packages.sprmee)(recoveredValue9));
            java.lang.String recoveredValue11 = recoveredValue10;
            if (arg0 != null) {
               java.util.Iterator recoveredValue12 = ((java.util.Set)(arg0)).iterator();
               java.util.Iterator recoveredValue13 = recoveredValue12;
               java.util.Iterator recoveredValue14 = (java.util.Iterator)(recoveredValue12);
               looprecoveredValue15: while (true) {
                  boolean recoveredValue16 = ((java.util.Iterator)(recoveredValue14)).hasNext();
                  if ((recoveredValue16 ? 1 : 0) == 0) {
                     continue looprecoveredValue5;
                  } else {
                     java.lang.Object recoveredValue17 = ((java.util.Iterator)(recoveredValue13)).next();
                     java.lang.String recoveredValue18 = (java.lang.String)((java.lang.Object)(recoveredValue17));
                     java.lang.String recoveredValue19 = recoveredValue18;
                     this.spr_u244A__u2031_((java.lang.String)(recoveredValue11), (java.lang.String)(recoveredValue19), (java.util.Set)(recoveredValue2));
                     java.util.Iterator recoveredValue20 = (java.util.Iterator)(recoveredValue13);
                     recoveredValue14 = recoveredValue20;
                     continue looprecoveredValue15;
                  }
               }
            } else {
               if (recoveredValue11 == null) {
                  continue looprecoveredValue5;
               } else {
                  boolean recoveredValue21 = ((java.util.Set)(recoveredValue2)).add((java.lang.Object)(recoveredValue11));
                  continue looprecoveredValue5;
               }
            }
         }
      }
   }


    private /* synthetic */ void spr_u2023__u2031_(Set arg0, sprbne arg1) throws sprzrb {
        if (arg0.isEmpty()) {
            return;
        }
        for (sprbne sprbne2 : (Set<sprbne>)arg0) {
            if (!sprkmb.spr_u2511__u2030_(arg1, sprbne2)) continue;
            throw new sprzrb(sprrsq.spr_u2156__u201C_((String)"G\"v=q4`wp>g#}9s\"}$|2pwz6y24>gwr%{:46zwq/w;a3q34$a5`%q2"));
        }
    }


    private /* synthetic */ String spr_u2026__u2031_(byte[] arg0) {
        int n;
        String string = "";
        int n2 = n = 0;
        while (n2 < arg0.length / 2) {
            StringBuilder stringBuilder = new StringBuilder().insert(0, string).append(Integer.toString(arg0[n] & 0xFF));
            string = stringBuilder.append(".").toString();
            n2 = ++n;
        }
        string = string.substring(0, string.length() - 1);
        string = new StringBuilder().insert(0, string).append("/").toString();
        int n3 = n = arg0.length / 2;
        while (n3 < arg0.length) {
            StringBuilder stringBuilder = new StringBuilder().insert(0, string).append(Integer.toString(arg0[n] & 0xFF));
            string = stringBuilder.append(".").toString();
            n3 = ++n;
        }
        string = string.substring(0, string.length() - 1);
        return string;
    }


    private /* synthetic */ void spr_u2030__u2030_(Set arg0, String arg1) throws sprzrb {
        if (arg0 == null) {
            return;
        }
        for (String string : (Set<String>)arg0) {
            if (!this.spr_u21A0__u2031_(arg1, string)) continue;
            return;
        }
        if (arg1.length() == 0 && arg0.size() == 0) {
            return;
        }
        throw new sprzrb(sprhcb.spr_u2156__u201C_((String)"@\"q=v4gwv:r>\u007fwr3w%v$`wz$39|#31a8~wrwc2a:z#g2ww`\"q#a2vy"));
    }


    private /* synthetic */ void spr_u203C__u2031_(Set arg0, String arg1) throws sprzrb {
        if (arg0.isEmpty()) {
            return;
        }
        for (String string : (Set<String>)arg0) {
            if (!this.spr_u21A0__u2031_(arg1, string)) continue;
            throw new sprzrb(sprhcb.spr_u2156__u201C_((String)"V:r>\u007fwr3w%v$`wz$31a8~wr932k4\u007f\"w2ww`\"q#a2vy"));
        }
    }


    private /* synthetic */ Set spr_u2154__u2030_(Set arg0, Set arg1) {
        HashSet<sprbne> hashSet = new HashSet<sprbne>();
        Iterator iterator = arg1.iterator();
        while (iterator.hasNext()) {
            sprbne sprbne2 = sprbne.spr_u2531__u201C_((Object)((sprbfe)iterator.next()).spr_u00A9__u21AE_().spr_u232D__uFEFF__u2014_().spr_u201C_());
            if (arg0 == null) {
                if (sprbne2 == null) continue;
                hashSet.add(sprbne2);
                continue;
            }
            for (sprbne sprbne3 : (Set<sprbne>)arg0) {
                if (sprkmb.spr_u2511__u2030_(sprbne2, sprbne3)) {
                    hashSet.add(sprbne2);
                    continue;
                }
                if (!sprkmb.spr_u2511__u2030_(sprbne3, sprbne2)) continue;
                hashSet.add(sprbne3);
            }
        }
        return hashSet;
    }


    private /* synthetic */ Set spr_u215C__u2030_(Set arg0, String arg1) {
        Iterator iterator;
        if (arg0.isEmpty()) {
            if (arg1 == null) {
                return arg0;
            }
            Set set = arg0;
            set.add(arg1);
            return set;
        }
        HashSet hashSet = new HashSet();
        Iterator iterator2 = iterator = arg0.iterator();
        while (iterator2.hasNext()) {
            String string = (String)iterator.next();
            iterator2 = iterator;
            this.spr_u232D__u2030_(string, arg1, hashSet);
        }
        return hashSet;
    }


    private java.util.Set spr_u2444__u2030_(java.util.Set arg0, java.util.Set arg1) {
      java.util.HashSet recoveredValue1 = new java.util.HashSet();
      java.util.HashSet recoveredValue2 = recoveredValue1;
      java.util.Iterator recoveredValue3 = ((java.util.Set)(arg1)).iterator();
      java.util.Iterator recoveredValue4 = recoveredValue3;
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue4)).hasNext();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            return (java.util.Set)(recoveredValue2);
         } else {
            java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue4)).next();
            com.spire.presentation.packages.sprbfe recoveredValue8 = (com.spire.presentation.packages.sprbfe)((java.lang.Object)(recoveredValue7));
            com.spire.presentation.packages.sprmee recoveredValue9 = ((com.spire.presentation.packages.sprbfe)(recoveredValue8)).spr_u00A9__u21AE_();
            com.spire.presentation.packages.spra recoveredValue10 = ((com.spire.presentation.packages.sprmee)(recoveredValue9)).spr_u232D__uFEFF__u2014_();
            com.spire.presentation.packages.sprxue recoveredValue11 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue10));
            byte[] recoveredValue12 = ((com.spire.presentation.packages.sprxue)(recoveredValue11)).spr_u222D__u21C6_();
            byte[] recoveredValue13 = recoveredValue12;
            if (arg0 != null) {
               java.util.Iterator recoveredValue14 = ((java.util.Set)(arg0)).iterator();
               java.util.Iterator recoveredValue15 = recoveredValue14;
               java.util.Iterator recoveredValue16 = (java.util.Iterator)(recoveredValue14);
               looprecoveredValue17: while (true) {
                  boolean recoveredValue18 = ((java.util.Iterator)(recoveredValue16)).hasNext();
                  if ((recoveredValue18 ? 1 : 0) == 0) {
                     continue looprecoveredValue5;
                  } else {
                     java.lang.Object recoveredValue19 = ((java.util.Iterator)(recoveredValue15)).next();
                     byte[] recoveredValue20 = (byte[])((java.lang.Object)(recoveredValue19));
                     byte[] recoveredValue21 = (byte[])((java.lang.Object)(recoveredValue20));
                     byte[] recoveredValue22 = recoveredValue21;
                     java.util.Set recoveredValue23 = this.spr_u2155__u2030_((byte[])(recoveredValue22), (byte[])(recoveredValue13));
                     boolean recoveredValue24 = ((java.util.Set)(recoveredValue2)).addAll((java.util.Collection)(recoveredValue23));
                     java.util.Iterator recoveredValue25 = (java.util.Iterator)(recoveredValue15);
                     recoveredValue16 = recoveredValue25;
                     continue looprecoveredValue17;
                  }
               }
            } else {
               if (recoveredValue13 == null) {
                  continue looprecoveredValue5;
               } else {
                  boolean recoveredValue26 = ((java.util.Set)(recoveredValue2)).add((java.lang.Object)(recoveredValue13));
                  continue looprecoveredValue5;
               }
            }
         }
      }
   }


    private java.util.Set spr_u2449__u2031_(java.util.Set arg0, java.util.Set arg1) {
      java.util.HashSet recoveredValue1 = new java.util.HashSet();
      java.util.HashSet recoveredValue2 = recoveredValue1;
      java.util.Iterator recoveredValue3 = ((java.util.Set)(arg1)).iterator();
      java.util.Iterator recoveredValue4 = recoveredValue3;
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue4)).hasNext();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            return (java.util.Set)(recoveredValue2);
         } else {
            java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue4)).next();
            com.spire.presentation.packages.sprbfe recoveredValue8 = (com.spire.presentation.packages.sprbfe)((java.lang.Object)(recoveredValue7));
            com.spire.presentation.packages.sprmee recoveredValue9 = ((com.spire.presentation.packages.sprbfe)(recoveredValue8)).spr_u00A9__u21AE_();
            java.lang.String recoveredValue10 = this.spr_u2532__u2030_((com.spire.presentation.packages.sprmee)(recoveredValue9));
            java.lang.String recoveredValue11 = recoveredValue10;
            if (arg0 != null) {
               java.util.Iterator recoveredValue12 = ((java.util.Set)(arg0)).iterator();
               java.util.Iterator recoveredValue13 = recoveredValue12;
               java.util.Iterator recoveredValue14 = (java.util.Iterator)(recoveredValue12);
               looprecoveredValue15: while (true) {
                  boolean recoveredValue16 = ((java.util.Iterator)(recoveredValue14)).hasNext();
                  if ((recoveredValue16 ? 1 : 0) == 0) {
                     continue looprecoveredValue5;
                  } else {
                     java.lang.Object recoveredValue17 = ((java.util.Iterator)(recoveredValue13)).next();
                     java.lang.String recoveredValue18 = (java.lang.String)((java.lang.Object)(recoveredValue17));
                     java.lang.String recoveredValue19 = recoveredValue18;
                     this.spr_u2582__u2030_((java.lang.String)(recoveredValue19), (java.lang.String)(recoveredValue11), (java.util.Set)(recoveredValue2));
                     java.util.Iterator recoveredValue20 = (java.util.Iterator)(recoveredValue13);
                     recoveredValue14 = recoveredValue20;
                     continue looprecoveredValue15;
                  }
               }
            } else {
               if (recoveredValue11 == null) {
                  continue looprecoveredValue5;
               } else {
                  boolean recoveredValue21 = ((java.util.Set)(recoveredValue2)).add((java.lang.Object)(recoveredValue11));
                  continue looprecoveredValue5;
               }
            }
         }
      }
   }


    private /* synthetic */ Set spr_u246B__u2031_(Set arg0, sprbne arg1) {
        if (arg0.isEmpty()) {
            if (arg1 == null) {
                return arg0;
            }
            Set set = arg0;
            set.add(arg1);
            return set;
        }
        HashSet<sprbne> hashSet = new HashSet<sprbne>();
        for (sprbne sprbne2 : (Set<sprbne>)arg0) {
            if (sprkmb.spr_u2511__u2030_(arg1, sprbne2)) {
                hashSet.add(sprbne2);
                continue;
            }
            HashSet<sprbne> hashSet2 = hashSet;
            if (sprkmb.spr_u2511__u2030_(sprbne2, arg1)) {
                hashSet2.add(arg1);
                continue;
            }
            hashSet2.add(sprbne2);
            hashSet.add(arg1);
        }
        return hashSet;
    }


    private /* synthetic */ void spr_u250E__u2031_(Set arg0, String arg1) throws sprzrb {
        if (arg0 == null) {
            return;
        }
        for (String string : (Set<String>)arg0) {
            if (!this.spr_u222C__u2031_(arg1, string) && !arg1.equalsIgnoreCase(string)) continue;
            return;
        }
        if (arg1.length() == 0 && arg0.size() == 0) {
            return;
        }
        throw new sprzrb(sprhcb.spr_u2156__u201C_((String)"W\u0019@wz$39|#31a8~wrwc2a:z#g2ww`\"q#a2vy"));
    }


    private /* synthetic */ void spr_u2518__u2031_(Set arg0, String arg1) throws sprzrb {
        if (arg0.isEmpty()) {
            return;
        }
        for (String string : (Set<String>)arg0) {
            if (!this.spr_u2326__u2031_(arg1, string)) continue;
            throw new sprzrb(sprhcb.spr_u2156__u201C_((String)"F\u0005Zwz$31a8~wr932k4\u007f\"w2ww`\"q#a2vy"));
        }
    }


    private /* synthetic */ void spr_u2519__u2030_(Set arg0, byte[] arg1) throws sprzrb {
        if (arg0.isEmpty()) {
            return;
        }
        for (byte[] byArray : (Set<byte[]>)arg0) {
            if (!this.spr_u2541__u2030_(arg1, byArray)) continue;
            throw new sprzrb(sprhcb.spr_u2156__u201C_((String)"\u001eCwz$31a8~wr932k4\u007f\"w2ww`\"q#a2vy"));
        }
    }


    private /* synthetic */ Set spr_u251D__u2030_(Set arg0, String arg1) {
        Iterator iterator;
        if (arg0.isEmpty()) {
            if (arg1 == null) {
                return arg0;
            }
            Set set = arg0;
            set.add(arg1);
            return set;
        }
        HashSet hashSet = new HashSet();
        Iterator iterator2 = iterator = arg0.iterator();
        while (iterator2.hasNext()) {
            String string = (String)iterator.next();
            iterator2 = iterator;
            this.spr_u2505__u2031_(string, arg1, hashSet);
        }
        return hashSet;
    }


    private /* synthetic */ Set spr_u252C__u2030_(Set arg0, byte[] arg1) {
        Iterator iterator;
        if (arg0.isEmpty()) {
            if (arg1 == null) {
                return arg0;
            }
            Set set = arg0;
            set.add(arg1);
            return set;
        }
        HashSet hashSet = new HashSet();
        Iterator iterator2 = iterator = arg0.iterator();
        while (iterator2.hasNext()) {
            byte[] byArray = (byte[])iterator.next();
            iterator2 = iterator;
            hashSet.addAll(this.spr_u232B__u2031_(byArray, arg1));
        }
        return hashSet;
    }


    private /* synthetic */ boolean spr_u2533__u2019_(Object arg0, Object arg1) {
        if (arg0 == arg1) {
            return true;
        }
        if (arg0 == null || arg1 == null) {
            return false;
        }
        if (arg0 instanceof byte[] && arg1 instanceof byte[]) {
            return sprzra.spr_u2520__u201D_((byte[])((byte[])arg0), (byte[])((byte[])arg1));
        }
        return arg0.equals(arg1);
    }


    private /* synthetic */ void spr_u2540__u2030_(Set arg0, sprbne arg1) throws sprzrb {
        if (arg0 == null) {
            return;
        }
        if (arg0.isEmpty() && arg1.spr_u2339_() == 0) {
            return;
        }
        for (sprbne sprbne2 : (Set<sprbne>)arg0) {
            if (!sprkmb.spr_u2511__u2030_(arg1, sprbne2)) continue;
            return;
        }
        throw new sprzrb(sprrsq.spr_u2156__u201C_((String)"G\"v=q4`wp>g#}9s\"}$|2pwz6y24>gwz8`wr%{:464'q%y>`#q34$a5`%q2"));
    }


    private /* synthetic */ void spr_u2583__u2030_(Set arg0, String arg1) throws sprzrb {
        if (arg0 == null) {
            return;
        }
        for (String string : (Set<String>)arg0) {
            if (!this.spr_u2326__u2031_(arg1, string)) continue;
            return;
        }
        if (arg1.length() == 0 && arg0.size() == 0) {
            return;
        }
        throw new sprzrb(sprrsq.spr_u2156__u201C_((String)"A\u0005]w}$49{#41f8ywuwd2f:}#`2pwg\"v#f2qy"));
    }


    private /* synthetic */ void spr_u2592__u2030_(Set arg0, String arg1) throws sprzrb {
        if (arg0.isEmpty()) {
            return;
        }
        for (String string : (Set<String>)arg0) {
            if (!this.spr_u222C__u2031_(arg1, string) && !arg1.equalsIgnoreCase(string)) continue;
            throw new sprzrb(sprrsq.spr_u2156__u201C_((String)"P\u0019Gw}$41f8ywu942l4x\"p2pwg\"v#f2qy"));
        }
    }


    private /* synthetic */ void spr_u25D0__u2030_(Set arg0, byte[] arg1) throws sprzrb {
        if (arg0 == null) {
            return;
        }
        for (byte[] byArray : (Set<byte[]>)arg0) {
            if (!this.spr_u2541__u2030_(arg1, byArray)) continue;
            return;
        }
        if (arg1.length == 0 && arg0.size() == 0) {
            return;
        }
        throw new sprzrb(sprrsq.spr_u2156__u201C_((String)"\u001eDw}$49{#41f8ywuwd2f:}#`2pwg\"v#f2qy"));
    }



    private /* synthetic */ Set spr_u2155__u2030_(byte[] arg0, byte[] arg1) {
        if (arg0.length != arg1.length) {
            return Collections.EMPTY_SET;
        }
        sprkmb sprkmb2 = this;
        byte[][] byArray = sprkmb2.spr_u2476__u2030_(arg0, arg1);
        byte[] byArray2 = byArray[0];
        byte[] byArray3 = byArray[1];
        byte[] byArray4 = byArray[2];
        byte[] byArray5 = byArray[3];
        byte[][] byArray6 = sprkmb2.spr_u201C__u2030_(byArray2, byArray3, byArray4, byArray5);
        byte[] byArray7 = sprkmb.spr_u232C__u2031_(byArray6[1], byArray6[3]);
        if (sprkmb.spr_u2327__u2030_(sprkmb.spr_u2557__u2030_(byArray6[0], byArray6[2]), byArray7) == 1) {
            return Collections.EMPTY_SET;
        }
        byte[] byArray8 = sprkmb.spr_u251C__u2030_(byArray6[0], byArray6[2]);
        byte[] byArray9 = sprkmb.spr_u251C__u2030_(byArray3, byArray5);
        return Collections.singleton(this.spr_u2021__u2031_(byArray8, byArray9));
    }


    private /* synthetic */ boolean spr_u21A0__u2031_(String arg0, String arg1) {
        String string = arg0;
        String string2 = string.substring(string.indexOf(64) + 1);
        return arg1.indexOf(64) != -1 ? arg0.equalsIgnoreCase(arg1) : (arg1.charAt(0) != '.' ? string2.equalsIgnoreCase(arg1) : this.spr_u222C__u2031_(string2, arg1));
    }


    private /* synthetic */ boolean spr_u2326__u2031_(String arg0, String arg1) {
        String string = sprkmb.spr_u2513__u2030_(arg0);
        return !arg1.startsWith(".") ? string.equalsIgnoreCase(arg1) : this.spr_u222C__u2031_(string, arg1);
    }


    private /* synthetic */ Set spr_u232B__u2031_(byte[] arg0, byte[] arg1) {
        HashSet<byte[]> hashSet = new HashSet<byte[]>();
        if (sprzra.spr_u2520__u201D_((byte[])arg0, (byte[])arg1)) {
            HashSet<byte[]> hashSet2 = hashSet;
            hashSet2.add(arg0);
            return hashSet2;
        }
        HashSet<byte[]> hashSet3 = hashSet;
        hashSet3.add(arg0);
        hashSet.add(arg1);
        return hashSet3;
    }


    private /* synthetic */ void spr_u232D__u2030_(String arg0, String arg1, Set arg2) {
        if (arg0.indexOf(64) != -1) {
            String string = arg0;
            String string2 = string.substring(string.indexOf(64) + 1);
            if (arg1.indexOf(64) != -1) {
                if (arg0.equalsIgnoreCase(arg1)) {
                    arg2.add(arg0);
                    return;
                }
                arg2.add(arg0);
                arg2.add(arg1);
                return;
            }
            if (arg1.startsWith(".")) {
                Set set = arg2;
                if (this.spr_u222C__u2031_(string2, arg1)) {
                    set.add(arg1);
                    return;
                }
                set.add(arg0);
                arg2.add(arg1);
                return;
            }
            Set set = arg2;
            if (string2.equalsIgnoreCase(arg1)) {
                set.add(arg1);
                return;
            }
            set.add(arg0);
            arg2.add(arg1);
            return;
        }
        if (arg0.startsWith(".")) {
            if (arg1.indexOf(64) != -1) {
                String string = arg1.substring(arg0.indexOf(64) + 1);
                Set set = arg2;
                if (this.spr_u222C__u2031_(string, arg0)) {
                    set.add(arg0);
                    return;
                }
                set.add(arg0);
                arg2.add(arg1);
                return;
            }
            if (arg1.startsWith(".")) {
                if (this.spr_u222C__u2031_(arg0, arg1) || arg0.equalsIgnoreCase(arg1)) {
                    arg2.add(arg1);
                    return;
                }
                Set set = arg2;
                if (this.spr_u222C__u2031_(arg1, arg0)) {
                    set.add(arg0);
                    return;
                }
                set.add(arg0);
                arg2.add(arg1);
                return;
            }
            Set set = arg2;
            if (this.spr_u222C__u2031_(arg1, arg0)) {
                set.add(arg0);
                return;
            }
            set.add(arg0);
            arg2.add(arg1);
            return;
        }
        if (arg1.indexOf(64) != -1) {
            String string = arg1.substring(arg0.indexOf(64) + 1);
            Set set = arg2;
            if (string.equalsIgnoreCase(arg0)) {
                set.add(arg0);
                return;
            }
            set.add(arg0);
            arg2.add(arg1);
            return;
        }
        if (arg1.startsWith(".")) {
            Set set = arg2;
            if (this.spr_u222C__u2031_(arg0, arg1)) {
                set.add(arg1);
                return;
            }
            set.add(arg0);
            arg2.add(arg1);
            return;
        }
        Set set = arg2;
        if (arg0.equalsIgnoreCase(arg1)) {
            set.add(arg0);
            return;
        }
        set.add(arg0);
        arg2.add(arg1);
    }


    private /* synthetic */ void spr_u244A__u2031_(String arg0, String arg1, Set arg2) {
        if (arg0.indexOf(64) != -1) {
            String string = arg0;
            String string2 = string.substring(string.indexOf(64) + 1);
            if (arg1.indexOf(64) != -1) {
                if (arg0.equalsIgnoreCase(arg1)) {
                    arg2.add(arg0);
                    return;
                }
            } else if (arg1.startsWith(".")) {
                if (this.spr_u222C__u2031_(string2, arg1)) {
                    arg2.add(arg0);
                    return;
                }
            } else if (string2.equalsIgnoreCase(arg1)) {
                arg2.add(arg0);
                return;
            }
        } else if (arg0.startsWith(".")) {
            if (arg1.indexOf(64) != -1) {
                String string = arg1.substring(arg0.indexOf(64) + 1);
                if (this.spr_u222C__u2031_(string, arg0)) {
                    arg2.add(arg1);
                    return;
                }
            } else if (arg1.startsWith(".")) {
                if (this.spr_u222C__u2031_(arg0, arg1) || arg0.equalsIgnoreCase(arg1)) {
                    arg2.add(arg0);
                    return;
                }
                if (this.spr_u222C__u2031_(arg1, arg0)) {
                    arg2.add(arg1);
                    return;
                }
            } else if (this.spr_u222C__u2031_(arg1, arg0)) {
                arg2.add(arg1);
                return;
            }
        } else if (arg1.indexOf(64) != -1) {
            String string = arg1;
            String string3 = string.substring(string.indexOf(64) + 1);
            if (string3.equalsIgnoreCase(arg0)) {
                arg2.add(arg1);
                return;
            }
        } else if (arg1.startsWith(".")) {
            if (this.spr_u222C__u2031_(arg0, arg1)) {
                arg2.add(arg0);
                return;
            }
        } else if (arg0.equalsIgnoreCase(arg1)) {
            arg2.add(arg0);
        }
    }


    private /* synthetic */ void spr_u2505__u2031_(String arg0, String arg1, Set arg2) {
        if (arg0.indexOf(64) != -1) {
            String string = arg0;
            String string2 = string.substring(string.indexOf(64) + 1);
            if (arg1.indexOf(64) != -1) {
                if (arg0.equalsIgnoreCase(arg1)) {
                    arg2.add(arg0);
                    return;
                }
                arg2.add(arg0);
                arg2.add(arg1);
                return;
            }
            if (arg1.startsWith(".")) {
                Set set = arg2;
                if (this.spr_u222C__u2031_(string2, arg1)) {
                    set.add(arg1);
                    return;
                }
                set.add(arg0);
                arg2.add(arg1);
                return;
            }
            Set set = arg2;
            if (string2.equalsIgnoreCase(arg1)) {
                set.add(arg1);
                return;
            }
            set.add(arg0);
            arg2.add(arg1);
            return;
        }
        if (arg0.startsWith(".")) {
            if (arg1.indexOf(64) != -1) {
                String string = arg1.substring(arg0.indexOf(64) + 1);
                Set set = arg2;
                if (this.spr_u222C__u2031_(string, arg0)) {
                    set.add(arg0);
                    return;
                }
                set.add(arg0);
                arg2.add(arg1);
                return;
            }
            if (arg1.startsWith(".")) {
                if (this.spr_u222C__u2031_(arg0, arg1) || arg0.equalsIgnoreCase(arg1)) {
                    arg2.add(arg1);
                    return;
                }
                Set set = arg2;
                if (this.spr_u222C__u2031_(arg1, arg0)) {
                    set.add(arg0);
                    return;
                }
                set.add(arg0);
                arg2.add(arg1);
                return;
            }
            Set set = arg2;
            if (this.spr_u222C__u2031_(arg1, arg0)) {
                set.add(arg0);
                return;
            }
            set.add(arg0);
            arg2.add(arg1);
            return;
        }
        if (arg1.indexOf(64) != -1) {
            String string = arg1.substring(arg0.indexOf(64) + 1);
            Set set = arg2;
            if (string.equalsIgnoreCase(arg0)) {
                set.add(arg0);
                return;
            }
            set.add(arg0);
            arg2.add(arg1);
            return;
        }
        if (arg1.startsWith(".")) {
            Set set = arg2;
            if (this.spr_u222C__u2031_(arg0, arg1)) {
                set.add(arg1);
                return;
            }
            set.add(arg0);
            arg2.add(arg1);
            return;
        }
        Set set = arg2;
        if (arg0.equalsIgnoreCase(arg1)) {
            set.add(arg0);
            return;
        }
        set.add(arg0);
        arg2.add(arg1);
    }


    private static /* synthetic */ boolean spr_u2511__u2030_(sprbne arg0, sprbne arg1) {
        int n;
        if (arg1.spr_u2339_() < 1) {
            return false;
        }
        if (arg1.spr_u2339_() > arg0.spr_u2339_()) {
            return false;
        }
        int n2 = n = arg1.spr_u2339_() - 1;
        while (n2 >= 0) {
            if (!arg1.spr_u2026__u222B_(n).equals(arg0.spr_u2026__u222B_(n))) {
                return false;
            }
            n2 = --n;
        }
        return true;
    }


    private /* synthetic */ boolean spr_u2541__u2030_(byte[] arg0, byte[] arg1) {
        int n;
        int n2 = arg0.length;
        if (n2 != arg1.length / 2) {
            return false;
        }
        byte[] byArray = new byte[n2];
        int n3 = n2;
        System.arraycopy(arg1, n3, byArray, 0, n2);
        byte[] byArray2 = new byte[n3];
        byte[] byArray3 = new byte[n2];
        int n4 = n = 0;
        while (n4 < n2) {
            int n5 = n;
            byArray2[n5] = (byte)(arg1[n] & byArray[n5]);
            int n6 = n;
            byte by = (byte)(arg0[n] & byArray[n6]);
            byArray3[n6] = by;
            n4 = ++n;
        }
        return sprzra.spr_u2520__u201D_((byte[])byArray2, (byte[])byArray3);
    }


    private /* synthetic */ void spr_u2582__u2030_(String arg0, String arg1, Set arg2) {
        if (arg0.indexOf(64) != -1) {
            String string = arg0;
            String string2 = string.substring(string.indexOf(64) + 1);
            if (arg1.indexOf(64) != -1) {
                if (arg0.equalsIgnoreCase(arg1)) {
                    arg2.add(arg0);
                    return;
                }
            } else if (arg1.startsWith(".")) {
                if (this.spr_u222C__u2031_(string2, arg1)) {
                    arg2.add(arg0);
                    return;
                }
            } else if (string2.equalsIgnoreCase(arg1)) {
                arg2.add(arg0);
                return;
            }
        } else if (arg0.startsWith(".")) {
            if (arg1.indexOf(64) != -1) {
                String string = arg1.substring(arg0.indexOf(64) + 1);
                if (this.spr_u222C__u2031_(string, arg0)) {
                    arg2.add(arg1);
                    return;
                }
            } else if (arg1.startsWith(".")) {
                if (this.spr_u222C__u2031_(arg0, arg1) || arg0.equalsIgnoreCase(arg1)) {
                    arg2.add(arg0);
                    return;
                }
                if (this.spr_u222C__u2031_(arg1, arg0)) {
                    arg2.add(arg1);
                    return;
                }
            } else if (this.spr_u222C__u2031_(arg1, arg0)) {
                arg2.add(arg1);
                return;
            }
        } else if (arg1.indexOf(64) != -1) {
            String string = arg1;
            String string3 = string.substring(string.indexOf(64) + 1);
            if (string3.equalsIgnoreCase(arg0)) {
                arg2.add(arg1);
                return;
            }
        } else if (arg1.startsWith(".")) {
            if (this.spr_u222C__u2031_(arg0, arg1)) {
                arg2.add(arg0);
                return;
            }
        } else if (arg0.equalsIgnoreCase(arg1)) {
            arg2.add(arg0);
        }
    }



    private /* synthetic */ byte[][] spr_u201C__u2030_(byte[] arg0, byte[] arg1, byte[] arg2, byte[] arg3) {
        int n;
        int n2 = arg0.length;
        byte[] byArray = new byte[n2];
        byte[] byArray2 = new byte[n2];
        byte[] byArray3 = new byte[n2];
        byte[] byArray4 = new byte[n2];
        int n3 = n = 0;
        while (n3 < n2) {
            int n4 = n;
            byArray[n4] = (byte)(arg0[n] & arg1[n4]);
            int n5 = n;
            byArray2[n5] = (byte)(arg0[n] & arg1[n5] | ~arg1[n]);
            int n6 = n;
            byArray3[n6] = (byte)(arg2[n] & arg3[n6]);
            int n7 = n;
            byte by = (byte)(arg2[n] & arg3[n7] | ~arg3[n]);
            byArray4[n7] = by;
            n3 = ++n;
        }
        byte[][] byArrayArray = new byte[4][];
        byArrayArray[0] = byArray;
        byArrayArray[1] = byArray2;
        byArrayArray[2] = byArray3;
        byArrayArray[3] = byArray4;
        return byArrayArray;
    }


    private /* synthetic */ byte[] spr_u2021__u2031_(byte[] arg0, byte[] arg1) {
        int n = arg0.length;
        byte[] byArray = new byte[n * 2];
        System.arraycopy(arg0, 0, byArray, 0, n);
        int n2 = n;
        System.arraycopy(arg1, 0, byArray, n2, n2);
        return byArray;
    }


    private static /* synthetic */ byte[] spr_u232C__u2031_(byte[] arg0, byte[] arg1) {
        int n;
        int n2 = n = 0;
        while (n2 < arg0.length) {
            if ((arg0[n] & 0xFFFF) < (arg1[n] & 0xFFFF)) {
                return arg0;
            }
            n2 = ++n;
        }
        return arg1;
    }


    private /* synthetic */ byte[][] spr_u2476__u2030_(byte[] arg0, byte[] arg1) {
        int n = arg0.length / 2;
        byte[] byArray = new byte[n];
        byte[] byArray2 = new byte[n];
        int n2 = n;
        System.arraycopy(arg0, 0, byArray, 0, n);
        System.arraycopy(arg0, n2, byArray2, 0, n);
        byte[] byArray3 = new byte[n2];
        byte[] byArray4 = new byte[n];
        System.arraycopy(arg1, 0, byArray3, 0, n);
        System.arraycopy(arg1, n, byArray4, 0, n);
        byte[][] byArrayArray = new byte[4][];
        byArrayArray[0] = byArray;
        byArrayArray[1] = byArray2;
        byArrayArray[2] = byArray3;
        byArrayArray[3] = byArray4;
        return byArrayArray;
    }


    private static /* synthetic */ String spr_u2513__u2030_(String arg0) {
        String string = arg0;
        String string2 = string.substring(string.indexOf(58) + 1);
        if (string2.indexOf(sprhcb.spr_u2156__u201C_((String)"<x")) != -1) {
            String string3 = string2;
            string2 = string3.substring(string3.indexOf(sprrsq.spr_u2156__u201C_((String)";x")) + 2);
        }
        if (string2.lastIndexOf(58) != -1) {
            String string4 = string2;
            string2 = string4.substring(0, string4.lastIndexOf(58));
        }
        String string5 = string2;
        string2 = string5.substring(string5.indexOf(58) + 1);
        if ((string2 = string2.substring(string2.indexOf(64) + 1)).indexOf(47) != -1) {
            String string6 = string2;
            string2 = string6.substring(0, string6.indexOf(47));
        }
        return string2;
    }


    private static /* synthetic */ byte[] spr_u251C__u2030_(byte[] arg0, byte[] arg1) {
        int n;
        byte[] byArray = new byte[arg0.length];
        int n2 = n = 0;
        while (n2 < arg0.length) {
            int n3 = n;
            byte by = (byte)(arg0[n] | arg1[n3]);
            byArray[n3] = by;
            n2 = ++n;
        }
        return byArray;
    }


    private static /* synthetic */ byte[] spr_u2557__u2030_(byte[] arg0, byte[] arg1) {
        int n;
        int n2 = n = 0;
        while (n2 < arg0.length) {
            if ((arg0[n] & 0xFFFF) > (arg1[n] & 0xFFFF)) {
                return arg0;
            }
            n2 = ++n;
        }
        return arg1;
    }



    private static /* synthetic */ int spr_u2327__u2030_(byte[] arg0, byte[] arg1) {
        if (sprzra.spr_u2520__u201D_((byte[])arg0, (byte[])arg1)) {
            return 0;
        }
        if (sprzra.spr_u2520__u201D_((byte[])sprkmb.spr_u2557__u2030_(arg0, arg1), (byte[])arg0)) {
            return 1;
        }
        return -1;
    }
}
