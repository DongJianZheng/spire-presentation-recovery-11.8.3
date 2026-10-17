package com.spire.presentation.packages;


import com.spire.presentation.packages.sprfqe;
import com.spire.presentation.packages.sprgim;
import com.spire.presentation.packages.sprigm;
import com.spire.presentation.packages.sprkdm;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprlcm;
import com.spire.presentation.packages.sprnbm;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprrwja;
import com.spire.presentation.packages.sprsem;
import com.spire.presentation.packages.sprsjfa;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprtdm;
import com.spire.presentation.packages.spruaf;
import com.spire.presentation.packages.sprupm;
import com.spire.presentation.packages.sprxd;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxjm;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.Map.Entry;
import java.util.Collection;

public class sprbbm implements sprxd {
   private Set spr_u2022_;
   private Set spr_u00AE_;
   private Set spr_u00A9_;
   private Set spr_u2019_;
   private Set spr_u00B6_;
   private Set spr_u201C_;
   private Set spr_u2018_;
   private Set spr_u2020_;
   private Set spr_u2026_;
   private Set spr_u203C_;
   private Set spr_u201D_ = new HashSet();
   private Set spr_u2031_;

   public sprbbm() {
      this.spr_u203C_ = new HashSet();
      this.spr_u2019_ = new HashSet();
      this.spr_u2031_ = new HashSet();
      this.spr_u2022_ = new HashSet();
      this.spr_u2018_ = new HashSet();
   }

   @Override
   public void spr_u25A7__u2013_/* $VF was: spr▧– */(sprigm sprigm) throws sprlcm {
      switch (sprigm.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
         case 0:

            this.spr_u2159__u2327_/* $VF was: spr⅙⌧ */(this.spr_u00B6_, sprgim.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
            return;
         case 1:
            this.spr_u2030__u2030_/* $VF was: spr‰‰ */(this.spr_u201C_, this.spr_u232D__u2327_/* $VF was: spr⌭⌧ */(sprigm));
            return;
         case 2:
            this.spr_u250E__u2031_/* $VF was: spr┎‱ */(this.spr_u2020_, this.spr_u232D__u2327_/* $VF was: spr⌭⌧ */(sprigm));
            return;
         case 3:
         case 5:
         default:
            return;
         case 4:
            this.spr_u2242__u2326_/* $VF was: spr≂⌦ */(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
            return;
         case 6:
            this.spr_u2583__u2030_/* $VF was: spr▃‰ */(this.spr_u00AE_, this.spr_u232D__u2327_/* $VF was: spr⌭⌧ */(sprigm));
            return;
         case 7:
            this.spr_u25D0__u2030_/* $VF was: spr◐‰ */(this.spr_u00A9_, sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
      }
   }

   @Override
   public void spr_u2583__u2013_/* $VF was: spr▃– */(sprsem[] asprsem) {
      HashMap hashmap = new HashMap();

      int i;
      for (int k = i = 0; k != asprsem.length; k = i) {
         sprsem sprsem;
         Integer integer = spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */((sprsem = asprsem[i]).spr_u00A9__u21AE_/* $VF was: spr©↮ */().spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */());
         if (hashmap.get(integer) == null) {
            hashmap.put(integer, new HashSet());
         }

         Object object = hashmap.get(integer);
         i++;
         ((Set)object).add(sprsem);
      }

      Iterator iterator = hashmap.entrySet().iterator();

      while (iterator.hasNext()) {
         Entry entry;
         int j;
         switch (j = (Integer)(entry = (Entry)iterator.next()).getKey()) {
            case 0:

               this.spr_u00B6_ = this.spr_u215D__u2327_/* $VF was: spr⅝⌧ */(this.spr_u00B6_, (Set)entry.getValue());
               break;
            case 1:
               this.spr_u201C_ = this.spr_u201C__u2031_/* $VF was: spr“‱ */(this.spr_u201C_, (Set)entry.getValue());
               break;
            case 2:
               this.spr_u2020_ = this.spr_u2019__u2030_/* $VF was: spr’‰ */(this.spr_u2020_, (Set)entry.getValue());
               break;
            case 3:
            case 5:
            default:
               throw new IllegalStateException(
                  new StringBuilder().insert(0, sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\"/\"+;*l0-#l!\"'#1\"0)6) vd")).append(j).toString()
               );
            case 4:
               this.spr_u2026_ = this.spr_u2154__u2030_/* $VF was: spr⅔‰ */(this.spr_u2026_, (Set)entry.getValue());
               break;
            case 6:
               this.spr_u00AE_ = this.spr_u2449__u2031_/* $VF was: spr⑉‱ */(this.spr_u00AE_, (Set)entry.getValue());
               break;
            case 7:
               this.spr_u00A9_ = this.spr_u2444__u2030_/* $VF was: spr⑄‰ */(this.spr_u00A9_, (Set)entry.getValue());
         }
      }
   }

   @Override
   public void spr_u25A5__u2013_/* $VF was: spr▥– */(sprigm sprigm) throws sprlcm {
      switch (sprigm.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
         case 0:

            this.spr_u2551__u2327_/* $VF was: spr║⌧ */(this.spr_u2018_, sprgim.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
            return;
         case 1:
            this.spr_u203C__u2031_/* $VF was: spr‼‱ */(this.spr_u2019_, this.spr_u232D__u2327_/* $VF was: spr⌭⌧ */(sprigm));
            return;
         case 2:
            this.spr_u2592__u2030_/* $VF was: spr▒‰ */(this.spr_u203C_, this.spr_u232D__u2327_/* $VF was: spr⌭⌧ */(sprigm));
            return;
         case 3:
         case 5:
         default:
            return;
         case 4:
            this.spr_u2550__u2327_/* $VF was: spr═⌧ */(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
            return;
         case 6:
            this.spr_u2518__u2031_/* $VF was: spr┘‱ */(this.spr_u2031_, this.spr_u232D__u2327_/* $VF was: spr⌭⌧ */(sprigm));
            return;
         case 7:
            this.spr_u2519__u2030_/* $VF was: spr┙‰ */(this.spr_u2022_, sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
      }
   }

   public void spr_u2242__u2326_/* $VF was: spr≂⌦ */(sprnbm sprnbm) throws sprlcm {
      this.spr_u250E__u2327_/* $VF was: spr┎⌧ */(this.spr_u2026_, sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprnbm.spr_u201C_/* $VF was: spr“ */()));
   }

   @Override
   public void spr_u252E__u2013_/* $VF was: spr┮– */(sprsem sprsem) {
      sprigm sprigm;
      switch ((sprigm = sprsem.spr_u00A9__u21AE_/* $VF was: spr©↮ */()).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
         case 0:

            this.spr_u2018_ = this.spr_u232E__u2327_/* $VF was: spr⌮⌧ */(this.spr_u2018_, sprgim.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
            return;
         case 1:
            this.spr_u2019_ = this.spr_u251D__u2030_/* $VF was: spr┝‰ */(this.spr_u2019_, this.spr_u232D__u2327_/* $VF was: spr⌭⌧ */(sprigm));
            return;
         case 2:
            this.spr_u203C_ = this.spr_u2500__u2031_/* $VF was: spr─‱ */(this.spr_u203C_, this.spr_u232D__u2327_/* $VF was: spr⌭⌧ */(sprigm));
            return;
         case 3:
         case 5:
         default:
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\"/\"+;*l0-#l!\"'#1\"0)6) vd"))
                  .append(sprigm.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */())
                  .toString()
            );
         case 4:
            this.spr_u201D_ = this.spr_u2538__u2327_/* $VF was: spr┸⌧ */(this.spr_u201D_, (sprszm)sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().spr_u201C_/* $VF was: spr“ */());
            return;
         case 6:
            this.spr_u2031_ = this.spr_u215C__u2030_/* $VF was: spr⅜‰ */(this.spr_u2031_, this.spr_u232D__u2327_/* $VF was: spr⌭⌧ */(sprigm));
            return;
         case 7:
            this.spr_u2022_ = this.spr_u252C__u2030_/* $VF was: spr┬‰ */(
               this.spr_u2022_, sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
            );
      }
   }

   public void spr_u2550__u2327_/* $VF was: spr═⌧ */(sprnbm sprnbm) throws sprlcm {
      this.spr_u2019__u2326_/* $VF was: spr’⌦ */(this.spr_u201D_, sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprnbm));
   }

   @Override
   public int hashCode() {
      return this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u201D_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u203C_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u2019_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u2022_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u2031_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u2018_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u2026_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u2020_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u201C_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u00A9_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u00AE_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u00B6_);
   }

