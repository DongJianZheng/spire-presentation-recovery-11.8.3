package com.spire.presentation.packages;

import java.io.IOException;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.Map.Entry;
import java.util.Collection;
import java.util.Collections;

public class sprxmg implements sprxd {
   private Set spr_u2022_;
   private Set spr_u00AE_;
   private Set spr_u00A9_;
   private Set spr_u2019_ = new HashSet();
   private Set spr_u00B6_ = new HashSet();
   private Set spr_u201C_;
   private Set spr_u2018_;
   private Set spr_u2020_;
   private Set spr_u2026_;
   private Set spr_u203C_;
   private Set spr_u201D_;
   private Set spr_u2031_ = new HashSet();

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder();
      this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("csa{zbgsw,"));
      if (this.spr_u201D_ != null) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ffr"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u201D_.toString());
      }

      if (this.spr_u2022_ != null) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("WX@,"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u2022_.toString());
      }

      if (this.spr_u201C_ != null) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("m%I!Dr"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u201C_.toString());
      }

      if (this.spr_u203C_ != null) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("FDZ,"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u203C_.toString());
      }

      if (this.spr_u00A9_ != null) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001xr"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u252B__u2030_/* $VF was: spr┫‰ */(this.spr_u00A9_));
      }

      if (this.spr_u00AE_ != null) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\b{saXr{v,"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u2156__u2328_/* $VF was: spr⅖⌨ */(this.spr_u00AE_));
      }

      this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("-P+D=L-Lr"));
      if (!this.spr_u2019_.isEmpty()) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("R],"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u2019_.toString());
      }

      if (!this.spr_u00B6_.isEmpty()) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0006{r"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u00B6_.toString());
      }

      if (!this.spr_u2031_.isEmpty()) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("V{r\u007f\u007f,"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u2031_.toString());
      }

      if (!this.spr_u2020_.isEmpty()) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u001aar"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u2020_.toString());
      }

      if (!this.spr_u2026_.isEmpty()) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("_C,"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u252B__u2030_/* $VF was: spr┫‰ */(this.spr_u2026_));
      }

      if (!this.spr_u2018_.isEmpty()) {
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("g<@-Z\u0006I%Mr"));
         this.spr_u2557__u2327_/* $VF was: spr╗⌧ */(stringbuilder, this.spr_u2156__u2328_/* $VF was: spr⅖⌨ */(this.spr_u2018_));
      }

      return stringbuilder.toString();
   }

   @Override
   public void spr_u25A7__u2013_/* $VF was: spr▧– */(sprigm sprigm) throws sprlcm {
      switch (sprigm.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
         case 0:

            this.spr_u2159__u2327_/* $VF was: spr⅙⌧ */(this.spr_u00AE_, sprgim.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
            return;
         case 1:
            this.spr_u2030__u2030_/* $VF was: spr‰‰ */(this.spr_u201C_, this.spr_u232D__u2327_/* $VF was: spr⌭⌧ */(sprigm));
            return;
         case 2:
            this.spr_u250E__u2031_/* $VF was: spr┎‱ */(this.spr_u2022_, sprupm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u2327_/* $VF was: spr⌧ */());
            return;
         case 3:
         case 5:
         default:
            return;
         case 4:
            this.spr_u2242__u2326_/* $VF was: spr≂⌦ */(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
            return;
         case 6:
            this.spr_u2583__u2030_/* $VF was: spr▃‰ */(this.spr_u203C_, sprupm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u2327_/* $VF was: spr⌧ */());
            return;
         case 7:
            byte[] abyte = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
            this.spr_u25D0__u2030_/* $VF was: spr◐‰ */(this.spr_u00A9_, abyte);
      }
   }

   public void spr_u2550__u2327_/* $VF was: spr═⌧ */(sprnbm sprnbm) throws sprlcm {
      this.spr_u2019__u2326_/* $VF was: spr’⌦ */(this.spr_u2019_, sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprnbm));
   }

   @Override
   public int hashCode() {
      return this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u2019_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u00B6_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u2031_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u2026_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u2020_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u2018_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u201D_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u2022_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u201C_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u00A9_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u203C_)
         + this.spr_u2533__u2030_/* $VF was: spr┳‰ */(this.spr_u00AE_);
   }

   public sprxmg() {
      this.spr_u2020_ = new HashSet();
      this.spr_u2026_ = new HashSet();
      this.spr_u2018_ = new HashSet();
   }

   public void spr_u2242__u2326_/* $VF was: spr≂⌦ */(sprnbm sprnbm) throws sprlcm {
      this.spr_u250E__u2327_/* $VF was: spr┎⌧ */(this.spr_u201D_, sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprnbm.spr_u201C_/* $VF was: spr“ */()));
   }

   @Override
   public boolean equals(Object object) {
      sprxmg sprxmg;
      return !(object instanceof sprxmg)
         ? false
         : this.spr_u2580__u2030_/* $VF was: spr▀‰ */((sprxmg = (sprxmg)object).spr_u2019_, this.spr_u2019_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprxmg.spr_u00B6_, this.spr_u00B6_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprxmg.spr_u2031_, this.spr_u2031_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprxmg.spr_u2026_, this.spr_u2026_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprxmg.spr_u2020_, this.spr_u2020_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprxmg.spr_u2018_, this.spr_u2018_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprxmg.spr_u201D_, this.spr_u201D_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprxmg.spr_u2022_, this.spr_u2022_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprxmg.spr_u201C_, this.spr_u201C_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprxmg.spr_u00A9_, this.spr_u00A9_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprxmg.spr_u203C_, this.spr_u203C_)
            && this.spr_u2580__u2030_/* $VF was: spr▀‰ */(sprxmg.spr_u00AE_, this.spr_u00AE_);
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

               this.spr_u00AE_ = this.spr_u215D__u2327_/* $VF was: spr⅝⌧ */(this.spr_u00AE_, (Set)entry.getValue());
               break;
            case 1:
               this.spr_u201C_ = this.spr_u201C__u2031_/* $VF was: spr“‱ */(this.spr_u201C_, (Set)entry.getValue());
               break;
            case 2:
               this.spr_u2022_ = this.spr_u2019__u2030_/* $VF was: spr’‰ */(this.spr_u2022_, (Set)entry.getValue());
               break;
            case 3:
            case 5:
            default:
               throw new IllegalStateException(
                  new StringBuilder().insert(0, sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("C}}}ydx3brq3s}u|c}bvdvr)6")).append(j).toString()
               );
            case 4:
               this.spr_u201D_ = this.spr_u2154__u2030_/* $VF was: spr⅔‰ */(this.spr_u201D_, (Set)entry.getValue());
               break;
            case 6:
               this.spr_u203C_ = this.spr_u2449__u2031_/* $VF was: spr⑉‱ */(this.spr_u203C_, (Set)entry.getValue());
               break;
            case 7:
               this.spr_u00A9_ = this.spr_u2444__u2030_/* $VF was: spr⑄‰ */(this.spr_u00A9_, (Set)entry.getValue());
         }
      }
   }

   @Override
   public void spr_u232B__u00AC_/* $VF was: spr⌫¬ */(sprsem sprsem) {
      sprsem[] asprsem = new sprsem[1];
      boolean flag = true;
      asprsem[0] = sprsem;
      this.spr_u2583__u2013_/* $VF was: spr▃– */(asprsem);
   }

   @Override
   public void spr_u222B__u2013_/* $VF was: spr∫– */(int i) {
      switch (i) {
         case 0:

            this.spr_u00AE_ = new HashSet();
            return;
         case 1:
            this.spr_u201C_ = new HashSet();
            return;
         case 2:
            this.spr_u2022_ = new HashSet();
            return;
         case 3:
         case 5:
         default:
            throw new IllegalStateException(new StringBuilder().insert(0, sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("C}}}ydx3brq3s}u|c}bvdvr)6")).append(i).toString());
         case 4:
            this.spr_u201D_ = new HashSet();
            return;
         case 6:
            this.spr_u203C_ = new HashSet();
            return;
         case 7:
            this.spr_u00A9_ = new HashSet();
      }
   }

   @Override
   public void spr_u252E__u2013_/* $VF was: spr┮– */(sprsem sprsem) {
      sprigm sprigm;
      switch ((sprigm = sprsem.spr_u00A9__u21AE_/* $VF was: spr©↮ */()).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
         case 0:

            this.spr_u2018_ = this.spr_u232E__u2327_/* $VF was: spr⌮⌧ */(this.spr_u2018_, sprgim.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
            return;
         case 1:
            this.spr_u2031_ = this.spr_u251D__u2030_/* $VF was: spr┝‰ */(this.spr_u2031_, this.spr_u232D__u2327_/* $VF was: spr⌭⌧ */(sprigm));
            return;
         case 2:
            this.spr_u00B6_ = this.spr_u2500__u2031_/* $VF was: spr─‱ */(this.spr_u00B6_, this.spr_u232D__u2327_/* $VF was: spr⌭⌧ */(sprigm));
            return;
         case 3:
         case 5:
         default:
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dF#F'_&\b<I/\b-F+G=F<M:M,\u0012h"))
                  .append(sprigm.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */())
                  .toString()
            );
         case 4:
            this.spr_u2019_ = this.spr_u2538__u2327_/* $VF was: spr┸⌧ */(this.spr_u2019_, (sprszm)sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().spr_u201C_/* $VF was: spr“ */());
            return;
         case 6:
            this.spr_u2020_ = this.spr_u215C__u2030_/* $VF was: spr⅜‰ */(this.spr_u2020_, this.spr_u232D__u2327_/* $VF was: spr⌭⌧ */(sprigm));
            return;
         case 7:
            this.spr_u2026_ = this.spr_u252C__u2030_/* $VF was: spr┬‰ */(
               this.spr_u2026_, sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
            );
      }
   }

   @Override
   public void spr_u25A5__u2013_/* $VF was: spr▥– */(sprigm sprigm) throws sprlcm {
      switch (sprigm.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
         case 0:

            this.spr_u2551__u2327_/* $VF was: spr║⌧ */(this.spr_u2018_, sprgim.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
            return;
         case 1:
            this.spr_u203C__u2031_/* $VF was: spr‼‱ */(this.spr_u2031_, this.spr_u232D__u2327_/* $VF was: spr⌭⌧ */(sprigm));
            return;
         case 2:
            this.spr_u2592__u2030_/* $VF was: spr▒‰ */(this.spr_u00B6_, sprupm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u2327_/* $VF was: spr⌧ */());
            return;
         case 3:
         case 5:
         default:
            return;
         case 4:
            this.spr_u2550__u2327_/* $VF was: spr═⌧ */(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
            return;
         case 6:
            this.spr_u2518__u2031_/* $VF was: spr┘‱ */(this.spr_u2020_, sprupm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u2327_/* $VF was: spr⌧ */());
            return;
         case 7:
            byte[] abyte = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprigm.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
            this.spr_u2519__u2030_/* $VF was: spr┙‰ */(this.spr_u2026_, abyte);
      }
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

   private String spr_u252B__u2030_(Set arg0) {
      StringBuilder var2;
      (var2 = new StringBuilder()).append("[");
      Iterator var3 = arg0.iterator();

      for(Iterator var10000 = var3; var10000.hasNext(); var10000 = var3) {
         if (var2.length() > 1) {
            var2.append(",");
         }

         var2.append(this.spr_u2026__u2031_((byte[])var3.next()));
      }

      var2.append("]");
      return var2.toString();
   }

   private String spr_u2156__u2328_(Set arg0) {
      StringBuilder var2;
      (var2 = new StringBuilder()).append("[");
      Iterator var3 = arg0.iterator();

      while(var3.hasNext()) {
         if (var2.length() > 1) {
            var2.append(",");
         }

         sprgim var4 = sprgim.spr_u2531__u201C_(var3.next());
         var2.append(var4.spr_u222F__u2501_().spr_u2539__u2018_());
         var2.append(":");

         try {
            var2.append(sprfqe.spr_u252A__u201D_(var4.spr_u2540_().spr_u201C_().spr_u2018_()));
         } catch (IOException var6) {
            var2.append(var6.toString());
         }
      }

      var2.append("]");
      return var2.toString();
   }
   private void spr_u2551__u2327_/* $VF was: spr║⌧ */(Set arg0, sprgim arg1) throws sprlcm {
      if (!arg0.isEmpty()) {
         Iterator var3 = arg0.iterator();

         while (var3.hasNext()) {
            sprgim var4 = sprgim.spr_u2531__u201C_/* $VF was: spr┱“ */(var3.next());
            if (this.spr_u215F__u2328_/* $VF was: spr⅟⌨ */(arg1, var4)) {
               throw new sprlcm(sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("g<@-Z\u0006I%MhA;\b.Z'EhI&\b-P+D=L-Lh[=J<Z-Mf"));
            }
         }
      }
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

   private void spr_u2030__u2030_/* $VF was: spr‰‰ */(Set arg0, String arg1) throws sprlcm {
      if (arg0 != null) {
         for (String var4 : (Set<String>) arg0) {
            if (this.spr_u21A0__u2031_/* $VF was: spr↠‱ */(arg1, var4)) {
               return;
            }
         }

         if (arg1.length() != 0 || arg0.size() != 0) {
            throw new sprlcm(sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("@cq|vug6v{r\u007f\u007f6rrwdve`6ze3x|b3pay~6r6csa{zbgsw6`cqbasv8"));
         }
      }
   }

   private void spr_u203C__u2031_/* $VF was: spr‼‱ */(Set arg0, String arg1) throws sprlcm {
      if (!arg0.isEmpty()) {
         for (String var4 : (Set<String>) arg0) {
            if (this.spr_u21A0__u2031_/* $VF was: spr↠‱ */(arg1, var4)) {
               throw new sprlcm(sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("m%I!DhI,L:M;[hA;\b.Z'EhI&\b-P+D=L-Lh[=J<Z-Mf"));
            }
         }
      }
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

   private static String spr_u2513__u2030_/* $VF was: spr┓‰ */(String arg0) {
      String var1;
      if ((var1 = arg0.substring(arg0.indexOf(58) + 1)).indexOf(sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<9")) != -1) {
         var1 = var1.substring(var1.indexOf(sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007g")) + 2);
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

   private Set spr_u2154__u2030_/* $VF was: spr⅔‰ */(Set arg0, Set arg1) {
      HashSet var3 = new HashSet();
      Iterator var4 = arg1.iterator();

      while (var4.hasNext()) {
         sprszm var5 = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(
            ((sprsem)var4.next()).spr_u00A9__u21AE_/* $VF was: spr©↮ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().spr_u201C_/* $VF was: spr“ */()
         );
         if (arg0 != null) {
            for (sprszm var7 : (Set<sprszm>) arg0) {
               if (spr_u250F__u2327_/* $VF was: spr┏⌧ */(var5, var7)) {
                  var3.add(var5);
               } else if (spr_u250F__u2327_/* $VF was: spr┏⌧ */(var7, var5)) {
                  var3.add(var7);
               }
            }
         } else if (var5 != null) {
            var3.add(var5);
         }
      }

      return var3;
   }

   private Set spr_u2019__u2030_/* $VF was: spr’‰ */(Set arg0, Set arg1) {
      HashSet var3 = new HashSet();
      Iterator var4 = arg1.iterator();

      while (var4.hasNext()) {
         String var5 = this.spr_u232D__u2327_/* $VF was: spr⌭⌧ */(((sprsem)var4.next()).spr_u00A9__u21AE_/* $VF was: spr©↮ */());
         if (arg0 != null) {
            for (String var7 : (Set<String>) arg0) {
               if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(var7, var5)) {
                  var3.add(var7);
               } else if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(var5, var7)) {
                  var3.add(var5);
               }
            }
         } else if (var5 != null) {
            var3.add(var5);
         }
      }

      return var3;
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

   private static boolean spr_u250F__u2327_/* $VF was: spr┏⌧ */(sprszm arg0, sprszm arg1) {
      if (arg1.spr_u2339_/* $VF was: spr⌹ */() < 1) {
         return false;
      }

      if (arg1.spr_u2339_/* $VF was: spr⌹ */() > arg0.spr_u2339_/* $VF was: spr⌹ */()) {
         return false;
      }

      int var2 = 0;
      sprszm var8;
      sprxjm var3 = sprxjm.spr_u2531__u201C_/* $VF was: spr┱“ */(arg1.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      int var4;
      int var10000 = var4 = 0;

      while (true) {
         if (var10000 >= arg0.spr_u2339_/* $VF was: spr⌹ */()) {
            var8 = arg1;
            break;
         }

         var2 = var4;
         if (sprxjm.spr_u2531__u201C_/* $VF was: spr┱“ */(arg0.spr_u2026__u222B_/* $VF was: spr…∫ */(var4)).equals(var3)) {
            var8 = arg1;
            break;
         }

         var10000 = ++var4;
      }

      if (var8.spr_u2339_/* $VF was: spr⌹ */() > arg0.spr_u2339_/* $VF was: spr⌹ */() - var2) {
         return false;
      }

      for (int var9 = var4 = 0; var9 < arg1.spr_u2339_/* $VF was: spr⌹ */(); var9 = ++var4) {
         sprxjm var5 = sprxjm.spr_u2531__u201C_/* $VF was: spr┱“ */(arg1.spr_u2026__u222B_/* $VF was: spr…∫ */(var4));
         sprxjm var6 = sprxjm.spr_u2531__u201C_/* $VF was: spr┱“ */(arg0.spr_u2026__u222B_/* $VF was: spr…∫ */(var2 + var4));
         if (var5.spr_u2339_/* $VF was: spr⌹ */() != var6.spr_u2339_/* $VF was: spr⌹ */()) {
            return false;
         }

         if (!var5.spr_u2530__u21C7_/* $VF was: spr┰⇇ */().spr_u2583_/* $VF was: spr▃ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(var6.spr_u2530__u21C7_/* $VF was: spr┰⇇ */().spr_u2583_/* $VF was: spr▃ */())) {
            return false;
         }

         if (var5.spr_u2339_/* $VF was: spr⌹ */() == 1 && var5.spr_u2530__u21C7_/* $VF was: spr┰⇇ */().spr_u2583_/* $VF was: spr▃ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprkdm.spr_u2022_)) {
            if (!var6.spr_u2530__u21C7_/* $VF was: spr┰⇇ */()
               .spr_u2540_/* $VF was: spr╀ */()
               .toString()
               .startsWith(var5.spr_u2530__u21C7_/* $VF was: spr┰⇇ */().spr_u2540_/* $VF was: spr╀ */().toString())) {
               return false;
            }
         } else if (!sprtdm.spr_u3181__u2500_/* $VF was: sprㆁ─ */(var5, var6)) {
            return false;
         }
      }

      return true;
   }

   private void spr_u2519__u2030_/* $VF was: spr┙‰ */(Set arg0, byte[] arg1) throws sprlcm {
      if (!arg0.isEmpty()) {
         for (byte[] var4 : (Set<byte[]>) arg0) {
            if (this.spr_u2541__u2030_/* $VF was: spr╁‰ */(arg1, var4)) {
               throw new sprlcm(sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("_C6ze3pay~6rx3sku\u007fcwsw6`cqbasv8"));
            }
         }
      }
   }

   private void spr_u2159__u2327_/* $VF was: spr⅙⌧ */(Set arg0, sprgim arg1) throws sprlcm {
      if (arg0 != null) {
         for (sprgim var4 : (Set<sprgim>) arg0) {
            if (this.spr_u215F__u2328_/* $VF was: spr⅟⌨ */(arg1, var4)) {
               return;
            }
         }

         throw new sprlcm(sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("{=J\"M+\\hg<@-Z\u0006I%MhA;\b&G<\b.Z'EhIhX-Z%A<\\-Lh[=J<Z-Mf"));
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

   private void spr_u25D0__u2030_/* $VF was: spr◐‰ */(Set arg0, byte[] arg1) throws sprlcm {
      if (arg0 != null) {
         for (byte[] var4 : (Set<byte[]>) arg0) {
            if (this.spr_u2541__u2030_/* $VF was: spr╁‰ */(arg1, var4)) {
               return;
            }
         }

         if (arg1.length != 0 || arg0.size() != 0) {
            throw new sprlcm(sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("_C6ze3x|b3pay~6r6csa{zbgsw6`cqbasv8"));
         }
      }
   }

   private void spr_u250E__u2327_/* $VF was: spr┎⌧ */(Set arg0, sprszm arg1) throws sprlcm {
      if (arg0 != null) {
         if (!arg0.isEmpty() || arg1.spr_u2339_/* $VF was: spr⌹ */() != 0) {
            for (sprszm var4 : (Set<sprszm>) arg0) {
               if (spr_u250F__u2327_/* $VF was: spr┏⌧ */(arg1, var4)) {
                  return;
               }
            }

            throw new sprlcm(sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("{=J\"M+\\hL![<A&O=A;@-LhF)E-\b![hF'\\hN:G%\b)\b8M:E!\\<M,\b;]*\\:M-"));
         }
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

   private Set spr_u2538__u2327_/* $VF was: spr┸⌧ */(Set arg0, sprszm arg1) {
      if (arg0.isEmpty()) {
         if (arg1 == null) {
            return arg0;
         }

         arg0.add(arg1);
         return arg0;
      } else {
         HashSet var3 = new HashSet();

         for (sprszm var5 : (Set<sprszm>) arg0) {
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

   private void spr_u2019__u2326_/* $VF was: spr’⌦ */(Set arg0, sprszm arg1) throws sprlcm {
      if (!arg0.isEmpty()) {
         for (sprszm var4 : (Set<sprszm>) arg0) {
            if (spr_u250F__u2327_/* $VF was: spr┏⌧ */(arg1, var4)) {
               throw new sprlcm(sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("@cq|vug6w\u007f`bzxtcze{sw6}w~s3\u007f`6ud|{3w}6vnpzfrvr3eftgdvs"));
            }
         }
      }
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

   private Set spr_u215D__u2327_/* $VF was: spr⅝⌧ */(Set arg0, Set arg1) {
      HashSet var10000 = new HashSet(arg0);
      var10000.retainAll(arg1);
      return var10000;
   }

   private void spr_u2592__u2030_/* $VF was: spr▒‰ */(Set arg0, String arg1) throws sprlcm {
      if (!arg0.isEmpty()) {
         for (String var4 : (Set<String>) arg0) {
            if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg1, var4) || arg1.equalsIgnoreCase(var4)) {
               throw new sprlcm(sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0006{hA;\b.Z'EhI&\b-P+D=L-Lh[=J<Z-Mf"));
            }
         }
      }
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

   private void spr_u2518__u2031_/* $VF was: spr┘‱ */(Set arg0, String arg1) throws sprlcm {
      if (!arg0.isEmpty()) {
         for (String var4 : (Set<String>) arg0) {
            if (this.spr_u2326__u2031_/* $VF was: spr⌦‱ */(arg1, var4)) {
               throw new sprlcm(sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u001aahA;\b.Z'EhI&\b-P+D=L-Lh[=J<Z-Mf"));
            }
         }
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

   private boolean spr_u2533__u2019_/* $VF was: spr┳’ */(Object arg0, Object arg1) {
      if (arg0 == arg1) {
         return true;
      } else if (arg0 == null || arg1 == null) {
         return false;
      } else {
         return arg0 instanceof byte[] && arg1 instanceof byte[] ? sproze.spr_u2520__u201D_/* $VF was: spr┠” */((byte[])arg0, (byte[])arg1) : arg0.equals(arg1);
      }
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

   private Set spr_u2500__u2031_/* $VF was: spr─‱ */(Set arg0, String arg1) {
      if (arg0.isEmpty()) {
         if (arg1 == null) {
            return arg0;
         }

         arg0.add(arg1);
         return arg0;
      } else {
         HashSet var3 = new HashSet();

         for (String var5 : (Set<String>) arg0) {
            if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(var5, arg1)) {
               var3.add(arg1);
            } else if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg1, var5)) {
               var3.add(var5);
            } else {
               var3.add(var5);
               var3.add(arg1);
            }
         }

         return var3;
      }
   }

   private static int spr_u2327__u2030_/* $VF was: spr⌧‰ */(byte[] arg0, byte[] arg1) {
      if (sproze.spr_u2520__u201D_/* $VF was: spr┠” */(arg0, arg1)) {
         return 0;
      } else {
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(spr_u2557__u2030_/* $VF was: spr╗‰ */(arg0, arg1), arg0) ? 1 : -1;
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

   private boolean spr_u215F__u2328_/* $VF was: spr⅟⌨ */(sprgim arg0, sprgim arg1) {
      return arg1.equals(arg0);
   }

   private void spr_u250E__u2031_/* $VF was: spr┎‱ */(Set arg0, String arg1) throws sprlcm {
      if (arg0 != null) {
         for (String var4 : (Set<String>) arg0) {
            if (this.spr_u222C__u2031_/* $VF was: spr∬‱ */(arg1, var4) || arg1.equalsIgnoreCase(var4)) {
               return;
            }
         }

         if (arg1.length() != 0 || arg0.size() != 0) {
            throw new sprlcm(sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0006{hA;\b&G<\b.Z'EhIhX-Z%A<\\-Lh[=J<Z-Mf"));
         }
      }
   }

   private void spr_u2583__u2030_/* $VF was: spr▃‰ */(Set arg0, String arg1) throws sprlcm {
      if (arg0 != null) {
         for (String var4 : (Set<String>) arg0) {
            if (this.spr_u2326__u2031_/* $VF was: spr⌦‱ */(arg1, var4)) {
               return;
            }
         }

         if (arg1.length() != 0 || arg0.size() != 0) {
            throw new sprlcm(sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("FDZ6ze3x|b3pay~6r6csa{zbgsw6`cqbasv8"));
         }
      }
   }

   private byte[][] spr_u201C__u2030_/* $VF was: spr“‰ */(byte[] arg0, byte[] arg1, byte[] arg2, byte[] arg3) {
      int var5;
      byte[] var10000 = new byte[var5 = arg0.length];
      byte var10002 = 1;
      byte[] var6 = var10000;
      var10000 = new byte[var5];
      var10002 = 1;
      byte[] var7 = var10000;
      var10000 = new byte[var5];
      var10002 = 1;
      byte[] var8 = var10000;
      var10000 = new byte[var5];
      var10002 = 1;
      byte[] var9 = var10000;

      int var10;
      for (int var14 = var10 = 0; var14 < var5; var14 = var10) {
         var6[var10] = (byte)(arg0[var10] & arg1[var10]);
         var7[var10] = (byte)(arg0[var10] & arg1[var10] | ~arg1[var10]);
         var8[var10] = (byte)(arg2[var10] & arg3[var10]);
         var10002 = arg2[var10];
         int var10001 = var10;
         var10002 = (byte)(var10002 & arg3[var10] | ~arg3[var10]);
         var10++;
         var9[var10001] = var10002;
      }

      byte[][] var15 = new byte[4][];
      boolean var21 = true;
      var15[0] = var6;
      var15[1] = var7;
      var15[2] = var8;
      var15[3] = var9;
      return var15;
   }

   private boolean spr_u2541__u2030_/* $VF was: spr╁‰ */(byte[] arg0, byte[] arg1) {
      int var3;
      if ((var3 = arg0.length) != arg1.length / 2) {
         return false;
      }

      byte[] var10000 = new byte[var3];
      byte var10002 = 1;
      byte[] var4 = var10000;
      System.arraycopy(arg1, var3, var4, 0, var3);
      var10000 = new byte[var3];
      var10002 = 1;
      byte[] var5 = var10000;
      var10000 = new byte[var3];
      var10002 = 1;
      byte[] var6 = var10000;

      int var7;
      for (int var10 = var7 = 0; var10 < var3; var10 = var7) {
         var5[var7] = (byte)(arg1[var7] & var4[var7]);
         var10002 = arg0[var7];
         int var10001 = var7;
         var10002 = (byte)(var10002 & var4[var7]);
         var7++;
         var6[var10001] = var10002;
      }

      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(var5, var6);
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

   private Set spr_u232E__u2327_/* $VF was: spr⌮⌧ */(Set arg0, sprgim arg1) {
      HashSet var10000 = new HashSet(arg0);
      var10000.add(arg1);
      return var10000;
   }
}
