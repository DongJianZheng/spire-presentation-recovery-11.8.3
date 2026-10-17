package com.spire.presentation;

import com.spire.presentation.packages.sprdeja;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.sprkyq;
import com.spire.presentation.packages.sprquha;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

public class Section {
   private sprkyq spr_u2018_;
   private String spr_u2020_ = "http://schemas.microsoft.com/office/powerpoint/2010/main";
   private String spr_u2026_;
   private List<Long> spr_u203C_ = new ArrayList<>();
   private String spr_u201D_;
   private SectionList spr_u2031_;

   public String spr_u00A7__u2153_/* $VF was: spr§⅓ */() {
      return new StringBuilder().insert(0, "{").append(UUID.randomUUID().toString()).append("}").toString();
   }

   public int spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u2031_.spr_u201C__u2153_/* $VF was: spr“⅓ */(this);
   }

   public Section(SectionList sectionlist) {
      this.spr_u2031_ = sectionlist;
   }

   public void spr_u2521__u2153_/* $VF was: spr┡⅓ */(ISlide[] aislide) {
      int a = this.spr_u203C_.size();
      ISlide[] ax = aislide;
      int j = aislide.length;

      int axx;
      for (int l = axx = 0; l < j; l = axx) {
         ISlide islide = ax[axx];
         this.spr_u00AC__u2153_/* $VF was: spr¬⅓ */(a, islide);
         axx++;
         a++;
      }
   }

   public Section(SectionList sectionlist, sprhfr sprhfr) {
      this.spr_u2031_ = sectionlist;
      this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }

   public void setName(String s) {
      this.spr_u2026_ = s;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u203C_.clear();
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws Exception {
      sprhfr sprhfrx;
      (sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("section", this.spr_u2020_)).spr_uFE3C__u253B_/* $VF was: spr︼┻ */("name", this.spr_u2026_);
      if (this.spr_u201D_ == null || "".equals(this.spr_u201D_.trim())) {
         this.spr_u201D_ = this.spr_u00A7__u2153_/* $VF was: spr§⅓ */();
      }

      sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("id", this.spr_u201D_);
      sprhfr sprhfrxx = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("sldIdLst", this.spr_u2020_);
      Iterator ax;
      Iterator iterator1 = ax = this.spr_u203C_.iterator();

      while (iterator1.hasNext()) {
         Long axx = (Long)ax.next();
         iterator1 = ax;
         sprhfrxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("sldId", this.spr_u2020_).spr_uFE3C__u253B_/* $VF was: spr︼┻ */("id", axx.toString());
      }
   }

   public void spr_u2581__u2153_/* $VF was: spr▁⅓ */(ISlide islide) {
      ISlide[] aislide = this.spr_u250A__u3181_/* $VF was: spr┊ㆁ */();

      int a;
      for (int j = a = 0; j < aislide.length; j = ++a) {
         if (aislide[a] == islide) {
            this.spr_u233B__u00A9_/* $VF was: spr⌻© */(a);
            return;
         }
      }
   }

   public String getName() {
      return this.spr_u2026_;
   }

   public Section(SectionList sectionlist, String s) {
      this.spr_u2031_ = sectionlist;
      this.spr_u2026_ = s;
   }

   public void spr_u322B__u20E1__u2153_/* $VF was: spr㈫⃡⅓ */() {
      this.spr_u2031_.spr_u2584__u2153_/* $VF was: spr▄⅓ */(this.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */());
   }

   public List<Long> getSlideIdList() {
      return this.spr_u203C_;
   }

   public ISlide[] spr_u250A__u3181_/* $VF was: spr┊ㆁ */() {
      ISlide[] aislide1 = new ISlide[this.spr_u203C_.size()];
      boolean flag = true;
      ISlide[] aislide = aislide1;

      int a;
      for (int j = a = 0; j < aislide.length; j = a) {
         int k = a;
         ISlide islide = this.spr_u2031_.spr_u2026_.findSlide(Integer.valueOf(this.spr_u203C_.get(a).toString()));
         a++;
         aislide[k] = islide;
      }

      return aislide;
   }

   public void spr_u2121__u3028_/* $VF was: spr℡〨 */() {
      this.spr_u2031_.spr_u2019__u2154_/* $VF was: spr’⅔ */(this.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */());
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      if (i >= 0 && i <= this.spr_u203C_.size()) {
         this.spr_u2031_.spr_u2447__u2154_/* $VF was: spr⑇⅔ */(this, i);
      } else {
         throw new sprdeja();
      }
   }

   public void spr_u2536__u253A_/* $VF was: spr┶┺ */(sprhfr sprhfr, sprkyq sprkyq) {
      this.spr_u2018_ = sprkyq;
      if (sprhfr != null) {
         this.spr_u2026_ = sprhfr.spr_u258B__u253B_/* $VF was: spr▋┻ */("name", "");
         this.spr_u201D_ = sprhfr.spr_u258B__u253B_/* $VF was: spr▋┻ */("id", "");
         sprhfr sprhfrx;
         if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("sldIdLst", this.spr_u2020_)) != null) {
            Iterator iterator = sprhfrx.spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();

            label27:
            while (true) {
               Iterator iterator1 = iterator;

               while (iterator1.hasNext()) {
                  sprhfr ax;
                  if ((ax = (sprhfr)((sprkgr)iterator.next())) == null) {
                     continue label27;
                  }

                  if (!"sldId".equals(ax.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                     iterator1 = iterator;
                  } else {
                     this.spr_u203C_.add(Long.parseLong(ax.spr_u258B__u253B_/* $VF was: spr▋┻ */("id", "")));
                     iterator1 = iterator;
                  }
               }

               return;
            }
         }
      }
   }

   public void spr_u25A5__u2539_/* $VF was: spr▥┹ */(sprhfr sprhfr, String s) {
      this.spr_u2020_ = s;
      this.spr_u2536__u253A_/* $VF was: spr┶┺ */(sprhfr, sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */());
   }

   public ISlide spr_u00AC__u2153_/* $VF was: spr¬⅓ */(int i, ISlide islide) {
      if (i >= 0 && i <= this.spr_u203C_.size()) {
         return this.spr_u2031_.spr_u2159__u3028_/* $VF was: spr⅙〨 */(this, i, islide);
      } else {
         throw new sprdeja();
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u25A5__u2539_/* $VF was: spr▥┹ */(sprhfr, "http://schemas.microsoft.com/office/powerpoint/2010/main");
   }

   public void spr_u251F__u2153_/* $VF was: spr┟⅓ */(int i, ISlide islide) {
      if (i >= 0 && i <= this.spr_u203C_.size()) {
         this.spr_u2031_.spr_u258C__u2153_/* $VF was: spr▌⅓ */(this, i, islide);
      } else {
         throw new sprdeja();
      }
   }

   public void spr_u2523__u2510_/* $VF was: spr┣┐ */(int i, int j) {
      if (i >= 0 && i + j <= this.spr_u203C_.size() && j > 0) {
         int a;
         for (int l = a = 0; l < j; l = a) {
            a++;
            this.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
         }
      } else {
         throw new sprquha();
      }
   }
}