   @Override
   public void spr_u232B__u00AC_/* $VF was: spr⌫¬ */(sprsem sprsem) {
      sprsem[] asprsem = new sprsem[1];
      boolean flag = true;
      asprsem[0] = sprsem;
      this.spr_u2583__u2013_/* $VF was: spr▃– */(asprsem);
   }

   @Override
   public boolean equals(Object object) {
      sprbbm sprbbm;
      return !(object instanceof sprbbm)
         ? false
         : this.spr_u2580__u2030_/* $VF was: spr▀‰ */((sprbbm = (sprbbm)object).spr_u201D_, this.spr_u201D_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprbbm.spr_u203C_, this.spr_u203C_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprbbm.spr_u2019_, this.spr_u2019_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprbbm.spr_u2022_, this.spr_u2022_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprbbm.spr_u2031_, this.spr_u2031_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprbbm.spr_u2018_, this.spr_u2018_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprbbm.spr_u2026_, this.spr_u2026_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprbbm.spr_u2020_, this.spr_u2020_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprbbm.spr_u201C_, this.spr_u201C_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprbbm.spr_u00A9_, this.spr_u00A9_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprbbm.spr_u00AE_, this.spr_u00AE_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprbbm.spr_u00B6_, this.spr_u00B6_);
   }

   @Override
   public void spr_u222B__u2013_/* $VF was: spr∫– */(int i) {
      switch (i) {
         case 0:

            this.spr_u00B6_ = new HashSet();
            return;
         case 1:
            this.spr_u201C_ = new HashSet();
            return;
         case 2:
            this.spr_u2020_ = new HashSet();
            return;
         case 3:
         case 5:
         default:
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u0005v\u0005r\u001csKi\nzKx\u0005~\u0004h\u0005i\u000eo\u000eyQ="))
                  .append(i)
                  .toString()
            );
         case 4:
            this.spr_u2026_ = new HashSet();
            return;
         case 6:
            this.spr_u00AE_ = new HashSet();
            return;
         case 7:
            this.spr_u00A9_ = new HashSet();
      }
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder();
      this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bx\u0019p\u0002i\u001fx\u000f'"));
      if (this.spr_u2026_ != null) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0002~"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u2026_.toString());
      }

      if (this.spr_u2020_ != null) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("/S8'"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u2020_.toString());
      }

      if (this.spr_u201C_ != null) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t)-- ~"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u201C_.toString());
      }

      if (this.spr_u00AE_ != null) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */(">O\"'"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u00AE_.toString());
      }

      if (this.spr_u00A9_ != null) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\u001c~"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u252B__u2030_/* $VF was: spr┫‰ */(this.spr_u00A9_));
      }

      if (this.spr_u00B6_ != null) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("$i\u0003x\u0019S\np\u000e'"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u2156__u2328_/* $VF was: spr⅖⌨ */(this.spr_u00B6_));
      }

      this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("!4' 1(!(~"));
      if (!this.spr_u201D_.isEmpty()) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y%'"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u201D_.toString());
      }

      if (!this.spr_u203C_.isEmpty()) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\n\u001f~"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u203C_.toString());
      }

      if (!this.spr_u2019_.isEmpty()) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */(".p\nt\u0007'"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u2019_.toString());
      }

      if (!this.spr_u2031_.isEmpty()) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0016\u0005~"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u2031_.toString());
      }

      if (!this.spr_u2022_.isEmpty()) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("T;'"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u252B__u2030_/* $VF was: spr┫‰ */(this.spr_u2022_));
      }

      if (!this.spr_u2018_.isEmpty()) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00030$!>\n-))~"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u2156__u2328_/* $VF was: spr⅖⌨ */(this.spr_u2018_));
      }

      return stringbuilder.toString();
   }
   private final void spr_u2557__u2327_(StringBuilder out, String value) { out.append(value).append(sprkoe.spr_u2508__u222D_()); }

   private int spr_u2533__u2030_(Collection arg0) {
      if (arg0 == null) {
         return 0;
      } else {
         int var2 = 0;
         Iterator var3 = arg0.iterator();

         while(var3.hasNext()) {
            Object var4;
            if ((var4 = var3.next()) instanceof byte[]) {
               var2 += sproze.spr_u06E9__u2021_((byte[])var4);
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

   private String spr_u232D__u2327_(sprigm arg0) {
      return sprupm.spr_u2531__u201C_(arg0.spr_u232D__uFEFF__u2014_()).spr_u2327_();
   }

   private /* synthetic */ String spr_u252B__u2030_(Set arg0) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        Iterator iterator = arg0.iterator();
        Iterator iterator2 = iterator;
        while (iterator2.hasNext()) {
            if (stringBuilder.length() > 1) {
                stringBuilder.append(",");
            }
            stringBuilder.append(this.spr_u2026__u2031_((byte[])iterator.next()));
            iterator2 = iterator;
        }
        StringBuilder stringBuilder2 = stringBuilder;
        stringBuilder2.append("]");
        return stringBuilder2.toString();
    }

   private java.lang.String spr_u2156__u2328_(java.util.Set arg0) {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.StringBuilder recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = "[";
      java.lang.StringBuilder recoveredValue4 = ((java.lang.StringBuilder)(recoveredValue1)).append((java.lang.String)(recoveredValue3));
      java.util.Iterator recoveredValue5 = ((java.util.Set)(arg0)).iterator();
      java.util.Iterator recoveredValue6 = recoveredValue5;
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            java.lang.String recoveredValue9 = "]";
            java.lang.StringBuilder recoveredValue10 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue9));
            java.lang.String recoveredValue11 = ((java.lang.StringBuilder)(recoveredValue2)).toString();
            return (java.lang.String)(recoveredValue11);
         } else {
            int recoveredValue12 = ((java.lang.StringBuilder)(recoveredValue2)).length();
            if (recoveredValue12 <= 1) {
               java.lang.Object recoveredValue13 = ((java.util.Iterator)(recoveredValue6)).next();
               com.spire.presentation.packages.sprgim recoveredValue14 = com.spire.presentation.packages.sprgim.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
               com.spire.presentation.packages.sprgim recoveredValue15 = recoveredValue14;
               com.spire.presentation.packages.sprlem recoveredValue16 = ((com.spire.presentation.packages.sprgim)(recoveredValue15)).spr_u222F__u2501_();
               java.lang.String recoveredValue17 = ((com.spire.presentation.packages.sprlem)(recoveredValue16)).spr_u2539__u2018_();
               java.lang.StringBuilder recoveredValue18 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue17));
               java.lang.String recoveredValue19 = ":";
               java.lang.StringBuilder recoveredValue20 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue19));
               tryExitrecoveredValue21: {
         try {
                  com.spire.presentation.packages.sprco recoveredValue22 = ((com.spire.presentation.packages.sprgim)(recoveredValue15)).spr_u2540_();
                  com.spire.presentation.packages.sprxgf recoveredValue23 = ((com.spire.presentation.packages.sprco)(recoveredValue22)).spr_u201C_();
                  byte[] recoveredValue24 = ((com.spire.presentation.packages.sprxgf)(recoveredValue23)).spr_u2018_();
                  java.lang.String recoveredValue25 = com.spire.presentation.packages.sprfqe.spr_u252A__u201D_((byte[])(recoveredValue24));
                  java.lang.StringBuilder recoveredValue26 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue25));
                  
                  break tryExitrecoveredValue21;
               } catch (java.io.IOException recoveredValue28) {
                  java.lang.String recoveredValue29 = ((java.io.IOException)(recoveredValue28)).toString();
                  java.lang.StringBuilder recoveredValue30 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue29));
                  continue looprecoveredValue7;
               }
               }
               continue looprecoveredValue7;
            } else {
               java.lang.String recoveredValue31 = ",";
               java.lang.StringBuilder recoveredValue32 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue31));
               java.lang.Object recoveredValue33 = ((java.util.Iterator)(recoveredValue6)).next();
               com.spire.presentation.packages.sprgim recoveredValue34 = com.spire.presentation.packages.sprgim.spr_u2531__u201C_((java.lang.Object)(recoveredValue33));
               com.spire.presentation.packages.sprgim recoveredValue35 = recoveredValue34;
               com.spire.presentation.packages.sprlem recoveredValue36 = ((com.spire.presentation.packages.sprgim)(recoveredValue35)).spr_u222F__u2501_();
               java.lang.String recoveredValue37 = ((com.spire.presentation.packages.sprlem)(recoveredValue36)).spr_u2539__u2018_();
               java.lang.StringBuilder recoveredValue38 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue37));
               java.lang.String recoveredValue39 = ":";
               java.lang.StringBuilder recoveredValue40 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue39));
               tryExitrecoveredValue41: {
         try {
                  com.spire.presentation.packages.sprco recoveredValue42 = ((com.spire.presentation.packages.sprgim)(recoveredValue35)).spr_u2540_();
                  com.spire.presentation.packages.sprxgf recoveredValue43 = ((com.spire.presentation.packages.sprco)(recoveredValue42)).spr_u201C_();
                  byte[] recoveredValue44 = ((com.spire.presentation.packages.sprxgf)(recoveredValue43)).spr_u2018_();
                  java.lang.String recoveredValue45 = com.spire.presentation.packages.sprfqe.spr_u252A__u201D_((byte[])(recoveredValue44));
                  java.lang.StringBuilder recoveredValue46 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue45));
                  
                  break tryExitrecoveredValue41;
               } catch (java.io.IOException recoveredValue48) {
                  java.lang.String recoveredValue49 = ((java.io.IOException)(recoveredValue48)).toString();
                  java.lang.StringBuilder recoveredValue50 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue49));
                  continue looprecoveredValue7;
               }
               }
               continue looprecoveredValue7;
            }
         }
      }
   }
   private boolean spr_u21A0__u2031_/* $VF was: spr↠‱ */(String arg0, String arg1) {
      String var3 = arg0.substring(arg0.indexOf(64) + 1);
      if (arg1.indexOf(64) != -1) {
         if (arg0.equalsIgnoreCase(arg1)) {
            return true;
         }

         if (var3.equalsIgnoreCase(arg1.substring(1))) {
            return true;
         }
      } else if (arg1.charAt(0) != '.') {
         if (var3.equalsIgnoreCase(arg1)) {
            return true;
         }
      } else if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(var3, arg1)) {
         return true;
      }

      return false;
   }


   private Set spr_u232E__u2327_/* $VF was: spr⌮⌧ */(Set arg0, sprgim arg1) {
      HashSet var3 = arg0 != null ? new HashSet(arg0) : new HashSet();
      var3.add(arg1);
      return var3;
   }


   private Set spr_u2444__u2030_/* $VF was: spr⑄‰ */(Set arg0, Set arg1) {
      HashSet var3 = new HashSet();
      Iterator var4 = arg1.iterator();

      while (var4.hasNext()) {
         byte[] var5 = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(((sprsem)var4.next()).spr_u00A9__u21AE_/* $VF was: spr©↮ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
            .spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
         if (arg0 != null) {
            Iterator var6;
            Iterator var10000 = var6 = arg0.iterator();

            while (var10000.hasNext()) {
               byte[] var7 = (byte[])var6.next();
               var10000 = var6;
               var3.addAll(this.spr_u2155__u2030_/* $VF was: spr⅕‰ */(var7, var5));
            }
         } else if (var5 != null) {
            var3.add(var5);
         }
      }

      return var3;
   }


   private void spr_u2511__u2501_/* $VF was: spr┑━ */(sprgim arg0, sprgim arg1, Set arg2) {
      if (arg0.equals(arg1)) {
         arg2.add(arg0);
      }
   }


   private boolean spr_u2533__u2019_/* $VF was: spr┳’ */(Object arg0, Object arg1) {
      if (arg0 == arg1) {
         return true;
      } else if (arg0 == null || arg1 == null) {
         return false;
      } else {
         return arg0 instanceof byte[] && arg1 instanceof byte[] ? sproze.spr_u2520__u201D_/* $VF was: spr┠” */((byte[])arg0, (byte[])arg1) : arg0.equals(arg1);
      }
   }


   private Set spr_u251D__u2030_/* $VF was: spr┝‰ */(Set arg0, String arg1) {
      if (arg0.isEmpty()) {
         if (arg1 == null) {
            return arg0;
         }

         arg0.add(arg1);
         return arg0;
      } else {
         HashSet var3 = new HashSet();
         Iterator var4;
         Iterator var10000 = var4 = arg0.iterator();

         while (var10000.hasNext()) {
            String var5 = (String)var4.next();
            var10000 = var4;
            this.spr_u2505__u2031_/* $VF was: spr┅‱ */(var5, arg1, var3);
         }

         return var3;
      }
   }


   private void spr_u2551__u2327_/* $VF was: spr║⌧ */(Set arg0, sprgim arg1) throws sprlcm {
      if (!arg0.isEmpty()) {
         Iterator var3 = arg0.iterator();

         while (var3.hasNext()) {
            sprgim var4 = sprgim.spr_u2531__u201C_/* $VF was: spr┱“ */(var3.next());
            if (this.spr_u215F__u2328_/* $VF was: spr⅟⌨ */(arg1, var4)) {
               throw new sprlcm(
                  sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "$i\u0003x\u0019S\np\u000e=\u0002nK{\u0019r\u0006=\nsKx\u0013~\u0007h\u000fx\u000f=\u0018h\ti\u0019x\u000e3"
                  )
               );
            }
         }
      }
   }


   private static String spr_u2513__u2030_/* $VF was: spr┓‰ */(String arg0) {
      String var1;
      if ((var1 = arg0.substring(arg0.indexOf(58) + 1)).indexOf(sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("D2")) != -1) {
         var1 = var1.substring(var1.indexOf(sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("ck")) + 2);
      }

      if (var1.lastIndexOf(58) != -1) {
         var1 = var1.substring(0, var1.lastIndexOf(58));
      }

      String var10000 = var1.substring(var1.indexOf(58) + 1);
      if ((var1 = var10000.substring(var10000.indexOf(64) + 1)).indexOf(47) != -1) {
         var1 = var1.substring(0, var1.indexOf(47));
      }

      return var1;
   }


   private Set spr_u215D__u2327_/* $VF was: spr⅝⌧ */(Set arg0, Set arg1) {
      HashSet var3 = new HashSet();
      Iterator var4 = arg1.iterator();

      while (var4.hasNext()) {
         sprgim var5 = sprgim.spr_u2531__u201C_/* $VF was: spr┱“ */(((sprsem)var4.next()).spr_u00A9__u21AE_/* $VF was: spr©↮ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
         if (arg0 != null) {
            Iterator var6;
            Iterator var10000 = var6 = arg0.iterator();

            while (var10000.hasNext()) {
               var10000 = var6;
               sprgim var7 = sprgim.spr_u2531__u201C_/* $VF was: spr┱“ */(var6.next());
               this.spr_u2511__u2501_/* $VF was: spr┑━ */(var5, var7, var3);
            }
         } else if (var5 != null) {
            var3.add(var5);
         }
      }

      return var3;
   }


   private static int spr_u2327__u2030_/* $VF was: spr⌧‰ */(byte[] arg0, byte[] arg1) {
      if (sproze.spr_u2520__u201D_/* $VF was: spr┠” */(arg0, arg1)) {
         return 0;
      } else {
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(spr_u2557__u2030_/* $VF was: spr╗‰ */(arg0, arg1), arg0) ? 1 : -1;
      }
   }


   private void spr_u2582__u2030_/* $VF was: spr▂‰ */(String arg0, String arg1, Set arg2) {
      if (arg0.indexOf(64) != -1) {
         String var4 = arg0.substring(arg0.indexOf(64) + 1);
         if (arg1.indexOf(64) != -1) {
            if (arg0.equalsIgnoreCase(arg1)) {
               arg2.add(arg0);
               return;
            }
         } else if (arg1.startsWith(".")) {
            if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(var4, arg1)) {
               arg2.add(arg0);
               return;
            }
         } else if (var4.equalsIgnoreCase(arg1)) {
            arg2.add(arg0);
            return;
         }
      } else if (arg0.startsWith(".")) {
         if (arg1.indexOf(64) != -1) {
            String var5 = arg1.substring(arg0.indexOf(64) + 1);
            if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(var5, arg0)) {
               arg2.add(arg1);
               return;
            }
         } else if (arg1.startsWith(".")) {
            if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg0, arg1) || arg0.equalsIgnoreCase(arg1)) {
               arg2.add(arg0);
               return;
            }

            if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg1, arg0)) {
               arg2.add(arg1);
               return;
            }
         } else if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg1, arg0)) {
            arg2.add(arg1);
            return;
         }
      } else if (arg1.indexOf(64) != -1) {
         if (arg1.substring(arg1.indexOf(64) + 1).equalsIgnoreCase(arg0)) {
            arg2.add(arg1);
            return;
         }
      } else if (arg1.startsWith(".")) {
         if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg0, arg1)) {
            arg2.add(arg0);
            return;
         }
      } else if (arg0.equalsIgnoreCase(arg1)) {
         arg2.add(arg0);
      }
   }


   private Set spr_u201C__u2031_/* $VF was: spr“‱ */(Set arg0, Set arg1) {
      HashSet var3 = new HashSet();
      Iterator var4 = arg1.iterator();

      while (var4.hasNext()) {
         String var5 = this.spr_u232D__u2327_/* $VF was: spr⌭⌧ */(((sprsem)var4.next()).spr_u00A9__u21AE_/* $VF was: spr©↮ */());
         if (arg0 != null) {
            Iterator var6;
            Iterator var10000 = var6 = arg0.iterator();

            while (var10000.hasNext()) {
               String var7 = (String)var6.next();
               var10000 = var6;
               this.spr_u244A__u2031_/* $VF was: spr⑊‱ */(var5, var7, var3);
            }
         } else if (var5 != null) {
            var3.add(var5);
         }
      }

      return var3;
   }


   private void spr_u244A__u2031_/* $VF was: spr⑊‱ */(String arg0, String arg1, Set arg2) {
      if (arg0.indexOf(64) != -1) {
         String var4 = arg0.substring(arg0.indexOf(64) + 1);
         if (arg1.indexOf(64) != -1) {
            if (arg0.equalsIgnoreCase(arg1)) {
               arg2.add(arg0);
               return;
            }
         } else if (arg1.startsWith(".")) {
            if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(var4, arg1)) {
               arg2.add(arg0);
               return;
            }
         } else if (var4.equalsIgnoreCase(arg1)) {
            arg2.add(arg0);
            return;
         }
      } else if (arg0.startsWith(".")) {
         if (arg1.indexOf(64) != -1) {
            String var5 = arg1.substring(arg0.indexOf(64) + 1);
            if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(var5, arg0)) {
               arg2.add(arg1);
               return;
            }
         } else if (arg1.startsWith(".")) {
            if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg0, arg1) || arg0.equalsIgnoreCase(arg1)) {
               arg2.add(arg0);
               return;
            }

            if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg1, arg0)) {
               arg2.add(arg1);
               return;
            }
         } else if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg1, arg0)) {
            arg2.add(arg1);
            return;
         }
      } else if (arg1.indexOf(64) != -1) {
         if (arg1.substring(arg1.indexOf(64) + 1).equalsIgnoreCase(arg0)) {
            arg2.add(arg1);
            return;
         }
      } else if (arg1.startsWith(".")) {
         if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg0, arg1)) {
            arg2.add(arg0);
            return;
         }
      } else if (arg0.equalsIgnoreCase(arg1)) {
         arg2.add(arg0);
      }
   }


   private void spr_u2159__u2327_/* $VF was: spr⅙⌧ */(Set arg0, sprgim arg1) throws sprlcm {
      if (arg0 != null) {
         Iterator var3 = arg0.iterator();

         while (var3.hasNext()) {
            sprgim var4 = sprgim.spr_u2531__u201C_/* $VF was: spr┱“ */(var3.next());
            if (this.spr_u215F__u2328_/* $VF was: spr⅟⌨ */(arg1, var4)) {
               return;
            }
         }

         throw new sprlcm(
            sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "8h\tw\u000e~\u001f=$i\u0003x\u0019S\np\u000e=\u0002nKs\u0004iK{\u0019r\u0006=\n=\u001bx\u0019p\u0002i\u001fx\u000f=\u0018h\ti\u0019x\u000e3"
            )
         );
      }
   }


   private Set spr_u232B__u2031_/* $VF was: spr⌫‱ */(byte[] arg0, byte[] arg1) {
      HashSet var3 = new HashSet();
      if (sproze.spr_u2520__u201D_/* $VF was: spr┠” */(arg0, arg1)) {
         var3.add(arg0);
         return var3;
      } else {
         var3.add(arg0);
         var3.add(arg1);
         return var3;
      }
   }


   private static byte[] spr_u251C__u2030_/* $VF was: spr├‰ */(byte[] arg0, byte[] arg1) {
      byte[] var10000 = new byte[arg0.length];
      byte var10002 = 1;
      byte[] var2 = var10000;

      int var3;
      for (int var4 = var3 = 0; var4 < arg0.length; var4 = var3) {
         var10002 = arg0[var3];
         int var10001 = var3;
         var10002 = (byte)(var10002 | arg1[var3]);
         var3++;
         var2[var10001] = var10002;
      }

      return var2;
   }


   private Set spr_u2155__u2030_/* $VF was: spr⅕‰ */(byte[] arg0, byte[] arg1) {
      if (arg0.length != arg1.length) {
         return Collections.EMPTY_SET;
      }

      byte[][] var10001 = this.spr_u2476__u2030_/* $VF was: spr⑶‰ */(arg0, arg1);
      byte[] var4 = var10001[0];
      byte[] var5 = var10001[1];
      byte[] var6 = var10001[2];
      byte[] var7 = var10001[3];
      byte[][] var8;
      byte[] var10 = spr_u232C__u2031_/* $VF was: spr⌬‱ */((var8 = this.spr_u201C__u2030_/* $VF was: spr“‰ */(var4, var5, var6, var7))[1], var8[3]);
      if (spr_u2327__u2030_/* $VF was: spr⌧‰ */(spr_u2557__u2030_/* $VF was: spr╗‰ */(var8[0], var8[2]), var10) == 1) {
         return Collections.EMPTY_SET;
      }

      byte[] var11 = spr_u251C__u2030_/* $VF was: spr├‰ */(var8[0], var8[2]);
      byte[] var12 = spr_u251C__u2030_/* $VF was: spr├‰ */(var5, var7);
      return Collections.singleton(this.spr_u2021__u2031_/* $VF was: spr‡‱ */(var11, var12));
   }


   private boolean spr_u222C__u2031_/* $VF was: spr∬‱ */(String arg0, String arg1) {
      String var3 = arg1;
      if (arg1.startsWith(".")) {
         var3 = var3.substring(1);
      }

      String[] var4 = sprkoe.spr_u224C__u201D_/* $VF was: spr≌” */(var3, '.');
      String[] var5;
      if ((var5 = sprkoe.spr_u224C__u201D_/* $VF was: spr≌” */(arg0, '.')).length <= var4.length) {
         return false;
      }

      int var6 = var5.length - var4.length;

      int var7;
      for (int var10000 = var7 = -1; var10000 < var4.length; var10000 = ++var7) {
         if (var7 == -1) {
            if (var5[var7 + var6].equals("")) {
               return false;
            }
         } else if (!var4[var7].equalsIgnoreCase(var5[var7 + var6])) {
            return false;
         }
      }

      return true;
   }


   private boolean spr_u215F__u2328_/* $VF was: spr⅟⌨ */(sprgim arg0, sprgim arg1) {
      return arg1.equals(arg0);
   }


   private byte[][] spr_u2476__u2030_/* $VF was: spr⑶‰ */(byte[] arg0, byte[] arg1) {
      int var3;
      byte[] var10000 = new byte[var3 = arg0.length / 2];
      boolean var10002 = true;
      byte[] var4 = var10000;
      var10000 = new byte[var3];
      var10002 = true;
      byte[] var5 = var10000;
      System.arraycopy(arg0, 0, var4, 0, var3);
      System.arraycopy(arg0, var3, var5, 0, var3);
      var10000 = new byte[var3];
      var10002 = true;
      byte[] var6 = var10000;
      var10000 = new byte[var3];
      var10002 = true;
      byte[] var7 = var10000;
      System.arraycopy(arg1, 0, var6, 0, var3);
      System.arraycopy(arg1, var3, var7, 0, var3);
      byte[][] var11 = new byte[4][];
      var10002 = true;
      var11[0] = var4;
      var11[1] = var5;
      var11[2] = var6;
      var11[3] = var7;
      return var11;
   }


   private boolean spr_u2326__u2031_/* $VF was: spr⌦‱ */(String arg0, String arg1) {
      String var3 = spr_u2513__u2030_/* $VF was: spr┓‰ */(arg0);
      if (!arg1.startsWith(".")) {
         if (var3.equalsIgnoreCase(arg1)) {
            return true;
         }
      } else if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(var3, arg1)) {
         return true;
      }

      return false;
   }


   private Set spr_u215C__u2030_/* $VF was: spr⅜‰ */(Set arg0, String arg1) {
      if (arg0.isEmpty()) {
         if (arg1 == null) {
            return arg0;
         }

         arg0.add(arg1);
         return arg0;
      } else {
         HashSet var3 = new HashSet();
         Iterator var4;
         Iterator var10000 = var4 = arg0.iterator();

         while (var10000.hasNext()) {
            String var5 = (String)var4.next();
            var10000 = var4;
            this.spr_u232D__u2030_/* $VF was: spr⌭‰ */(var5, arg1, var3);
         }

         return var3;
      }
   }


   private void spr_u2505__u2031_/* $VF was: spr┅‱ */(String arg0, String arg1, Set arg2) {
      if (arg0.indexOf(64) != -1) {
         String var5 = arg0.substring(arg0.indexOf(64) + 1);
         if (arg1.indexOf(64) != -1) {
            if (arg0.equalsIgnoreCase(arg1)) {
               arg2.add(arg0);
            } else {
               arg2.add(arg0);
               arg2.add(arg1);
            }
         } else if (arg1.startsWith(".")) {
            if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(var5, arg1)) {
               arg2.add(arg1);
            } else {
               arg2.add(arg0);
               arg2.add(arg1);
            }
         } else if (var5.equalsIgnoreCase(arg1)) {
            arg2.add(arg1);
         } else {
            arg2.add(arg0);
            arg2.add(arg1);
         }
      } else if (arg0.startsWith(".")) {
         if (arg1.indexOf(64) != -1) {
            String var4 = arg1.substring(arg0.indexOf(64) + 1);
            if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(var4, arg0)) {
               arg2.add(arg0);
            } else {
               arg2.add(arg0);
               arg2.add(arg1);
            }
         } else if (arg1.startsWith(".")) {
            if (!this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg0, arg1) && !arg0.equalsIgnoreCase(arg1)) {
               if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg1, arg0)) {
                  arg2.add(arg0);
               } else {
                  arg2.add(arg0);
                  arg2.add(arg1);
               }
            } else {
               arg2.add(arg1);
            }
         } else if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg1, arg0)) {
            arg2.add(arg0);
         } else {
            arg2.add(arg0);
            arg2.add(arg1);
         }
      } else if (arg1.indexOf(64) != -1) {
         if (arg1.substring(arg0.indexOf(64) + 1).equalsIgnoreCase(arg0)) {
            arg2.add(arg0);
         } else {
            arg2.add(arg0);
            arg2.add(arg1);
         }
      } else if (arg1.startsWith(".")) {
         if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg0, arg1)) {
            arg2.add(arg1);
         } else {
            arg2.add(arg0);
            arg2.add(arg1);
         }
      } else if (arg0.equalsIgnoreCase(arg1)) {
         arg2.add(arg0);
      } else {
         arg2.add(arg0);
         arg2.add(arg1);
      }
   }


   private String spr_u2026__u2031_/* $VF was: spr…‱ */(byte[] arg0) {
      StringBuilder var2 = new StringBuilder();

      int var3;
      for (int var10000 = var3 = 0; var10000 < arg0.length / 2; var10000 = var3) {
         if (var2.length() > 0) {
            var2.append(".");
         }

         byte var10001 = arg0[var3];
         var3++;
         var2.append(Integer.toString(var10001 & 255));
      }

      var2.append("/");
      boolean var5 = true;

      int var4;
      for (int var6 = var4 = arg0.length / 2; var6 < arg0.length; var6 = var4) {
         StringBuilder var7;
         if (var5) {
            var5 = false;
            var7 = var2;
         } else {
            var7 = var2;
            var2.append(".");
         }

         byte var8 = arg0[var4];
         var4++;
         var7.append(Integer.toString(var8 & 255));
      }

      return var2.toString();
   }


   private Set spr_u2449__u2031_/* $VF was: spr⑉‱ */(Set arg0, Set arg1) {
      HashSet var3 = new HashSet();
      Iterator var4 = arg1.iterator();

      while (var4.hasNext()) {
         String var5 = this.spr_u232D__u2327_/* $VF was: spr⌭⌧ */(((sprsem)var4.next()).spr_u00A9__u21AE_/* $VF was: spr©↮ */());
         if (arg0 != null) {
            Iterator var6;
            Iterator var10000 = var6 = arg0.iterator();

            while (var10000.hasNext()) {
               String var7 = (String)var6.next();
               var10000 = var6;
               this.spr_u2582__u2030_/* $VF was: spr▂‰ */(var7, var5, var3);
            }
         } else if (var5 != null) {
            var3.add(var5);
         }
      }

      return var3;
   }


   private Set spr_u2538__u2327_/* $VF was: spr┸⌧ */(Set arg0, sprszm arg1) {
      if (arg0.isEmpty()) {
         if (arg1 == null) {
            return arg0;
         }

         arg0.add(arg1);
         return arg0;
      } else {
         HashSet var3 = new HashSet();
         Iterator var4 = arg0.iterator();

         while (var4.hasNext()) {
            sprszm var5 = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(var4.next());
            if (spr_u250F__u2327_/* $VF was: spr┏⌧ */(arg1, var5)) {
               var3.add(var5);
            } else if (spr_u250F__u2327_/* $VF was: spr┏⌧ */(var5, arg1)) {
               var3.add(arg1);
            } else {
               var3.add(var5);
               var3.add(arg1);
            }
         }

         return var3;
      }
   }


   private Set spr_u252C__u2030_/* $VF was: spr┬‰ */(Set arg0, byte[] arg1) {
      if (arg0.isEmpty()) {
         if (arg1 == null) {
            return arg0;
         }

         arg0.add(arg1);
         return arg0;
      } else {
         HashSet var3 = new HashSet();
         Iterator var4;
         Iterator var10000 = var4 = arg0.iterator();

         while (var10000.hasNext()) {
            byte[] var5 = (byte[])var4.next();
            var10000 = var4;
            var3.addAll(this.spr_u232B__u2031_/* $VF was: spr⌫‱ */(var5, arg1));
         }

         return var3;
      }
   }


   private static byte[] spr_u2557__u2030_/* $VF was: spr╗‰ */(byte[] arg0, byte[] arg1) {
      int var2;
      for (int var10000 = var2 = 0; var10000 < arg0.length; var10000 = ++var2) {
         if ((arg0[var2] & '\uffff') > (arg1[var2] & '\uffff')) {
            return arg0;
         }
      }

      return arg1;
   }


   private void spr_u232D__u2030_/* $VF was: spr⌭‰ */(String arg0, String arg1, Set arg2) {
      if (arg0.indexOf(64) != -1) {
         String var5 = arg0.substring(arg0.indexOf(64) + 1);
         if (arg1.indexOf(64) != -1) {
            if (arg0.equalsIgnoreCase(arg1)) {
               arg2.add(arg0);
            } else {
               arg2.add(arg0);
               arg2.add(arg1);
            }
         } else if (arg1.startsWith(".")) {
            if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(var5, arg1)) {
               arg2.add(arg1);
            } else {
               arg2.add(arg0);
               arg2.add(arg1);
            }
         } else if (var5.equalsIgnoreCase(arg1)) {
            arg2.add(arg1);
         } else {
            arg2.add(arg0);
            arg2.add(arg1);
         }
      } else if (arg0.startsWith(".")) {
         if (arg1.indexOf(64) != -1) {
            String var4 = arg1.substring(arg0.indexOf(64) + 1);
            if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(var4, arg0)) {
               arg2.add(arg0);
            } else {
               arg2.add(arg0);
               arg2.add(arg1);
            }
         } else if (arg1.startsWith(".")) {
            if (!this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg0, arg1) && !arg0.equalsIgnoreCase(arg1)) {
               if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg1, arg0)) {
                  arg2.add(arg0);
               } else {
                  arg2.add(arg0);
                  arg2.add(arg1);
               }
            } else {
               arg2.add(arg1);
            }
         } else if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg1, arg0)) {
            arg2.add(arg0);
         } else {
            arg2.add(arg0);
            arg2.add(arg1);
         }
      } else if (arg1.indexOf(64) != -1) {
         if (arg1.substring(arg0.indexOf(64) + 1).equalsIgnoreCase(arg0)) {
            arg2.add(arg0);
         } else {
            arg2.add(arg0);
            arg2.add(arg1);
         }
      } else if (arg1.startsWith(".")) {
         if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg0, arg1)) {
            arg2.add(arg1);
         } else {
            arg2.add(arg0);
            arg2.add(arg1);
         }
      } else if (arg0.equalsIgnoreCase(arg1)) {
         arg2.add(arg0);
      } else {
         arg2.add(arg0);
         arg2.add(arg1);
      }
   }


   private byte[] spr_u2021__u2031_/* $VF was: spr‡‱ */(byte[] arg0, byte[] arg1) {
      int var3;
      byte[] var10000 = new byte[(var3 = arg0.length) * 2];
      boolean var10002 = true;
      byte[] var4 = var10000;
      System.arraycopy(arg0, 0, var4, 0, var3);
      System.arraycopy(arg1, 0, var4, var3, var3);
      return var4;
   }


   private static byte[] spr_u232C__u2031_/* $VF was: spr⌬‱ */(byte[] arg0, byte[] arg1) {
      int var2;
      for (int var10000 = var2 = 0; var10000 < arg0.length; var10000 = ++var2) {
         if ((arg0[var2] & '\uffff') < (arg1[var2] & '\uffff')) {
            return arg0;
         }
      }

      return arg1;
   }


   // Restored 16 omitted private methods from the matching CFR candidate.
   
       private /* synthetic */ void spr_u250E__u2327_(Set arg0, sprszm arg1) throws sprlcm {
           if (arg0 == null) {
               return;
           }
           if (arg0.isEmpty() && arg1.spr_u2339_() == 0) {
               return;
           }
           for (Object rawElement0 : arg0) {
              sprszm sprszm2 = (sprszm)rawElement0;
               if (!sprbbm.spr_u250F__u2327_(arg1, sprszm2)) continue;
               return;
           }
           throw new sprlcm(sprsjfa.spr_u2156__u201C_((String)"\u001f1..)'8d(-?0%*+1%7$!(d\"%!!l-?d\"+8d*6#)l%l4)6!-80) l79&86)!"));
       }

   
       private /* synthetic */ void spr_u25D0__u2030_(Set arg0, byte[] arg1) throws sprlcm {
           if (arg0 == null) {
               return;
           }
           for (Object rawElement2 : arg0) {
              byte[] byArray = (byte[])rawElement2;
               if (!this.spr_u2541__u2030_(arg1, byArray)) continue;
               return;
           }
           if (arg1.length == 0 && arg0.size() == 0) {
               return;
           }
           throw new sprlcm(sprsjfa.spr_u2156__u201C_((String)"\r\u001cd%7l*#0l\">+!d-d<!>)%08!(d?1.0>!)j"));
       }

   
       private /* synthetic */ void spr_u203C__u2031_(Set arg0, String arg1) throws sprlcm {
           if (arg0.isEmpty()) {
               return;
           }
           for (Object rawElement4 : arg0) {
              String string = (String)rawElement4;
               if (!this.spr_u21A0__u2031_(arg1, string)) continue;
               throw new sprlcm(sprrwja.spr_u2156__u201C_((String)".p\nt\u0007=\ny\u000fo\u000en\u0018=\u0002nK{\u0019r\u0006=\nsKx\u0013~\u0007h\u000fx\u000f=\u0018h\ti\u0019x\u000e3"));
           }
       }

   
       private /* synthetic */ Set spr_u2154__u2030_(Set arg0, Set arg1) {
           HashSet<sprszm> hashSet = new HashSet<sprszm>();
           Iterator iterator = arg1.iterator();
           while (iterator.hasNext()) {
               sprszm sprszm2 = sprszm.spr_u2531__u201C_((Object)((sprsem)iterator.next()).spr_u00A9__u21AE_().spr_u232D__uFEFF__u2014_().spr_u201C_());
               if (arg0 == null) {
                   if (sprszm2 == null) continue;
                   hashSet.add(sprszm2);
                   continue;
               }
               for (Object rawElement11 : arg0) {
                  sprszm sprszm3 = (sprszm)rawElement11;
                   if (sprbbm.spr_u250F__u2327_(sprszm2, sprszm3)) {
                       hashSet.add(sprszm2);
                       continue;
                   }
                   if (!sprbbm.spr_u250F__u2327_(sprszm3, sprszm2)) continue;
                   hashSet.add(sprszm3);
               }
           }
           return hashSet;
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
           return sproze.spr_u2520__u201D_((byte[])byArray2, (byte[])byArray3);
       }

   
       private /* synthetic */ void spr_u2030__u2030_(Set arg0, String arg1) throws sprlcm {
           if (arg0 == null) {
               return;
           }
           for (Object rawElement5 : arg0) {
              String string = (String)rawElement5;
               if (!this.spr_u21A0__u2031_(arg1, string)) continue;
               return;
           }
           if (arg1.length() == 0 && arg0.size() == 0) {
               return;
           }
           throw new sprlcm(sprrwja.spr_u2156__u201C_((String)"8h\tw\u000e~\u001f=\u000ep\nt\u0007=\ny\u000fo\u000en\u0018=\u0002nKs\u0004iK{\u0019r\u0006=\n=\u001bx\u0019p\u0002i\u001fx\u000f=\u0018h\ti\u0019x\u000e3"));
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

   
       private /* synthetic */ void spr_u2583__u2030_(Set arg0, String arg1) throws sprlcm {
           if (arg0 == null) {
               return;
           }
           for (Object rawElement6 : arg0) {
              String string = (String)rawElement6;
               if (!this.spr_u2326__u2031_(arg1, string)) continue;
               return;
           }
           if (arg1.length() == 0 && arg0.size() == 0) {
               return;
           }
           throw new sprlcm(sprsjfa.spr_u2156__u201C_((String)"\u0019\u0016\u0005d%7l*#0l\">+!d-d<!>)%08!(d?1.0>!)j"));
       }

   
       private /* synthetic */ void spr_u2019__u2326_(Set arg0, sprszm arg1) throws sprlcm {
           if (arg0.isEmpty()) {
               return;
           }
           for (Object rawElement1 : arg0) {
              sprszm sprszm2 = (sprszm)rawElement1;
               if (!sprbbm.spr_u250F__u2327_(arg1, sprszm2)) continue;
               throw new sprlcm(sprrwja.spr_u2156__u201C_((String)"8h\tw\u000e~\u001f=\u000ft\u0018i\u0002s\fh\u0002n\u0003x\u000f=\u0005|\u0006xKt\u0018=\ro\u0004pK|\u0005=\u000ee\bq\u001ey\u000eyKn\u001e\u007f\u001fo\u000ex"));
           }
       }

   
       private static /* synthetic */ boolean spr_u250F__u2327_(sprszm arg0, sprszm arg1) {
           sprszm sprszm2;
           sprxjm sprxjm2;
           int n;
           int n2;
           block10: {
               if (arg1.spr_u2339_() < 1) {
                   return false;
               }
               if (arg1.spr_u2339_() > arg0.spr_u2339_()) {
                   return false;
               }
               n2 = 0;
               sprxjm sprxjm3 = sprxjm.spr_u2531__u201C_((Object)arg1.spr_u2026__u222B_(0));
               int n3 = n = 0;
               while (n3 < arg0.spr_u2339_()) {
                   n2 = n;
                   sprxjm2 = sprxjm.spr_u2531__u201C_((Object)arg0.spr_u2026__u222B_(n));
                   if (sprtdm.spr_u3181__u2500_((sprxjm)sprxjm3, (sprxjm)sprxjm2)) {
                       sprszm2 = arg1;
                       break block10;
                   }
                   n3 = ++n;
               }
               sprszm2 = arg1;
           }
           if (sprszm2.spr_u2339_() > arg0.spr_u2339_() - n2) {
               return false;
           }
           int n4 = n = 0;
           while (n4 < arg1.spr_u2339_()) {
               sprxjm2 = sprxjm.spr_u2531__u201C_((Object)arg1.spr_u2026__u222B_(n));
               sprxjm sprxjm4 = sprxjm.spr_u2531__u201C_((Object)arg0.spr_u2026__u222B_(n2 + n));
               if (sprxjm2.spr_u2339_() == sprxjm4.spr_u2339_()) {
                   if (!sprxjm2.spr_u2530__u21C7_().spr_u2583_().spr_u2327__u222E_((sprxgf)sprxjm4.spr_u2530__u21C7_().spr_u2583_())) {
                       return false;
                   }
                   if (sprxjm2.spr_u2339_() == 1 && sprxjm2.spr_u2530__u21C7_().spr_u2583_().spr_u2327__u222E_((sprxgf)sprkdm.spr_u2022_) ? !sprxjm4.spr_u2530__u21C7_().spr_u2540_().toString().startsWith(sprxjm2.spr_u2530__u21C7_().spr_u2540_().toString()) : !sprtdm.spr_u3181__u2500_((sprxjm)sprxjm2, (sprxjm)sprxjm4)) {
                       return false;
                   }
               } else {
                   return false;
               }
               n4 = ++n;
           }
           return true;
       }

   
       private /* synthetic */ Set spr_u2500__u2031_(Set arg0, String arg1) {
           if (arg0.isEmpty()) {
               if (arg1 == null) {
                   return arg0;
               }
               Set set = arg0;
               set.add(arg1);
               return set;
           }
           HashSet<String> hashSet = new HashSet<String>();
           for (Object rawElement7 : arg0) {
              String string = (String)rawElement7;
               if (this.spr_u222C__u2031_(string, arg1)) {
                   hashSet.add(arg1);
                   continue;
               }
               HashSet<String> hashSet2 = hashSet;
               if (this.spr_u222C__u2031_(arg1, string)) {
                   hashSet2.add(string);
                   continue;
               }
               hashSet2.add(string);
               hashSet.add(arg1);
           }
           return hashSet;
       }

   
       private /* synthetic */ void spr_u2592__u2030_(Set arg0, String arg1) throws sprlcm {
           if (arg0.isEmpty()) {
               return;
           }
           for (Object rawElement8 : arg0) {
              String string = (String)rawElement8;
               if (!this.spr_u222C__u2031_(arg1, string) && !arg1.equalsIgnoreCase(string)) continue;
               throw new sprlcm(sprsjfa.spr_u2156__u201C_((String)"\b\n\u001fd%7l\">+!d-*l!4' 1(!(d?1.0>!)j"));
           }
       }

   
       private /* synthetic */ Set spr_u2019__u2030_(Set arg0, Set arg1) {
           HashSet<String> hashSet = new HashSet<String>();
           Iterator iterator = arg1.iterator();
           while (iterator.hasNext()) {
               String string = this.spr_u232D__u2327_(((sprsem)iterator.next()).spr_u00A9__u21AE_());
               if (arg0 == null) {
                   if (string == null) continue;
                   hashSet.add(string);
                   continue;
               }
               for (Object rawElement12 : arg0) {
                  String string2 = (String)rawElement12;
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

   
       private /* synthetic */ void spr_u250E__u2031_(Set arg0, String arg1) throws sprlcm {
           if (arg0 == null) {
               return;
           }
           for (Object rawElement9 : arg0) {
              String string = (String)rawElement9;
               if (!this.spr_u222C__u2031_(arg1, string) && !arg1.equalsIgnoreCase(string)) continue;
               return;
           }
           if (arg1.length() == 0 && arg0.size() == 0) {
               return;
           }
           throw new sprlcm(sprrwja.spr_u2156__u201C_((String)"/S8=\u0002nKs\u0004iK{\u0019r\u0006=\n=\u001bx\u0019p\u0002i\u001fx\u000f=\u0018h\ti\u0019x\u000e3"));
       }

   
       private /* synthetic */ void spr_u2519__u2030_(Set arg0, byte[] arg1) throws sprlcm {
           if (arg0.isEmpty()) {
               return;
           }
           for (Object rawElement3 : arg0) {
              byte[] byArray = (byte[])rawElement3;
               if (!this.spr_u2541__u2030_(arg1, byArray)) continue;
               throw new sprlcm(sprsjfa.spr_u2156__u201C_((String)"\r\u001cd%7l\">+!d-*l!4' 1(!(d?1.0>!)j"));
           }
       }

   
       private /* synthetic */ void spr_u2518__u2031_(Set arg0, String arg1) throws sprlcm {
           if (arg0.isEmpty()) {
               return;
           }
           for (Object rawElement10 : arg0) {
              String string = (String)rawElement10;
               if (!this.spr_u2326__u2031_(arg1, string)) continue;
               throw new sprlcm(sprsjfa.spr_u2156__u201C_((String)"\u0019\u0016\u0005d%7l\">+!d-*l!4' 1(!(d?1.0>!)j"));
           }
       }
}
