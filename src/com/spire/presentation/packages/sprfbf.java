package com.spire.presentation.packages;

import java.util.Iterator;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class sprfbf {
   private sprhgm spr_u203C_;
   private static Set spr_u201D_ = Collections.unmodifiableSet(new HashSet());
   private sprdem spr_u2031_;

   public List spr_u322E__u20DE__u201D_/* $VF was: spr㈮⃞” */() {
      return sprkye.spr_u258B__u222E_/* $VF was: spr▋∮ */(this.spr_u203C_);
   }

   public BigInteger spr_u2587__u2013_/* $VF was: spr▇– */() {
      return this.spr_u2031_.spr_u2587__u2013_/* $VF was: spr▇– */() != null ? this.spr_u2031_.spr_u2587__u2013_/* $VF was: spr▇– */().spr_u2540_/* $VF was: spr╀ */() : null;
   }

   public sprhgm spr_u25A1__u201D_/* $VF was: spr□” */() {
      return this.spr_u203C_;
   }

   public boolean spr_u2046__u201D_/* $VF was: spr⁆” */() {
      return this.spr_u2031_.spr_u2046__u201D_/* $VF was: spr⁆” */() != null ? this.spr_u2031_.spr_u2046__u201D_/* $VF was: spr⁆” */().spr_u2527__u222B_/* $VF was: spr┧∫ */() : false;
   }

   public sprlem spr_uFE3B__u201D_/* $VF was: spr︻” */() {
      return this.spr_u2031_.spr_uFE3B__u201D_/* $VF was: spr︻” */() != null ? this.spr_u2031_.spr_uFE3B__u201D_/* $VF was: spr︻” */() : null;
   }

   public sprddm spr_u2582__u222D_/* $VF was: spr▂∭ */() {
      return this.spr_u2031_.spr_u2513__u2022_/* $VF was: spr┓• */().spr_u2541__u2013_/* $VF was: spr╁– */();
   }

   public sprfbf(byte[] abyte) throws IOException {
      this(new ByteArrayInputStream(abyte));
   }

   public void spr_u2524__u201D_/* $VF was: spr┤” */(Set set, Set set1, Set set2) throws sprahf {
      set = this.spr_u2247__u201D_/* $VF was: spr≇” */(set);
      set1 = this.spr_u2247__u201D_/* $VF was: spr≇” */(set1);
      set2 = this.spr_u2247__u201D_/* $VF was: spr≇” */(set2);
      if (!set.contains(this.spr_u2580__u201D_/* $VF was: spr▀” */())) {
         throw new sprsff(sprtbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("[(X8L>]mJ\"G9H$G>\t8G&G\"^#\t,E*F?@9A "), 128);
      }

      if (set1 != null && this.spr_uFE3B__u201D_/* $VF was: spr︻” */() != null && !set1.contains(this.spr_uFE3B__u201D_/* $VF was: spr︻” */())) {
         throw new sprsff(sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */("!<\",6*'y06=-20=*s,=2=6$7s)<5::*"), 256);
      }

      if (this.spr_u25A1__u201D_/* $VF was: spr□” */() != null && set2 != null) {
         Enumeration enumeration = this.spr_u25A1__u201D_/* $VF was: spr□” */().spr_u201C__u21C7_/* $VF was: spr“⇇ */();

         while (enumeration.hasMoreElements()) {
            sprlem sprlem = (sprlem)enumeration.nextElement();
            if (!set2.contains(sprlem)) {
               throw new sprsff(sprtbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("[(X8L>]mJ\"G9H$G>\t8G&G\"^#\t(Q9L#Z$F#"), 8388608);
            }
         }
      }

      if (sprkye.spr_u250B__u201D_/* $VF was: spr┋” */(this.spr_u2580__u201D_/* $VF was: spr▀” */().spr_u2539__u2018_/* $VF was: spr┹‘ */()) != this.spr_u2518__u201D_/* $VF was: spr┘” */().length) {
         throw new sprsff(sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */(":4#+:7'y704< -s-;<s.!6=>s5674-;"), 4);
      }
   }

   public sprlem spr_u2580__u201D_/* $VF was: spr▀” */() {
      return this.spr_u2031_.spr_u2513__u2022_/* $VF was: spr┓• */().spr_u2541__u2013_/* $VF was: spr╁– */().spr_u250F_/* $VF was: spr┏ */();
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_.spr_u201D_/* $VF was: spr” */().spr_u2122__u232E_/* $VF was: spr™⌮ */();
   }

   public Set spr_u2515__u2021_/* $VF was: spr┕‡ */() {
      return this.spr_u203C_ == null ? spr_u201D_ : Collections.unmodifiableSet(new HashSet<>(Arrays.asList(this.spr_u203C_.spr_u2515__u2021_/* $VF was: spr┕‡ */())));
   }

   public sprfbf(sprdem sprdem) {
      this.spr_u2031_ = sprdem;
      this.spr_u203C_ = sprdem.spr_u25A1__u201D_/* $VF was: spr□” */();
   }

   public sprrdm spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem sprlem) {
      return this.spr_u203C_ != null ? this.spr_u203C_.spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem) : null;
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
   }

   public Set spr_uFEFF__u2014__u2021_/* $VF was: spr﻿—‡ */() {
      return this.spr_u203C_ == null ? spr_u201D_ : Collections.unmodifiableSet(new HashSet<>(Arrays.asList(this.spr_u203C_.spr_uFEFF__u2014__u2021_/* $VF was: spr﻿—‡ */())));
   }

   public boolean spr_u2536__u201D_/* $VF was: spr┶” */() {
      return this.spr_u203C_ != null;
   }

   public byte[] spr_u2518__u201D_/* $VF was: spr┘” */() {
      return this.spr_u2031_.spr_u2513__u2022_/* $VF was: spr┓• */().spr_u2532__u21C7_/* $VF was: spr┲⇇ */();
   }

   public sprfbf(InputStream inputstream) throws IOException {
      this(spr_u2031__u201D_/* $VF was: spr‱” */(inputstream));
   }

   private Set spr_u2247__u201D_(Set arg0) {
      if (arg0 == null) {
         return arg0;
      } else {
         HashSet var2 = new HashSet(arg0.size());
         Iterator var3 = arg0.iterator();

         while(var3.hasNext()) {
            Object var4;
            if ((var4 = var3.next()) instanceof String) {
               var2.add(new sprlem((String)var4));
            } else {
               var2.add(var4);
            }
         }

         return var2;
      }
   }


    private static  sprdem spr_u2031__u201D_(InputStream arg0) throws IOException {
        try {
            return sprdem.spr_u2531__u201C_(new sprrzm(arg0).spr_u2500__uFEFF__u2014_());
        }
        catch (ClassCastException classCastException) {
            throw new IOException(new StringBuilder().insert(0, sprtbz.spr_u2156__u201C_(" H!O\"[ L)\t?L<\\(Z9_u0013_m")).append(classCastException).toString());
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw new IOException(new StringBuilder().insert(0, sprywe.spr_u2156__u201C_(">8??<+><7y!<\",6*'cs")).append(illegalArgumentException).toString());
        }
    }
}
